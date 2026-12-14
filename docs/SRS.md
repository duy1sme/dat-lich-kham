# Đặc tả yêu cầu phần mềm (SRS) · Hệ thống quản lý đặt lịch khám bệnh

## 1. Mở đầu

### 1.1. Mục đích tài liệu

Tài liệu quy định hành vi của website đặt lịch tại một phòng khám nhiều chuyên khoa. Nhóm phát triển dùng mã F để liên kết màn hình với nghiệp vụ. Nhóm kiểm thử dùng quy tắc BR và tiêu chí cùng mã F để xác định kết quả mong đợi. Các yêu cầu phi chức năng dùng mã NFR. Ký hiệu [ĐX] chỉ phương án đang chờ thống nhất.

Ví dụ xuyên suốt là một ca từ 08 giờ đến 10 giờ. Quản trị viên phân công bác sĩ và phòng. Bệnh nhân chọn 09 giờ. Lễ tân xác nhận, tiếp nhận người đến khám và cấp số. Bác sĩ ghi kết quả. Bệnh nhân có thể đọc kết quả và đánh giá một lần. Tài liệu mô tả kết quả kỳ vọng. Mức triển khai được đối chiếu riêng trong RTM.


### 1.2. Phạm vi dự án

Phạm vi gồm tài khoản, hồ sơ, tra cứu, đặt/đổi/hủy, email lịch khám, tiếp nhận, lịch bác sĩ, ca và phòng, báo bận, kết quả, tái khám và đánh giá. Ngoài phạm vi gồm thanh toán trực tuyến, bảo hiểm y tế, kho thuốc, khám từ xa, SMS, nhiều chi nhánh và báo cáo thống kê. Tài liệu nguồn không mô tả thanh toán tại quầy như một chức năng phần mềm.


### 1.3. Định nghĩa, thuật ngữ và từ viết tắt

BN là bệnh nhân, LT là lễ tân, BS là bác sĩ, QT là quản trị viên, HT là hệ thống. SMTP là giao thức gửi thư. Ca là khoảng làm việc, khung là 30 phút trong ca. Check-in là xác nhận bệnh nhân đã đến. F chỉ yêu cầu chức năng, NFR là yêu cầu phi chức năng, BR là quy tắc nghiệp vụ. UC là ca sử dụng, AD là sơ đồ hoạt động, SD là sơ đồ tuần tự, AC là tiêu chí chấp nhận. RTM là ma trận truy vết. [ĐX] là đề xuất cần xác nhận.


### 1.4. Tài liệu tham chiếu

- BTL-Quản-lí-đặt-lịch-khám-bệnh.pdf, tr. 1–4, phạm vi, chức năng, quy tắc và công nghệ.
- Tổng-quan-đề-tài-đặt-lịch-khám-bệnh.pdf, tr. 1–2, trình tự xác nhận, nhắc lịch và báo bận.
- Phân-công-công-việc-nhóm-5-người.pdf, tr. 1–6, đầu ra TV1, giao việc, điều kiện đánh giá và kiểm thử.
- ThS. Tân Văn Sơn, Công nghệ phần mềm – CSE1531, Trường Đại học Thăng Long. Chương 4, Kỹ nghệ yêu cầu, tr. 20–28, 31–32, 35. Chương 5, Kỹ nghệ mô hình hoá hệ thống, tr. 20–27, 32–35, 39.
- ThS. Tân Văn Sơn, cùng học phần. Chương 7, Cài đặt và kiểm thử phần mềm, tr. 18–21, 44. Chương 9, Ứng dụng công cụ AI trong công nghệ phần mềm, tr. 35.
- Object Management Group, UML 2.5.1, chương 15, 17 và 18. https://www.omg.org/spec/UML/2.5.1
- Kho mã duy1sme/dat-lich-kham, mốc 632ac04 và các nguyên mẫu cục bộ.

## 2. Mô tả tổng quan


### 2.1. Bối cảnh sản phẩm

Một phòng khám nhiều chuyên khoa nhận lịch qua điện thoại và ghi sổ. Khi hai người cùng lấy một giờ, lễ tân khó biết ai đã được giữ chỗ. Website cho phép bệnh nhân tự đặt, đổi và hủy trực tuyến 24/7. Lễ tân và bệnh nhân dùng chung danh sách lịch. Bác sĩ tra cứu ca và ghi kết quả. Quản trị viên xếp ca theo tuần.

