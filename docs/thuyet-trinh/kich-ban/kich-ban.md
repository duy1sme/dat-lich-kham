# Kịch bản bảo vệ · Nhóm 3 · CSE1531

## Slide 1 · TV5 · Bùi Thế Duy · Mở đầu

Em xin chào thầy và các bạn. Nhóm 3 trình bày hệ thống quản lý đặt lịch khám bệnh của một phòng khám nhiều chuyên khoa. Nếu bệnh nhân trên web và lễ tân cùng chọn 9 giờ của một bác sĩ, ai được giữ chỗ? Nam trình bày bài toán, Use Case và Activity. Huy phụ trách dữ liệu, Hiệp phụ trách kiểm thử, Dũng phụ trách demo. Em sẽ tổng kết những điểm đã có và giới hạn của phiên bản đối chiếu.

## Slide 2 · TV1 · Lê Hải Nam · Bài toán

Em xin bắt đầu ở quầy lễ tân. Khi lịch được nhận qua điện thoại rồi ghi sổ, hai người có thể cùng được hẹn một giờ. Bệnh nhân đến nơi phải chờ, còn lễ tân khó xác định ai đã giữ chỗ. Mục tiêu của nhóm là để quầy và người dùng trực tuyến cùng tra cứu một nguồn lịch. Một yêu cầu đặt thành công phải xuất hiện ở danh sách chờ xác nhận và làm giờ vừa chọn hết trống. Ta có thể kiểm tra mục tiêu này bằng hai phiên truy cập.

## Slide 3 · TV1 · Lê Hải Nam · Phạm vi

Hệ thống phục vụ một cơ sở có nhiều chuyên khoa. Bệnh nhân và lễ tân cùng có thể đặt lịch. Bác sĩ xem ca và ghi kết quả. Quản trị viên chuẩn bị ca và phòng. Dịch vụ email hỗ trợ liên lạc. Nhóm xác định 19 yêu cầu chức năng, 4 yêu cầu phi chức năng và 10 quy tắc. Ví dụ, ca 8 đến 10 giờ tạo bốn khung 30 phút. Cùng giờ, hai bác sĩ ở hai phòng có thể nhận hai người khác nhau. Một bệnh nhân không được giữ cả hai lịch. Thanh toán trực tuyến và SMS nằm ngoài phạm vi.

## Slide 4 · TV1 · Lê Hải Nam · Use Case tổng quát

Em chỉ vào đường biên của website trước. Người dùng và dịch vụ SMTP đứng ngoài, các hình elip là mục tiêu mà họ tham gia. Trên hình rút gọn, bệnh nhân và lễ tân cùng nối với đặt lịch. Lễ tân xác nhận, bệnh nhân nhận thư qua dịch vụ email. Bác sĩ khám và có thể gửi báo bận, quản trị viên xét duyệt. Đường nối chỉ sự tham gia, không biểu thị thứ tự thời gian. Báo cáo có một hình tổng quan và bốn hình chi tiết cho 22 ca sử dụng. Đăng nhập là tiền điều kiện của các thao tác cần quyền.

## Slide 5 · TV1 · Lê Hải Nam · Đặc tả UC04

Ở nhóm đặt lịch, em chọn UC04. Trước khi đặt, cần đăng nhập và xác định đúng hồ sơ. Bước 1 đến 4 là chọn khoa, bác sĩ, ngày và xem giờ. Ở bước 5 người đặt chọn khung, nhập lý do và gửi. Bước 6 máy chủ phải kiểm tra quyền, hạn đặt và xung đột khi ghi. Nếu chỗ vừa bị lấy, nhánh 6a báo hết chỗ và quay về bước 4. Khi thành công, bước 7 tạo đúng một lịch Chờ xác nhận. Việc xác nhận thuộc UC08 của lễ tân.

## Slide 6 · TV1 · Lê Hải Nam · Hoạt động đặt lịch

Em đi từ nút đen qua thao tác của người đặt rồi đến kiểm tra của hệ thống. Giờ khám chưa được qua và cách lúc đặt tối đa 30 ngày. Hệ thống còn phải xét chính người bệnh có trùng giờ ở bác sĩ khác hay không. Hai người có thể nhìn thấy cùng một giờ trống. Kết quả chỉ được quyết định khi lưu. Nếu mất chỗ, lượt gửi này dừng và người dùng có thể chọn lại. Nếu giữ được chỗ thì tạo lịch Chờ xác nhận. Đây là hành vi yêu cầu, hiện chưa có bằng chứng máy chủ đã chống trùng.

