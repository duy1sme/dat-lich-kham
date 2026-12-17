# Đối chiếu trước và sau chỉnh sửa · Nhóm 3

Mốc 632ac04, nhánh ba/tai-lieu và tài liệu cục bộ chưa commit. Trang tính từ trang đầu PDF. P0 ảnh hưởng nghiệp vụ hoặc bảo vệ, P1 thiếu nội dung quan trọng, P2 trình bày. Yêu cầu bảo vệ và phạm vi của nhóm được ưu tiên khi áp dụng ví dụ bài giảng.

|STT|Nội dung|Chương và trang PDF / nguồn khác|Yêu cầu|Hiện trạng ban đầu|Vấn đề|Phương án sửa|File chịu ảnh hưởng|Ưu tiên|Trạng thái sau chỉnh sửa|
|---|---|---|---|---|---|---|---|---|---|
|1|SRS|4 tr.20–28|Ba phần, rõ, nhất quán, kiểm chứng được|Có F, BR, NFR và trạng thái|Bố cục phẳng, thiếu đầu vào và lỗi theo F|Lập phiếu cho 19 F, giữ dữ kiện gốc|SRS.md, Word|P1|Đã chuẩn hóa 19 phiếu|
|2|Ưu tiên|4 tr.35|Phân loại MoSCoW|Có phạm vi|Chưa tách mức ưu tiên|Gắn [ĐX], giữ nguyên 19 F|SRS.md|P1|Đã gắn [ĐX], chờ nhóm duyệt|
|3|Biên hệ thống|5 tr.20–23,39|Mục tiêu ngoài, quan hệ có lý do|5 hình, tổng quan chọn lọc|Vai trò đăng nhập chưa đủ trên tổng quan|Đồng bộ quyền, SMTP và nhãn hành động|02-usecase/so-do|P0|Đã sửa 5 hình, nhóm chi tiết đủ 22 UC|
|4|Đặc tả|5 tr.21,39|Bảng 5.1, tối thiểu ba|22 trường hợp ngắn|Thiếu điểm mở rộng, tham chiếu bước|Chuẩn hóa cả 22|02-usecase, Word|P1|Đã kiểm tra 22 bảng, 12 trường mỗi bảng|
|5|Tiếp nhận và khám|Bảo vệ mục 3, bổ sung UML 2.5.1 ch.15|Phân biệt trách nhiệm và nhánh|9 sơ đồ có nhãn vai trò|Thiếu làn, thao tác khám chưa rõ|Tách làn, nối AD04 với AD05 bằng trạng thái|03-activity|P0|Đã sửa 9 hình, có khám và hoàn tất|
|6|Báo bận|Bảo vệ mục 3, BTL và phân công|Duyệt rồi xét từng lịch|Có ngưỡng 24 giờ|Cần thấy rõ điều kiện dừng|Gộp hai nhánh, giảm tập lịch chưa xét|AD07, UC18|P0|Đã sửa AD07, còn chờ mốc duyệt muộn|
|7|Lớp và tuần tự|5 tr.24–27,39|Lớp, bội số, hai tương tác|Chưa có|Thiếu phân tích bổ trợ|Bổ sung phụ lục đề xuất, tách khỏi ERD|phu-luc, Word|P1|Đã thêm CD01, SD01, SD02 [ĐX]|
|8|Truy vết|4 tr.31–32, 5 tr.32–35,39|Theo hai chiều|Có bảng F|Chưa nối đến lớp, SD, TC|Ma trận từng UC và chỉ mục ngược|RTM.md, Word|P1|Đã nối 22 dòng, thiếu dữ liệu tích hợp|
|9|Nghiệm thu|7 tr.18–21,44|Phân lớp, biên và mức kiểm thử|Có ca đúng và dưới ngưỡng|Chưa đủ bộ ba biên|Tách điều kiện, kỳ vọng và kết quả chạy|acceptance.md|P1|Đã thiết kế biên, chưa chạy|
|10|Báo cáo|9 tr.35, mẫu thvp|Thống nhất hình, bảng và chương|Có Word, 5 giao diện|Thiếu phụ lục và cấu trúc mới|Đồng bộ chương, trường tự động, xuất PDF|bao-cao|P2|Đã kiểm tra 86 trang|
|11|Bảo vệ|9 tr.35 và sáu mục bảo vệ|Đủ nội dung, phân vai, demo thực|13 slide cũ|Thiếu trang riêng tổng quan và demo|Bố trí lại, ghi chú và ôn tập|thuyet-trinh|P0|Đã sửa 13 slide và lời thoại, chờ minh chứng|
|12|CSDL và API|6 tr.43, bảo vệ mục 4|Đối chiếu thiết kế nhóm|Có kiểm tra kết nối|Chưa có schema, ERD, API nghiệp vụ|Ghi rõ thiếu bằng chứng, chờ TV2|RTM, slide 9|P0|Chờ TV2 và TV5|
|13|Kiểm thử thực tế|7 tr.44, 9 tr.35|Bộ test và kết quả|Mới có tiêu chí BA|Thiếu báo cáo chạy|Chờ TV4, TV5|slide 10|P0|Chờ TV4 và TV5|
|14|Demo thực tế|9 tr.35, bảo vệ mục 6|Demo chức năng Must|Có trang trạng thái và HTML tĩnh|Chưa có luồng tích hợp|Tách kịch bản khỏi hiện trạng, chờ TV3|slide 11–12|P0|Chờ TV3 tích hợp với TV2|
