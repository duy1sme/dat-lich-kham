package vn.btl.datlichkham.service;

import java.time.Clock;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vn.btl.datlichkham.common.Loi;
import vn.btl.datlichkham.dto.BacSiResponse;
import vn.btl.datlichkham.dto.ChuyenKhoaResponse;
import vn.btl.datlichkham.dto.DinhDang;
import vn.btl.datlichkham.dto.KhungGioResponse;
import vn.btl.datlichkham.entity.BacSi;
import vn.btl.datlichkham.entity.CaLam;
import vn.btl.datlichkham.entity.KhungGio;
import vn.btl.datlichkham.entity.TrangThaiCa;
import vn.btl.datlichkham.entity.TrangThaiLich;
import vn.btl.datlichkham.repository.BacSiRepository;
import vn.btl.datlichkham.repository.CaLamRepository;
import vn.btl.datlichkham.repository.ChuyenKhoaRepository;
import vn.btl.datlichkham.repository.LichHenRepository;

/** F03: tra cuu chuyen khoa, bac si va khung gio con nhan. Ai cung goi duoc. */
@Service
public class TraCuuService {

    private final ChuyenKhoaRepository chuyenKhoaRepository;
    private final BacSiRepository bacSiRepository;
    private final CaLamRepository caLamRepository;
    private final LichHenRepository lichHenRepository;
    private final Clock clock;

    public TraCuuService(ChuyenKhoaRepository chuyenKhoaRepository, BacSiRepository bacSiRepository,
                         CaLamRepository caLamRepository, LichHenRepository lichHenRepository, Clock clock) {
        this.chuyenKhoaRepository = chuyenKhoaRepository;
        this.bacSiRepository = bacSiRepository;
        this.caLamRepository = caLamRepository;
        this.lichHenRepository = lichHenRepository;
        this.clock = clock;
    }

    @Transactional(readOnly = true)
    public List<ChuyenKhoaResponse> chuyenKhoa() {
        return chuyenKhoaRepository.findByHoatDongTrueOrderByTenAsc().stream().map(ChuyenKhoaResponse::tu).toList();
    }

    @Transactional(readOnly = true)
    public List<BacSiResponse> bacSi(Long chuyenKhoaId, String ten) {
        String loc = (ten == null || ten.isBlank()) ? null : "%" + ten.trim().toLowerCase() + "%";
        return bacSiRepository.traCuu(chuyenKhoaId, loc).stream().map(BacSiResponse::congKhai).toList();
    }

    @Transactional(readOnly = true)
    public BacSiResponse motBacSi(Long id) {
        BacSi b = bacSiRepository.findById(id).orElseThrow(() -> Loi.khongTimThay("Không tìm thấy bác sĩ."));
        return BacSiResponse.congKhai(b);
    }

    /**
     * Khung gio cua 1 bac si trong 1 ngay (F03-1).
     * Chi lay ca DA_PHAN_CONG; bo khung da qua gio va qua 30 ngay (BR03).
     * Khung da co lich van tra ve voi trangThai DA_DAT de frontend hien mo, khong cho chon (F03-4).
     */
    @Transactional(readOnly = true)
    public List<KhungGioResponse> khungGio(Long bacSiId, LocalDate ngay) {
        List<CaLam> cacCa = caLamRepository.findByBacSiIdAndNgayAndTrangThaiOrderByGioBatDauAsc(
                bacSiId, ngay, TrangThaiCa.DA_PHAN_CONG);
        LocalDateTime now = LocalDateTime.now(clock);
        LocalDateTime toiDa = now.plusDays(LichHenService.NGAY_DAT_TOI_DA);

        List<KhungGio> cacKhung = new ArrayList<>();
        for (CaLam ca : cacCa) {
            for (KhungGio k : ca.getCacKhung()) {
                LocalDateTime gio = k.thoiGian();
                if (gio.isAfter(now) && !gio.isAfter(toiDa)) cacKhung.add(k);
            }
        }
        if (cacKhung.isEmpty()) return List.of();

        Set<Long> daGiu = new HashSet<>(lichHenRepository.khungDangGiu(
                cacKhung.stream().map(KhungGio::getId).toList(),
                List.of(TrangThaiLich.DA_HUY, TrangThaiLich.VANG_MAT)));

        return cacKhung.stream().map(k -> new KhungGioResponse(
                k.getId(), k.getCaLam().getId(),
                DinhDang.gio(k.getGioBatDau()), DinhDang.gio(k.getGioKetThuc()),
                k.getCaLam().getPhong().hienThi(),
                daGiu.contains(k.getId()) ? "DA_DAT" : "TRONG")).toList();
    }
}