- Đến sớm lấy số, khách vãng lai chen hàng → hẹn theo giờ, check-in và ưu tiên người đúng hẹn (F04, F09–F10).
- Khó chọn khoa, quên lịch hoặc mất giấy kết quả → mô tả chuyên khoa, email và lịch sử khám (F03, F06–F07).
- Trùng ca trên Excel hoặc bác sĩ nghỉ đột xuất → kiểm tra phân công, duyệt báo bận và liên hệ từng người (F15–F18).
- Khó theo dõi sau khám → kết quả, tái khám và đánh giá (F12–F13, F19).


### 2.2. Chức năng sản phẩm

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

Phân nhóm MoSCoW theo Chương 4 tr. 35 là đề xuất thứ tự ưu tiên của BA. Cả 19 chức năng vẫn thuộc phạm vi.

|Mức MoSCoW|Phạm vi [ĐX]|Căn cứ ưu tiên|
|---|---|---|
|Must have|F01–F05, F08–F09, F11–F12, F14–F18|Vận hành từ lập ca đến khám, tránh trùng và xử lý gián đoạn.|
|Should have|F06, F07, F10|Tra cứu sau khám, giảm quên lịch và phục vụ khách trực tiếp.|
|Could have|F13, F19|Theo dõi và phản hồi sau lượt khám.|
|Won’t have|Thanh toán trực tuyến, SMS và các mục ngoài phạm vi|Không thuộc phiên bản này.|


### 2.3. Các lớp người dùng và đặc điểm

| Mã | Tác nhân | Trách nhiệm |
|---|---|---|
| BN | Bệnh nhân | Đăng ký, đăng nhập, quản lý hồ sơ, tra cứu và đặt/đổi/hủy, xem lịch và kết quả, đánh giá. |
| LT | Lễ tân | Tra cứu hoặc đặt/đổi/hủy hộ, xác nhận, check-in, cấp số, tiếp nhận khách trực tiếp và gọi khi báo bận gấp. |
| BS | Bác sĩ | Xem lịch của mình, ghi kết quả, hẹn tái khám, báo bận. |
| QT | Quản trị viên | Quản lý danh mục và tài khoản, tạo ca, phân công bác sĩ/phòng và duyệt báo bận. |
| SMTP | Dịch vụ email | Tác nhân hỗ trợ bên ngoài nhận yêu cầu gửi thư xác nhận, nhắc và thông báo hủy lịch. |

HT là luồng tự động nằm trong hệ thống. F07 được kích hoạt bởi xác nhận lịch hoặc tác vụ theo ngày. F18 được kích hoạt sau duyệt báo bận. UML dùng SMTP ở ngoài biên và biểu diễn tự động hóa trong Activity Diagram.

BN cần chọn nhanh trên điện thoại. LT cần đối chiếu đúng người khi có nhiều lượt đến quầy. BS cần thấy đúng ca phụ trách. QT cần so sánh lịch tuần để tránh trùng tài nguyên. SMTP là dịch vụ ngoài.


### 2.4. Môi trường vận hành

Trình duyệt trên điện thoại hoặc máy tính, giao diện HTML, CSS, JavaScript kết nối ứng dụng Spring Boot, MySQL và SMTP.

- Baseline Git `632ac04` có Spring Boot, cấu hình MySQL/SMTP, `@EnableScheduling`, bảo mật tạm và `/api/health`. Trang `frontend/index.html` gọi endpoint này để hiển thị tình trạng ứng dụng/cơ sở dữ liệu.
- Chưa có endpoint nghiệp vụ, schema/seed SQL, thiết kế API, tài khoản bốn vai trò hoặc báo cáo kiểm thử trong bản làm việc. F01–F19 trong bộ BA là yêu cầu và kết quả mong đợi. Trang quản trị và đánh giá được bàn giao dưới dạng HTML/CSS tĩnh.
- Nguồn chính dùng để chốt phạm vi là BTL. Tổng quan làm rõ thứ tự xác nhận và email. Phân công giải thích trách nhiệm, đầu ra và một số ca biên. Gói BA hiện có cung cấp phân tích, wireframe và slide để kế thừa.


### 2.5. Ràng buộc thiết kế và cài đặt

Kiểm tra quyền và xung đột tại máy chủ khi lưu. Dùng chung nguồn lịch cho quầy và trang bệnh nhân. Phân biệt dữ liệu minh họa với hồ sơ thật. Không đưa thông tin xác thực vào kho mã.


### 2.6. Giả định và phụ thuộc

Phụ thuộc danh mục, phân ca, địa chỉ nhận thư và cấu hình gửi thư. Các quyết định cần xác nhận [ĐX] gồm các mục sau.

