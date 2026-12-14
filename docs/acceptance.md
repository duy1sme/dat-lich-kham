# Tiêu chí chấp nhận F01–F19

BN = bệnh nhân · LT = lễ tân · BS = bác sĩ · QT = quản trị viên · HT = hệ thống. [ĐX] là phương án đề xuất, cần nhóm duyệt. Đây là kết quả mong đợi, chưa chạy kiểm thử. Mỗi tình huống dùng dữ liệu độc lập.

## F01 · Tài khoản

Điều kiện chung — Bốn vai trò đăng nhập và khôi phục. Tự đăng ký dành cho BN [ĐX].

| Mã | Khi | Kết quả mong đợi |
|---|---|---|
| F01-1 | Chọn đăng ký, nhập thông tin và gửi → đăng nhập bằng thông tin vừa tạo → mở trang theo vai trò | Đăng nhập thành công thì chỉ thấy chức năng được cấp quyền |
| F01-2 | Người dùng chọn Quên mật khẩu và xác minh quyền sở hữu theo kênh đã chốt | Đặt lại thành công và đăng nhập được. Kênh email là phương án [ĐX] |
| F01-3 | Sai thông tin đăng nhập | từ chối tạo phiên |
| F01-4 | Email đã đăng ký | không tạo tài khoản thứ hai [ĐX] |
| F01-5 | Không xác minh được quyền sở hữu [ĐX] | Không thay đổi mật khẩu hoặc tạo phiên đăng nhập |

## F02 · Hồ sơ cá nhân

Điều kiện chung — BN. Đã đăng nhập.

| Mã | Khi | Kết quả mong đợi |
|---|---|---|
| F02-1 | Mở hồ sơ → chỉnh thông tin liên hệ → lưu và tải lại | Thông tin mới được lưu cho đúng người |
| F02-2 | Bỏ chỉnh sửa | giữ bản cũ |
| F02-3 | Số điện thoại sai định dạng | giữ dữ liệu cũ [ĐX] |
| F02-4 | Sửa hồ sơ người khác | từ chối |

## F03 · Tra cứu lịch

Điều kiện chung — BN, LT. Có danh mục chuyên khoa.

| Mã | Khi | Kết quả mong đợi |
|---|---|---|
| F03-1 | Xem mô tả và triệu chứng thường gặp → chọn khoa, bác sĩ và ngày → xem giờ trống | Kết quả chỉ gồm giờ còn nhận của đúng bác sĩ và ngày |
| F03-2 | Đổi ngày | tải lại danh sách |
| F03-3 | Không còn chỗ | báo hết chỗ và cho chọn ngày khác |
| F03-4 | Khung đã có người đặt | không cho chọn |

## F04 · Đặt lịch

Điều kiện chung — BN, LT. Đã xác định bệnh nhân và giờ muốn đặt.

| Mã | Khi | Kết quả mong đợi |
|---|---|---|
| F04-1 | Chọn giờ → nhập lý do khám → kiểm tra lại → gửi → hệ thống kiểm tra thời gian và trùng lịch khi lưu | Tạo đúng một lịch Chờ xác nhận và giữ chỗ |
| F04-2 | Lễ tân đặt hộ | chọn đúng hồ sơ trước khi gửi |
| F04-3 | Hai người cùng đặt một chỗ | chỉ một lịch thành công, người còn lại chọn lại |
| F04-4 | Giờ đã qua, quá 30 ngày hoặc bệnh nhân trùng giờ ở bác sĩ khác | không tạo lịch |

## F05 · Đổi hoặc hủy lịch

Điều kiện chung — BN, LT. Có lịch còn hiệu lực trước khi check-in [ĐX].

| Mã | Khi | Kết quả mong đợi |
|---|---|---|
| F05-1 | Chọn lịch → chọn đổi → chọn giờ mới hợp lệ → xác nhận → thay giờ và trả chỗ cũ | Đúng 2 giờ trước khám, BN được đổi sang giờ hợp lệ hoặc hủy |
| F05-2 | Chọn hủy → xác nhận | chuyển Đã hủy và trả chỗ |
| F05-3 | BN còn 1 giờ 59 phút | từ chối đổi và hủy, giữ lịch cũ |
| F05-4 | Giờ mới bị chiếm | không mất chỗ cũ |

