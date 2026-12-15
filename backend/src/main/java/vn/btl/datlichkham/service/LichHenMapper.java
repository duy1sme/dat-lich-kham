package vn.btl.datlichkham.service;

import org.springframework.stereotype.Component;
import vn.btl.datlichkham.dto.DinhDang;
import vn.btl.datlichkham.dto.KetQuaResponse;
import vn.btl.datlichkham.dto.LichHenResponse;
import vn.btl.datlichkham.entity.BacSi;
import vn.btl.datlichkham.entity.CaLam;
import vn.btl.datlichkham.entity.KetQuaKham;
import vn.btl.datlichkham.entity.LichHen;
import vn.btl.datlichkham.repository.KetQuaKhamRepository;
import vn.btl.datlichkham.repository.DanhGiaRepository;

/** Doi LichHen (entity) thanh LichHenResponse (JSON). Goi trong transaction de doc duoc quan he LAZY. */
@Component
public class LichHenMapper {

    private final KetQuaKhamRepository ketQuaKhamRepository;
    private final DanhGiaRepository danhGiaRepository;

    public LichHenMapper(KetQuaKhamRepository ketQuaKhamRepository, DanhGiaRepository danhGiaRepository) {
        this.ketQuaKhamRepository = ketQuaKhamRepository;
        this.danhGiaRepository = danhGiaRepository;
    }

    public LichHenResponse tu(LichHen l) {
        CaLam ca = l.getCaLam();
        BacSi bs = ca.getBacSi();
        KetQuaKham kq = ketQuaKhamRepository.findById(l.getId()).orElse(null);
        KetQuaResponse ketQua = kq == null ? null : new KetQuaResponse(
                kq.getChanDoan(), DinhDang.rong(kq.getKetQua()), DinhDang.rong(kq.getLoiDan()),
                bs == null ? "" : bs.getHoTen(), DinhDang.ngay(l.getThoiGianKham().toLocalDate()));
        return new LichHenResponse(
                l.getId(), l.getMaLich(), l.getTrangThai(), l.getLoai(),
                DinhDang.ngay(ca.getNgay()),
                DinhDang.gio(l.getKhungGio().getGioBatDau()), DinhDang.gio(l.getKhungGio().getGioKetThuc()),
                bs == null ? null : bs.getId(),
                bs == null ? "" : bs.getHoTen(),
                bs == null ? "" : bs.getChuyenKhoa().getTen(),
                ca.getPhong() == null ? "" : ca.getPhong().hienThi(),
                ca.getId(),
                l.getBenhNhan().getId(), l.getBenhNhan().getHoTen(), DinhDang.rong(l.getBenhNhan().getSoDienThoai()),
                DinhDang.rong(l.getLyDoKham()), l.getSoThuTu(), l.getPhienBan(), l.getTaiKhamTuId(),
                l.getLyDoHuy(), kq != null, danhGiaRepository.existsByLichHenId(l.getId()), ketQua);
    }
}
