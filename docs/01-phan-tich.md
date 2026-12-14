# Phân tích yêu cầu hệ thống quản lý đặt lịch khám bệnh
Lê Hải Nam · A50403 · TV1 · Bản phân tích để nhóm rà soát

## Bài toán và phạm vi
Một phòng khám nhiều chuyên khoa nhận lịch qua điện thoại và ghi sổ. Khi hai người cùng lấy một giờ, lễ tân khó biết ai đã được giữ chỗ. Website cho phép bệnh nhân tự đặt, đổi và hủy trực tuyến 24/7. Lễ tân và bệnh nhân dùng chung danh sách lịch. Bác sĩ tra cứu ca và ghi kết quả. Quản trị viên xếp ca theo tuần.

Phạm vi gồm tài khoản, hồ sơ, tra cứu, đặt/đổi/hủy, email lịch khám, tiếp nhận, lịch bác sĩ, ca và phòng, báo bận, kết quả, tái khám và đánh giá. Ngoài phạm vi gồm thanh toán trực tuyến, bảo hiểm y tế, kho thuốc, khám từ xa, SMS, nhiều chi nhánh và báo cáo thống kê. Tài liệu nguồn không mô tả thanh toán tại quầy như một chức năng phần mềm.

## Tác nhân và biên hệ thống

| Mã | Tác nhân | Trách nhiệm |
|---|---|---|
| BN | Bệnh nhân | Đăng ký, đăng nhập, quản lý hồ sơ, tra cứu và đặt/đổi/hủy, xem lịch và kết quả, đánh giá. |
| LT | Lễ tân | Tra cứu hoặc đặt/đổi/hủy hộ, xác nhận, check-in, cấp số, tiếp nhận khách trực tiếp và gọi khi báo bận gấp. |
| BS | Bác sĩ | Xem lịch của mình, ghi kết quả, hẹn tái khám, báo bận. |
| QT | Quản trị viên | Quản lý danh mục và tài khoản, tạo ca, phân công bác sĩ/phòng và duyệt báo bận. |
| SMTP | Dịch vụ email | Tác nhân hỗ trợ bên ngoài nhận yêu cầu gửi thư xác nhận, nhắc và thông báo hủy lịch. |

HT là luồng tự động nằm trong hệ thống. F07 được kích hoạt bởi xác nhận lịch hoặc tác vụ theo ngày. F18 được kích hoạt sau duyệt báo bận. UML dùng SMTP ở ngoài biên và biểu diễn tự động hóa trong Activity Diagram.

## Từ vấn đề đến chức năng
- Đến sớm lấy số, khách vãng lai chen hàng → hẹn theo giờ, check-in và ưu tiên người đúng hẹn (F04, F09–F10).
- Khó chọn khoa, quên lịch hoặc mất giấy kết quả → mô tả chuyên khoa, email và lịch sử khám (F03, F06–F07).
- Trùng ca trên Excel hoặc bác sĩ nghỉ đột xuất → kiểm tra phân công, duyệt báo bận và liên hệ từng người (F15–F18).
- Khó theo dõi sau khám → kết quả, tái khám và đánh giá (F12–F13, F19).

## Yêu cầu chức năng và danh mục Use Case
BN = bệnh nhân · LT = lễ tân · BS = bác sĩ · QT = quản trị viên · HT = hệ thống. [ĐX] là phương án đề xuất, cần nhóm duyệt.

