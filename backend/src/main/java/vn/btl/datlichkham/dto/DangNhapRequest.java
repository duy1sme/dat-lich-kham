package vn.btl.datlichkham.dto;

import jakarta.validation.constraints.NotBlank;

/** POST /api/auth/dang-nhap (F01). */
public record DangNhapRequest(
        @NotBlank(message = "Vui lòng nhập email.") String email,
        @NotBlank(message = "Vui lòng nhập mật khẩu.") String matKhau
) { }
