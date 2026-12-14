package vn.btl.datlichkham.dto;

import vn.btl.datlichkham.entity.TaiKhoan;
import vn.btl.datlichkham.entity.VaiTro;

public record TaiKhoanResponse(Long id, String email, String hoTen, String soDienThoai, VaiTro vaiTro,
                               boolean kichHoat, String ngayTao) {
    public static TaiKhoanResponse tu(TaiKhoan t) {
        return new TaiKhoanResponse(t.getId(), t.getEmail(), t.getHoTen(), DinhDang.rong(t.getSoDienThoai()),
                t.getVaiTro(), t.isKichHoat(), DinhDang.ngayGio(t.getNgayTao()));
    }
}
