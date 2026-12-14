package vn.btl.datlichkham.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

/** F14: sua thong tin bac si (khong doi email, mat khau o day). */
public record BacSiSuaRequest(
        @NotBlank(message = "Vui lòng nhập họ tên.") @Size(max = 100, message = "Họ tên tối đa 100 ký tự.") String hoTen,
        @Pattern(regexp = "^$|^0\\d{9,10}$", message = "Số điện thoại phải gồm 10–11 chữ số, bắt đầu bằng 0.")
        String soDienThoai,
        @NotBlank(message = "Vui lòng nhập mã bác sĩ.")
        @Pattern(regexp = "^[A-Za-z0-9_-]{1,20}$", message = "Mã gồm chữ không dấu, số, '-' hoặc '_', tối đa 20 ký tự.")
        String ma,
        @NotNull(message = "Vui lòng chọn chuyên khoa.") Long chuyenKhoaId,
        @Size(max = 50, message = "Học vị tối đa 50 ký tự.") String hocVi,
        @Size(max = 1000, message = "Giới thiệu tối đa 1000 ký tự.") String gioiThieu
) { }
