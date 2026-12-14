package vn.btl.datlichkham.common;

import org.springframework.http.HttpStatus;

/** Tao nhanh cac loi nghiep vu hay dung (ma loi xem docs/api.md). */
public final class Loi {

    private Loi() { }

    public static ApiException khongTimThay(String thongBao) {
        return new ApiException(HttpStatus.NOT_FOUND, "KHONG_TIM_THAY", thongBao);
    }

    public static ApiException khongCoQuyen(String thongBao) {
        return new ApiException(HttpStatus.FORBIDDEN, "KHONG_CO_QUYEN", thongBao);
    }

    public static ApiException xungDot(String maLoi, String thongBao) {
        return new ApiException(HttpStatus.CONFLICT, maLoi, thongBao);
    }

    public static ApiException saiTrangThai(String thongBao) {
        return new ApiException(HttpStatus.CONFLICT, "SAI_TRANG_THAI", thongBao);
    }

    public static ApiException duLieuSai(String thongBao) {
        return new ApiException(HttpStatus.BAD_REQUEST, "DU_LIEU_KHONG_HOP_LE", thongBao);
    }
}
