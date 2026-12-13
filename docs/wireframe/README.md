# Bản mẫu và câu báo lỗi

Mở index.html trong từng thư mục. Màn hình quản trị và đánh giá dùng trực tiếp bản HTML trong frontend. F07 chạy nền. TV3 gắn sự kiện theo data-action, đặt thông báo vào msg-Fxx. Tên trường chỉ dùng cho giao diện, đối chiếu docs/api.md của TV2 trước khi tích hợp.

| Mã | Tình huống | Nội dung hiển thị |
|---|---|---|
| F01 | Sai thông tin đăng nhập | Thông tin đăng nhập chưa đúng. Vui lòng thử lại. |
| F02 | Số điện thoại sai định dạng | Vui lòng kiểm tra số điện thoại. |
| F03 | Không còn chỗ | Ngày này đã hết chỗ. Vui lòng chọn ngày khác. |
| F04 | Hai người cùng đặt một chỗ | Khung giờ vừa có người đặt. Vui lòng chọn lại. |
| F05 | BN còn 1 giờ 59 phút | Bạn chỉ có thể đổi hoặc hủy trước giờ khám ít nhất 2 giờ. |
| F06 | Mở lịch người khác | Bạn không có quyền xem lịch này. |
| F07 | Tác vụ chạy lại | Thư này đã được gửi. |
| F08 | Lịch đã hủy | Lịch đã hủy nên không thể xác nhận. |
| F09 | Check-in lần hai | Bệnh nhân đã được cấp số. |
| F10 | Hết chỗ | Không còn khung giờ trống. |
| F11 | Truy cập danh sách của bác sĩ khác | Bạn không có quyền xem ca này. |
| F12 | Sai bác sĩ phụ trách | Bạn không phụ trách lượt khám này. |
| F13 | Giờ tái khám trùng lịch BN | Bệnh nhân đã có lịch vào giờ này. |
| F14 | Trùng mã trong cùng danh mục | Mã đã tồn tại. Hãy nhập mã khác. |
| F15 | Giờ kết thúc trước giờ bắt đầu | Giờ kết thúc phải sau giờ bắt đầu. |
| F16 | Cùng bác sĩ khác phòng nhưng chồng giờ | Bác sĩ đã có ca trong khoảng giờ này. |
| F17 | BS tự duyệt | Chỉ quản trị viên được duyệt yêu cầu. |
| F18 | Gọi không được | Chưa liên hệ được. Vui lòng gọi lại. |
| F19 | Lịch chưa hoàn thành hoặc thuộc người khác | Bạn chỉ có thể đánh giá lượt khám đã hoàn thành của mình. |

Các thông báo khác gồm “Phòng đã có ca trong khoảng giờ này”, “Bạn đã đánh giá lượt khám này”, “Vui lòng chọn số sao”, “Chỉ được đặt trước tối đa 30 ngày” và “Giờ khám đã qua”.

## Màn hình minh họa

Bộ thiết kế HTML/CSS trong thiet-ke/ minh họa từng thao tác. Dữ liệu là ví dụ. Các mẫu nhập liệu dùng cho tích hợp nằm tại đường dẫn trong hướng dẫn sử dụng.

- [Đặt lịch](thiet-ke/benh-nhan.html)
- [Tiếp nhận](thiet-ke/le-tan.html)
- [Ghi kết quả](thiet-ke/bac-si.html)
- [Phân công ca](thiet-ke/admin.html)
- [Đánh giá](thiet-ke/review.html)
