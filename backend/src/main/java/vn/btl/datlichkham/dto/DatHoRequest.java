package vn.btl.datlichkham.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/** F04 le tan dat ho, F10 khach khong hen. */
public record DatHoRequest(
        @NotNull(message = "Vui lòng chọn hồ sơ bệnh nhân.") Long benhNhanId,
        @NotNull(message = "Vui lòng chọn khung giờ.") Long khungGioId,
        @Size(max = 255, message = "Lý do khám tối đa 255 ký tự.") String lyDoKham
) { }
