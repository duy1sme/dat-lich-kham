package vn.btl.datlichkham.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/** F17: bac si bao ban 1 ca. */
public record BaoBanRequest(
        @NotNull(message = "Vui lòng chọn ca.") Long caLamId,
        @NotBlank(message = "Vui lòng nhập lý do.") @Size(max = 255, message = "Lý do tối đa 255 ký tự.") String lyDo
) { }