Các chi tiết ngoài ba PDF là đề xuất thiết kế. Ưu tiên chốt trước khi viết kiểm thử.
1. F01–02, F04, F14, F19 — Ai cấp tài khoản nhân viên? Kênh khôi phục mật khẩu nào được dùng? Trường nào bắt buộc? Đề xuất chỉ BN tự đăng ký, sao từ 1 đến 5, nhận xét tùy chọn.
2. F04–05 — Đề xuất tính 30 ngày theo thời gian thực từ lúc gửi, dùng giờ Việt Nam. LT có được đổi sát giờ? Lịch đổi có cần xác nhận lại?
3. F07 — Mấy giờ gửi nhắc? Với lịch đặt trong ngày, đề xuất chỉ gửi xác nhận.
4. F09–10, F13 — Cấp số theo phòng hay theo ngày? Khách trực tiếp có cần xác nhận? Tái khám là lời dặn hay một lịch mới?
5. F15–16 — Đề xuất chỉ mở đặt sau phân công. Hai ca liền kề được phép, ca lẻ phút cần sửa.
6. F17–18 — Đề xuất tính từ lúc gửi báo bận đến từng giờ khám. Nếu duyệt muộn hoặc chưa gọi được, thời điểm hủy lịch gấp cần chốt riêng.

## 3. Yêu cầu chi tiết


### 3.1. Yêu cầu giao diện bên ngoài

Không yêu cầu thiết bị chuyên dụng trong phạm vi hiện tại. Trình duyệt trao đổi với máy chủ qua HTTP trong môi trường phát triển. Giao diện nghiệp vụ chờ đặc tả API.

| Thành phần | Dữ liệu trao đổi | Hành vi cần quan sát |
|---|---|---|
| Trình duyệt | Hồ sơ, bác sĩ, ngày, giờ, lý do khám và mã lịch | HTML, CSS, JavaScript bằng tiếng Việt. Hiển thị giờ trống, trạng thái sau khi lưu và lỗi để người dùng chọn lại. |
| Máy chủ | Đặt, đổi, hủy, xác nhận, tiếp nhận, kết quả và đánh giá | Spring Boot và Spring Security kiểm tra quyền tại từng thao tác. Kiểm tra lại trạng thái khi lưu. |
| Lưu trữ | Ca, phòng, phân công, khung giờ, lượt khám và người liên quan | MySQL lưu danh sách lịch dùng chung. Tải lại màn hình phải thấy đúng kết quả vừa lưu. |
| Thư điện tử | Địa chỉ người nhận, bác sĩ, giờ khám và loại thông báo | Gửi qua Spring Mail và SMTP. Tác vụ nhắc chạy theo ngày. Phân biệt trạng thái xác nhận lịch với kết quả gửi thư. |
| Tại quầy | Mã lịch, người đến, số thứ tự và ca khám | Lễ tân kiểm tra người đến. Khi bác sĩ báo gấp, lễ tân gọi điện trực tiếp cho người bị ảnh hưởng. |


### 3.2. Yêu cầu chức năng

Các mã AC dẫn tới [tiêu chí chấp nhận](acceptance.md). Tra quan hệ với UC và trạng thái triển khai trong [RTM](RTM.md).


#### F01 · Tài khoản

|Trường|Nội dung|
|---|---|
|Mã|F01|
|Tên|Tài khoản|
|Mô tả|Tạo tài khoản cá nhân để sử dụng dịch vụ. Vào đúng khu vực được cấp quyền. Lấy lại quyền truy cập khi quên mật khẩu.|
|Tác nhân|Bốn vai trò|
|Đầu vào|Email, mật khẩu và thông tin cá nhân [ĐX] / Định danh và mật khẩu / Định danh, bằng chứng sở hữu, mật khẩu mới|
|Xử lý chính|Bệnh nhân mở mục đăng ký. Bệnh nhân nhập thông tin và gửi. Hệ thống kiểm tra dữ liệu và email. Hệ thống tạo tài khoản bệnh nhân và báo thành công. Người dùng nhập thông tin đăng nhập. Hệ thống xác thực và xác định quyền. Hệ thống tạo phiên và hiển thị chức năng theo vai trò. Người dùng chọn quên mật khẩu và khai báo tài khoản. Hệ thống yêu cầu xác minh quyền sở hữu. Người dùng xác minh và nhập mật khẩu mới. Hệ thống kiểm tra bằng chứng và lưu mật khẩu mới.|
|Ngoại lệ|Email đã dùng [ĐX]. Hệ thống từ chối tạo trùng, gợi ý đăng nhập. Thông tin sai. Hệ thống báo lỗi, không tạo phiên. Xác minh thất bại. Hệ thống từ chối thay đổi và không mở phiên.|
|Đầu ra|Đăng ký, đăng nhập và quên mật khẩu. Đăng nhập thành công chỉ mở chức năng được cấp quyền|
|Quy tắc|Không có BR riêng|
|Tiêu chí|F01-1 đến F01-5|