## F06 · Xem lịch và kết quả

Điều kiện chung — BN. Đã đăng nhập.

| Mã | Khi | Kết quả mong đợi |
|---|---|---|
| F06-1 | Mở lịch của tôi → lọc lịch sử → mở lần khám đã hoàn thành → đọc kết quả và lời dặn | Hiển thị đúng lịch và kết quả của chủ hồ sơ |
| F06-2 | Chưa có lịch | hiển thị danh sách trống |
| F06-3 | Mở lịch người khác | chặn cả nội dung chi tiết |
| F06-4 | Chưa có kết quả | báo chưa có, không hiển thị kết quả lần khác |

## F07 · Email lịch khám

Điều kiện chung — HT. Có lịch vừa được xác nhận.

| Mã | Khi | Kết quả mong đợi |
|---|---|---|
| F07-1 | Nhận sự kiện xác nhận → lấy email bệnh nhân → gửi thông tin lịch → ghi nhận lần gửi | Thư đúng người, đúng ngày giờ và bác sĩ |
| F07-2 | Vào ngày liền trước ngày khám | gửi một thư nhắc cho lịch còn hiệu lực |
| F07-3 | Tác vụ chạy lại | không gửi trùng cùng loại thư cho cùng phiên bản lịch |
| F07-4 | Gửi thất bại | ghi nhận lỗi, không báo đã gửi [ĐX] |

## F08 · Xác nhận lịch

Điều kiện chung — LT. Có lịch Chờ xác nhận.

| Mã | Khi | Kết quả mong đợi |
|---|---|---|
| F08-1 | Mở hàng chờ → đối chiếu hồ sơ và khung giờ → xác nhận → kích hoạt F07 | Lịch chuyển Đã xác nhận đúng một lần |
| F08-2 | Bệnh nhân vừa đổi giờ trong khi lễ tân đang mở lịch | Yêu cầu tải lại và đối chiếu giờ mới trước khi xác nhận [ĐX] |
| F08-3 | Lịch đã hủy | không xác nhận hoặc gửi thư |
| F08-4 | Bấm xác nhận hai lần | không tạo thêm sự kiện gửi |

## F09 · Check-in và cấp số

Điều kiện chung — LT. Bệnh nhân có lịch đã xác nhận và đến phòng khám.

| Mã | Khi | Kết quả mong đợi |
|---|---|---|
| F09-1 | Tìm lịch → đối chiếu người đến → check-in → thông báo số thứ tự | Lịch Đã check-in có một số và xuất hiện ở danh sách khám |
| F09-2 | Khách chưa có hẹn | chuyển F10 |
| F09-3 | Check-in lần hai | không cấp số thứ hai |
| F09-4 | Lịch đã hủy | từ chối cấp số |

## F10 · Khách không hẹn

Điều kiện chung — LT. Khách đến trực tiếp.

| Mã | Khi | Kết quả mong đợi |
|---|---|---|
| F10-1 | Tìm hồ sơ → tra chỗ trống → xếp vào giờ còn nhận → tiếp nhận và cấp số theo F08–F09 [ĐX] | Khách có chỗ hợp lệ, không chiếm suất của người đã hẹn |
| F10-2 | Khách có hẹn đến đúng giờ | ưu tiên khách có hẹn |
| F10-3 | Hết chỗ | báo hết chỗ, không ghi đè lịch đã đặt |
| F10-4 | Chỗ vừa bị lấy | yêu cầu chọn lại |

## F11 · Lịch bác sĩ

Điều kiện chung — BS. Đã đăng nhập tài khoản bác sĩ.

| Mã | Khi | Kết quả mong đợi |
|---|---|---|
| F11-1 | Chọn ngày → xem ca, phòng → mở danh sách bệnh nhân theo ca | Danh sách khớp bác sĩ, ngày và ca đã chọn |
| F11-2 | Ngày nghỉ | hiển thị không có ca |
| F11-3 | Truy cập danh sách của bác sĩ khác | từ chối |
| F11-4 | Đổi ngày | không giữ bệnh nhân từ ngày trước |

## F12 · Ghi kết quả khám

Điều kiện chung — BS. Có bệnh nhân Đã check-in thuộc ca của mình.

