package vn.btl.datlichkham.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/** F13: hen tai kham vao 1 khung trong ca cua chinh bac si. */
public record TaiKhamRequest(
        @NotNull(message = "Vui lòng chọn giờ tái khám.") Long khungGioId,
        @Size(max = 255, message = "Ghi chú tối đa 255 ký tự.") String ghiChu
) { }
