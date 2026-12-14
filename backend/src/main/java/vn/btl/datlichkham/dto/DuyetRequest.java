package vn.btl.datlichkham.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/** F17: quan tri duyet (dongY = true) hoac tu choi. */
public record DuyetRequest(
        @NotNull(message = "Vui lòng chọn duyệt hoặc từ chối.") Boolean dongY,
        @Size(max = 255, message = "Ghi chú tối đa 255 ký tự.") String ghiChu
) { }
