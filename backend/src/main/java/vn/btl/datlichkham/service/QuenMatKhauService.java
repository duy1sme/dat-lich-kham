package vn.btl.datlichkham.service;

import java.security.SecureRandom;
import java.time.Clock;
import java.time.LocalDateTime;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vn.btl.datlichkham.common.ApiException;
import vn.btl.datlichkham.dto.DatLaiMatKhauRequest;
import vn.btl.datlichkham.dto.QuenMatKhauRequest;
import vn.btl.datlichkham.dto.ThongBaoResponse;
import vn.btl.datlichkham.entity.KenhXacMinh;
import vn.btl.datlichkham.entity.MaXacMinh;
import vn.btl.datlichkham.entity.TaiKhoan;
import vn.btl.datlichkham.repository.MaXacMinhRepository;
import vn.btl.datlichkham.repository.TaiKhoanRepository;
import vn.btl.datlichkham.sms.CongSms;

/**
 * Quen mat khau (F01, UC01c): gui ma 6 chu so qua email hoac SMS, nhap dung ma thi dat mat khau moi.
 * - Luon tra cung 1 thong bao du tai khoan co ton tai hay khong (khong lo ai co tai khoan).
 * - Ma het han sau 15 phut, sai qua 5 lan thi phai xin ma moi, moi tai khoan xin toi da 1 lan/60 giay.
 */
@Service
public class QuenMatKhauService {

    private static final Logger log = LoggerFactory.getLogger(QuenMatKhauService.class);
    static final int PHUT_HIEU_LUC = 15;
    static final int SO_LAN_SAI_TOI_DA = 5;
    static final int GIAY_CHO_GUI_LAI = 60;
    private static final String THONG_BAO_CHUNG =
            "Nếu thông tin đúng, mã xác minh 6 chữ số đã được gửi. Mã có hiệu lực trong 15 phút.";

    private final TaiKhoanRepository taiKhoanRepository;
    private final MaXacMinhRepository maXacMinhRepository;
    private final PasswordEncoder passwordEncoder;
    private final ObjectProvider<JavaMailSender> mailSender;
    private final CongSms congSms;
    private final Clock clock;
    private final String emailGui;
    private final SecureRandom random = new SecureRandom();

    public QuenMatKhauService(TaiKhoanRepository taiKhoanRepository, MaXacMinhRepository maXacMinhRepository,
                              PasswordEncoder passwordEncoder, ObjectProvider<JavaMailSender> mailSender,
                              CongSms congSms, Clock clock,
                              @Value("${spring.mail.username:}") String emailGui) {
        this.taiKhoanRepository = taiKhoanRepository;
        this.maXacMinhRepository = maXacMinhRepository;
        this.passwordEncoder = passwordEncoder;
        this.mailSender = mailSender;
        this.congSms = congSms;
        this.clock = clock;
        this.emailGui = emailGui;
    }

    @Transactional
    public ThongBaoResponse guiMa(QuenMatKhauRequest req) {
        Optional<TaiKhoan> tim = timTaiKhoan(req.dinhDanh(), req.kenh());
        if (tim.isEmpty() || !tim.get().isKichHoat()) {
            return new ThongBaoResponse(THONG_BAO_CHUNG);
        }
        TaiKhoan tk = tim.get();
        LocalDateTime now = LocalDateTime.now(clock);

        // Chong xin ma lien tuc
        Optional<MaXacMinh> gan = maXacMinhRepository.findFirstByTaiKhoanIdOrderByNgayTaoDesc(tk.getId());
        if (gan.isPresent() && gan.get().getNgayTao().isAfter(now.minusSeconds(GIAY_CHO_GUI_LAI))) {
            return new ThongBaoResponse(THONG_BAO_CHUNG);
        }

        // Vo hieu cac ma cu, tao ma moi
        maXacMinhRepository.findByTaiKhoanIdAndDaDungFalse(tk.getId()).forEach(MaXacMinh::danhDauDaDung);
        String ma = String.format("%06d", random.nextInt(1_000_000));
        maXacMinhRepository.save(new MaXacMinh(tk.getId(), req.kenh(), passwordEncoder.encode(ma),
                now, now.plusMinutes(PHUT_HIEU_LUC)));

        String noiDung = "Ma xac minh dat lai mat khau cua ban la " + ma
                + ". Ma co hieu luc " + PHUT_HIEU_LUC + " phut. Khong chia se ma nay cho ai.";
        if (req.kenh() == KenhXacMinh.SMS) {
            congSms.gui(tk.getSoDienThoai(), noiDung);
        } else {
            guiEmail(tk.getEmail(), noiDung);
        }
        return new ThongBaoResponse(THONG_BAO_CHUNG);
    }

    /**
     * Nhap sai van phai luu so lan sai, nen KHONG rollback khi nem ApiException.
     */
    @Transactional(noRollbackFor = ApiException.class)
    public void datLai(DatLaiMatKhauRequest req) {
        KenhXacMinh kenh = req.dinhDanh().contains("@") ? KenhXacMinh.EMAIL : KenhXacMinh.SMS;
        TaiKhoan tk = timTaiKhoan(req.dinhDanh(), kenh).orElseThrow(QuenMatKhauService::maSai);
        MaXacMinh mxm = maXacMinhRepository.findFirstByTaiKhoanIdOrderByNgayTaoDesc(tk.getId())
                .orElseThrow(QuenMatKhauService::maSai);

        LocalDateTime now = LocalDateTime.now(clock);
        if (mxm.isDaDung() || now.isAfter(mxm.getHetHan()) || mxm.getSoLanSai() >= SO_LAN_SAI_TOI_DA) {
            throw maSai();
        }
        if (!passwordEncoder.matches(req.maXacMinh(), mxm.getMaHash())) {
            mxm.tangLanSai();
            throw maSai();
        }
        mxm.danhDauDaDung();
        tk.setMatKhauHash(passwordEncoder.encode(req.matKhauMoi()));
    }

    private Optional<TaiKhoan> timTaiKhoan(String dinhDanh, KenhXacMinh kenh) {
        String s = dinhDanh.trim();
        return kenh == KenhXacMinh.EMAIL
                ? taiKhoanRepository.findByEmail(s.toLowerCase())
                : taiKhoanRepository.findBySoDienThoai(s);
    }

    /** Khong cau hinh SMTP (chay thu tren may) thi in ma ra log thay vi gui. */
    private void guiEmail(String toi, String noiDung) {
        JavaMailSender sender = mailSender.getIfAvailable();
        if (sender == null || emailGui == null || emailGui.isBlank()) {
            log.warn("[EMAIL DEMO - chua cau hinh SMTP] Gui toi {}: {}", toi, noiDung);
            return;
        }
        try {
            SimpleMailMessage m = new SimpleMailMessage();
            m.setFrom(emailGui);
            m.setTo(toi);
            m.setSubject("Mã xác minh đặt lại mật khẩu");
            m.setText(noiDung);
            sender.send(m);
        } catch (Exception e) {
            log.error("Gui email ma xac minh toi {} that bai: {}", toi, e.getMessage());
        }
    }

    private static ApiException maSai() {
        return new ApiException(HttpStatus.BAD_REQUEST, "MA_XAC_MINH_SAI",
                "Mã xác minh không đúng hoặc đã hết hạn. Vui lòng kiểm tra lại hoặc xin mã mới.");
    }
}
