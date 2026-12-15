package vn.btl.datlichkham.dto;
import jakarta.validation.constraints.*;
public record DanhGiaRequest(@NotNull @Positive Long lichHenId, @Min(1) @Max(5) int soSao, @Size(max=500) String nhanXet) {}
