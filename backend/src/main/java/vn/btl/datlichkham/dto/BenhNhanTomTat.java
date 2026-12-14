package vn.btl.datlichkham.dto;

import vn.btl.datlichkham.entity.BenhNhan;

/** Le tan tim ho so (F04-2, F10). */
public record BenhNhanTomTat(Long id, String hoTen, String soDienThoai, String email, String ngaySinh, boolean coTaiKhoan) {
    public static BenhNhanTomTat tu(BenhNhan b) {
        return new BenhNhanTomTat(b.getId(), b.getHoTen(), DinhDang.rong(b.getSoDienThoai()),
                DinhDang.rong(b.getEmail()), b.getNgaySinh() == null ? "" : b.getNgaySinh().toString(),
                b.getTaiKhoanId() != null);
    }
}
