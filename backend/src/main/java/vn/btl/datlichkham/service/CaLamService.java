package vn.btl.datlichkham.service;

import java.time.Clock;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vn.btl.datlichkham.common.Loi;
import vn.btl.datlichkham.dto.CaLamResponse;
import vn.btl.datlichkham.dto.CaXemTruocResponse;
import vn.btl.datlichkham.dto.DinhDang;
import vn.btl.datlichkham.dto.KhungGioResponse;
import vn.btl.datlichkham.dto.PhanCongRequest;
import vn.btl.datlichkham.dto.TaoCaRequest;
import vn.btl.datlichkham.entity.BacSi;
import vn.btl.datlichkham.entity.CaLam;
import vn.btl.datlichkham.entity.KhungGio;
import vn.btl.datlichkham.entity.Phong;
import vn.btl.datlichkham.entity.TrangThaiCa;
import vn.btl.datlichkham.entity.TrangThaiLich;
import vn.btl.datlichkham.repository.BacSiRepository;
import vn.btl.datlichkham.repository.BaoBanRepository;
import vn.btl.datlichkham.repository.CaLamRepository;
import vn.btl.datlichkham.repository.LichHenRepository;
import vn.btl.datlichkham.repository.PhongRepository;

/** F15 tao ca theo tuan, sinh khung 30 phut; F16 phan cong bac si + phong, chan chong gio (BR09). */
@Service
public class CaLamService {

    /** BR01 */
    static final int PHUT_MOI_KHUNG = 30;

    private final CaLamRepository caLamRepository;
    private final BacSiRepository bacSiRepository;
    private final PhongRepository phongRepository;
    private final LichHenRepository lichHenRepository;
    private final BaoBanRepository baoBanRepository;
    private final Clock clock;

    public CaLamService(CaLamRepository caLamRepository, BacSiRepository bacSiRepository,
                        PhongRepository phongRepository, LichHenRepository lichHenRepository,
                        BaoBanRepository baoBanRepository, Clock clock) {
        this.caLamRepository = caLamRepository;
        this.bacSiRepository = bacSiRepository;
        this.phongRepository = phongRepository;
        this.lichHenRepository = lichHenRepository;
        this.baoBanRepository = baoBanRepository;
        this.clock = clock;
    }

    // ------------------------------------------------------------------ F15

    /** Xem truoc: tra danh sach ca se tao, KHONG luu. */
    public List<CaXemTruocResponse> xemTruoc(TaoCaRequest r) {
        List<LocalDate> cacNgay = kiemTraVaLayNgay(r);
        List<String> khung = cacGioKhung(r.gioBatDau(), r.gioKetThuc());
        int soCa = r.soCa() == null ? 1 : r.soCa();
        List<CaXemTruocResponse> kq = new ArrayList<>();
        for (LocalDate ngay : cacNgay) {
            for (int i = 0; i < soCa; i++) {
                kq.add(new CaXemTruocResponse(ngay.toString(), DinhDang.gio(r.gioBatDau()),
                        DinhDang.gio(r.gioKetThuc()), khung.size(), khung));
            }
        }
        return kq;
    }

    /** Luu ca (CHUA_PHAN_CONG) va sinh khung 30 phut cho moi ca. Ca 08:00-10:00 -> 4 khung (F15-2). */
    @Transactional
    public List<CaLamResponse> taoCa(TaoCaRequest r, Long quanTriId) {
        List<LocalDate> cacNgay = kiemTraVaLayNgay(r);
        int soCa = r.soCa() == null ? 1 : r.soCa();
        List<CaLamResponse> kq = new ArrayList<>();
        for (LocalDate ngay : cacNgay) {
            for (int i = 0; i < soCa; i++) {
                CaLam ca = new CaLam();
                ca.setNgay(ngay);
                ca.setGioBatDau(r.gioBatDau());
                ca.setGioKetThuc(r.gioKetThuc());
                ca.setTaoBoi(quanTriId);
                for (LocalTime t = r.gioBatDau(); t.isBefore(r.gioKetThuc()); t = t.plusMinutes(PHUT_MOI_KHUNG)) {
                    ca.themKhung(new KhungGio(t, t.plusMinutes(PHUT_MOI_KHUNG)));
                }
                kq.add(CaLamResponse.tu(caLamRepository.save(ca), 0));
            }
        }
        return kq;
    }

