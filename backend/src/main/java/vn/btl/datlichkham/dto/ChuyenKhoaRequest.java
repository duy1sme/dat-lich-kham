package vn.btl.datlichkham.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

/** F14: them/sua chuyen khoa. */
public record ChuyenKhoaRequest(
        // Bo trong thi he thong tu sinh ma tu ten (vd "Noi tong quat" -> NTQ)
        @Pattern(regexp = "^$|^[A-Za-z0-9_-]{1,20}$", message = "Mã gồm chữ không dấu, số, '-' hoặc '_', tối đa 20 ký tự.")
        String ma,
        @NotBlank(message = "Vui lòng nhập tên chuyên khoa.")
        @Size(max = 100, message = "Tên tối đa 100 ký tự.") String ten,
        @Size(max = 500, message = "Mô tả tối đa 500 ký tự.") String moTa,
        @Size(max = 500, message = "Triệu chứng tối đa 500 ký tự.") String trieuChung,
        Boolean hoatDong
) { }
