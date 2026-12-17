# Hướng dẫn sử dụng theo vai trò

Các hình dưới đây là phác thảo theo các trường của HTML tĩnh. Mẫu chưa kết nối máy chủ. Dữ liệu chỉ để minh họa. Sau tích hợp, đối chiếu từng bước và bổ sung ảnh chụp bản chạy thực tế.

## Quản trị viên

Tạo chuyên khoa, phòng, bác sĩ và tài khoản. Chọn thứ, khoảng ngày và giờ. Xem trước số khung rồi tạo ca. Gán bác sĩ và phòng, kiểm tra trùng trước khi lưu. Khi có báo bận, đối chiếu các lịch bị ảnh hưởng trước khi duyệt.

[Mở mẫu](../frontend/admin/index.html)

![Phác thảo Quản trị phòng khám](wireframe/admin.png)

## Bệnh nhân

Đăng ký hoặc đăng nhập, cập nhật hồ sơ. Chọn khoa, bác sĩ, ngày và giờ trống. Nhập lý do và đặt lịch. Theo dõi trạng thái Chờ xác nhận và email sau khi lễ tân xác nhận. Nếu cần đổi hoặc hủy, thao tác trước giờ hẹn ít nhất 2 giờ.

[Mở mẫu](wireframe/thiet-ke/benh-nhan.html)

![Phác thảo Bệnh nhân](wireframe/benh-nhan.png)

## Lễ tân

Tìm mã lịch và xác nhận. Khi bệnh nhân đến, đối chiếu lịch rồi check-in và cấp số. Khách không hẹn chỉ được xếp vào giờ trống. Mở danh sách liên hệ gấp khi bác sĩ báo bận dưới 24 giờ, gọi và ghi nhận kết quả.

[Mở mẫu](wireframe/thiet-ke/le-tan.html)

![Phác thảo Lễ tân](wireframe/le-tan.png)

## Bác sĩ

Chọn ngày và ca, đối chiếu số thứ tự. Mở đúng lượt đã check-in, thực hiện khám rồi nhập chẩn đoán, kết quả và lời dặn. Lưu hoàn thành rồi hẹn tái khám nếu cần. Khi bận, chọn ca và gửi yêu cầu duyệt.

[Mở mẫu](wireframe/thiet-ke/bac-si.html)

![Phác thảo Bác sĩ](wireframe/bac-si.png)

## Bệnh nhân sau khám

Mở lịch sử, xem kết quả của lượt đã hoàn thành. Chọn Đánh giá, chọn số sao, nhập nhận xét nếu muốn và gửi một lần.

[Mở mẫu đánh giá](wireframe/thiet-ke/review.html)

![Phác thảo Đánh giá sau khám](wireframe/review.png)


## Mở và đối chiếu bản tĩnh

- Mở các tệp HTML tại những liên kết mẫu và thử bố cục ở cửa sổ rộng và hẹp. Các trường nhập và nút trong mẫu minh họa bố cục, thông báo và điểm bàn giao cho TV3.
- Các thao tác lưu, email, chống trùng, xác nhận và phân quyền cần được kiểm tra lại trên bản tích hợp. Xem [ma trận truy vết](RTM.md) và [tiêu chí chấp nhận](acceptance.md).