| Mã | Use Case | Chức năng | Tác nhân | Kết quả cần đạt |
|---|---|---|---|---|
| F01 | UC01a–c | Tài khoản | Bốn vai trò | Đăng ký, đăng nhập và quên mật khẩu. Đăng nhập thành công chỉ mở chức năng được cấp quyền |
| F02 | UC02 | Hồ sơ cá nhân | BN | Thông tin mới được lưu cho đúng người |
| F03 | UC03 | Tra cứu lịch | BN, LT | Kết quả chỉ gồm giờ còn nhận của đúng bác sĩ và ngày |
| F04 | UC04 | Đặt lịch | BN, LT | Tạo đúng một lịch Chờ xác nhận và giữ chỗ |
| F05 | UC05a–b | Đổi hoặc hủy lịch | BN, LT | Đúng 2 giờ trước khám, BN được đổi sang giờ hợp lệ hoặc hủy |
| F06 | UC06 | Xem lịch và kết quả | BN | Hiển thị đúng lịch và kết quả của chủ hồ sơ |
| F07 | UC07 | Email lịch khám | HT → BN, SMTP | Thư đúng người, đúng ngày giờ và bác sĩ |
| F08 | UC08 | Xác nhận lịch | LT | Lịch chuyển Đã xác nhận đúng một lần |
| F09 | UC09 | Check-in và cấp số | LT | Lịch Đã check-in có một số và xuất hiện ở danh sách khám |
| F10 | UC10 | Khách không hẹn | LT | Khách có chỗ hợp lệ, không chiếm suất của người đã hẹn |
| F11 | UC11 | Lịch bác sĩ | BS | Danh sách khớp bác sĩ, ngày và ca đã chọn |
| F12 | UC12 | Ghi kết quả khám | BS | Lịch Hoàn thành và bệnh nhân xem được kết quả qua F06 |
| F13 | UC13 | Hẹn tái khám | BS | Ghi nhận nhu cầu tái khám cho đúng bệnh nhân. Tạo lịch độc lập là phương án [ĐX] |
| F14 | UC14 | Quản lý danh mục | QT | Thêm và sửa được ở từng nhóm trong bốn danh mục |
| F15 | UC15 | Tạo ca theo tuần | QT | Số khung bằng số phút hợp lệ chia 30 cho mỗi ca |
| F16 | UC16 | Phân công ca | QT | Ca hợp lệ gắn đúng bác sĩ và phòng, sẵn sàng tra cứu |
| F17 | UC17 | Báo bận và duyệt | BS, QT | Chỉ quyết định duyệt hợp lệ mới dẫn đến xử lý lịch bị ảnh hưởng |
| F18 | UC18 | Xử lý lịch bị ảnh hưởng | HT, LT, BN, SMTP | Đúng 24 giờ thuộc nhánh hủy và email, dưới 24 giờ thuộc nhánh gọi điện |
| F19 | UC19 | Đánh giá sau khám | BN | Mỗi lần khám hợp lệ chỉ có một đánh giá |

## Quy tắc nghiệp vụ
- **BR01** — Mỗi khung dài 30 phút. Mỗi bác sĩ nhận tối đa một bệnh nhân mỗi khung.
- **BR02** — Một bệnh nhân không được có hai lịch trùng giờ, kể cả khác bác sĩ.
- **BR03** — Không đặt giờ đã qua hoặc xa hơn 30 ngày.
- **BR04** — Bệnh nhân đổi hoặc hủy khi còn ít nhất 2 giờ trước giờ khám.
- **BR05** — Gửi email nhắc vào ngày trước ngày khám một ngày.
- **BR06** — Bác sĩ báo trước từ 24 giờ, hệ thống hủy và gửi email mời đặt lại sau khi được duyệt.
- **BR07** — Báo trước dưới 24 giờ, lễ tân gọi xin lỗi và hẹn lại.
- **BR08** — Người có hẹn đến đúng giờ được ưu tiên trước khách không hẹn.
- **BR09** — Bác sĩ và phòng đều không được có ca chồng giờ.
- **BR10** — Chờ xác nhận → Đã xác nhận → Đã check-in → Hoàn thành. Lịch bị hủy chuyển Đã hủy. Cuối ngày, lịch còn chờ hoặc đã xác nhận mà chưa check-in chuyển Vắng mặt. Không đổi lịch đã hủy thành Vắng mặt.

## Yêu cầu phi chức năng

