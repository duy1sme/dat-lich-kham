# Sơ đồ Use Case

Mở tệp .drawio trong diagrams.net để sửa từng tác nhân, nút và đường nối. Bản SVG và PNG được xuất từ Draw.io. Bản PlantUML trình bày cùng nghiệp vụ theo bố cục riêng.

[Báo cáo Word](../bao-cao/final/Nhom3_BaoCaoCNPM_Final.docx)

Chương 5 tr. 20–23, 39. Tổng quan chọn mười mục tiêu tiêu biểu. Bốn hình nhóm bao phủ cả 22 UC. Đăng nhập là tiền điều kiện của nghiệp vụ cần quyền. Không có hành vi chung cần tách bằng include hay điểm mở rộng cần extend. BN tham gia UC07 và UC18 với tư cách người nhận. SMTP hỗ trợ bên ngoài, tác vụ theo giờ ở trong hệ thống. Kênh khôi phục UC01c còn chờ chốt. Tên mã UC01b chỉ đăng nhập, còn uc-01 là tên tệp hình nhóm.

## Hình 2.1 Use Case tổng quát

![Use Case tổng quát](so-do/uc-00-tong-quat.svg)

Hình trình bày các luồng tiêu biểu của bốn vai trò. Bệnh nhân và lễ tân dùng chung chức năng đặt lịch. Bác sĩ và quản trị viên cùng tham gia báo bận. Dịch vụ SMTP hỗ trợ gửi thư và nằm ngoài biên ứng dụng.

[Draw.io](so-do/uc-00-tong-quat.drawio) · [Nguồn PlantUML](so-do/uc-00-tong-quat.puml) · [SVG](so-do/uc-00-tong-quat.svg) · [PNG](so-do/uc-00-tong-quat.png)

## Hình 2.2 Use Case tài khoản và hồ sơ bệnh nhân

![Use Case tài khoản và hồ sơ bệnh nhân](so-do/uc-01-tai-khoan-benh-nhan.svg)

F01 được tách thành đăng ký, đăng nhập và quên mật khẩu. Quyền đăng nhập và khôi phục thuộc bốn vai trò. Sơ đồ thể hiện phương án bệnh nhân tự đăng ký. Hồ sơ, kết quả và đánh giá gắn với bệnh nhân sở hữu dữ liệu.

[Draw.io](so-do/uc-01-tai-khoan-benh-nhan.drawio) · [Nguồn PlantUML](so-do/uc-01-tai-khoan-benh-nhan.puml) · [SVG](so-do/uc-01-tai-khoan-benh-nhan.svg) · [PNG](so-do/uc-01-tai-khoan-benh-nhan.png)

## Hình 2.3 Use Case đặt lịch và tiếp nhận

![Use Case đặt lịch và tiếp nhận](so-do/uc-02-dat-lich-tiep-nhan.svg)

Bệnh nhân tự thao tác lịch hoặc được lễ tân hỗ trợ. Đổi và hủy có kết quả khác nhau nên tách thành UC05a và UC05b. Sau khi đặt, lễ tân xác nhận và chỉ check-in khi bệnh nhân đến. Hệ thống gửi email theo sự kiện và theo lịch nhắc.

[Draw.io](so-do/uc-02-dat-lich-tiep-nhan.drawio) · [Nguồn PlantUML](so-do/uc-02-dat-lich-tiep-nhan.puml) · [SVG](so-do/uc-02-dat-lich-tiep-nhan.svg) · [PNG](so-do/uc-02-dat-lich-tiep-nhan.png)

## Hình 2.4 Use Case nghiệp vụ bác sĩ

![Use Case nghiệp vụ bác sĩ](so-do/uc-03-bac-si.svg)

Bác sĩ xem danh sách theo ca, ghi kết quả và hẹn tái khám. Báo bận cần quản trị viên duyệt. UC17 xuất hiện ở nhóm bác sĩ và quản trị vì hai vai trò cùng tham gia một nghiệp vụ.

[Draw.io](so-do/uc-03-bac-si.drawio) · [Nguồn PlantUML](so-do/uc-03-bac-si.puml) · [SVG](so-do/uc-03-bac-si.svg) · [PNG](so-do/uc-03-bac-si.png)

## Hình 2.5 Use Case quản trị ca và báo bận

![Use Case quản trị ca và báo bận](so-do/uc-04-quan-tri-ca-bao-ban.svg)

Quản trị viên duy trì danh mục, tạo ca, phân công bác sĩ và phòng. Khi duyệt báo bận, hệ thống tự xử lý nhóm đủ 24 giờ qua SMTP và giao nhóm dưới 24 giờ cho lễ tân liên hệ.

[Draw.io](so-do/uc-04-quan-tri-ca-bao-ban.drawio) · [Nguồn PlantUML](so-do/uc-04-quan-tri-ca-bao-ban.puml) · [SVG](so-do/uc-04-quan-tri-ca-bao-ban.svg) · [PNG](so-do/uc-04-quan-tri-ca-bao-ban.png)
