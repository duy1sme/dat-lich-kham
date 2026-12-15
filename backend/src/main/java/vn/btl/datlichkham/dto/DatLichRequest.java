package vn.btl.datlichkham.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/** F04: benh nhan tu dat. */
public record DatLichRequest(
        @NotNull(message = "Vui lòng chọn khung giờ.") Long khungGioId,
        @Size(max = 255, message = "Lý do khám tối đa 255 ký tự.") String lyDoKham
) { }