| Mã | Yêu cầu | Cách xác minh sau tích hợp |
|---|---|---|
| NFR01 | Bảo vệ mật khẩu và kiểm tra quyền theo vai trò. Đề xuất dùng hàm băm mật khẩu một chiều và kiểm tra quyền truy cập theo chủ hồ sơ trên máy chủ. | Thử sai vai trò và truy cập lịch của người khác. Rà cách lưu mật khẩu và cấu hình máy chủ. |
| NFR02 | Trang phản hồi dưới 3 giây trong demo. | Đo các thao tác đại diện trên máy demo và ghi rõ dữ liệu, điều kiện đo, thời gian thực tế. |
| NFR03 | Giao diện tiếng Việt và dùng được trên điện thoại. | Thử theo các vai trò ở màn hình nhỏ, kiểm tra nhập liệu, lỗi hiển thị và thông báo. |
| NFR04 | Hai yêu cầu đồng thời không được cùng giữ một khung của bác sĩ. | Gửi song song hai yêu cầu, kiểm tra chỉ một lịch được tạo và dữ liệu vẫn đúng khi tải lại. |

## Quyết định cần nhóm chốt
Các chi tiết ngoài ba PDF là đề xuất thiết kế. Ưu tiên chốt trước khi viết kiểm thử.
1. F01–02, F04, F14, F19 — Ai cấp tài khoản nhân viên? Kênh khôi phục mật khẩu nào được dùng? Trường nào bắt buộc? Đề xuất chỉ BN tự đăng ký, sao từ 1 đến 5, nhận xét tùy chọn.
2. F04–05 — Đề xuất tính 30 ngày theo thời gian thực từ lúc gửi, dùng giờ Việt Nam. LT có được đổi sát giờ? Lịch đổi có cần xác nhận lại?
3. F07 — Mấy giờ gửi nhắc? Với lịch đặt trong ngày, đề xuất chỉ gửi xác nhận.
4. F09–10, F13 — Cấp số theo phòng hay theo ngày? Khách trực tiếp có cần xác nhận? Tái khám là lời dặn hay một lịch mới?
5. F15–16 — Đề xuất chỉ mở đặt sau phân công. Hai ca liền kề được phép, ca lẻ phút cần sửa.
6. F17–18 — Đề xuất tính từ lúc gửi báo bận đến từng giờ khám. Nếu duyệt muộn hoặc chưa gọi được, thời điểm hủy lịch gấp cần chốt riêng.

## Đối chiếu với mã nguồn hiện tại

- Baseline Git `632ac04` có Spring Boot, cấu hình MySQL/SMTP, `@EnableScheduling`, bảo mật tạm và `/api/health`. Trang `frontend/index.html` gọi endpoint này để hiển thị tình trạng ứng dụng/cơ sở dữ liệu.
- Chưa có endpoint nghiệp vụ, schema/seed SQL, thiết kế API, tài khoản bốn vai trò hoặc báo cáo kiểm thử trong bản làm việc. F01–F19 trong bộ BA là yêu cầu và kết quả mong đợi. Trang quản trị và đánh giá được bàn giao dưới dạng HTML/CSS tĩnh.
- Nguồn chính dùng để chốt phạm vi là BTL. Tổng quan làm rõ thứ tự xác nhận và email. Phân công giải thích trách nhiệm, đầu ra và một số ca biên. Gói BA hiện có cung cấp phân tích, wireframe và slide để kế thừa.

## Căn cứ
- BTL-Quản-lí-đặt-lịch-khám-bệnh.pdf, tr. 1–4, phạm vi, chức năng, quy tắc và công nghệ.
- Tổng-quan-đề-tài-đặt-lịch-khám-bệnh.pdf, tr. 1–2, trình tự xác nhận, nhắc lịch và báo bận.
- Phân-công-công-việc-nhóm-5-người.pdf, tr. 1–6, đầu ra TV1, giao việc, điều kiện đánh giá và kiểm thử.


Xem [SRS](SRS.md) để tra phiếu từng chức năng và [RTM](RTM.md) để đối chiếu hai chiều.