| Mã | Khi | Kết quả mong đợi |
|---|---|---|
| F12-1 | Chọn lượt → thực hiện khám → nhập chẩn đoán, kết quả, lời dặn → lưu hoàn tất | Lịch Hoàn thành và bệnh nhân xem được kết quả qua F06 |
| F12-2 | Cần tái khám | mở F13 |
| F12-3 | Sai bác sĩ phụ trách | không ghi kết quả |
| F12-4 | Lưu thất bại | không chuyển Hoàn thành |

## F13 · Hẹn tái khám

Điều kiện chung — BS. Có lượt khám cần theo dõi.

| Mã | Khi | Kết quả mong đợi |
|---|---|---|
| F13-1 | Chọn tái khám → chọn giờ còn trống → xác nhận liên kết với lần khám trước [ĐX] | Có lịch tái khám riêng cho đúng bệnh nhân [ĐX] |
| F13-2 | Không cần tái khám | kết thúc và giữ kết quả cũ |
| F13-3 | Giờ tái khám trùng lịch BN | yêu cầu chọn lại [ĐX] |
| F13-4 | Lưu hẹn lỗi | giữ nguyên kết quả đã ghi |

## F14 · Quản lý danh mục

Điều kiện chung — QT. Đăng nhập quản trị.

| Mã | Khi | Kết quả mong đợi |
|---|---|---|
| F14-1 | Chọn chuyên khoa, phòng, bác sĩ hoặc tài khoản → nhập thông tin → lưu → tìm lại | Thêm và sửa được ở từng nhóm trong bốn danh mục |
| F14-2 | Sửa thông tin đối tượng đã có | lưu thay đổi |
| F14-3 | Trùng mã trong cùng danh mục | báo lỗi [ĐX] |
| F14-4 | Tài khoản ngoài vai trò quản trị | chặn ghi |

## F15 · Tạo ca theo tuần

Điều kiện chung — QT. Có mẫu tuần và khoảng áp dụng.

| Mã | Khi | Kết quả mong đợi |
|---|---|---|
| F15-1 | Chọn thứ, ngày áp dụng và giờ → xem trước → lưu ca → sinh khung 30 phút | Số khung bằng số phút hợp lệ chia 30 cho mỗi ca |
| F15-2 | Ca 08h00–10h00 | sinh 4 giờ bắt đầu 08h00, 08h30, 09h00, 09h30 |
| F15-3 | Giờ kết thúc trước giờ bắt đầu | từ chối |
| F15-4 | Ca dư 15 phút | yêu cầu chỉnh thành bội số 30 phút [ĐX] |

## F16 · Phân công ca

Điều kiện chung — QT. Có ca, bác sĩ và phòng.

| Mã | Khi | Kết quả mong đợi |
|---|---|---|
| F16-1 | Chọn ca → gán bác sĩ và phòng → kiểm tra giao giờ → lưu phân công | Ca hợp lệ gắn đúng bác sĩ và phòng, sẵn sàng tra cứu |
| F16-2 | Ca trước kết thúc đúng lúc ca sau bắt đầu | cho phép [ĐX] |
| F16-3 | Cùng bác sĩ khác phòng nhưng chồng giờ | chặn |
| F16-4 | Cùng phòng khác bác sĩ nhưng chồng giờ | chặn |

## F17 · Báo bận và duyệt

Điều kiện chung — BS, QT. Bác sĩ đã được phân ca.

| Mã | Khi | Kết quả mong đợi |
|---|---|---|
| F17-1 | BS chọn ca của mình → gửi yêu cầu → QT xem lịch ảnh hưởng → duyệt → kích hoạt F18 | Chỉ quyết định duyệt hợp lệ mới dẫn đến xử lý lịch bị ảnh hưởng |
| F17-2 | QT từ chối | giữ nguyên ca và lịch [ĐX] |
| F17-3 | BS tự duyệt | từ chối |
| F17-4 | Duyệt lại yêu cầu đã xử lý | không kích hoạt F18 lần hai [ĐX] |

## F18 · Xử lý lịch bị ảnh hưởng

Điều kiện chung — HT, LT. Yêu cầu báo bận đã duyệt.

