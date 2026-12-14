# Đặc tả Use Case · Nhóm 3

Theo mẫu Bảng 5.1, Chương 5 tr. 21, bổ sung ngoại lệ, điều kiện và quy tắc. Người đặt là bệnh nhân hoặc lễ tân được phép thao tác. Các bước đánh số theo từng UC. Nhánh a thay thế, b ngoại lệ. [ĐX] cần nhóm xác nhận. Đăng nhập là tiền điều kiện của thao tác cần quyền. SMTP chỉ tham gia gửi thư đã xác định trong phạm vi.


## UC01a · Đăng ký tài khoản

**Mã Use Case**  
UC01a

**Tên Use Case**  
Đăng ký tài khoản

**Tác nhân chính**  
Bệnh nhân

**Tác nhân hỗ trợ**  
Không có

**Mục tiêu**  
Tạo tài khoản cá nhân để sử dụng dịch vụ.

**Tiền điều kiện**  
Chưa có tài khoản. Chỉ BN tự đăng ký [ĐX].

**Luồng cơ bản**  
1. Bệnh nhân mở mục đăng ký.  
2. Bệnh nhân nhập thông tin và gửi.  
3. Hệ thống kiểm tra dữ liệu và email.  
4. Hệ thống tạo tài khoản bệnh nhân và báo thành công.

**Luồng thay thế**  
3a. Dữ liệu thiếu [ĐX].  
3a.1. Hệ thống chỉ ra trường cần bổ sung.  
3a.2. Quay lại bước 2.

**Luồng ngoại lệ**  
3b. Email đã dùng [ĐX].  
3b.1. Hệ thống từ chối tạo trùng, gợi ý đăng nhập.  
3b.2. Kết thúc.

**Điểm mở rộng**  
Không có

**Hậu điều kiện**  
Có một tài khoản mới, chưa mở phiên.

**Quy tắc liên quan**  
Không có BR riêng


## UC01b · Đăng nhập

**Mã Use Case**  
UC01b

**Tên Use Case**  
Đăng nhập

**Tác nhân chính**  
Người dùng (BN, LT, BS, QT)

**Tác nhân hỗ trợ**  
Không có

**Mục tiêu**  
Vào đúng khu vực được cấp quyền.

**Tiền điều kiện**  
Có tài khoản, chưa đăng nhập.

**Luồng cơ bản**  
1. Người dùng nhập thông tin đăng nhập.  
2. Hệ thống xác thực và xác định quyền.  
3. Hệ thống tạo phiên và hiển thị chức năng theo vai trò.

**Luồng thay thế**  
1a. Quên mật khẩu.  
1a.1. Người dùng chuyển sang UC01c.  
1a.2. Kết thúc.

**Luồng ngoại lệ**  
2b. Thông tin sai.  
2b.1. Hệ thống báo lỗi, không tạo phiên.  
2b.2. Kết thúc.

**Điểm mở rộng**  
Không có

**Hậu điều kiện**  
Người dùng có phiên với quyền tương ứng.

**Quy tắc liên quan**  
Không có BR riêng


## UC01c · Khôi phục mật khẩu

**Mã Use Case**  
UC01c

**Tên Use Case**  
Khôi phục mật khẩu

**Tác nhân chính**  
Người dùng (BN, LT, BS, QT)

**Tác nhân hỗ trợ**  
Không có

**Mục tiêu**  
Lấy lại quyền truy cập khi quên mật khẩu.

**Tiền điều kiện**  
Có tài khoản và phương tiện xác minh.

**Luồng cơ bản**  
1. Người dùng chọn quên mật khẩu và khai báo tài khoản.  
2. Hệ thống yêu cầu xác minh quyền sở hữu.  
3. Người dùng xác minh và nhập mật khẩu mới.  
4. Hệ thống kiểm tra bằng chứng và lưu mật khẩu mới.

