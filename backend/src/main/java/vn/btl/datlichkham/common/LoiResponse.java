package vn.btl.datlichkham.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.Map;

/**
 * Dang loi chung cua moi API (xem docs/api.md):
 * { "maLoi": "...", "thongBao": "...", "truongLoi": { "email": "..." } }
 * truongLoi chi co khi loi 400 do du lieu nhap sai.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record LoiResponse(String maLoi, String thongBao, Map<String, String> truongLoi) {

    public LoiResponse(String maLoi, String thongBao) {
        this(maLoi, thongBao, null);
    }
}