## Slide 7 · TV1 · Lê Hải Nam · Đổi và hủy

Giả sử bệnh nhân có lịch 10 giờ. Gửi yêu cầu lúc 8 giờ 01 chỉ còn 119 phút, nên cả đổi và hủy đều bị từ chối. Gửi lúc 8 giờ còn đúng 120 phút thì đủ hạn. Lúc 7 giờ 59 cũng đủ. Với hủy, hệ thống chuyển Đã hủy và trả chỗ. Với đổi, cần kiểm tra giờ mới. Nếu có người lấy chỗ trước, lịch cũ vẫn được giữ. Quyền của lễ tân khi sát giờ và việc xác nhận lại sau đổi còn cần thống nhất.

## Slide 8 · TV1 · Lê Hải Nam · Báo bận

Em đọc từ bác sĩ báo bận đến quản trị viên duyệt. Từ chối thì giữ nguyên. Sau duyệt, hệ thống xét từng lịch còn hiệu lực. Ví dụ báo lúc 9 giờ hôm nay và duyệt ngay. Lịch 8 giờ 30 ngày mai còn 23 giờ 30, lễ tân gọi xin lỗi và hẹn lại. Lịch 9 giờ ngày mai đủ 24 giờ, hệ thống hủy và gửi email mời đặt lại. Xử lý xong một lịch thì quay về kiểm tra danh sách. Mốc khi duyệt muộn chưa chốt. Sau phần luồng nghiệp vụ, em xin chuyển cho Huy trình bày dữ liệu.

## Slide 9 · TV2 · Phạm Gia Huy · Cơ sở dữ liệu

Mã đang đối chiếu dùng cấu hình MySQL và Spring Boot. GET /api/health kiểm tra khả năng kết nối. Chức năng này không mô tả quan hệ giữa các bảng. Tại mốc 632ac04, chưa có schema.sql hoặc ERD trong bản làm việc. Vì vậy em chưa thể xác nhận khóa và cơ chế giữ chỗ. Sơ đồ lớp trong báo cáo BA chỉ dùng để phân tích. Khi có thiết kế thật, cần chỉ ra cách ràng buộc lịch theo bác sĩ và theo người bệnh.

## Slide 10 · TV4 · Nguyễn Quang Hiệp · Kiểm thử

Hiện nhóm có tiêu chí chấp nhận của BA, chưa có báo cáo chạy để công bố số ca đạt hay lỗi. Ví dụ kiểm thử hộp đen là đổi lịch khi còn 119, 120 và 121 phút. Mong đợi lần đầu bị chặn và hai lần sau được phép khi các điều kiện khác đều đạt. Với hai phiên cùng đặt một chỗ, phải đối chiếu dữ liệu sau khi tải lại. Kết quả chạy, môi trường và mã ca sẽ lấy từ bộ kiểm thử khi có.

## Slide 11 · TV3 · Đàm Quang Dũng · Kịch bản demo

Kịch bản dự kiến bắt đầu bằng quản trị viên tạo ca và phân công. Bệnh nhân chọn một giờ, lễ tân xác nhận rồi làm thủ tục khi người bệnh đến. Bác sĩ mở lượt đã check-in, khám và lưu kết quả. Cuối cùng bệnh nhân xem lại kết quả. Điểm cần quan sát là cùng một lịch qua các vai trò. Bản đối chiếu chưa cung cấp tài khoản và luồng tích hợp nên đây là trình tự dự kiến.

## Slide 12 · TV3 · Đàm Quang Dũng · Demo trực tiếp

Chuyển sang trình duyệt của bản đang chạy nếu có. Phần mã có thể đối chiếu là trang trạng thái gọi GET /api/health. Khi trình diễn, đọc hai giá trị app và database đúng như màn hình trả về, kể cả khi có lỗi. Nếu chưa có môi trường chạy, thông báo rõ chưa trình diễn được và quay về slide. Kiểm tra kết nối chưa chứng minh việc đặt lịch thành công. Chưa có bằng chứng demo bốn vai trò.

## Slide 13 · TV5 · Bùi Thế Duy · Tổng kết

Quay lại câu hỏi ban đầu, chỉ một bệnh nhân được giữ khung 9 giờ của cùng bác sĩ. Nhóm đã làm rõ điều kiện đặt, quy tắc đổi và cách xử lý khi bác sĩ báo bận. Việc xác minh trên sản phẩm cần thêm schema, API, bản tích hợp bốn vai trò và kết quả kiểm thử. Chúng em cảm ơn thầy và các bạn đã lắng nghe. Nhóm xin nhận câu hỏi.