**Luồng thay thế**  
3a. Bỏ khôi phục.  
3a.1. Hệ thống giữ mật khẩu hiện tại.  
3a.2. Kết thúc.

**Luồng ngoại lệ**  
4b. Xác minh thất bại.  
4b.1. Hệ thống từ chối thay đổi và không mở phiên.  
4b.2. Kết thúc.

**Điểm mở rộng**  
Không có

**Hậu điều kiện**  
Có thể đăng nhập bằng mật khẩu mới. Kênh email chỉ là [ĐX].

**Quy tắc liên quan**  
Không có BR riêng


## UC02 · Cập nhật hồ sơ

**Mã Use Case**  
UC02

**Tên Use Case**  
Cập nhật hồ sơ

**Tác nhân chính**  
Bệnh nhân

**Tác nhân hỗ trợ**  
Không có

**Mục tiêu**  
Duy trì liên hệ chính xác của mình.

**Tiền điều kiện**  
Đăng nhập bằng tài khoản bệnh nhân.

**Luồng cơ bản**  
1. Bệnh nhân mở hồ sơ của mình.  
2. Hệ thống hiển thị thông tin hiện có.  
3. Bệnh nhân sửa liên hệ và gửi.  
4. Hệ thống kiểm tra chủ hồ sơ, định dạng và lưu.

**Luồng thay thế**  
3a. Bỏ chỉnh sửa.  
3a.1. Hệ thống giữ dữ liệu cũ.  
3a.2. Kết thúc.

**Luồng ngoại lệ**  
4b. Sai chủ hồ sơ hoặc số điện thoại sai định dạng [ĐX].  
4b.1. Hệ thống từ chối ghi và nêu lỗi.  
4b.2. Kết thúc.

**Điểm mở rộng**  
Không có

**Hậu điều kiện**  
Tải lại thấy liên hệ mới của đúng người.

**Quy tắc liên quan**  
Không có BR riêng


## UC03 · Tra cứu giờ khám

**Mã Use Case**  
UC03

**Tên Use Case**  
Tra cứu giờ khám

**Tác nhân chính**  
Bệnh nhân hoặc lễ tân

**Tác nhân hỗ trợ**  
Không có

**Mục tiêu**  
Tìm bác sĩ và giờ khám còn nhận bệnh.

**Tiền điều kiện**  
Có danh mục chuyên khoa.

**Luồng cơ bản**  
1. Người đặt xem mô tả và triệu chứng thường gặp.  
2. Người đặt chọn chuyên khoa.  
3. Hệ thống liệt kê bác sĩ phù hợp.  
4. Người đặt chọn bác sĩ và ngày.  
5. Hệ thống trả các khung 30 phút còn trống.

**Luồng thay thế**  
5a. Hết chỗ hoặc muốn đổi ngày.  
5a.1. Hệ thống cho phép chọn ngày khác.  
5a.2. Quay lại bước 4.

**Luồng ngoại lệ**  
5b. Không tải được lịch.  
5b.1. Hệ thống thông báo lỗi, không coi dữ liệu cũ là chỗ trống.  
5b.2. Kết thúc.

**Điểm mở rộng**  
Không có

**Hậu điều kiện**  
Có danh sách phù hợp hoặc thông báo hết chỗ. Chưa giữ chỗ.

**Quy tắc liên quan**  
BR01, BR03, BR09


## UC04 · Đặt lịch khám

**Mã Use Case**  
UC04

**Tên Use Case**  
Đặt lịch khám

**Tác nhân chính**  
Bệnh nhân hoặc lễ tân

**Tác nhân hỗ trợ**  
Không có

**Mục tiêu**  
Giữ một chỗ khám cho đúng hồ sơ.

**Tiền điều kiện**  
Đã đăng nhập và có hồ sơ bệnh nhân.

