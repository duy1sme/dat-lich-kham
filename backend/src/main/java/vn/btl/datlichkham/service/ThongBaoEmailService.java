package vn.btl.datlichkham.service;

import java.time.Clock;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;
import vn.btl.datlichkham.entity.CaLam;
import vn.btl.datlichkham.entity.EmailDaGui;
import vn.btl.datlichkham.entity.LichHen;
import vn.btl.datlichkham.entity.LoaiEmail;
import vn.btl.datlichkham.entity.TrangThaiLich;
import vn.btl.datlichkham.event.LichHenBiHuyEvent;
import vn.btl.datlichkham.event.LichHenDaXacNhanEvent;
import vn.btl.datlichkham.repository.EmailDaGuiRepository;
import vn.btl.datlichkham.repository.LichHenRepository;

/**
 * F07: gui email sau khi transaction commit; nhac lich vao ngay truoc ngay kham (BR05).
 * - Gui o luong rieng (@Async) nen SMTP cham/treo khong lam treo API xac nhan, huy lich.
 * - Moi lan gui (thanh cong hay that bai) deu ghi vao email_da_gui (F07-1, F07-4).
 * - Da gui thanh cong thi khong gui lai cung loai, cung phien ban lich (F07-3). That bai thi lan sau thu lai.
 */
@Service
public class ThongBaoEmailService {

    private static final Logger log = LoggerFactory.getLogger(ThongBaoEmailService.class);
    private static final DateTimeFormatter NGAY_GIO = DateTimeFormatter.ofPattern("HH:mm 'ngày' dd/MM/yyyy");
    private static final List<TrangThaiLich> CON_HIEU_LUC = List.of(TrangThaiLich.DA_XAC_NHAN);

    private final JavaMailSender sender;
    private final LichHenRepository lichRepo;
    private final EmailDaGuiRepository logRepo;
    private final Clock clock;
    private final String from;

    public ThongBaoEmailService(JavaMailSender sender, LichHenRepository lichRepo, EmailDaGuiRepository logRepo,
                                Clock clock, @Value("${spring.mail.username:}") String from) {
        this.sender = sender;
        this.lichRepo = lichRepo;
        this.logRepo = logRepo;
        this.clock = clock;
        this.from = from;
    }

    @Async
    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void daXacNhan(LichHenDaXacNhanEvent e) {
        guiTheoLich(e.lichHenId(), LoaiEmail.XAC_NHAN, e.phienBan(), "Xác nhận lịch khám",
                "Lịch khám của bạn đã được lễ tân xác nhận.");
    }

    @Async
    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void daHuy(LichHenBiHuyEvent e) {
        LichHen l = lichRepo.findById(e.lichHenId()).orElse(null);
        if (l == null) return;
        if (e.moiDatLai()) {
            guiTheoLich(l.getId(), LoaiEmail.MOI_DAT_LAI, l.getPhienBan(), "Lịch khám thay đổi - vui lòng đặt lại",
                    "Bác sĩ phát sinh lịch bận nên lịch khám của bạn đã được hủy. Vui lòng đăng nhập để chọn lịch khác.");
        } else {
            guiTheoLich(l.getId(), LoaiEmail.HUY_LICH, l.getPhienBan(), "Thông báo hủy lịch khám",
                    "Lịch khám của bạn đã được hủy. Lý do: " + e.lyDo());
        }
    }

    /** BR05: nhac lich ngay mai. Gio chay doi duoc bang app.email.nhac-cron (vd khi kiem thu: 0 * * * * *). */
    @Scheduled(cron = "${app.email.nhac-cron:0 0 9 * * *}", zone = "Asia/Ho_Chi_Minh")
    @Transactional
    public void nhacLichNgayMai() {
        LocalDate mai = LocalDate.now(clock).plusDays(1);
        List<LichHen> ds = lichRepo.findByThoiGianKhamGreaterThanEqualAndThoiGianKhamLessThanAndTrangThaiIn(
                mai.atStartOfDay(), mai.plusDays(1).atStartOfDay(), CON_HIEU_LUC);
        for (LichHen l : ds) {
            guiTheoLich(l.getId(), LoaiEmail.NHAC_LICH, l.getPhienBan(), "Nhắc lịch khám ngày mai",
                    "Bạn có lịch khám vào ngày mai. Vui lòng đến trước giờ hẹn 15 phút để làm thủ tục.");
        }
    }

    private void guiTheoLich(Long id, LoaiEmail loai, int phienBan, String tieuDe, String loiMo) {
        LichHen l = lichRepo.findById(id).orElse(null);
        if (l == null) return;
        String toi = l.getBenhNhan().getEmail();
        if (toi == null || toi.isBlank()) return;            // F07-6: khong co email thi bo qua
        if (from == null || from.isBlank()) {
            log.info("Chua cau hinh MAIL_USERNAME, bo qua email {} cho lich {}", loai, id);
            return;
        }
        EmailDaGui ghi = logRepo.findByLichHenIdAndLoaiAndPhienBanLich(id, loai, phienBan).orElse(null);
        if (ghi != null && ghi.isThanhCong()) return;        // F07-3: da gui roi
        try {
            SimpleMailMessage m = new SimpleMailMessage();
            m.setFrom(from);
            m.setTo(toi);
            m.setSubject("[Phòng khám An Bình] " + tieuDe);
            m.setText(noiDung(l, loiMo));
            sender.send(m);
            luu(ghi, id, loai, phienBan, toi, true, null);
        } catch (Exception ex) {                             // F07-4: ghi loi, khong doi trang thai lich
            log.warn("Khong gui duoc email {} cho lich {}: {}", loai, id, ex.getMessage());
            String loi = ex.getMessage() == null ? ex.getClass().getSimpleName() : ex.getMessage();
            luu(ghi, id, loai, phienBan, toi, false, loi.length() > 255 ? loi.substring(0, 255) : loi);
        }
    }

    private void luu(EmailDaGui ghi, Long id, LoaiEmail loai, int phienBan, String toi, boolean ok, String loi) {
        if (ghi == null) logRepo.save(new EmailDaGui(id, loai, phienBan, toi, ok, loi));
        else { ghi.capNhat(toi, ok, loi); logRepo.save(ghi); }
    }

    /** F07-1: thu ghi ro ma lich, ngay gio, bac si, chuyen khoa, phong. */
    private String noiDung(LichHen l, String loiMo) {
        CaLam ca = l.getCaLam();
        StringBuilder sb = new StringBuilder();
        sb.append("Xin chào ").append(l.getBenhNhan().getHoTen()).append(",\n\n").append(loiMo).append("\n\n");
        sb.append("Mã lịch: ").append(l.getMaLich()).append('\n');
        sb.append("Thời gian: ").append(l.getThoiGianKham().format(NGAY_GIO)).append('\n');
        if (ca.getBacSi() != null) {
            sb.append("Bác sĩ: ").append(ca.getBacSi().getHoTen()).append('\n');
            if (ca.getBacSi().getChuyenKhoa() != null) {
                sb.append("Chuyên khoa: ").append(ca.getBacSi().getChuyenKhoa().getTen()).append('\n');
            }
        }
        if (ca.getPhong() != null) sb.append("Phòng: ").append(ca.getPhong().getTen()).append('\n');
        sb.append("\nTrân trọng,\nPhòng khám An Bình");
        return sb.toString();
    }
}