| Mã | Khi | Kết quả mong đợi |
|---|---|---|
| F18-1 | Chặn nhận thêm ở ca bận [ĐX] → xét từng lịch → nếu báo trước từ 24 giờ thì hủy và gửi email mời đặt lại | Đúng 24 giờ thuộc nhánh hủy và email, dưới 24 giờ thuộc nhánh gọi điện |
| F18-2 | Báo trước 23 giờ 59 phút | đưa vào danh sách lễ tân gọi xin lỗi và hẹn khác |
| F18-3 | Gọi không được | giữ việc cần liên hệ, không ghi đã hẹn lại [ĐX] |
| F18-4 | Lịch ngoài ca bận | không hủy và không thông báo |

## F19 · Đánh giá sau khám

Điều kiện chung — BN. Có lịch Hoàn thành của chính mình.

| Mã | Khi | Kết quả mong đợi |
|---|---|---|
| F19-1 | Mở lần khám → chọn số sao → nhập nhận xét → gửi | Mỗi lần khám hợp lệ chỉ có một đánh giá |
| F19-2 | Chọn lại số sao trước khi gửi | lấy lựa chọn cuối |
| F19-3 | Lịch chưa hoàn thành hoặc thuộc người khác | chặn |
| F19-4 | Gửi lần hai cùng lịch | không lưu bản thứ hai |

## Kiểm tra bổ sung
- F04-5 [ĐX] — Đúng 30 ngày kể từ lúc gửi và còn chỗ thì cho đặt. Thêm 1 phút thì từ chối. Dùng đồng hồ kiểm thử cố định.
- F05-5 — BN hủy khi còn đúng 120 phút thì lịch chuyển Đã hủy. Còn 119 phút thì trạng thái và chỗ được giữ nguyên.
- F07-5 — Lịch ngày 15 đã xác nhận từ ngày 12, tác vụ ngày 14 gửi đúng một thư nhắc dù chạy hai lần. Lịch đã hủy trước đó không nhận thư nhắc.
- F09-5 — Cuối ngày, hai lịch chưa đến ở trạng thái Chờ xác nhận và Đã xác nhận chuyển Vắng mặt. Lịch Đã hủy, Đã check-in và Hoàn thành giữ nguyên.
- F16-5 — Đã có ca 08h00–10h00. Ca 09h30–11h00 trùng phòng hoặc bác sĩ đều bị chặn. Đổi cả hai sang tài nguyên rảnh thì lưu được.
- F18-5 [ĐX] — Báo lúc 09h00 hôm trước. Trong cùng ca, lịch 08h30 hôm sau cần gọi, lịch 09h00 nhận email và bị hủy. Chỉ xử lý sau duyệt.
- F19-5 [ĐX] — Chọn 1 hoặc 5 sao và bỏ trống nhận xét vẫn gửi được. Chưa chọn sao thì yêu cầu chọn.
- NFR — Đo thời gian từng trang khi demo, từ 3 giây trở lên là không đạt. Kiểm tra ở chiều rộng 360 px [ĐX], không mất nút thao tác. Thử truy cập trực tiếp bằng vai trò sai, hệ thống phải từ chối.

## Tiêu chí bổ sung độc lập

|Mã|Điều kiện và thao tác|Kết quả mong đợi|
|---|---|---|
|F04-6|Lúc 10h01 chọn 10h00 cùng ngày|Từ chối, không tạo lịch.|
|F04-7|Đã có lịch 09h00 với BS A, đặt 09h00 cùng ngày với BS B|Từ chối, chỉ còn lịch với A.|
|F04-8|Đặt cùng giờ với hai bệnh nhân khác nhau và hai bác sĩ khác nhau tại hai phòng còn trống|Hai yêu cầu độc lập đều hợp lệ.|
|F05-6|Đổi lịch 10h00 lúc 08h00 sang chỗ còn trống|Đổi thành công. Thử lại trên dữ liệu ban đầu lúc 08h01 thì bị từ chối.|
|F07-6|Lịch còn chờ, đến ngày gửi thư nhắc|[ĐX] Chưa gửi xác nhận hoặc nhắc khi chưa được duyệt.|
|F16-6|Giữ bác sĩ, đổi phòng nhưng chồng 30 phút với ca cũ|Báo trùng bác sĩ và giữ phân công cũ.|
|F18-6|Tách hai tình huống báo trước 1.440 và 1.439 phút, duyệt ngay|Lần đầu hủy và gửi thư mời đặt lại. Lần sau chuyển LT gọi.|
|F19-6|Gửi hai đánh giá liên tiếp cho một lịch hoàn thành của chính mình|Chỉ có một bản ghi. Lần hai nhận thông báo đã đánh giá.|