**Luồng cơ bản**  
1. Người đặt chọn chuyên khoa.  
2. Hệ thống hiển thị bác sĩ của khoa.  
3. Người đặt chọn bác sĩ và ngày.  
4. Hệ thống liệt kê giờ còn nhận.  
5. Người đặt chọn giờ, kiểm tra hồ sơ, nhập lý do và gửi.  
6. Hệ thống xét quyền, hạn đặt, trùng giờ và chỗ trống khi ghi.  
7. Hệ thống giữ chỗ và tạo một lịch Chờ xác nhận.

**Luồng thay thế**  
6a. Khung vừa bị lấy.  
6a.1. Hệ thống báo hết chỗ và mời chọn lại.  
6a.2. Quay lại bước 4.

**Luồng ngoại lệ**  
6b. Sai quyền, quá hạn hoặc trùng lịch.  
6b.1. Hệ thống nêu lý do, không tạo lịch.  
6b.2. Kết thúc.

**Điểm mở rộng**  
Không có

**Hậu điều kiện**  
Một lịch giữ đúng một khung. LT đặt hộ phải chọn hồ sơ ở bước 5.

**Quy tắc liên quan**  
BR01, BR02, BR03, BR10


## UC05a · Đổi lịch khám

**Mã Use Case**  
UC05a

**Tên Use Case**  
Đổi lịch khám

**Tác nhân chính**  
Bệnh nhân hoặc lễ tân

**Tác nhân hỗ trợ**  
Không có

**Mục tiêu**  
Chuyển giờ mà không mất lịch khi đổi lỗi.

**Tiền điều kiện**  
Đăng nhập, có lịch còn chờ hoặc đã xác nhận [ĐX].

**Luồng cơ bản**  
1. Người đặt chọn lịch cần đổi.  
2. Hệ thống xét quyền, trạng thái và hạn hai giờ của bệnh nhân.  
3. Người đặt chọn giờ mới và xác nhận.  
4. Hệ thống kiểm tra lại hạn, xung đột và khả năng giữ chỗ.  
5. Hệ thống lưu giờ mới đồng thời trả chỗ cũ.

**Luồng thay thế**  
4a. Có người vừa lấy chỗ mới.  
4a.1. Hệ thống giữ lịch cũ và đề nghị chọn lại.  
4a.2. Quay lại bước 3.

**Luồng ngoại lệ**  
2b. Sai quyền, trạng thái hoặc thiếu thời gian.  
2b.1. Hệ thống từ chối đổi, giữ chỗ ban đầu.  
2b.2. Kết thúc.

**Điểm mở rộng**  
Không có

**Hậu điều kiện**  
Chỉ giờ mới được giữ. Chờ xác nhận lại [ĐX].

**Quy tắc liên quan**  
BR01, BR02, BR03, BR04, BR10


## UC05b · Hủy lịch khám

**Mã Use Case**  
UC05b

**Tên Use Case**  
Hủy lịch khám

**Tác nhân chính**  
Bệnh nhân hoặc lễ tân

**Tác nhân hỗ trợ**  
Không có

**Mục tiêu**  
Giải phóng chỗ không còn nhu cầu.

**Tiền điều kiện**  
Đăng nhập, có lịch còn chờ hoặc đã xác nhận [ĐX].

**Luồng cơ bản**  
1. Người đặt mở lịch và chọn hủy.  
2. Hệ thống hiển thị giờ và người khám.  
3. Người đặt xác nhận hủy.  
4. Hệ thống xét quyền, trạng thái và hạn hai giờ của bệnh nhân.  
5. Hệ thống chuyển Đã hủy và trả chỗ.

**Luồng thay thế**  
3a. Đổi ý.  
3a.1. Người đặt quay về danh sách, giữ nguyên lịch.  
3a.2. Kết thúc.

**Luồng ngoại lệ**  
4b. Không đủ điều kiện hoặc đã hủy.  
4b.1. Hệ thống báo trạng thái, không trả chỗ lần hai.  
4b.2. Kết thúc.

**Điểm mở rộng**  
Không có

**Hậu điều kiện**  
Lịch Đã hủy không được nhắc hoặc tính vắng mặt.