#### F02 · Hồ sơ cá nhân

|Trường|Nội dung|
|---|---|
|Mã|F02|
|Tên|Hồ sơ cá nhân|
|Mô tả|Duy trì liên hệ chính xác của mình.|
|Tác nhân|BN|
|Đầu vào|Hồ sơ và thông tin liên hệ mới|
|Xử lý chính|Bệnh nhân mở hồ sơ của mình. Hệ thống hiển thị thông tin hiện có. Bệnh nhân sửa liên hệ và gửi. Hệ thống kiểm tra chủ hồ sơ, định dạng và lưu.|
|Ngoại lệ|Sai chủ hồ sơ hoặc số điện thoại sai định dạng [ĐX]. Hệ thống từ chối ghi và nêu lỗi.|
|Đầu ra|Thông tin mới được lưu cho đúng người|
|Quy tắc|Không có BR riêng|
|Tiêu chí|F02-1 đến F02-4|


#### F03 · Tra cứu lịch

|Trường|Nội dung|
|---|---|
|Mã|F03|
|Tên|Tra cứu lịch|
|Mô tả|Tìm bác sĩ và giờ khám còn nhận bệnh.|
|Tác nhân|BN, LT|
|Đầu vào|Chuyên khoa, ngày, bác sĩ|
|Xử lý chính|Người đặt xem mô tả và triệu chứng thường gặp. Người đặt chọn chuyên khoa. Hệ thống liệt kê bác sĩ phù hợp. Người đặt chọn bác sĩ và ngày. Hệ thống trả các khung 30 phút còn trống.|
|Ngoại lệ|Không tải được lịch. Hệ thống thông báo lỗi, không coi dữ liệu cũ là chỗ trống.|
|Đầu ra|Kết quả chỉ gồm giờ còn nhận của đúng bác sĩ và ngày|
|Quy tắc|BR01, BR03, BR09|
|Tiêu chí|F03-1 đến F03-4|


#### F04 · Đặt lịch

|Trường|Nội dung|
|---|---|
|Mã|F04|
|Tên|Đặt lịch|
|Mô tả|Giữ một chỗ khám cho đúng hồ sơ.|
|Tác nhân|BN, LT|
|Đầu vào|Hồ sơ, bác sĩ, ngày, khung giờ và lý do|
|Xử lý chính|Người đặt chọn chuyên khoa. Hệ thống hiển thị bác sĩ của khoa. Người đặt chọn bác sĩ và ngày. Hệ thống liệt kê giờ còn nhận. Người đặt chọn giờ, kiểm tra hồ sơ, nhập lý do và gửi. Hệ thống xét quyền, hạn đặt, trùng giờ và chỗ trống khi ghi. Hệ thống giữ chỗ và tạo một lịch Chờ xác nhận.|
|Ngoại lệ|Sai quyền, quá hạn hoặc trùng lịch. Hệ thống nêu lý do, không tạo lịch.|
|Đầu ra|Tạo đúng một lịch Chờ xác nhận và giữ chỗ|
|Quy tắc|BR01, BR02, BR03, BR10|
|Tiêu chí|F04-1 đến F04-10|


#### F05 · Đổi hoặc hủy lịch

|Trường|Nội dung|
|---|---|
|Mã|F05|
|Tên|Đổi hoặc hủy lịch|
|Mô tả|Chuyển giờ mà không mất lịch khi đổi lỗi. Giải phóng chỗ không còn nhu cầu.|
|Tác nhân|BN, LT|
|Đầu vào|Lịch cũ và khung đề nghị / Mã lịch và xác nhận hủy|
|Xử lý chính|Người đặt chọn lịch cần đổi. Hệ thống xét quyền, trạng thái và hạn hai giờ của bệnh nhân. Người đặt chọn giờ mới và xác nhận. Hệ thống kiểm tra lại hạn, xung đột và khả năng giữ chỗ. Hệ thống lưu giờ mới đồng thời trả chỗ cũ. Người đặt mở lịch và chọn hủy. Hệ thống hiển thị giờ và người khám. Người đặt xác nhận hủy. Hệ thống xét quyền, trạng thái và hạn hai giờ của bệnh nhân. Hệ thống chuyển Đã hủy và trả chỗ.|
|Ngoại lệ|Sai quyền, trạng thái hoặc thiếu thời gian. Hệ thống từ chối đổi, giữ chỗ ban đầu. Không đủ điều kiện hoặc đã hủy. Hệ thống báo trạng thái, không trả chỗ lần hai.|
|Đầu ra|Đúng 2 giờ trước khám, BN được đổi sang giờ hợp lệ hoặc hủy|
|Quy tắc|BR01, BR02, BR03, BR04, BR10|
|Tiêu chí|F05-1 đến F05-7|


