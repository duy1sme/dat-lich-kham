# Đối chiếu yêu cầu và bàn giao TV1

BTL là tài liệu “Quản lí đặt lịch khám bệnh”. TQ là “Tổng quan đề tài”. PC là “Phân công công việc nhóm 5 người”. Cả ba tài liệu đề ngày 11/12/2026. Cột trang ghi số trang PDF. Mỗi hàng dẫn tới đặc tả UC cùng số (F01 có UC01a–c, F05 có UC05a–b) và tiêu chí cùng mã trong acceptance.md. [ĐX] là đề xuất chưa duyệt.

|Mã|Nguồn, trang|Điểm đã rà soát hoặc cần xác nhận|Màn hình hoặc sự kiện|
|---|---|---|---|
|F01|BTL 2–3|Phân biệt đăng ký, đăng nhập và quên mật khẩu. Kênh khôi phục email là [ĐX]. Cấp tài khoản nhân viên do QT là [ĐX].|Tài khoản dùng chung|
|F02|BTL 2|Chỉ sửa hồ sơ cá nhân. Định dạng điện thoại chưa chốt.|Hồ sơ BN|
|F03|BTL 1–2|Bổ sung thông tin chuyên khoa và trạng thái hết chỗ.|Tra cứu BN, LT|
|F04|BTL 2–3|Tách lỗi quá hạn, trùng giờ cùng người và tranh chỗ khác người.|Đặt lịch BN, LT|
|F05|BTL 3, PC 4|Giới hạn 2 giờ ghi cho BN. Quyền LT sát giờ chưa chốt.|Đổi hoặc hủy|
|F06|BTL 2–3|Lịch của người khác bị chặn theo quyền sở hữu.|Lịch sử BN|
|F07|TQ 1, PC 4|Thư xác nhận sau F08 khác với nhắc vào ngày hôm trước.|Tác vụ nền|
|F08|TQ 1|Lễ tân xác nhận sau đặt. Đặt xong chưa phải Đã xác nhận.|Hàng chờ LT|
|F09|BTL 3|Kiểm tra trạng thái Vắng mặt cuối ngày. Phạm vi đánh số chưa chốt.|Tiếp nhận LT|
|F10|BTL 2–3|Không chiếm giờ đã đặt. Qua F08 trước khi cấp số là [ĐX].|Khách trực tiếp|
|F11|BTL 2–3|Giới hạn danh sách theo bác sĩ phụ trách.|Lịch BS|
|F12|BTL 2–3|Chỉ hoàn thành khi có kết quả lưu thành công [ĐX].|Lượt khám BS|
|F13|BTL 2|Tạo lịch tái khám độc lập là [ĐX].|Tái khám BS|
|F14|BTL 2, PC 2|Một mẫu chung cho bốn danh mục. TV3 cần thay trường theo loại.|Quản trị|
|F15|BTL 3|Độ dài khung là 30 phút. Từ chối ca dư phút là [ĐX].|Tạo ca|
|F16|BTL 3|Kiểm tra riêng xung đột phòng và xung đột bác sĩ.|Phân công|
|F17|BTL 2, TQ 1|BS gửi, QT duyệt. Không tự xử lý ngay khi gửi.|Báo bận và duyệt|
|F18|BTL 3, TQ 1|Mốc 24 giờ thuộc nhánh email. Chưa rõ thời điểm hủy lịch gấp.|Danh sách gọi LT|
|F19|PC 4, BTL 2|Mỗi lịch hoàn thành chỉ đánh giá một lần. Thang 1–5 là [ĐX].|Đánh giá BN|

## Thay đổi so với bản đầu
- Bổ sung các ca biên tách riêng, hình phác thảo theo vai trò, bảng rà soát, kiểm tra độ rộng, slide có lời thoại và câu hỏi phản biện.
- Cải thiện bố cục trên màn hình hẹp, bổ sung nhãn thông báo và chỉ dẫn bàn giao cho TV3. Đường dẫn HTML không phụ thuộc máy tác giả.
- Phần quản trị và đánh giá nằm ở frontend. Mẫu còn lại nằm ở docs/wireframe để TV3 tham khảo.

## Những phần phụ thuộc bản tích hợp
- TV2 cung cấp docs/api.md và database/schema.sql để đối chiếu dữ liệu. Chưa xác minh cách máy chủ ngăn đặt trùng.
- TV3 cung cấp bản chạy thử cùng tài khoản đúng vai trò. TV1 thay hình minh họa bằng ảnh chụp bốn vai trò và kiểm tra thật trên trình duyệt.
- TV4 và TV5 cung cấp tests/test-design.xlsx và tests/test-report.xlsx để đối chiếu kết quả. Chưa có kết luận đạt hay lỗi.
- Đã có bản làm việc `Desktop/cnpm/dat-lich-kham` trên `ba/tai-lieu`. Mốc đối chiếu mã nguồn là `632ac04`. Chờ nhóm duyệt và tích hợp theo PC tr. 1.

## Câu hỏi phản biện cho Nam
1. **Tại sao danh sách giờ trống chưa đủ để chống trùng?** Trong lúc một người chọn, người khác có thể vừa đặt. Máy chủ cần kiểm tra và giữ chỗ trong cùng thao tác lưu. Tiêu chí là chỉ một lịch được tạo.
2. **Hai bác sĩ cùng rảnh thì một người đặt cả hai được không?** Không. Ngoài ràng buộc của từng bác sĩ, hệ thống còn kiểm tra thời gian của chính bệnh nhân.
3. **Đổi lịch thất bại thì sao?** Đề xuất chỉ trả chỗ cũ sau khi giữ được chỗ mới. Nếu chỗ mới hết, bệnh nhân vẫn còn lịch cũ.
4. **Tại sao có cả hai mốc 2 giờ và 24 giờ?** Hai giờ áp dụng khi bệnh nhân chủ động đổi hoặc hủy. Hai mươi bốn giờ dùng để chọn cách liên hệ khi bác sĩ báo bận. Đúng mốc thuộc nhánh cho phép đổi hoặc hủy và nhánh gửi email tương ứng.
5. **Có phải cứ chưa check-in là vắng mặt?** Chỉ xét cuối ngày khám với lịch đang chờ hoặc đã xác nhận. Không chuyển lịch đã hủy hay đã hoàn thành sang vắng mặt.


## Hiện trạng bàn giao

| Nhóm | Có trong bản làm việc | Còn phụ thuộc |
|---|---|---|
| BA | Phân tích F01–F19, 22 đặc tả, 5 sơ đồ Use Case, 9 sơ đồ Activity, tiêu chí nghiệm thu và báo cáo Word tích hợp. | Chốt các mục [ĐX] và rà soát với nhóm. |
| Giao diện | Trang kiểm tra trạng thái, wireframe và bản HTML/CSS tĩnh của quản trị và đánh giá. | TV3 gắn API và kiểm tra bốn vai trò trên bản tích hợp. |
| Backend | Khung Spring Boot, `/api/health`, cấu hình bảo mật tạm, MySQL và SMTP. | Chưa có API F01–F19, schema, seed hoặc xác minh SMTP. |
| Kiểm thử | Tiêu chí mong đợi (phần BA). | Chưa có `tests/test-design.xlsx`, `tests/test-report.xlsx` hoặc kết quả chạy nghiệp vụ. |
| Báo cáo | Bản Word mới tổng hợp phần BA từ ba PDF, gói BA và mã nguồn hiện có. | Trình bày theo mẫu A50403 của Trường Đại học Thăng Long. Phần triển khai và kiểm thử do các thành viên phụ trách bổ sung. |