**Quy tắc liên quan**  
BR04, BR10


## UC06 · Xem lịch và kết quả

**Mã Use Case**  
UC06

**Tên Use Case**  
Xem lịch và kết quả

**Tác nhân chính**  
Bệnh nhân

**Tác nhân hỗ trợ**  
Không có

**Mục tiêu**  
Tra cứu lịch sử và lời dặn từng lần khám.

**Tiền điều kiện**  
Đã đăng nhập tài khoản bệnh nhân.

**Luồng cơ bản**  
1. Bệnh nhân mở lịch của mình và chọn lịch sử.  
2. Hệ thống lọc lịch theo chủ hồ sơ.  
3. Bệnh nhân chọn lần khám đã hoàn thành.  
4. Hệ thống kiểm tra quyền và hiển thị kết quả, lời dặn.

**Luồng thay thế**  
2a. Chưa có lịch.  
2a.1. Hệ thống hiển thị danh sách trống.  
2a.2. Kết thúc.

**Luồng ngoại lệ**  
4b. Lịch của người khác hoặc thiếu kết quả.  
4b.1. Hệ thống chặn truy cập trái quyền hoặc báo chưa có kết quả.  
4b.2. Kết thúc.

**Điểm mở rộng**  
Không có

**Hậu điều kiện**  
Bệnh nhân chỉ đọc được dữ liệu của chính mình.

**Quy tắc liên quan**  
BR10


## UC07 · Gửi email lịch khám

**Mã Use Case**  
UC07

**Tên Use Case**  
Gửi email lịch khám

**Tác nhân chính**  
Bệnh nhân (người nhận)

**Tác nhân hỗ trợ**  
Dịch vụ email SMTP

**Mục tiêu**  
Nhận thông tin xác nhận hoặc thư nhắc đúng lịch.

**Tiền điều kiện**  
UC08 vừa thành công hoặc đến ngày nhắc. Có địa chỉ nhận.

**Luồng cơ bản**  
1. Hệ thống nhận sự kiện xác nhận.  
2. Hệ thống kiểm tra hiệu lực, người nhận và lần gửi.  
3. Hệ thống gửi giờ khám và bác sĩ qua SMTP.  
4. Dịch vụ SMTP phản hồi kết quả gửi.  
5. Hệ thống ghi nhận kết quả.

**Luồng thay thế**  
1a. Đến ngày liền trước ngày khám.  
1a.1. Hệ thống chọn lịch còn hiệu lực, đã xác nhận [ĐX] để gửi thư nhắc.  
1a.2. Tiếp tục bước 2.

**Luồng ngoại lệ**  
3b. SMTP từ chối.  
3b.1. Hệ thống ghi nhận lỗi, không đổi trạng thái lịch [ĐX].  
3b.2. Kết thúc.

**Điểm mở rộng**  
Không có

**Hậu điều kiện**  
Ghi nhận một lần gửi cho từng loại thư và phiên bản lịch. Bỏ qua thư trùng tại bước 2.

**Quy tắc liên quan**  
BR05, BR10


## UC08 · Xác nhận lịch

**Mã Use Case**  
UC08

**Tên Use Case**  
Xác nhận lịch

**Tác nhân chính**  
Lễ tân

**Tác nhân hỗ trợ**  
Không có

**Mục tiêu**  
Chốt thông tin trước khi tiếp nhận.

**Tiền điều kiện**  
LT đăng nhập, có lịch Chờ xác nhận.

**Luồng cơ bản**  
1. Lễ tân mở hàng chờ.  
2. Hệ thống hiển thị hồ sơ và giờ hẹn.  
3. Lễ tân đối chiếu và xác nhận.  
4. Hệ thống kiểm tra phiên bản, lưu Đã xác nhận và kích hoạt UC07.

**Luồng thay thế**  
4a. Giờ đã đổi [ĐX].  
4a.1. Hệ thống tải lại dữ liệu.  
4a.2. Quay lại bước 2.