#### F06 · Xem lịch và kết quả

|Trường|Nội dung|
|---|---|
|Mã|F06|
|Tên|Xem lịch và kết quả|
|Mô tả|Tra cứu lịch sử và lời dặn từng lần khám.|
|Tác nhân|BN|
|Đầu vào|Chủ hồ sơ, bộ lọc và lần khám|
|Xử lý chính|Bệnh nhân mở lịch của mình và chọn lịch sử. Hệ thống lọc lịch theo chủ hồ sơ. Bệnh nhân chọn lần khám đã hoàn thành. Hệ thống kiểm tra quyền và hiển thị kết quả, lời dặn.|
|Ngoại lệ|Lịch của người khác hoặc thiếu kết quả. Hệ thống chặn truy cập trái quyền hoặc báo chưa có kết quả.|
|Đầu ra|Hiển thị đúng lịch và kết quả của chủ hồ sơ|
|Quy tắc|BR10|
|Tiêu chí|F06-1 đến F06-4|


#### F07 · Email lịch khám

|Trường|Nội dung|
|---|---|
|Mã|F07|
|Tên|Email lịch khám|
|Mô tả|Nhận thông tin xác nhận hoặc thư nhắc đúng lịch.|
|Tác nhân|HT → BN, SMTP|
|Đầu vào|Lịch, email, loại thư, ngày hiện tại|
|Xử lý chính|Hệ thống nhận sự kiện xác nhận. Hệ thống kiểm tra hiệu lực, người nhận và lần gửi. Hệ thống gửi giờ khám và bác sĩ qua SMTP. Dịch vụ SMTP phản hồi kết quả gửi. Hệ thống ghi nhận kết quả.|
|Ngoại lệ|SMTP từ chối. Hệ thống ghi nhận lỗi, không đổi trạng thái lịch [ĐX].|
|Đầu ra|Thư đúng người, đúng ngày giờ và bác sĩ|
|Quy tắc|BR05, BR10|
|Tiêu chí|F07-1 đến F07-6|


#### F08 · Xác nhận lịch

|Trường|Nội dung|
|---|---|
|Mã|F08|
|Tên|Xác nhận lịch|
|Mô tả|Chốt thông tin trước khi tiếp nhận.|
|Tác nhân|LT|
|Đầu vào|Lịch chờ và hồ sơ|
|Xử lý chính|Lễ tân mở hàng chờ. Hệ thống hiển thị hồ sơ và giờ hẹn. Lễ tân đối chiếu và xác nhận. Hệ thống kiểm tra phiên bản, lưu Đã xác nhận và kích hoạt UC07.|
|Ngoại lệ|Đã hủy hoặc đã xác nhận. Hệ thống từ chối, không phát sự kiện lặp.|
|Đầu ra|Lịch chuyển Đã xác nhận đúng một lần|
|Quy tắc|BR10|
|Tiêu chí|F08-1 đến F08-4|


#### F09 · Check-in và cấp số

|Trường|Nội dung|
|---|---|
|Mã|F09|
|Tên|Check-in và cấp số|
|Mô tả|Đưa đúng người đến khám vào danh sách bác sĩ.|
|Tác nhân|LT|
|Đầu vào|Thông tin người đến và mã lịch nếu có|
|Xử lý chính|Lễ tân tìm lịch. Hệ thống hiển thị lịch Đã xác nhận. Lễ tân đối chiếu người đến và chọn check-in. Hệ thống kiểm tra trạng thái, cấp một số và cập nhật danh sách.|
|Ngoại lệ|Đã có số, sai người hoặc lịch hủy. Hệ thống không cấp thêm số.|
|Đầu ra|Lịch Đã check-in có một số và xuất hiện ở danh sách khám|
|Quy tắc|BR08, BR10|
|Tiêu chí|F09-1 đến F09-5|


#### F10 · Khách không hẹn

|Trường|Nội dung|
|---|---|
|Mã|F10|
|Tên|Khách không hẹn|
|Mô tả|Xếp khách trực tiếp vào chỗ còn trống.|
|Tác nhân|LT|
|Đầu vào|Hồ sơ, ca và giờ tại quầy|
|Xử lý chính|Lễ tân tìm hồ sơ khách. Hệ thống liệt kê giờ còn nhận. Lễ tân chọn chỗ và đề nghị tiếp nhận. Hệ thống xét xung đột và giữ chỗ hợp lệ. Lễ tân thực hiện UC08 và UC09 [ĐX].|
|Ngoại lệ|Hết chỗ hoặc chỗ vừa bị lấy. Hệ thống báo hết chỗ, không ghi đè lịch.|
|Đầu ra|Khách có chỗ hợp lệ, không chiếm suất của người đã hẹn|
|Quy tắc|BR01, BR02, BR03, BR08, BR10|
|Tiêu chí|F10-1 đến F10-4|


