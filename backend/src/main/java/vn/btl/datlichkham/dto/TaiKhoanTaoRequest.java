package vn.btl.datlichkham.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import vn.btl.datlichkham.entity.VaiTro;

/** F14: quan tri tao tai khoan le tan, quan tri (hoac bac si, neu gui kem chuyenKhoaId). */
public record TaiKhoanTaoRequest(
        @NotBlank(message = "Vui lòng nhập email.") @Email(message = "Email không hợp lệ.")
        @Size(max = 100, message = "Email tối đa 100 ký tự.") String email,
        @NotBlank(message = "Vui lòng nhập mật khẩu.")
        @Size(min = 6, max = 50, message = "Mật khẩu phải có từ 6 đến 50 ký tự.") String matKhau,
        @NotBlank(message = "Vui lòng nhập họ tên.") @Size(max = 100, message = "Họ tên tối đa 100 ký tự.") String hoTen,
        @Pattern(regexp = "^$|^0\\d{9,10}$", message = "Số điện thoại phải gồm 10–11 chữ số, bắt đầu bằng 0.")
        String soDienThoai,
        @NotNull(message = "Vui lòng chọn vai trò.") VaiTro vaiTro,
        // Chi dung khi vaiTro = BAC_SI (frontend ban 1 tao bac si o man hinh tai khoan)
        Long chuyenKhoaId,
        @Size(max = 50, message = "Học vị tối đa 50 ký tự.") String hocVi,
        @Pattern(regexp = "^$|^[A-Za-z0-9_-]{1,20}$", message = "Mã gồm chữ không dấu, số, '-' hoặc '_', tối đa 20 ký tự.")
        String maBacSi
) { }
