# TV1 · Phân tích nghiệp vụ đặt lịch khám bệnh (F01–F19)

**Lê Hải Nam · A50403 · Nhóm 3 · Business Analyst**

[Báo cáo PDF](bao-cao/Bao-cao-BA-Le-Hai-Nam-A50403.pdf) · [Bản Word](bao-cao/Bao-cao-BA-Le-Hai-Nam-A50403.docx) · [Ma trận truy vết](RTM.md)

## Tài liệu bàn giao

| Nội dung | Tài liệu | Phạm vi |
|---|---|---|
| Phân tích yêu cầu | [Phân tích đề tài](01-phan-tich.md) · [SRS](SRS.md) | 19 yêu cầu chức năng, 4 yêu cầu phi chức năng và 10 quy tắc nghiệp vụ |
| Tác nhân và mục tiêu | [5 sơ đồ Use Case](02-usecase/README.md) · [22 đặc tả](02-usecase/dac-ta-usecase.md) | Luồng chính, thay thế và ngoại lệ theo từng vai trò |
| Quy trình nghiệp vụ | [9 sơ đồ Activity](03-activity/README.md) | Từ đăng ký, đặt lịch đến khám, phân ca và xử lý báo bận |
| Mô hình đề xuất | [Phụ lục UML](phu-luc/README.md) | 1 sơ đồ lớp nghiệp vụ và 2 sơ đồ tuần tự |
| Nghiệm thu | [97 tiêu chí chấp nhận](acceptance.md) · [RTM](RTM.md) | Liên kết yêu cầu, Use Case, quy tắc và kết quả mong đợi |
| Giao diện | [5 wireframe](wireframe/README.md) · [Hướng dẫn](huong-dan.md) | Bệnh nhân, lễ tân, bác sĩ và quản trị viên |

## Cách đối chiếu khi tích hợp

Ví dụ với **F04 – Đặt lịch khám**, tra UC04 trong đặc tả rồi xem AD01 và SD01. Nếu hai người cùng chọn một khung của cùng bác sĩ, tiêu chí F04-10 yêu cầu chỉ một lịch được tạo. Người còn lại nhận thông báo hết chỗ và có thể chọn giờ khác.

Hai trường hợp cần kiểm tra thêm là **F05-7** khi bệnh nhân đổi hoặc hủy sát mốc 2 giờ và **F18-7** khi bác sĩ báo bận sát mốc 24 giờ. Các tiêu chí mô tả kết quả mong đợi. Nhóm kiểm thử sẽ ghi kết quả thực tế khi chạy bản tích hợp.

Các mục **[ĐX]** cần nhóm thống nhất. Sơ đồ lớp mô tả nghiệp vụ, còn thiết kế lưu trữ và API do nhóm phát triển phụ trách. Dùng tệp `.drawio` để chỉnh từng đối tượng hoặc mở ảnh SVG/PNG trong các thư mục sơ đồ.
