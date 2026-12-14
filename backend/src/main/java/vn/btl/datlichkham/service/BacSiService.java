package vn.btl.datlichkham.service;

import java.time.Clock;
import java.time.LocalDate;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vn.btl.datlichkham.common.Loi;
import vn.btl.datlichkham.dto.CaLamResponse;
import vn.btl.datlichkham.dto.KetQuaRequest;
import vn.btl.datlichkham.dto.LichHenResponse;
import vn.btl.datlichkham.dto.TaiKhamRequest;
import vn.btl.datlichkham.entity.CaLam;
import vn.btl.datlichkham.entity.KetQuaKham;
import vn.btl.datlichkham.entity.KhungGio;
import vn.btl.datlichkham.entity.LichHen;
import vn.btl.datlichkham.entity.LoaiLich;
import vn.btl.datlichkham.entity.TrangThaiLich;
import vn.btl.datlichkham.repository.CaLamRepository;
import vn.btl.datlichkham.repository.KetQuaKhamRepository;
import vn.btl.datlichkham.repository.LichHenRepository;

/** Nghiep vu cua bac si: lich cua toi (F11), ghi ket qua (F12), hen tai kham (F13). */
@Service
public class BacSiService {

    private final CaLamRepository caLamRepository;
    private final LichHenRepository lichHenRepository;
    private final KetQuaKhamRepository ketQuaKhamRepository;
    private final LichHenService lichHenService;
    private final LichHenMapper mapper;
    private final Clock clock;

    public BacSiService(CaLamRepository caLamRepository, LichHenRepository lichHenRepository,
                        KetQuaKhamRepository ketQuaKhamRepository, LichHenService lichHenService,
                        LichHenMapper mapper, Clock clock) {
        this.caLamRepository = caLamRepository;
        this.lichHenRepository = lichHenRepository;
        this.ketQuaKhamRepository = ketQuaKhamRepository;
        this.lichHenService = lichHenService;
        this.mapper = mapper;
        this.clock = clock;
    }

    /** F11: ca cua toi trong ngay; ngay nghi tra [] (F11-2). Khong chon ngay -> 14 ngay toi (de chon ca bao ban). */
    @Transactional(readOnly = true)
    public List<CaLamResponse> caCuaToi(Long bacSiId, LocalDate ngay) {
        List<CaLam> ds = ngay != null
                ? caLamRepository.findByBacSiIdAndNgayOrderByGioBatDauAsc(bacSiId, ngay)
                : caLamRepository.findByBacSiIdAndNgayBetweenOrderByNgayAscGioBatDauAsc(
                        bacSiId, LocalDate.now(clock), LocalDate.now(clock).plusDays(14));
        return ds.stream()
                .map(c -> CaLamResponse.tu(c, lichHenRepository.countByCaLamIdAndTrangThaiIn(
                        c.getId(), CaLamService.conHieuLuc())))
                .toList();
    }

    /** F11: benh nhan trong 1 ca cua toi. Ca bac si khac -> 403 (F11-3). */
    @Transactional(readOnly = true)
    public List<LichHenResponse> lichTrongCa(Long bacSiId, Long caLamId) {
        CaLam ca = caLamRepository.findById(caLamId).orElseThrow(() -> Loi.khongTimThay("Không tìm thấy ca."));
        if (ca.getBacSi() == null || !ca.getBacSi().getId().equals(bacSiId)) {
            throw Loi.khongCoQuyen("Bạn không phụ trách ca này.");
        }
        return lichHenRepository.trongCa(caLamId, TrangThaiLich.DA_HUY).stream().map(mapper::tu).toList();
    }

    /** F11: tat ca benh nhan cua toi trong 1 ngay. */
    @Transactional(readOnly = true)
    public List<LichHenResponse> lichTrongNgay(Long bacSiId, LocalDate ngay) {
        LocalDate d = ngay != null ? ngay : LocalDate.now(clock);
        return lichHenRepository.cuaBacSi(bacSiId, d.atStartOfDay(), d.plusDays(1).atStartOfDay(), TrangThaiLich.DA_HUY)
                .stream().map(mapper::tu).toList();
    }

    /**
     * UC12 buoc 2: "He thong xac minh bac si phu trach va mo luot". Chi kiem tra, KHONG doi trang thai
     * (BR10 khong co trang thai Dang kham).
     */
    @Transactional(readOnly = true)
    public LichHenResponse moLuot(Long bacSiId, Long lichId) {
        LichHen l = lichCuaToi(bacSiId, lichId);
        if (l.getTrangThai() != TrangThaiLich.DA_CHECK_IN) {
            throw Loi.saiTrangThai("Chỉ mở lượt khám cho bệnh nhân đã check-in (lịch này: " + l.getTrangThai() + ").");
        }
        return mapper.tu(l);
    }

    /**
     * F12: chi lich DA_CHECK_IN thuoc ca cua toi. Luu ket qua va chuyen HOAN_THANH trong cung transaction:
     * luu loi thi ca 2 cung rollback, lich giu DA_CHECK_IN (F12-4).
     */
    @Transactional
    public LichHenResponse ghiKetQua(Long bacSiId, Long lichId, KetQuaRequest r) {
        LichHen l = lichCuaToi(bacSiId, lichId);
        if (l.getTrangThai() != TrangThaiLich.DA_CHECK_IN) {
            throw Loi.saiTrangThai("Chỉ ghi kết quả cho bệnh nhân đã check-in (lịch này: " + l.getTrangThai() + ").");
        }
        ketQuaKhamRepository.save(new KetQuaKham(l.getId(), bacSiId, r.chanDoan().trim(),
                r.ketQuaDayDu(), r.loiDanDayDu()));
        l.setTrangThai(TrangThaiLich.HOAN_THANH);
        return mapper.tu(lichHenRepository.saveAndFlush(l));
    }

    /**
     * F13: tao lich TAI_KHAM rieng cho dung benh nhan, lien ket lan kham truoc [DX].
     * Chi chon khung trong ca cua chinh minh. Trung gio benh nhan -> 409 (F13-3); ket qua cu giu nguyen (F13-4).
     */
    @Transactional
    public LichHenResponse henTaiKham(Long bacSiId, Long lichId, TaiKhamRequest r) {
        LichHen truoc = lichCuaToi(bacSiId, lichId);
        if (truoc.getTrangThai() != TrangThaiLich.HOAN_THANH) {
            throw Loi.saiTrangThai("Chỉ hẹn tái khám sau khi đã ghi kết quả lần khám này.");
        }
        KhungGio k = lichHenService.layKhung(r.khungGioId());
        if (k.getCaLam().getBacSi() == null || !k.getCaLam().getBacSi().getId().equals(bacSiId)) {
            throw Loi.duLieuSai("Chỉ hẹn tái khám vào ca của chính bác sĩ.");
        }
        String lyDo = AuthService.rongThanhNull(r.ghiChu());
        LichHen moi = lichHenService.taoLich(truoc.getBenhNhan(), k.getId(),
                lyDo == null ? "Tái khám theo hẹn của bác sĩ" : lyDo,
                LoaiLich.TAI_KHAM, TrangThaiLich.CHO_XAC_NHAN, bacSiId, truoc.getId());
        return mapper.tu(moi);
    }

    private LichHen lichCuaToi(Long bacSiId, Long lichId) {
        LichHen l = lichHenService.layLich(lichId);
        if (l.getCaLam().getBacSi() == null || !l.getCaLam().getBacSi().getId().equals(bacSiId)) {
            throw Loi.khongCoQuyen("Bạn không phụ trách lượt khám này."); // F12-3
        }
        return l;
    }
}
