package vn.btl.datlichkham.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

/** F14: them/sua phong. */
public record PhongRequest(
        @NotBlank(message = "Vui lòng nhập mã phòng.")
        @Pattern(regexp = "^[A-Za-z0-9_.-]{1,20}$", message = "Mã gồm chữ không dấu, số, '-', '_' hoặc '.', tối đa 20 ký tự.")
        String ma,
        @NotBlank(message = "Vui lòng nhập tên phòng.")
        @Size(max = 100, message = "Tên tối đa 100 ký tự.") String ten,
        @Size(max = 255, message = "Ghi chú tối đa 255 ký tự.") String ghiChu,
        Boolean hoatDong
) { }