    /** F15-3, F15-4 va gioi han 1 tuan. Tra ve cac ngay trong khoang co thu duoc chon. */
    private List<LocalDate> kiemTraVaLayNgay(TaoCaRequest r) {
        if (!r.gioKetThuc().isAfter(r.gioBatDau())) {
            throw Loi.duLieuSai("Giờ kết thúc phải sau giờ bắt đầu.");
        }
        if (r.gioBatDau().getSecond() != 0 || (r.gioBatDau().getMinute() % PHUT_MOI_KHUNG) != 0) {
            throw Loi.duLieuSai("Giờ bắt đầu phải ở phút 00 hoặc 30.");
        }
        long phut = Duration.between(r.gioBatDau(), r.gioKetThuc()).toMinutes();
        if (phut % PHUT_MOI_KHUNG != 0) {
            throw Loi.duLieuSai("Độ dài ca phải là bội số của 30 phút (đang dư "
                    + (phut % PHUT_MOI_KHUNG) + " phút). Vui lòng chỉnh giờ kết thúc.");
        }
        if (r.denNgay().isBefore(r.tuNgay())) {
            throw Loi.duLieuSai("Ngày kết thúc áp dụng phải sau hoặc bằng ngày bắt đầu.");
        }
        if (ChronoUnit.DAYS.between(r.tuNgay(), r.denNgay()) > 6) {
            throw Loi.duLieuSai("Mỗi lần chỉ tạo ca cho tối đa 7 ngày (một tuần).");
        }
        if (r.tuNgay().isBefore(LocalDate.now(clock))) {
            throw Loi.duLieuSai("Không tạo ca cho ngày đã qua.");
        }
        Set<Integer> thu = new HashSet<>(r.cacThu());
        List<LocalDate> ngay = new ArrayList<>();
        for (LocalDate d = r.tuNgay(); !d.isAfter(r.denNgay()); d = d.plusDays(1)) {
            if (thu.contains(d.getDayOfWeek().getValue())) ngay.add(d);
        }
        if (ngay.isEmpty()) {
            throw Loi.duLieuSai("Trong khoảng ngày đã chọn không có thứ nào được chọn.");
        }
        return ngay;
    }

    private static List<String> cacGioKhung(LocalTime batDau, LocalTime ketThuc) {
        List<String> ds = new ArrayList<>();
        for (LocalTime t = batDau; t.isBefore(ketThuc); t = t.plusMinutes(PHUT_MOI_KHUNG)) ds.add(DinhDang.gio(t));
        return ds;
    }

    // ------------------------------------------------------------------ xem, xoa

    @Transactional(readOnly = true)
    public List<CaLamResponse> danhSach(LocalDate tuNgay, LocalDate denNgay, TrangThaiCa trangThai) {
        LocalDate tu = tuNgay != null ? tuNgay : LocalDate.now(clock);
        LocalDate den = denNgay != null ? denNgay : tu.plusDays(6);
        return caLamRepository.timTheoKhoang(tu, den, trangThai).stream()
                .map(c -> CaLamResponse.tu(c, lichHenRepository.countByCaLamIdAndTrangThaiIn(c.getId(), conHieuLuc())))
                .toList();
    }

    @Transactional(readOnly = true)
    public List<KhungGioResponse> khungCuaCa(Long caId) {
        CaLam ca = layCa(caId);
        List<Long> ids = ca.getCacKhung().stream().map(KhungGio::getId).toList();
        Set<Long> daGiu = ids.isEmpty() ? Set.of() : new HashSet<>(lichHenRepository.khungDangGiu(ids,
                List.of(TrangThaiLich.DA_HUY, TrangThaiLich.VANG_MAT)));
        String phong = ca.getPhong() == null ? "" : ca.getPhong().hienThi();
        return ca.getCacKhung().stream().map(k -> new KhungGioResponse(k.getId(), ca.getId(),
                DinhDang.gio(k.getGioBatDau()), DinhDang.gio(k.getGioKetThuc()), phong,
                daGiu.contains(k.getId()) ? "DA_DAT" : "TRONG")).toList();
    }

