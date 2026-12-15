package vn.btl.datlichkham.service;

import java.security.SecureRandom;
import java.time.Clock;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vn.btl.datlichkham.common.Loi;
import vn.btl.datlichkham.common.RangBuoc;
import vn.btl.datlichkham.dto.LichHenResponse;
import vn.btl.datlichkham.entity.BenhNhan;
import vn.btl.datlichkham.entity.KhungGio;
import vn.btl.datlichkham.entity.LichHen;
import vn.btl.datlichkham.entity.LoaiLich;
import vn.btl.datlichkham.entity.TrangThaiCa;
import vn.btl.datlichkham.entity.TrangThaiLich;
import vn.btl.datlichkham.event.LichHenBiHuyEvent;
import vn.btl.datlichkham.repository.KhungGioRepository;
import vn.btl.datlichkham.repository.LichHenRepository;

/**
 * Nghiep vu dat, doi, huy lich dung chung cho benh nhan, le tan va bac si (F04, F05, F10, F13).
 *
 * Chong dat trung KHONG dua vao viec "kiem tra truoc roi moi luu" (2 request cung luc deu thay khung trong).
 * Ta cu luu, va de rang buoc UNIQUE trong MySQL chan; loi rang buoc doi thanh 409 (NFR04, F04-3).
 */
@Service
public class LichHenService {

    /** BR04: benh nhan doi/huy khi con it nhat 120 phut. */
    static final long PHUT_TOI_THIEU_DOI_HUY = 120;
    /** BR03: khong dat xa hon 30 ngay. */
    static final long NGAY_DAT_TOI_DA = 30;

    private static final DateTimeFormatter NGAY_MA = DateTimeFormatter.ofPattern("yyMMdd");
    private static final String KY_TU_MA = "ABCDEFGHJKLMNPQRSTUVWXYZ23456789";

    private final LichHenRepository lichHenRepository;
    private final KhungGioRepository khungGioRepository;
    private final LichHenMapper mapper;
    private final ApplicationEventPublisher events;
    private final Clock clock;
    private final SecureRandom random = new SecureRandom();

    public LichHenService(LichHenRepository lichHenRepository, KhungGioRepository khungGioRepository,
                          LichHenMapper mapper, ApplicationEventPublisher events, Clock clock) {
        this.lichHenRepository = lichHenRepository;
        this.khungGioRepository = khungGioRepository;
        this.mapper = mapper;
        this.events = events;
        this.clock = clock;
    }

    // ------------------------------------------------------------------ dat lich

    /**
     * Tao lich moi (F04 benh nhan/le tan dat, F10 khach khong hen, F13 tai kham).
     * Nem 409 KHUNG_GIO_DA_DAT / TRUNG_GIO_BENH_NHAN / KHUNG_GIO_KHONG_KHA_DUNG.
     */
    @Transactional
    public LichHen taoLich(BenhNhan bn, Long khungGioId, String lyDo, LoaiLich loai,
                           TrangThaiLich trangThaiDau, Long nguoiTaoId, Long taiKhamTuId) {
        KhungGio k = layKhung(khungGioId);
        kiemTraKhungDatDuoc(k);

        LichHen l = new LichHen();
        l.setMaLich(taoMaLich());
        l.setBenhNhan(bn);
        l.ganKhung(k);
        l.setLyDoKham(AuthService.rongThanhNull(lyDo));
        l.setLoai(loai);
        l.setTrangThai(trangThaiDau);
        l.setNguoiTaoId(nguoiTaoId);
        l.setTaiKhamTuId(taiKhamTuId);
        return luu(l);
    }

    // ------------------------------------------------------------------ doi, huy

    /**
     * F05: doi sang khung moi tren CHINH lich do (giu nguyen ma lich).
     * Khung moi bi chiem -> MySQL tu choi -> transaction rollback -> lich cu giu nguyen (F05-4).
     * apMocHaiGio = true voi benh nhan (BR04); le tan dat ho khong ap moc [DX].
     */
    @Transactional
    public LichHen doiLich(LichHen l, Long khungGioMoiId, boolean apMocHaiGio) {
        if (!l.getTrangThai().chuaDen()) {
            throw Loi.saiTrangThai("Chỉ đổi được lịch đang chờ xác nhận hoặc đã xác nhận.");
        }
        if (apMocHaiGio) kiemTraMocHaiGio(l);
        if (l.getKhungGio().getId().equals(khungGioMoiId)) {
            throw Loi.duLieuSai("Giờ mới trùng với giờ hiện tại của lịch.");
        }
        KhungGio moi = layKhung(khungGioMoiId);
        kiemTraKhungDatDuoc(moi);

        l.ganKhung(moi);
        l.setTrangThai(TrangThaiLich.CHO_XAC_NHAN); // [DX] doi xong le tan xac nhan lai, gui thu moi
        return luu(l);
    }

