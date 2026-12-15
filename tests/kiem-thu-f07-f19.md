# Checklist kiểm thử tích hợp F07 và F19

## Chuẩn bị
- Chạy `database/schema.sql`, sau đó `database/seed.sql`.
- Cấu hình `MAIL_USERNAME` và `MAIL_PASSWORD` bằng Gmail App Password; dùng email bệnh nhân có thể nhận thư.
- Khởi động Backend và mở Frontend qua `http://localhost:8080`.
- Đăng nhập tài khoản bệnh nhân, bảo đảm API đang ở chế độ `real`.

## Chạy nhanh bằng script
Sửa `EMAIL_THAT` trong `tests/thu-f07-f19.js` thành Gmail của bạn, dán vào Console (F12) tại `http://localhost:8080`. Script tự làm các bước dưới và in danh sách thư phải nhận. Phần F19 cần chạy trước 16:00.

## F07 – Email
1. Tạo lịch cho bệnh nhân có email, đăng nhập lễ tân và xác nhận lịch: bệnh nhân nhận đúng một email xác nhận.
2. Gọi lại thao tác xác nhận hoặc phát lại cùng sự kiện: không gửi email xác nhận trùng cho cùng phiên bản lịch.
3. Hủy lịch: bệnh nhân nhận email thông báo hủy; email chứa mã lịch, thời gian và lý do.
4. Tạo lịch có thời gian khám vào ngày mai, trạng thái `DA_XAC_NHAN`; tác vụ lúc 09:00 gửi một email nhắc lịch.
5. Kiểm tra `email_da_gui`: có bản ghi `XAC_NHAN`, `HUY_LICH` hoặc `NHAC_LICH` tương ứng; khóa duy nhất ngăn gửi lặp.
6. Thử tài khoản không có email hoặc SMTP chưa cấu hình: luồng nghiệp vụ vẫn hoạt động, không phát sinh lỗi 500.

## F19 – Đánh giá
1. Lịch `HOAN_THANH` của chính bệnh nhân: gửi 1–5 sao và nhận xét hợp lệ, API trả `201`.
2. Gửi lại cùng `lichHenId`: API trả `409 DA_DANH_GIA`.
3. Lịch chưa hoàn thành: API trả `409 SAI_TRANG_THAI`.
4. Dùng `lichHenId` của bệnh nhân khác: API trả `403 KHONG_CO_QUYEN`.
5. Gửi `soSao=0`, `soSao=6` hoặc nhận xét dài hơn 500 ký tự: API trả `400`.
6. Gọi `GET /api/bac-si/{id}/danh-gia`: chỉ trả các đánh giá thuộc bác sĩ tương ứng.
7. Gọi danh sách lịch bệnh nhân: trường `daDanhGia` chuyển thành `true` sau khi đánh giá thành công.

Ghi kết quả thực tế, thời điểm chạy và mã Issue vào `tests/test-report.xlsx` sau khi chạy trên máy nhóm.