**Luồng ngoại lệ**  
4b. Đã hủy hoặc đã xác nhận.  
4b.1. Hệ thống từ chối, không phát sự kiện lặp.  
4b.2. Kết thúc.

**Điểm mở rộng**  
Không có

**Hậu điều kiện**  
Lịch Đã xác nhận đúng một lần.

**Quy tắc liên quan**  
BR10


## UC09 · Check-in và cấp số

**Mã Use Case**  
UC09

**Tên Use Case**  
Check-in và cấp số

**Tác nhân chính**  
Lễ tân

**Tác nhân hỗ trợ**  
Không có

**Mục tiêu**  
Đưa đúng người đến khám vào danh sách bác sĩ.

**Tiền điều kiện**  
LT đăng nhập, có người đến quầy.

**Luồng cơ bản**  
1. Lễ tân tìm lịch.  
2. Hệ thống hiển thị lịch Đã xác nhận.  
3. Lễ tân đối chiếu người đến và chọn check-in.  
4. Hệ thống kiểm tra trạng thái, cấp một số và cập nhật danh sách.

**Luồng thay thế**  
2a. Khách không hẹn.  
2a.1. Lễ tân chuyển sang UC10.  
2a.2. Kết thúc.

**Luồng ngoại lệ**  
4b. Đã có số, sai người hoặc lịch hủy.  
4b.1. Hệ thống không cấp thêm số.  
4b.2. Kết thúc.

**Điểm mở rộng**  
Không có

**Hậu điều kiện**  
Lịch Đã check-in có đúng một số. Cuối ngày xử lý vắng mặt riêng theo BR10.

**Quy tắc liên quan**  
BR08, BR10


## UC10 · Tiếp nhận khách vãng lai

**Mã Use Case**  
UC10

**Tên Use Case**  
Tiếp nhận khách vãng lai

**Tác nhân chính**  
Lễ tân

**Tác nhân hỗ trợ**  
Không có

**Mục tiêu**  
Xếp khách trực tiếp vào chỗ còn trống.

**Tiền điều kiện**  
LT đăng nhập, khách chưa đặt trước.

**Luồng cơ bản**  
1. Lễ tân tìm hồ sơ khách.  
2. Hệ thống liệt kê giờ còn nhận.  
3. Lễ tân chọn chỗ và đề nghị tiếp nhận.  
4. Hệ thống xét xung đột và giữ chỗ hợp lệ.  
5. Lễ tân thực hiện UC08 và UC09 [ĐX].

**Luồng thay thế**  
3a. Có khách đúng hẹn.  
3a.1. Lễ tân ưu tiên người đã hẹn rồi tra cứu lại.  
3a.2. Quay lại bước 2.

**Luồng ngoại lệ**  
4b. Hết chỗ hoặc chỗ vừa bị lấy.  
4b.1. Hệ thống báo hết chỗ, không ghi đè lịch.  
4b.2. Kết thúc.

**Điểm mở rộng**  
Không có

**Hậu điều kiện**  
Khách được tiếp nhận khi còn chỗ. Trình tự xác nhận tại quầy chờ chốt.

**Quy tắc liên quan**  
BR01, BR02, BR03, BR08, BR10


## UC11 · Xem lịch theo ca

**Mã Use Case**  
UC11

**Tên Use Case**  
Xem lịch theo ca

**Tác nhân chính**  
Bác sĩ

**Tác nhân hỗ trợ**  
Không có

**Mục tiêu**  
Xác định ca, phòng và người cần khám.

**Tiền điều kiện**  
Đã đăng nhập vai trò bác sĩ.

**Luồng cơ bản**  
1. Bác sĩ chọn ngày.  
2. Hệ thống hiển thị ca và phòng được phân công.  
3. Bác sĩ chọn ca của mình.  
4. Hệ thống kiểm tra quyền và trả danh sách bệnh nhân.

