package vn.btl.datlichkham.dto;

import vn.btl.datlichkham.entity.TaiKhoan;
import vn.btl.datlichkham.entity.VaiTro;

/** Tra ve sau dang ky, dang nhap va GET /api/auth/toi. Frontend dung vaiTro de hien menu. */
public record NguoiDungResponse(Long id, String email, String hoTen, VaiTro vaiTro) {

    public static NguoiDungResponse tu(TaiKhoan tk) {
        return new NguoiDungResponse(tk.getId(), tk.getEmail(), tk.getHoTen(), tk.getVaiTro());
    }
}