## Phân lớp và giá trị biên
Thiết kế hộp đen theo Chương 7, tr. 18–21. Cố định đồng hồ, tạo lại dữ liệu gốc mỗi lần và chỉ thay một điều kiện. Dùng giờ Việt Nam, tính khoảng thời gian thực từ lúc gửi yêu cầu [ĐX]. Với F18 cho duyệt ngay để tách riêng rủi ro duyệt muộn. Thời gian nhắc ở F07 theo ngày lịch, khác với khoảng 24 giờ ở F18.

| Mã | Lớp tương đương và dữ liệu biên | Kỳ vọng theo thứ tự |
|---|---|---|
| F04-9 | Giờ đã qua, trong hạn, quá hạn. Đặt cùng giờ sau 29, 30, 31 ngày trên khung còn trống. | Cho đặt, cho đặt, từ chối. Thử riêng giờ quá khứ theo F04-6. |
| F05-7 | BN trước ngưỡng và đủ hạn. Khám 10h00, gửi lúc 08h01, 08h00, 07h59. Thử lại bộ ba cho từng thao tác đổi và hủy. | Còn 1 giờ 59 phút giữ nguyên. Đúng 2 giờ và 2 giờ 01 phút cho đổi sang giờ hợp lệ hoặc hủy. |
| F18-7 | Hai lớp dưới và từ 24 giờ. Lần lượt báo trước 23 giờ 59 phút, 24 giờ, 24 giờ 01 phút. | LT gọi xin lỗi và hẹn lại ở mốc đầu. Hai mốc sau hủy lịch, gửi email mời đặt lại. |
| F04-10 | Hai hồ sơ cùng tranh một khung đang rảnh. Gửi đồng thời rồi tải lại cả hai phiên. | Một thành công, một báo hết chỗ. Chỉ có một lịch mới kể cả khi tải lại. |
| F18-8 | Một ca có nhiều lịch, một ca không có lịch, một lịch ngoài ca. | Duyệt xong chỉ xét mỗi lịch bị ảnh hưởng một lần. Danh sách rỗng thì kết thúc. |

## Các mức kiểm thử
- Đơn vị — Kiểm tra riêng cách tính thời hạn, giao khoảng ca và phân loại từng lịch báo bận.
- Tích hợp — Kiểm tra thao tác giữ chỗ trên MySQL và kết quả gửi SMTP khi đã có bản tích hợp.
- Hệ thống — Đi qua bốn vai trò từ tạo ca, đặt đến tiếp nhận, khám và xem kết quả. Thử cả hai phiên cùng đặt.
- Chấp nhận — Đại diện nghiệp vụ so sánh kết quả quan sát với tiêu chí từng F và xác nhận những mục [ĐX]. Đây là thiết kế của BA. TV4 và TV5 cung cấp mã ca, môi trường và kết quả chạy thực tế.

## Theo dõi thực thi

Các dòng trên là tiêu chí chấp nhận, chưa phải kết quả kiểm thử. Dùng mã F để ghép với đặc tả trong [danh sách Use Case](02-usecase/dac-ta-usecase.md). Cần xác nhận riêng các ca biên sau khi có API và dữ liệu mẫu.

| Ca biên | Kết quả mong đợi |
|---|---|
| F04 · Đúng 30 ngày so với quá 30 ngày | Chấp nhận đúng mốc nếu các điều kiện khác đều đạt, từ chối quá mốc. Cách quy đổi lịch và múi giờ là quyết định cần chốt. |
| F05 · 120 và 119 phút | Cho phép bệnh nhân ở 120 phút nếu đủ điều kiện khác, từ chối 119 phút cho cả đổi và hủy. |
| F18 · 24 giờ và 23 giờ 59 phút | Đúng 24 giờ thuộc nhánh hủy và email, dưới 24 giờ thuộc nhánh lễ tân gọi. |
| F09 · Chốt cuối ngày | Lịch Chờ xác nhận hoặc Đã xác nhận chưa check-in thành Vắng mặt. Lịch Đã hủy, Đã check-in và Hoàn thành giữ nguyên. |