**Luồng thay thế**  
2a. Không có ca.  
2a.1. Hệ thống báo ngày trống, cho đổi ngày.  
2a.2. Quay lại bước 1.

**Luồng ngoại lệ**  
4b. Ca của bác sĩ khác.  
4b.1. Hệ thống không trả danh sách.  
4b.2. Kết thúc.

**Điểm mở rộng**  
Không có

**Hậu điều kiện**  
Chỉ có dữ liệu của ca đã chọn, không giữ danh sách ngày cũ.

**Quy tắc liên quan**  
BR09


## UC12 · Khám và ghi kết quả

**Mã Use Case**  
UC12

**Tên Use Case**  
Khám và ghi kết quả

**Tác nhân chính**  
Bác sĩ

**Tác nhân hỗ trợ**  
Không có

**Mục tiêu**  
Hoàn tất lượt khám đúng bệnh nhân.

**Tiền điều kiện**  
BS đăng nhập, có lượt Đã check-in thuộc ca mình.

**Luồng cơ bản**  
1. Bác sĩ chọn người đã check-in.  
2. Hệ thống xác minh bác sĩ phụ trách và mở lượt.  
3. Bác sĩ thực hiện khám.  
4. Bác sĩ nhập chẩn đoán, kết quả, lời dặn và lưu.  
5. Hệ thống ghi kết quả và chuyển Hoàn thành.

**Luồng thay thế**  
5a. Cần theo dõi.  
5a.1. Bác sĩ mở UC13 sau khi lưu thành công.  
5a.2. Kết thúc.

**Luồng ngoại lệ**  
5b. Không lưu được.  
5b.1. Hệ thống báo lỗi và giữ Đã check-in. Sai bác sĩ bị chặn ở bước 2.  
5b.2. Kết thúc.

**Điểm mở rộng**  
Không có

**Hậu điều kiện**  
Kết quả có thể đọc qua UC06, lịch đủ điều kiện đánh giá.

**Quy tắc liên quan**  
BR10


## UC13 · Hẹn tái khám

**Mã Use Case**  
UC13

**Tên Use Case**  
Hẹn tái khám

**Tác nhân chính**  
Bác sĩ

**Tác nhân hỗ trợ**  
Không có

**Mục tiêu**  
Ghi nhận nhu cầu theo dõi sau khám.

**Tiền điều kiện**  
BS phụ trách đã lưu kết quả. Luồng tạo lịch riêng là [ĐX].

**Luồng cơ bản**  
1. Bác sĩ chọn tái khám.  
2. Hệ thống liệt kê khung trống.  
3. Bác sĩ chọn giờ và xác nhận.  
4. Hệ thống kiểm tra điều kiện đặt, lưu liên kết với lần trước.

**Luồng thay thế**  
3a. Không cần hẹn nữa.  
3a.1. Bác sĩ kết thúc mà không tạo lịch.  
3a.2. Kết thúc.

**Luồng ngoại lệ**  
4b. Giờ trùng hoặc lỗi lưu.  
4b.1. Hệ thống giữ kết quả cũ và đề nghị chọn lại.  
4b.2. Kết thúc.

**Điểm mở rộng**  
Không có

**Hậu điều kiện**  
Có lịch tái khám Chờ xác nhận [ĐX]. Nhóm cần chốt phương án chỉ ghi lời dặn.

**Quy tắc liên quan**  
BR01, BR02, BR03, BR10


## UC14 · Quản lý danh mục

**Mã Use Case**  
UC14

**Tên Use Case**  
Quản lý danh mục

**Tác nhân chính**  
Quản trị viên

**Tác nhân hỗ trợ**  
Không có

**Mục tiêu**  
Duy trì dữ liệu phục vụ vận hành.

**Tiền điều kiện**  
Đã đăng nhập quyền quản trị.

