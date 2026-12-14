package vn.btl.datlichkham.common;

import java.util.Map;
import org.springframework.http.HttpStatus;

/**
 * Nem loi nghiep vu tu service, GlobalExceptionHandler se doi thanh JSON.
 * Vi du: throw new ApiException(HttpStatus.CONFLICT, "EMAIL_DA_TON_TAI", "Email nay da duoc dang ky.");
 */
public class ApiException extends RuntimeException {
    private final HttpStatus status;
    private final String maLoi;
    private final Map<String, String> truongLoi;

    public ApiException(HttpStatus status, String maLoi, String thongBao) {
        this(status, maLoi, thongBao, null);
    }

    public ApiException(HttpStatus status, String maLoi, String thongBao, Map<String, String> truongLoi) {
        super(thongBao);
        this.status = status;
        this.maLoi = maLoi;
        this.truongLoi = truongLoi;
    }

    public HttpStatus getStatus() { return status; }
    public String getMaLoi() { return maLoi; }
    public Map<String, String> getTruongLoi() { return truongLoi; }
}
