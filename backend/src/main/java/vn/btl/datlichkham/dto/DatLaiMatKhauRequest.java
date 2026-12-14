package vn.btl.datlichkham.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

/** POST /api/auth/dat-lai-mat-khau. */
public record DatLaiMatKhauRequest(
        @NotBlank(message = "Vui lòng nhập email hoặc số điện thoại.") String dinhDanh,
        @NotBlank(message = "Vui lòng nhập mã xác minh.")
        @Pattern(regexp = "^\\d{6}$", message = "Mã xác minh gồm 6 chữ số.") String maXacMinh,
        @NotBlank(message = "Vui lòng nhập mật khẩu mới.")
        @Size(min = 6, max = 50, message = "Mật khẩu phải có từ 6 đến 50 ký tự.") String matKhauMoi
) { }