**Luồng cơ bản**  
1. Quản trị viên chọn nhóm danh mục và thêm mới.  
2. Hệ thống hiển thị biểu mẫu.  
3. Quản trị viên nhập thông tin và gửi.  
4. Hệ thống kiểm tra quyền và dữ liệu rồi lưu.  
5. Quản trị viên tra cứu lại đối tượng.

**Luồng thay thế**  
1a. Sửa thông tin.  
1a.1. Quản trị viên chọn đối tượng hiện có.  
1a.2. Tiếp tục bước 2.

**Luồng ngoại lệ**  
4b. Sai quyền hoặc trùng mã [ĐX].  
4b.1. Hệ thống báo lỗi và không ghi.  
4b.2. Kết thúc.

**Điểm mở rộng**  
Không có

**Hậu điều kiện**  
Đối tượng được lưu đúng danh mục, tra cứu lại được.

**Quy tắc liên quan**  
Không có BR riêng


## UC15 · Tạo ca theo tuần

**Mã Use Case**  
UC15

**Tên Use Case**  
Tạo ca theo tuần

**Tác nhân chính**  
Quản trị viên

**Tác nhân hỗ trợ**  
Không có

**Mục tiêu**  
Chia ca làm việc thành khung khám.

**Tiền điều kiện**  
QT đăng nhập, xác định tuần áp dụng.

**Luồng cơ bản**  
1. Quản trị viên nhập lịch tuần.  
2. Hệ thống kiểm tra khoảng giờ và hiển thị bản xem trước.  
3. Quản trị viên xác nhận tạo ca.  
4. Hệ thống lưu ca và sinh các khung 30 phút.

**Luồng thay thế**  
3a. Cần chỉnh giờ.  
3a.1. Quản trị viên quay về biểu mẫu.  
3a.2. Quay lại bước 1.

**Luồng ngoại lệ**  
2b. Kết thúc trước lúc bắt đầu hoặc dư phút [ĐX].  
2b.1. Hệ thống yêu cầu sửa và không sinh khung.  
2b.2. Kết thúc.

**Điểm mở rộng**  
Không có

**Hậu điều kiện**  
Có đủ khung trong ca. Chưa nhận đặt khi chưa phân công [ĐX].

**Quy tắc liên quan**  
BR01


## UC16 · Phân công ca

**Mã Use Case**  
UC16

**Tên Use Case**  
Phân công ca

**Tác nhân chính**  
Quản trị viên

**Tác nhân hỗ trợ**  
Không có

**Mục tiêu**  
Gắn bác sĩ và phòng còn rảnh với ca.

**Tiền điều kiện**  
QT đăng nhập, có ca và danh mục.

**Luồng cơ bản**  
1. Quản trị viên chọn ca và gán bác sĩ, phòng.  
2. Hệ thống kiểm tra chồng giờ của từng tài nguyên.  
3. Quản trị viên xác nhận phân công.  
4. Hệ thống kiểm tra lại và lưu.

**Luồng thay thế**  
2a. Hai ca liền kề [ĐX].  
2a.1. Hệ thống cho phép tiếp tục.  
2a.2. Tiếp tục bước 3.

**Luồng ngoại lệ**  
4b. Trùng bác sĩ hoặc phòng.  
4b.1. Hệ thống thông báo tài nguyên bị trùng, giữ phân công cũ.  
4b.2. Kết thúc.

**Điểm mở rộng**  
Không có

**Hậu điều kiện**  
Ca có phân công hợp lệ được tra cứu [ĐX].

**Quy tắc liên quan**  
BR01, BR09


## UC17 · Báo bận và xét duyệt

**Mã Use Case**  
UC17

**Tên Use Case**  
Báo bận và xét duyệt

**Tác nhân chính**  
Bác sĩ

**Tác nhân hỗ trợ**  
Quản trị viên

**Mục tiêu**  
Xin nghỉ một ca đã được phân công.

**Tiền điều kiện**  
BS đăng nhập, có ca của mình. QT có quyền duyệt.

