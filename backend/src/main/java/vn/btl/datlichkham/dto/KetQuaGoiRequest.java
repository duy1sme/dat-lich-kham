package vn.btl.datlichkham.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import vn.btl.datlichkham.entity.TrangThaiXuLy;

/** F18: le tan ghi ket qua goi. ketQua: DA_LIEN_HE hoac CHUA_LIEN_LAC_DUOC. */
public record KetQuaGoiRequest(
        @NotNull(message = "Vui lòng chọn kết quả gọi.") TrangThaiXuLy ketQua,
        @Size(max = 255, message = "Ghi chú tối đa 255 ký tự.") String ghiChu,
        Boolean huyLich
) { }
