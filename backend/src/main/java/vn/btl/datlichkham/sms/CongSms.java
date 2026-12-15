package vn.btl.datlichkham.sms;

/**
 * Cong gui SMS (quen mat khau, F01).
 * Ban mac dinh (CongSmsGhiLog) chi ghi tin ra log de demo.
 * Khi co tai khoan cong SMS that (eSMS, SpeedSMS...), viet 1 lop moi cai interface nay,
 * danh dau @Primary, khong can sua code nghiep vu.
 */
public interface CongSms {
    void gui(String soDienThoai, String noiDung);
}
