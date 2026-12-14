package vn.btl.datlichkham.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

/**
 * F15: tao ca theo tuan. cacThu: 1 = thu Hai ... 7 = Chu nhat.
 * soCa: so ca giong nhau moi ngay (moi bac si can 1 ca).
 */
public record TaoCaRequest(
        @NotNull(message = "Vui lòng chọn ngày bắt đầu áp dụng.") LocalDate tuNgay,
        @NotNull(message = "Vui lòng chọn ngày kết thúc áp dụng.") LocalDate denNgay,
        @NotEmpty(message = "Vui lòng chọn ít nhất một thứ trong tuần.")
        List<@NotNull @Min(value = 1, message = "Thứ từ 1 (thứ Hai) đến 7 (Chủ nhật).")
             @Max(value = 7, message = "Thứ từ 1 (thứ Hai) đến 7 (Chủ nhật).") Integer> cacThu,
        @NotNull(message = "Vui lòng nhập giờ bắt đầu.") LocalTime gioBatDau,
        @NotNull(message = "Vui lòng nhập giờ kết thúc.") LocalTime gioKetThuc,
        @Min(value = 1, message = "Số ca mỗi ngày từ 1 đến 20.") @Max(value = 20, message = "Số ca mỗi ngày từ 1 đến 20.")
        Integer soCa
) { }
