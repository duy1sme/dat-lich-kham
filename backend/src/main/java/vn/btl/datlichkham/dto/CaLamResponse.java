package vn.btl.datlichkham.dto;

import vn.btl.datlichkham.entity.CaLam;
import vn.btl.datlichkham.entity.TrangThaiCa;

public record CaLamResponse(Long id, String ngay, String gioBatDau, String gioKetThuc, TrangThaiCa trangThai,
                            Long bacSiId, String bacSi, Long phongId, String phong, int soKhung, long soLich) {

    public static CaLamResponse tu(CaLam c, long soLich) {
        return new CaLamResponse(c.getId(), DinhDang.ngay(c.getNgay()), DinhDang.gio(c.getGioBatDau()),
                DinhDang.gio(c.getGioKetThuc()), c.getTrangThai(),
                c.getBacSi() == null ? null : c.getBacSi().getId(),
                c.getBacSi() == null ? "" : c.getBacSi().getHoTen(),
                c.getPhong() == null ? null : c.getPhong().getId(),
                c.getPhong() == null ? "" : c.getPhong().hienThi(),
                c.getCacKhung().size(), soLich);
    }
}
