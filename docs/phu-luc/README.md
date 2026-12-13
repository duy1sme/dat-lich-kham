# Phụ lục phân tích [ĐX]

Áp dụng Chương 5 tr. 24–27, 39. Đây là mô hình nghiệp vụ bổ trợ. Chưa xác nhận thiết kế hiện thực hoặc ERD. Các thông điệp diễn tả trách nhiệm ở mức logic. Ứng dụng ở SD02 gộp giao diện và xử lý máy chủ. Thao tác hủy do ứng dụng thực hiện trước khi yêu cầu SMTP gửi thư. Không bổ sung mục bảo vệ thứ bảy.

## Lớp nghiệp vụ phòng khám

![Lớp nghiệp vụ phòng khám](cd-01.svg)

Một ca có tối đa một bác sĩ và một phòng trước khi mở đặt. Mỗi khung thuộc một ca và có thể liên quan đến nhiều lịch trong lịch sử, nhưng chỉ có một lịch giữ chỗ tại cùng thời điểm. Kết quả và đánh giá là tùy chọn trước khi hoàn thành. Mô hình chọn các khái niệm chính, không mô tả khóa, bảng hoặc lớp Java.

[drawio](cd-01.drawio) · [puml](cd-01.puml) · [svg](cd-01.svg) · [png](cd-01.png)

## Đặt lịch khám · UC04

![Đặt lịch khám · UC04](sd-01.svg)

Người đặt chọn giờ từ danh sách có thể thay đổi. Lúc ghi, hệ thống cần bảo đảm kiểm tra và giữ chỗ trong một thao tác nguyên tử [ĐX]. Nếu hai người cùng chọn, chỉ người giữ được chỗ nhận lịch Chờ xác nhận.

[drawio](sd-01.drawio) · [puml](sd-01.puml) · [svg](sd-01.svg) · [png](sd-01.png)

## Báo bận và xử lý từng lịch · UC17, UC18

![Báo bận và xử lý từng lịch · UC17, UC18](sd-02.svg)

Quản trị viên quyết định trước khi hệ thống xử lý. Nhánh duyệt lặp trên tập hữu hạn. Với từng lịch, hệ thống chọn một trong hai cách liên hệ theo mốc 24 giờ. Chưa chốt cách tính khi duyệt muộn hoặc khi không liên hệ được.

[drawio](sd-02.drawio) · [puml](sd-02.puml) · [svg](sd-02.svg) · [png](sd-02.png)