**Luồng cơ bản**  
1. Bác sĩ chọn ca của mình và gửi báo bận.  
2. Hệ thống ghi nhận thời điểm và hiển thị lịch liên quan.  
3. Quản trị viên rà soát và duyệt yêu cầu.  
4. Hệ thống ghi quyết định một lần và kích hoạt UC18.

**Luồng thay thế**  
3a. Từ chối [ĐX].  
3a.1. Hệ thống giữ ca và lịch, không gọi UC18.  
3a.2. Kết thúc.

**Luồng ngoại lệ**  
4b. Sai quyền hoặc yêu cầu đã xử lý.  
4b.1. Hệ thống từ chối, không kích hoạt lần hai.  
4b.2. Kết thúc.

**Điểm mở rộng**  
Không có

**Hậu điều kiện**  
Chỉ yêu cầu được duyệt mới làm phát sinh xử lý lịch.

**Quy tắc liên quan**  
BR06, BR07


## UC18 · Xử lý lịch bị ảnh hưởng

**Mã Use Case**  
UC18

**Tên Use Case**  
Xử lý lịch bị ảnh hưởng

**Tác nhân chính**  
Lễ tân (nhánh gấp), bệnh nhân (người nhận)

**Tác nhân hỗ trợ**  
Dịch vụ email SMTP

**Mục tiêu**  
Thông báo và hỗ trợ người đã hẹn khi bác sĩ bận.

**Tiền điều kiện**  
UC17 đã được duyệt. Hệ thống tự khởi động.

**Luồng cơ bản**  
1. Hệ thống ngừng nhận thêm [ĐX] và lọc lịch còn hiệu lực.  
2. Hệ thống lấy một lịch chưa xét, tính thời gian báo trước.  
3. Hệ thống hủy nếu còn từ 24 giờ và gửi email mời đặt lại.  
4. Hệ thống ghi nhận việc xử lý, lặp bước 2 đến hết danh sách.

**Luồng thay thế**  
3a. Dưới 24 giờ.  
3a.1. Lễ tân gọi xin lỗi và thỏa thuận hẹn lại.  
3a.2. Tiếp tục bước 4.

**Luồng ngoại lệ**  
3b. Chưa liên lạc được hoặc gửi lỗi.  
3b.1. Hệ thống ghi nhận việc còn tồn [ĐX], không báo đã hẹn lại.  
3b.2. Tiếp tục bước 4.

**Điểm mở rộng**  
Không có

**Hậu điều kiện**  
Xử lý riêng từng lịch. Không tự hủy nhánh gấp khi chưa chốt. Không có lịch thì dừng sau bước 1.

**Quy tắc liên quan**  
BR06, BR07, BR10


## UC19 · Đánh giá sau khám

**Mã Use Case**  
UC19

**Tên Use Case**  
Đánh giá sau khám

**Tác nhân chính**  
Bệnh nhân

**Tác nhân hỗ trợ**  
Không có

**Mục tiêu**  
Gửi phản hồi cho đúng lần khám.

**Tiền điều kiện**  
BN đăng nhập, có lịch Hoàn thành của mình.

**Luồng cơ bản**  
1. Bệnh nhân mở lần khám.  
2. Bệnh nhân chọn số sao, nhập nhận xét nếu muốn và gửi.  
3. Hệ thống kiểm tra chủ sở hữu, trạng thái và đánh giá trước.  
4. Hệ thống lưu một đánh giá.

**Luồng thay thế**  
2a. Thay đổi số sao trước khi gửi.  
2a.1. Bệnh nhân chọn lại mức cuối cùng.  
2a.2. Quay lại bước 2.

**Luồng ngoại lệ**  
3b. Sai người, chưa hoàn thành hoặc đã gửi.  
3b.1. Hệ thống từ chối và không tạo bản ghi mới.  
3b.2. Kết thúc.

**Điểm mở rộng**  
Không có

**Hậu điều kiện**  
Lượt khám có đúng một đánh giá.

**Quy tắc liên quan**  
BR10