    /** F05: huy lich. Benh nhan ap moc 2 gio (BR04); le tan khong ap [DX]. */
    @Transactional
    public LichHen huyLich(LichHen l, String lyDo, Long nguoiHuyId, boolean apMocHaiGio) {
        if (!l.getTrangThai().chuaDen()) {
            throw Loi.saiTrangThai("Lịch này không còn hủy được (đã hủy, đã check-in hoặc đã khám).");
        }
        if (apMocHaiGio) kiemTraMocHaiGio(l);
        String lyDoHuy = AuthService.rongThanhNull(lyDo);
        l.huy(lyDoHuy == null ? "Không ghi lý do" : lyDoHuy, nguoiHuyId, LocalDateTime.now(clock));
        LichHen daLuu = lichHenRepository.saveAndFlush(l);
        events.publishEvent(new LichHenBiHuyEvent(daLuu.getId(), daLuu.getLyDoHuy(), false));
        return daLuu;
    }

    // ------------------------------------------------------------------ xem

    @Transactional(readOnly = true)
    public List<LichHenResponse> cuaBenhNhan(Long benhNhanId, TrangThaiLich trangThai) {
        return lichHenRepository.cuaBenhNhan(benhNhanId, trangThai).stream().map(mapper::tu).toList();
    }

    @Transactional(readOnly = true)
    public LichHen layLich(Long id) {
        return lichHenRepository.findById(id).orElseThrow(() -> Loi.khongTimThay("Không tìm thấy lịch hẹn."));
    }

    // ------------------------------------------------------------------ kiem tra dung chung

    /** BR03 + F16: khung phai thuoc ca da phan cong, chua qua gio, khong xa hon 30 ngay. */
    void kiemTraKhungDatDuoc(KhungGio k) {
        if (k.getCaLam().getTrangThai() != TrangThaiCa.DA_PHAN_CONG) {
            throw Loi.xungDot("KHUNG_GIO_KHONG_KHA_DUNG", "Ca khám này chưa mở đặt lịch hoặc đã ngừng nhận.");
        }
        LocalDateTime now = LocalDateTime.now(clock);
        LocalDateTime gio = k.thoiGian();
        if (!gio.isAfter(now)) {
            throw Loi.xungDot("KHUNG_GIO_KHONG_KHA_DUNG", "Giờ khám này đã qua, vui lòng chọn giờ khác.");
        }
        if (gio.isAfter(now.plusDays(NGAY_DAT_TOI_DA))) {
            throw Loi.xungDot("KHUNG_GIO_KHONG_KHA_DUNG", "Chỉ đặt được lịch trong vòng 30 ngày tới.");
        }
    }

    /** BR04: con it nhat 120 phut truoc gio kham. Dung 120 phut van duoc, 119 phut thi khong. */
    void kiemTraMocHaiGio(LichHen l) {
        LocalDateTime now = LocalDateTime.now(clock);
        if (now.isAfter(l.getThoiGianKham().minusMinutes(PHUT_TOI_THIEU_DOI_HUY))) {
            throw Loi.xungDot("QUA_HAN_DOI_HUY",
                    "Chỉ được đổi hoặc hủy trước giờ khám ít nhất 2 giờ. Vui lòng liên hệ lễ tân.");
        }
    }

    KhungGio layKhung(Long id) {
        return khungGioRepository.findById(id).orElseThrow(() -> Loi.khongTimThay("Không tìm thấy khung giờ."));
    }

    /** Luu va day xuong MySQL ngay de bat loi rang buoc UNIQUE tai cho. */
    private LichHen luu(LichHen l) {
        try {
            return lichHenRepository.saveAndFlush(l);
        } catch (DataIntegrityViolationException e) {
            throw RangBuoc.doiThanhLoi(e);
        }
    }

    /** Vd LH261221-K7QMXA: ngay dat + 6 ky tu ngau nhien (bo cac ky tu de nham 0/O, 1/I). */
    private String taoMaLich() {
        StringBuilder sb = new StringBuilder("LH").append(LocalDateTime.now(clock).format(NGAY_MA)).append('-');
        for (int i = 0; i < 6; i++) sb.append(KY_TU_MA.charAt(random.nextInt(KY_TU_MA.length())));
        return sb.toString();
    }
}
