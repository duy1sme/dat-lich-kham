package vn.btl.datlichkham.dto;

import jakarta.validation.constraints.NotNull;

/** F16: gan bac si va phong cho ca. */
public record PhanCongRequest(
        @NotNull(message = "Vui lòng chọn bác sĩ.") Long bacSiId,
        @NotNull(message = "Vui lòng chọn phòng.") Long phongId
) { }
