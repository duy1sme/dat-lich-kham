# Nhật ký hoàn thiện báo cáo BA của Nhóm 3

Ngày đối chiếu 17/12/2026 · Học phần Công nghệ phần mềm CSE1531

## Phiên bản và phạm vi

- Mốc nguồn là [commit 4a2b3293805ca51903b5c038a9b3d5296d8519d9](https://github.com/duy1sme/dat-lich-kham/tree/4a2b3293805ca51903b5c038a9b3d5296d8519d9). Đã kiểm tra lại đầu nhánh `main` trên GitHub sau khi xuất PDF. Nhánh làm tài liệu là `ba/bao-cao-final`.
- Đã rà soát 266 tệp được Git theo dõi, gồm mã nguồn, cấu hình, lược đồ, tài liệu, hình và kịch bản. Các căn cứ chính là [đặc tả](../../SRS.md), [phân tích](../../01-phan-tich.md), [tiêu chí](../../acceptance.md), [RTM](../../RTM.md), [API](../../api.md), [ERD](../../erd.md) và [lược đồ SQL](../../../database/schema.sql).
- Không tìm thấy tệp mang tên `A50403_LeHaiNam_BaoCaoBA_v3.docx`. Bản đối chiếu hiện có là [báo cáo Word trong Git](../Bao-cao-BA-Le-Hai-Nam-A50403.docx) và [bản PDF đi kèm](../Bao-cao-BA-Le-Hai-Nam-A50403.pdf). Giữ nguyên cả hai. Không thể kết luận đã bảo toàn nội dung riêng của một bản v3 chưa nhận được.
- Dùng bìa, logo và cách trình bày từ `A50403_LeHaiNam_BaiTapKhoaLuan.docx`. Sử dụng đề bài, tổng quan, tài liệu phân công và các chương bài giảng hiện có. Phân công trong báo cáo theo bốn thành viên thực tế. Tài liệu năm người chỉ dùng để tham khảo nhiệm vụ.

## Tệp bàn giao

| Tệp | Nội dung |
|---|---|
| [Báo cáo Word](A50403_LeHaiNam_BaoCaoBA_Final.docx) | Bảy chương, tài liệu tham khảo và ba phụ lục. Có thể cập nhật các trường trong Word. |
| [Bản PDF](A50403_LeHaiNam_BaoCaoBA_Final.pdf) | Xuất trực tiếp từ Word sau khi cập nhật các trường. Gồm 13 trang đầu và 127 trang đánh số từ Chương 1. |
| [Sơ đồ tổng hợp](SoDoUML_Nhom3_Final.drawio) | 37 trang có đối tượng và đường nối chỉnh sửa được. |
| [Nguồn và ảnh sơ đồ](SoDoUML_Nhom3_Final.zip) | 10 thư mục, 37 bộ Draw.io, SVG và PNG. |
| `DanhSachThayDoi.md` | Thay đổi, minh chứng và giới hạn xác minh. |

## Nội dung bổ sung và chỉnh sửa

1. Chương 1 mô tả tình huống đặt lịch, khó khăn tại quầy, phạm vi và quy trình trước, sau khi có hệ thống. Quy trình thủ công là giả định từ đề bài. Chưa khảo sát tại phòng khám.
2. Chương 2 liên hệ kỹ nghệ yêu cầu, UML, ERD, lập kế hoạch theo Sprint và kiểm thử với nghiệp vụ đặt lịch. Bổ sung trích dẫn đánh số và phân biệt kế hoạch Sprint với việc áp dụng đầy đủ Scrum.
3. Chương 3 tách nhu cầu, F01–F19, NFR01–NFR04, BR01–BR10, quyền và mức ưu tiên. Bổ sung đủ 15 trường cho từng đặc tả của 22 Use Case. Mỗi đặc tả nằm trên một trang.
4. Chương 4 nối các mô hình với kiến trúc, lớp xử lý và dữ liệu. Phụ lục B mô tả 114 cột, 24 khóa ngoại thuộc 14 bảng đã đối chiếu với 14 lớp thực thể. Phân biệt cột do MySQL quản lý với thuộc tính ánh xạ trực tiếp.
5. Chương 5 sử dụng bảy ảnh chụp từ giao diện của nhóm chạy trên Chrome với dữ liệu mô phỏng. Bổ sung hướng dẫn theo vai trò, cách kiểm tra đầu vào và dấu hiệu nhận biết kết quả.
6. Chương 6 giữ đủ 97 mã trong `acceptance.md`, gồm 90 dòng bảng và bảy mục bổ sung. Ba bảng RTM dùng chung mã F để nối chức năng, mô hình, dịch vụ, dữ liệu, tiêu chí, nhãn kịch bản và mức xác minh. Phụ lục A có chiều tra ngược từ quy tắc.
7. Chương 7 tách kết quả của dự án, kết quả BA, hạn chế và đề xuất tương lai. Phụ lục C lập danh sách sản phẩm và vị trí từng nhóm hình.

## Những điểm nghiệp vụ cần chú ý

| Mã | Kết quả đối chiếu |
|---|---|
| F04, NFR04 | Hai lời gọi đồng thời trong [kịch bản API](../../../tests/thu-api-tv2.js) cùng dùng phiên BN1. BN2 đặt ở bước sau. Chưa có bằng chứng tranh chấp cùng một khung giữa hai hồ sơ độc lập. Phân biệt với một người đặt hai bác sĩ cùng giờ. |
| F05 | Bệnh nhân được đổi hoặc hủy khi còn ít nhất 120 phút. Lễ tân thao tác hộ được miễn giới hạn này ở dịch vụ. Đổi thành công giữ mã và trở lại Chờ xác nhận. Giao diện tiếp nhận có hủy hộ, chưa có biểu mẫu riêng cho đặt trước hộ và đổi hộ. |
| F07, F08 | Tách xác nhận, gửi thư và nhắc theo ngày. Phiên bản lịch chỉ được so sánh khi yêu cầu gửi kèm giá trị. Phát sự kiện chưa chứng minh người bệnh nhận được thư. |
| F09, F10 | Xác nhận khác check-in. Khách không hẹn được tạo lịch Đã xác nhận trong ngày rồi mới cấp số theo ca. Cần thử ưu tiên khách hẹn đúng giờ, xử lý lặp và chuyển Vắng mặt cuối ngày. |
| F13 | UC13 tạo lịch tái khám riêng với loại `TAI_KHAM`, liên kết lượt Hoàn thành qua `tai_kham_tu_id`. Giữ nguyên kết quả khám cũ. |
| F15, F16 | Phân biệt ca có bác sĩ và phòng với khung khám 30 phút. Xét giao nhau của cả khoảng ca khi phân công. |
| F17, F18 | Xét riêng từng lịch theo khoảng từ lúc báo bận đến giờ khám. Duyệt cho phép bắt đầu xử lý. Dưới 24 giờ chuyển gọi, từ 24 giờ hủy và phát sự kiện thông báo. |
| F19 | Tiêu chí F19-2 kiểm tra đổi số sao trước khi gửi. Nhãn F19-2 trong [kịch bản F07/F19](../../../tests/thu-f07-f19.js) thử gửi lần hai, tương ứng hành vi ở F19-4 và F19-6. Giữ mã gốc và lập bảng đối chiếu thay vì sửa kịch bản. |

## Các sơ đồ đã dựng lại và bổ sung

| Thư mục | Số lượng | Phạm vi |
|---|---:|---|
| `01_BFD` | 1 | Phân rã 19 chức năng |
| `02_UseCase` | 5 | Tổng quát, tài khoản, đặt và tiếp nhận, bác sĩ, quản trị |
| `03_Activity` | 9 | Đặt, đổi, hủy, tiếp nhận, khám, phân ca, báo bận, đăng ký và đăng nhập |
| `04_Sequence` | 11 | Dựng lại đặt lịch, báo bận và bổ sung đăng nhập, đổi, hủy, xác nhận, check-in, khám, tái khám, phân ca, đánh giá |
| `05_ClassDiagram` | 1 | Lớp nghiệp vụ và bội số |
| `06_StateMachine` | 1 | Vòng đời lịch, gồm đổi lịch và khách không hẹn |
| `07_ERD` | 5 | Tài khoản, ca làm, lịch hẹn, kết quả và thông báo, báo bận |
| `08_Architecture` | 1 | Kiến trúc và thành phần tích hợp |
| `09_ASIS_TOBE` | 2 | Quy trình qua điện thoại và quy trình trực tuyến |
| `10_Navigation` | 1 | Điều hướng màn hình theo vai trò |

## Minh chứng kiểm tra

- Biên dịch mã chính bằng Java 17 và Maven ngoại tuyến thành công. Khi đóng gói ngoại tuyến, thiếu phụ thuộc của Surefire 3.5.6. Chưa xác nhận toàn bộ bộ kiểm thử tích hợp.
- Chạy 13 phép thử trực tiếp trên lớp Java với đồng hồ gốc 09h00 ngày 17/12/2026, múi giờ Việt Nam. Sáu trường hợp hạn đặt, ba trường hợp 119, 120, 121 phút và bốn trường hợp duyệt sau lúc báo 60 phút cho nhánh xử lý như dự kiến. Mục 6.7 ghi riêng từng đầu vào và kết quả. Dùng kho dữ liệu giả lập và bộ thu sự kiện cho luồng duyệt. Mã chạy thử và nhật ký cục bộ nằm tại `target/bao-cao-final/RuleEvidence.java` và `target/bao-cao-final/rules.log`.
- Đã xem bản thu nhỏ của toàn bộ 140 trang PDF và phóng to các trang cần rà soát. Đã chỉnh trang mục lục, độ rộng cột, vị trí ngắt trang của đặc tả, giao diện và phụ lục. Không phát hiện trang trắng, bảng vượt lề hoặc chú thích hình tách trang sau khi chỉnh.
- Đối chiếu 230 liên kết nội bộ của Word và PDF, gồm 115 mục đề mục và 115 chú thích. Kiểm tra đủ 71 bảng có số, 44 hình nội dung và logo bìa. Cả 73 bảng kể cả hai bảng đầu có hàng tiêu đề lặp và không tô nền ô. Kiểm tra màu chữ, kích thước, tỉ lệ hình và số trang.
- Đã giải nén kiểm tra 111 mục của ZIP, so khớp 37 mô hình với tệp tổng hợp và kiểm tra màu nguồn. Kết xuất bằng thư viện diagrams.net trong Chrome. Thử chỉnh một nhãn, mã hóa và đọc lại trong bộ nhớ trên từng trang tổng hợp và từng bản lẻ. Không lưu nhãn thử vào sản phẩm.

## Giới hạn

- Không tìm thấy đúng bản v3, hai mẫu PDF SRS N5 và HRTech, `MẪU-VÍ DỤ Test Plan.docx` và `CS102-Tong-hop-ly-thuyet`. Đã tham khảo mẫu kế hoạch kiểm thử iSofHcare, bài giảng và tài liệu CS102 hiện có. Chưa truy cập được nội dung khóa eLearning 21029.
- Chưa chạy hệ thống tích hợp với MySQL và SMTP, chưa đo hiệu năng hoặc kiểm tra đồng thời hai phiên độc lập. Ảnh mô phỏng và kết quả thử hàm không thay thế nghiệm thu hệ thống.
- Các điều chỉnh giới hạn trong bộ tài liệu. Không sửa mã ứng dụng, lược đồ hoặc kịch bản của thành viên khác. Bản cục bộ chưa được Git theo dõi của `frontend/review/index.html` trước đồng bộ đã được sao lưu riêng và kiểm tra SHA-256. Bản sao nằm ngoài repository tại `cnpm/sao-luu-BA-20261217/frontend-review-index.truoc-dong-bo.html`.