#### F11 · Lịch bác sĩ

|Trường|Nội dung|
|---|---|
|Mã|F11|
|Tên|Lịch bác sĩ|
|Mô tả|Xác định ca, phòng và người cần khám.|
|Tác nhân|BS|
|Đầu vào|Bác sĩ hiện tại và ngày|
|Xử lý chính|Bác sĩ chọn ngày. Hệ thống hiển thị ca và phòng được phân công. Bác sĩ chọn ca của mình. Hệ thống kiểm tra quyền và trả danh sách bệnh nhân.|
|Ngoại lệ|Ca của bác sĩ khác. Hệ thống không trả danh sách.|
|Đầu ra|Danh sách khớp bác sĩ, ngày và ca đã chọn|
|Quy tắc|BR09|
|Tiêu chí|F11-1 đến F11-4|


#### F12 · Ghi kết quả khám

|Trường|Nội dung|
|---|---|
|Mã|F12|
|Tên|Ghi kết quả khám|
|Mô tả|Hoàn tất lượt khám đúng bệnh nhân.|
|Tác nhân|BS|
|Đầu vào|Lượt, chẩn đoán, kết quả và lời dặn|
|Xử lý chính|Bác sĩ chọn người đã check-in. Hệ thống xác minh bác sĩ phụ trách và mở lượt. Bác sĩ thực hiện khám. Bác sĩ nhập chẩn đoán, kết quả, lời dặn và lưu. Hệ thống ghi kết quả và chuyển Hoàn thành.|
|Ngoại lệ|Không lưu được. Hệ thống báo lỗi và giữ Đã check-in. Sai bác sĩ bị chặn ở bước 2.|
|Đầu ra|Lịch Hoàn thành và bệnh nhân xem được kết quả qua F06|
|Quy tắc|BR10|
|Tiêu chí|F12-1 đến F12-4|


#### F13 · Hẹn tái khám

|Trường|Nội dung|
|---|---|
|Mã|F13|
|Tên|Hẹn tái khám|
|Mô tả|Ghi nhận nhu cầu theo dõi sau khám.|
|Tác nhân|BS|
|Đầu vào|Lần khám trước và thời điểm dự kiến|
|Xử lý chính|Bác sĩ chọn tái khám. Hệ thống liệt kê khung trống. Bác sĩ chọn giờ và xác nhận. Hệ thống kiểm tra điều kiện đặt, lưu liên kết với lần trước.|
|Ngoại lệ|Giờ trùng hoặc lỗi lưu. Hệ thống giữ kết quả cũ và đề nghị chọn lại.|
|Đầu ra|Ghi nhận nhu cầu tái khám cho đúng bệnh nhân. Tạo lịch độc lập là phương án [ĐX]|
|Quy tắc|BR01, BR02, BR03, BR10|
|Tiêu chí|F13-1 đến F13-4|


#### F14 · Quản lý danh mục

|Trường|Nội dung|
|---|---|
|Mã|F14|
|Tên|Quản lý danh mục|
|Mô tả|Duy trì dữ liệu phục vụ vận hành.|
|Tác nhân|QT|
|Đầu vào|Chuyên khoa, phòng, bác sĩ hoặc tài khoản|
|Xử lý chính|Quản trị viên chọn nhóm danh mục và thêm mới. Hệ thống hiển thị biểu mẫu. Quản trị viên nhập thông tin và gửi. Hệ thống kiểm tra quyền và dữ liệu rồi lưu. Quản trị viên tra cứu lại đối tượng.|
|Ngoại lệ|Sai quyền hoặc trùng mã [ĐX]. Hệ thống báo lỗi và không ghi.|
|Đầu ra|Thêm và sửa được ở từng nhóm trong bốn danh mục|
|Quy tắc|Không có BR riêng|
|Tiêu chí|F14-1 đến F14-4|


#### F15 · Tạo ca theo tuần

|Trường|Nội dung|
|---|---|
|Mã|F15|
|Tên|Tạo ca theo tuần|
|Mô tả|Chia ca làm việc thành khung khám.|
|Tác nhân|QT|
|Đầu vào|Thứ, ngày áp dụng, giờ đầu và cuối|
|Xử lý chính|Quản trị viên nhập lịch tuần. Hệ thống kiểm tra khoảng giờ và hiển thị bản xem trước. Quản trị viên xác nhận tạo ca. Hệ thống lưu ca và sinh các khung 30 phút.|
|Ngoại lệ|Kết thúc trước lúc bắt đầu hoặc dư phút [ĐX]. Hệ thống yêu cầu sửa và không sinh khung.|
|Đầu ra|Số khung bằng số phút hợp lệ chia 30 cho mỗi ca|
|Quy tắc|BR01|
|Tiêu chí|F15-1 đến F15-4|