    /** Chi xoa ca chua tung co lich va chua co bao ban. */
    @Transactional
    public void xoa(Long caId) {
        CaLam ca = layCa(caId);
        if (lichHenRepository.countByCaLamId(caId) > 0 || baoBanRepository.countByCaLamId(caId) > 0) {
            throw Loi.xungDot("CA_DA_CO_LICH", "Ca đã có lịch hẹn hoặc báo bận, không xoá được.");
        }
        caLamRepository.delete(ca);
    }

    // ------------------------------------------------------------------ F16

    /**
     * Gan bac si + phong. Kiem tra bac si roi den phong (F16-6: giu bac si, doi phong, chong gio -> bao trung bac si).
     * Chong gio: A.batDau < B.ketThuc va B.batDau < A.ketThuc. Ca noi tiep duoc phep (F16-2).
     * Loi thi nem ngoai le -> transaction rollback -> giu phan cong cu.
     */
    @Transactional
    public CaLamResponse phanCong(Long caId, PhanCongRequest r) {
        CaLam ca = layCa(caId);
        if (ca.getTrangThai() == TrangThaiCa.NGUNG_NHAN) {
            throw Loi.saiTrangThai("Ca đã ngừng nhận do bác sĩ báo bận, không phân công lại được.");
        }
        if (ca.getNgay().isBefore(LocalDate.now(clock))) {
            throw Loi.saiTrangThai("Không phân công ca đã qua.");
        }
        BacSi bs = bacSiRepository.findById(r.bacSiId()).orElseThrow(() -> Loi.khongTimThay("Không tìm thấy bác sĩ."));
        Phong phong = phongRepository.findById(r.phongId()).orElseThrow(() -> Loi.khongTimThay("Không tìm thấy phòng."));
        if (!bs.getTaiKhoan().isKichHoat()) throw Loi.duLieuSai("Tài khoản bác sĩ đang bị khoá.");
        if (!phong.isHoatDong()) throw Loi.duLieuSai("Phòng đang ngừng hoạt động.");

        boolean doiBacSi = ca.getBacSi() == null || !ca.getBacSi().getId().equals(bs.getId());
        if (doiBacSi && lichHenRepository.countByCaLamIdAndTrangThaiIn(caId, conHieuLuc()) > 0) {
            throw Loi.xungDot("CA_DA_CO_LICH", "Ca đã có bệnh nhân đặt lịch, không đổi bác sĩ được.");
        }
        if (caLamRepository.demChongGioBacSi(ca.getId(), ca.getNgay(), bs.getId(),
                ca.getGioBatDau(), ca.getGioKetThuc()) > 0) {
            throw Loi.xungDot("TRUNG_BAC_SI", "Bác sĩ " + bs.getHoTen() + " đã có ca khác chồng giờ trong ngày này.");
        }
        if (caLamRepository.demChongGioPhong(ca.getId(), ca.getNgay(), phong.getId(),
                ca.getGioBatDau(), ca.getGioKetThuc()) > 0) {
            throw Loi.xungDot("TRUNG_PHONG", "Phòng " + phong.hienThi() + " đã có ca khác chồng giờ trong ngày này.");
        }
        ca.setBacSi(bs);
        ca.setPhong(phong);
        ca.setTrangThai(TrangThaiCa.DA_PHAN_CONG);
        CaLam daLuu = caLamRepository.save(ca);
        return CaLamResponse.tu(daLuu, lichHenRepository.countByCaLamIdAndTrangThaiIn(caId, conHieuLuc()));
    }

    CaLam layCa(Long id) {
        return caLamRepository.findById(id).orElseThrow(() -> Loi.khongTimThay("Không tìm thấy ca làm việc."));
    }

    /** Lich con giu cho trong ca (chua huy, chua vang). */
    static List<TrangThaiLich> conHieuLuc() {
        return List.of(TrangThaiLich.CHO_XAC_NHAN, TrangThaiLich.DA_XAC_NHAN,
                TrangThaiLich.DA_CHECK_IN, TrangThaiLich.HOAN_THANH);
    }
}
