# Ma trận truy vết hai chiều (RTM)

Chương 4 tr. 31–32 và Chương 5 tr. 32–35, 39. Tra theo [SRS](SRS.md), [UC](02-usecase/dac-ta-usecase.md), [AD](03-activity/README.md), [tiêu chí](acceptance.md) và [mô hình đề xuất](phu-luc/README.md). Mỗi dòng nối một UC với F gốc. AC là tiêu chí chấp nhận, không phải mã Test Case. Dấu — chỉ trường hợp không có BR riêng. Nhãn trong ngoặc chỉ phần được vẽ. Không có AD riêng cho mọi UC.

Mốc 632ac04 và các tệp cục bộ. Mẫu tĩnh chỉ thể hiện giao diện một phần, chưa có bằng chứng nghiệp vụ chạy được. GET /api/health kiểm tra kết nối, không đại diện cho F01–F19. Chưa có tài liệu API nghiệp vụ, schema hoặc mã ca thử để đối chiếu.

|F|Use Case|Activity|BR|AC|Lớp nghiệp vụ / SD|API hoặc bảng|Test Case|Triển khai|
|---|---|---|---|---|---|---|---|---|
|F01|UC01a|AD08|—|F01-1, F01-4|Tài khoản|Chưa có dữ liệu|Chưa có dữ liệu|Chưa có dữ liệu|
|F01|UC01b|AD09|—|F01-1, F01-3|Tài khoản|Chưa có dữ liệu|Chưa có dữ liệu|Chưa có dữ liệu|
|F01|UC01c|Không có|—|F01-2, F01-5|Tài khoản|Chưa có dữ liệu|Chưa có dữ liệu|Chưa có dữ liệu|
|F02|UC02|Không có|—|F02-1 đến F02-4|Hồ sơ|Chưa có dữ liệu|Chưa có dữ liệu|Chưa có dữ liệu|
|F03|UC03|AD01 (đầu vào)|BR01, BR03, BR09|F03-1 đến F03-4|Ca, Khung giờ|Chưa có dữ liệu|Chưa có dữ liệu|Chưa có dữ liệu|
|F04|UC04|AD01|BR01, BR02, BR03, BR10|F04-1 đến F04-10|Hồ sơ, Khung giờ, Lịch hẹn / SD01|Chưa có dữ liệu|Chưa có dữ liệu|Chưa có dữ liệu|
|F05|UC05a|AD02|BR01, BR02, BR03, BR04, BR10|F05-1, F05-3, F05-4, F05-6, F05-7|Lịch hẹn, Khung giờ|Chưa có dữ liệu|Chưa có dữ liệu|Chưa có dữ liệu|
|F05|UC05b|AD03|BR04, BR10|F05-2, F05-3, F05-5, F05-7|Lịch hẹn, Khung giờ|Chưa có dữ liệu|Chưa có dữ liệu|Chưa có dữ liệu|
|F06|UC06|Không có|BR10|F06-1 đến F06-4|Hồ sơ, Lịch hẹn, Kết quả|Chưa có dữ liệu|Chưa có dữ liệu|Chưa có dữ liệu|
|F07|UC07|AD04 (kích hoạt)|BR05, BR10|F07-1 đến F07-6|Lịch hẹn|Chưa có dữ liệu|Chưa có dữ liệu|Chưa có dữ liệu|
|F08|UC08|AD04|BR10|F08-1 đến F08-4|Lịch hẹn|Chưa có dữ liệu|Chưa có dữ liệu|Chưa có dữ liệu|
|F09|UC09|AD04|BR08, BR10|F09-1 đến F09-5|Hồ sơ, Lịch hẹn|Chưa có dữ liệu|Chưa có dữ liệu|Chưa có dữ liệu|
|F10|UC10|AD04 (sau khi có hẹn)|BR01, BR02, BR03, BR08, BR10|F10-1 đến F10-4|Hồ sơ, Khung giờ, Lịch hẹn|Chưa có dữ liệu|Chưa có dữ liệu|Chưa có dữ liệu|
|F11|UC11|AD05|BR09|F11-1 đến F11-4|Bác sĩ, Ca, Lịch hẹn|Chưa có dữ liệu|Chưa có dữ liệu|Chưa có dữ liệu|
|F12|UC12|AD05|BR10|F12-1 đến F12-4|Bác sĩ, Lịch hẹn, Kết quả|Chưa có dữ liệu|Chưa có dữ liệu|Chưa có dữ liệu|
|F13|UC13|AD05 (điểm gọi)|BR01, BR02, BR03, BR10|F13-1 đến F13-4|Kết quả, Lịch hẹn|Chưa có dữ liệu|Chưa có dữ liệu|Chưa có dữ liệu|
|F14|UC14|Không có|—|F14-1 đến F14-4|Bác sĩ, Phòng, Tài khoản|Chưa có dữ liệu|Chưa có dữ liệu|Mẫu tĩnh|
|F15|UC15|AD06|BR01|F15-1 đến F15-4|Ca, Khung giờ|Chưa có dữ liệu|Chưa có dữ liệu|Mẫu tĩnh|
|F16|UC16|AD06|BR01, BR09|F16-1 đến F16-6|Bác sĩ, Phòng, Ca|Chưa có dữ liệu|Chưa có dữ liệu|Mẫu tĩnh|
|F17|UC17|AD07|BR06, BR07|F17-1 đến F17-4|Ca, Báo bận / SD02|Chưa có dữ liệu|Chưa có dữ liệu|Mẫu tĩnh|
|F18|UC18|AD07|BR06, BR07, BR10|F18-1 đến F18-8|Báo bận, Lịch hẹn / SD02|Chưa có dữ liệu|Chưa có dữ liệu|Chưa có dữ liệu|
|F19|UC19|Không có|BR10|F19-1 đến F19-6|Lịch hẹn, Đánh giá|Chưa có dữ liệu|Chưa có dữ liệu|Mẫu tĩnh|

