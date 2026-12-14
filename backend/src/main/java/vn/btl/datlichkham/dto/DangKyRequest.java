package vn.btl.datlichkham.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

/** POST /api/auth/dang-ky (F01). Chi benh nhan tu dang ky. */
public record DangKyRequest(
        @NotBlank(message = "Vui lòng nhập email.")
        @Email(message = "Email không hợp lệ.")
        @Size(max = 100, message = "Email tối đa 100 ký tự.")
        String email,

        @NotBlank(message = "Vui lòng nhập mật khẩu.")
        @Size(min = 6, max = 50, message = "Mật khẩu phải có từ 6 đến 50 ký tự.")
        String matKhau,

        @NotBlank(message = "Vui lòng nhập họ tên.")
        @Size(max = 100, message = "Họ tên tối đa 100 ký tự.")
        String hoTen,

        // Khong bat buoc; neu nhap thi phai dung dinh dang
        @Pattern(regexp = "^$|^0\\d{9,10}$", message = "Số điện thoại phải gồm 10–11 chữ số, bắt đầu bằng 0.")
        String soDienThoai
) { }
