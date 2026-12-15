package vn.btl.datlichkham.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import vn.btl.datlichkham.entity.KenhXacMinh;

/** POST /api/auth/quen-mat-khau. dinhDanh la email (kenh EMAIL) hoac so dien thoai (kenh SMS). */
public record QuenMatKhauRequest(
        @NotBlank(message = "Vui lòng nhập email hoặc số điện thoại.") String dinhDanh,
        @NotNull(message = "Vui lòng chọn cách nhận mã: EMAIL hoặc SMS.") KenhXacMinh kenh
) { }