## Từ mô hình về yêu cầu

Tìm mã AC theo tiền tố F và cột AC ở trên. Ví dụ F05-7 tác động cả UC05a và UC05b. Khi BR04 thay đổi, lần theo hai dòng đó để sửa AD02, AD03 và các biên thời gian. Khi nhận schema và kết quả chạy, đối chiếu mã do TV2, TV4 và TV5 cung cấp với từng dòng trước khi cập nhật trạng thái.

|Điểm tra cứu|Use Case và yêu cầu|
|---|---|
|AD01|UC03 (F03), UC04 (F04)|
|AD02|UC05a (F05)|
|AD03|UC05b (F05)|
|AD04|UC07 (F07), UC08 (F08), UC09 (F09), UC10 (F10)|
|AD05|UC11 (F11), UC12 (F12), UC13 (F13)|
|AD06|UC15 (F15), UC16 (F16)|
|AD07|UC17 (F17), UC18 (F18)|
|AD08|UC01a (F01)|
|AD09|UC01b (F01)|
|BR01|UC03 (F03), UC04 (F04), UC05a (F05), UC10 (F10), UC13 (F13), UC15 (F15), UC16 (F16)|
|BR02|UC04 (F04), UC05a (F05), UC10 (F10), UC13 (F13)|
|BR03|UC03 (F03), UC04 (F04), UC05a (F05), UC10 (F10), UC13 (F13)|
|BR04|UC05a (F05), UC05b (F05)|
|BR05|UC07 (F07)|
|BR06|UC17 (F17), UC18 (F18)|
|BR07|UC17 (F17), UC18 (F18)|
|BR08|UC09 (F09), UC10 (F10)|
|BR09|UC03 (F03), UC11 (F11), UC16 (F16)|
|BR10|UC04 (F04), UC05a (F05), UC05b (F05), UC06 (F06), UC07 (F07), UC08 (F08), UC09 (F09), UC10 (F10), UC12 (F12), UC13 (F13), UC18 (F18), UC19 (F19)|
|Bác sĩ|UC11 (F11), UC12 (F12), UC14 (F14), UC16 (F16)|
|Báo bận|UC17 (F17), UC18 (F18)|
|Ca|UC03 (F03), UC11 (F11), UC15 (F15), UC16 (F16), UC17 (F17)|
|Hồ sơ|UC02 (F02), UC04 (F04), UC06 (F06), UC09 (F09), UC10 (F10)|
|Khung giờ|UC03 (F03), UC04 (F04), UC05a (F05), UC05b (F05), UC10 (F10), UC15 (F15)|
|Kết quả|UC06 (F06), UC12 (F12), UC13 (F13)|
|Lịch hẹn|UC04 (F04), UC05a (F05), UC05b (F05), UC06 (F06), UC07 (F07), UC08 (F08), UC09 (F09), UC10 (F10), UC11 (F11), UC12 (F12), UC13 (F13), UC18 (F18), UC19 (F19)|
|Phòng|UC14 (F14), UC16 (F16)|
|SD01|UC04 (F04)|
|SD02|UC17 (F17), UC18 (F18)|
|Tài khoản|UC01a (F01), UC01b (F01), UC01c (F01), UC14 (F14)|
|Đánh giá|UC19 (F19)|

## Ràng buộc xuyên suốt


|NFR|Phạm vi xác minh|Minh chứng thực thi|
|---|---|---|
|NFR01|F01 và các thao tác truy cập dữ liệu theo vai trò, đặc biệt F02, F06, F11, F12|Chưa có dữ liệu|
|NFR02|Các trang demo F01–F19, ghi điều kiện đo theo SRS|Chưa có dữ liệu|
|NFR03|Các giao diện tiếng Việt của bốn vai trò|Chưa có dữ liệu|
|NFR04|UC04, UC05a, UC10 và UC13 [ĐX] khi tạo lịch, xem F04-3 và F04-10|Chưa có dữ liệu|
