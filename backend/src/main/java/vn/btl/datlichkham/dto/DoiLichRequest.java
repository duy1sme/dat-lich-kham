package vn.btl.datlichkham.dto;

import jakarta.validation.constraints.NotNull;

public record DoiLichRequest(@NotNull(message = "Vui lòng chọn giờ mới.") Long khungGioMoiId) { }
