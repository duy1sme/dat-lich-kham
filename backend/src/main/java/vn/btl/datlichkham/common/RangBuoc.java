package vn.btl.datlichkham.common;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;

/**
 * Doi loi rang buoc MySQL (Duplicate entry ... for key 'ten_rang_buoc') thanh loi de doc.
 * Ten rang buoc dat trong database/schema.sql.
 */
public final class RangBuoc {

    private RangBuoc() { }

    public static ApiException doiThanhLoi(DataIntegrityViolationException e) {
        String msg = String.valueOf(e.getMostSpecificCause().getMessage());
        if (msg.contains("uq_lh_giu_cho")) {
            return Loi.xungDot("KHUNG_GIO_DA_DAT", "Khung giờ này vừa có người đặt, vui lòng chọn giờ khác.");
        }
        if (msg.contains("uq_lh_bn_gio")) {
            return Loi.xungDot("TRUNG_GIO_BENH_NHAN", "Bệnh nhân đã có lịch khác vào đúng giờ này.");
        }
        if (msg.contains("uq_lh_stt")) {
            return Loi.xungDot("XUNG_DOT_DU_LIEU", "Số thứ tự vừa được cấp cho người khác, vui lòng bấm lại.");
        }
        if (msg.contains("uq_bb_cho")) {
            return Loi.xungDot("DA_CO_YEU_CAU", "Ca này đã có yêu cầu báo bận đang chờ duyệt.");
        }
        if (msg.contains("so_dien_thoai")) {
            return Loi.xungDot("SDT_DA_TON_TAI", "Số điện thoại này đã được dùng cho tài khoản khác.");
        }
        if (msg.contains("email")) {
            return Loi.xungDot("EMAIL_DA_TON_TAI", "Email này đã được đăng ký.");
        }
        if (msg.contains("Duplicate entry")) {
            return Loi.xungDot("MA_DA_TON_TAI", "Mã hoặc tên này đã tồn tại.");
        }
        return new ApiException(HttpStatus.CONFLICT, "XUNG_DOT_DU_LIEU",
                "Dữ liệu không hợp lệ hoặc đang được dùng ở nơi khác.");
    }
}
