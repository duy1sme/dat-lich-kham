package vn.btl.datlichkham.common;

import java.util.LinkedHashMap;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/** Doi moi loi thanh JSON { maLoi, thongBao } de frontend hien thi tieng Viet. */
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ApiException.class)
    public ResponseEntity<LoiResponse> apiException(ApiException e) {
        return ResponseEntity.status(e.getStatus())
                .body(new LoiResponse(e.getMaLoi(), e.getMessage(), e.getTruongLoi()));
    }

    /** Loi @Valid: thieu truong, sai dinh dang. */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<LoiResponse> invalid(MethodArgumentNotValidException e) {
        Map<String, String> truongLoi = new LinkedHashMap<>();
        for (FieldError f : e.getBindingResult().getFieldErrors()) {
            truongLoi.putIfAbsent(f.getField(), f.getDefaultMessage());
        }
        return ResponseEntity.badRequest().body(new LoiResponse(
                "DU_LIEU_KHONG_HOP_LE", "Vui lòng kiểm tra lại thông tin đã nhập.", truongLoi));
    }

    /** JSON gui len bi hong hoac sai kieu (vd gioiTinh = "ABC"). */
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<LoiResponse> unreadable(HttpMessageNotReadableException e) {
        return ResponseEntity.badRequest().body(new LoiResponse(
                "DU_LIEU_KHONG_HOP_LE", "Dữ liệu gửi lên không đúng định dạng."));
    }

    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<LoiResponse> badCredentials(BadCredentialsException e) {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(new LoiResponse(
                "SAI_TAI_KHOAN", "Email hoặc mật khẩu không đúng."));
    }

    @ExceptionHandler(DisabledException.class)
    public ResponseEntity<LoiResponse> disabled(DisabledException e) {
        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(new LoiResponse(
                "TAI_KHOAN_BI_KHOA", "Tài khoản đã bị khoá. Vui lòng liên hệ phòng khám."));
    }

    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<LoiResponse> accessDenied(AccessDeniedException e) {
        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(new LoiResponse(
                "KHONG_CO_QUYEN", "Bạn không có quyền thực hiện thao tác này."));
    }
}