#### F16 · Phân công ca

|Trường|Nội dung|
|---|---|
|Mã|F16|
|Tên|Phân công ca|
|Mô tả|Gắn bác sĩ và phòng còn rảnh với ca.|
|Tác nhân|QT|
|Đầu vào|Ca, bác sĩ và phòng|
|Xử lý chính|Quản trị viên chọn ca và gán bác sĩ, phòng. Hệ thống kiểm tra chồng giờ của từng tài nguyên. Quản trị viên xác nhận phân công. Hệ thống kiểm tra lại và lưu.|
|Ngoại lệ|Trùng bác sĩ hoặc phòng. Hệ thống thông báo tài nguyên bị trùng, giữ phân công cũ.|
|Đầu ra|Ca hợp lệ gắn đúng bác sĩ và phòng, sẵn sàng tra cứu|
|Quy tắc|BR01, BR09|
|Tiêu chí|F16-1 đến F16-6|


#### F17 · Báo bận và duyệt

|Trường|Nội dung|
|---|---|
|Mã|F17|
|Tên|Báo bận và duyệt|
|Mô tả|Xin nghỉ một ca đã được phân công.|
|Tác nhân|BS, QT|
|Đầu vào|Ca, thời điểm báo và quyết định|
|Xử lý chính|Bác sĩ chọn ca của mình và gửi báo bận. Hệ thống ghi nhận thời điểm và hiển thị lịch liên quan. Quản trị viên rà soát và duyệt yêu cầu. Hệ thống ghi quyết định một lần và kích hoạt UC18.|
|Ngoại lệ|Sai quyền hoặc yêu cầu đã xử lý. Hệ thống từ chối, không kích hoạt lần hai.|
|Đầu ra|Chỉ quyết định duyệt hợp lệ mới dẫn đến xử lý lịch bị ảnh hưởng|
|Quy tắc|BR06, BR07|
|Tiêu chí|F17-1 đến F17-4|


#### F18 · Xử lý lịch bị ảnh hưởng

|Trường|Nội dung|
|---|---|
|Mã|F18|
|Tên|Xử lý lịch bị ảnh hưởng|
|Mô tả|Thông báo và hỗ trợ người đã hẹn khi bác sĩ bận.|
|Tác nhân|HT, LT, BN, SMTP|
|Đầu vào|Ca bận, thời điểm báo, từng lịch và liên hệ|
|Xử lý chính|Hệ thống ngừng nhận thêm [ĐX] và lọc lịch còn hiệu lực. Hệ thống lấy một lịch chưa xét, tính thời gian báo trước. Hệ thống hủy nếu còn từ 24 giờ và gửi email mời đặt lại. Hệ thống ghi nhận việc xử lý, lặp bước 2 đến hết danh sách.|
|Ngoại lệ|Chưa liên lạc được hoặc gửi lỗi. Hệ thống ghi nhận việc còn tồn [ĐX], không báo đã hẹn lại.|
|Đầu ra|Đúng 24 giờ thuộc nhánh hủy và email, dưới 24 giờ thuộc nhánh gọi điện|
|Quy tắc|BR06, BR07, BR10|
|Tiêu chí|F18-1 đến F18-8|


#### F19 · Đánh giá sau khám

|Trường|Nội dung|
|---|---|
|Mã|F19|
|Tên|Đánh giá sau khám|
|Mô tả|Gửi phản hồi cho đúng lần khám.|
|Tác nhân|BN|
|Đầu vào|Lần khám, 1–5 sao và nhận xét tùy chọn [ĐX]|
|Xử lý chính|Bệnh nhân mở lần khám. Bệnh nhân chọn số sao, nhập nhận xét nếu muốn và gửi. Hệ thống kiểm tra chủ sở hữu, trạng thái và đánh giá trước. Hệ thống lưu một đánh giá.|
|Ngoại lệ|Sai người, chưa hoàn thành hoặc đã gửi. Hệ thống từ chối và không tạo bản ghi mới.|
|Đầu ra|Mỗi lần khám hợp lệ chỉ có một đánh giá|
|Quy tắc|BR10|
|Tiêu chí|F19-1 đến F19-6|


#### Quy tắc nghiệp vụ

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


#### Dữ liệu nghiệp vụ và điều kiện toàn vẹn

| Đối tượng | Nội dung cần quản lý | Quan hệ và điều kiện |
|---|---|---|
| Tài khoản và hồ sơ | Vai trò, thông tin đăng nhập, liên hệ của bệnh nhân | Quyền theo vai trò. Bệnh nhân chỉ đọc hoặc cập nhật hồ sơ của mình. |
| Danh mục | Chuyên khoa, mô tả, triệu chứng thường gặp, bác sĩ và phòng | Quản trị viên duy trì danh mục. Tra cứu dùng dữ liệu của ca đã phân công [ĐX]. |
| Ca và khung giờ | Ngày, giờ bắt đầu, giờ kết thúc, bác sĩ, phòng | Mỗi khung 30 phút. Bác sĩ và phòng đều phải rảnh trong toàn bộ khoảng phân công. |
| Lịch hẹn | Bệnh nhân, bác sĩ, khung giờ, lý do khám, trạng thái, số thứ tự khi đến | Một chỗ chỉ thuộc một bệnh nhân tại một thời điểm. Bệnh nhân cũng không được trùng giờ ở bác sĩ khác. |
| Kết quả và tái khám | Lượt khám, chẩn đoán, kết quả, lời dặn và hẹn lại nếu cần | Bác sĩ phụ trách lưu thông tin. Bệnh nhân xem đúng lần khám của mình. |
| Báo bận | Ca liên quan, thời điểm báo, quyết định duyệt và các lịch bị tác động | Phân loại từng lịch sau duyệt. Cách tính mốc khi duyệt muộn cần nhóm chốt. |
| Đánh giá | Lần khám, mức đánh giá, nhận xét | Lượt khám phải hoàn thành, thuộc người đánh giá và chỉ có tối đa một đánh giá. |


#### Chuyển trạng thái lịch khám

| Trạng thái trước | Sự kiện và điều kiện | Kết quả |
|---|---|---|
| Chưa có lịch | UC04 giữ được khung hợp lệ | Chờ xác nhận. Khung đã có người giữ. |
| Chờ xác nhận | UC08 đối chiếu và xác nhận đúng lịch | Đã xác nhận. Kích hoạt thư xác nhận UC07. |
| Đã xác nhận | UC09 đối chiếu đúng người đến, chưa có số | Đã check-in. Cấp số đúng một lần. |
| Đã check-in | UC12 lưu kết quả thành công | Hoàn thành. Cho phép chủ hồ sơ xem kết quả và đánh giá. |
| Lịch đủ điều kiện hủy | UC05b hủy hợp lệ hoặc UC18 hủy theo nhánh từ 24 giờ | Đã hủy. Giải phóng chỗ, loại khỏi danh sách nhắc. |
| Chờ xác nhận hoặc Đã xác nhận | Hết ngày khám, bệnh nhân chưa check-in | Vắng mặt. Các lịch đã hủy, đã tiếp nhận và hoàn thành giữ trạng thái hiện tại. |

Đổi lịch là thay đổi giờ của lịch hợp lệ. Nếu không giữ được giờ mới, đề xuất duy trì lịch cũ. Việc xác nhận lại sau khi đổi và trạng thái khi lễ tân chưa liên hệ được người bệnh trong nhánh báo gấp còn để mở.


### 3.3. Yêu cầu phi chức năng

| Mã | Yêu cầu | Cách xác minh sau tích hợp |
|---|---|---|
| NFR01 | Bảo vệ mật khẩu và kiểm tra quyền theo vai trò. Đề xuất dùng hàm băm mật khẩu một chiều và kiểm tra quyền truy cập theo chủ hồ sơ trên máy chủ. | Thử sai vai trò và truy cập lịch của người khác. Rà cách lưu mật khẩu và cấu hình máy chủ. |
| NFR02 | Trang phản hồi dưới 3 giây trong demo. | Đo các thao tác đại diện trên máy demo và ghi rõ dữ liệu, điều kiện đo, thời gian thực tế. |
| NFR03 | Giao diện tiếng Việt và dùng được trên điện thoại. | Thử theo các vai trò ở màn hình nhỏ, kiểm tra nhập liệu, lỗi hiển thị và thông báo. |
| NFR04 | Hai yêu cầu đồng thời không được cùng giữ một khung của bác sĩ. | Gửi song song hai yêu cầu, kiểm tra chỉ một lịch được tạo và dữ liệu vẫn đúng khi tải lại. |

NFR02 dùng ngưỡng của đề bài trong môi trường demo. Đo từ thao tác đến khi hiển thị kết quả [ĐX]. NFR03 kiểm tra khả năng đọc, chọn giờ và gửi biểu mẫu không bị che trên thiết bị thử. Nhóm cần ghi rõ thiết bị và dữ liệu khi chạy. Chưa có số đo thực tế.
