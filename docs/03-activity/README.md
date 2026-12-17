# Sơ đồ hoạt động

Mở tệp .drawio trong diagrams.net để sửa từng tác nhân, nút và đường nối. Bản SVG và PNG được xuất từ Draw.io. Bản PlantUML trình bày cùng nghiệp vụ theo bố cục riêng.

[Báo cáo Word](../bao-cao/final/Nhom3_BaoCaoCNPM_Final.docx)

Nguồn ký pháp bổ sung [OMG UML 2.5.1, chương 15](https://www.omg.org/spec/UML/2.5.1). Mỗi làn chỉ bên chịu trách nhiệm. Hình thoi tách nhánh theo điều kiện hoặc gộp các luồng loại trừ. Không cần fork/join vì các luồng này không đòi hỏi xử lý song song. AD01, AD02–03, AD04–05, AD06 và AD07 lần lượt bao phủ năm nhóm phân công. AD08–09 bổ sung tài khoản. Mã AD theo tên tệp, số hình theo thứ tự đọc báo cáo.

## Hình 4.1 Hoạt động đăng ký

![Hoạt động đăng ký](so-do-06/ad-08-dang-ky.svg)

Luồng thể hiện phương án bệnh nhân tự đăng ký, kiểm tra dữ liệu và kết quả tạo tài khoản. Cấp tài khoản nhân viên, trường bắt buộc và quy tắc định danh cần nhóm chốt.

[Draw.io](so-do-06/ad-08-dang-ky.drawio) · [Nguồn PlantUML](so-do-06/ad-08-dang-ky.puml) · [SVG](so-do-06/ad-08-dang-ky.svg) · [PNG](so-do-06/ad-08-dang-ky.png)

## Hình 4.2 Hoạt động đăng nhập

![Hoạt động đăng nhập](so-do-06/ad-09-dang-nhap.svg)

Hệ thống xác thực và xác định vai trò trước khi tạo phiên. Nhánh xác thực thất bại kết thúc với thông báo. Luồng quên mật khẩu được đặc tả ở UC01c.

[Draw.io](so-do-06/ad-09-dang-nhap.drawio) · [Nguồn PlantUML](so-do-06/ad-09-dang-nhap.puml) · [SVG](so-do-06/ad-09-dang-nhap.svg) · [PNG](so-do-06/ad-09-dang-nhap.png)

## Hình 4.3 Hoạt động đặt lịch khám

![Hoạt động đặt lịch khám](so-do-01/ad-01-dat-lich.svg)

Hệ thống kiểm tra thời hạn 30 ngày, trùng giờ của bệnh nhân và quyền giữ khung tại thời điểm lưu. Giữ chỗ thành công mới tạo lịch Chờ xác nhận. Mỗi bác sĩ chỉ nhận một người trong một khung 30 phút.

[Draw.io](so-do-01/ad-01-dat-lich.drawio) · [Nguồn PlantUML](so-do-01/ad-01-dat-lich.puml) · [SVG](so-do-01/ad-01-dat-lich.svg) · [PNG](so-do-01/ad-01-dat-lich.png)

## Hình 4.4 Hoạt động đổi lịch khám

![Hoạt động đổi lịch khám](so-do-02/ad-02-doi-lich.svg)

Bệnh nhân đủ mốc 2 giờ mới được chọn giờ khác. Phương án thiết kế giữ lịch cũ đến khi giữ thành công chỗ mới. Quyền đổi sát giờ của lễ tân và trạng thái sau khi đổi còn chờ nhóm chốt.

[Draw.io](so-do-02/ad-02-doi-lich.drawio) · [Nguồn PlantUML](so-do-02/ad-02-doi-lich.puml) · [SVG](so-do-02/ad-02-doi-lich.svg) · [PNG](so-do-02/ad-02-doi-lich.png)

## Hình 4.5 Hoạt động hủy lịch khám

![Hoạt động hủy lịch khám](so-do-02/ad-03-huy-lich.svg)

Mốc đúng 2 giờ thuộc nhánh cho phép bệnh nhân hủy nếu đủ điều kiện khác. Hủy thành công trả chỗ và chuyển sang Đã hủy. Lịch đã hủy sẽ không thành Vắng mặt khi chốt ngày.

[Draw.io](so-do-02/ad-03-huy-lich.drawio) · [Nguồn PlantUML](so-do-02/ad-03-huy-lich.puml) · [SVG](so-do-02/ad-03-huy-lich.svg) · [PNG](so-do-02/ad-03-huy-lich.png)

## Hình 4.6 Hoạt động xác nhận và tiếp nhận lịch khám

![Hoạt động xác nhận và tiếp nhận lịch khám](so-do-03/ad-04-tiep-nhan.svg)

Xác nhận lịch và check-in là hai thao tác. Xác nhận phát sinh email. Check-in diễn ra khi bệnh nhân đến và chỉ cấp một số. Khách đến trực tiếp xử lý theo UC10 với khung còn trống và ưu tiên người có hẹn đến đúng giờ.

[Draw.io](so-do-03/ad-04-tiep-nhan.drawio) · [Nguồn PlantUML](so-do-03/ad-04-tiep-nhan.puml) · [SVG](so-do-03/ad-04-tiep-nhan.svg) · [PNG](so-do-03/ad-04-tiep-nhan.png)

## Hình 4.7 Hoạt động quản lý lịch khám của bác sĩ

![Hoạt động quản lý lịch khám của bác sĩ](so-do-03/ad-05-lich-bac-si.svg)

Bác sĩ chỉ xem và xử lý lượt thuộc ca mình. Sau AD04, bác sĩ thực hiện khám và nhập chẩn đoán, kết quả, lời dặn. Lưu kết quả thành công mới chuyển Hoàn thành. Bước tái khám là tùy nhu cầu. Việc tạo lịch độc lập hay ghi lời dặn chờ nhóm xác nhận.

[Draw.io](so-do-03/ad-05-lich-bac-si.drawio) · [Nguồn PlantUML](so-do-03/ad-05-lich-bac-si.puml) · [SVG](so-do-03/ad-05-lich-bac-si.svg) · [PNG](so-do-03/ad-05-lich-bac-si.png)

## Hình 4.8 Hoạt động tạo và phân công ca

![Hoạt động tạo và phân công ca](so-do-04/ad-06-tao-phan-cong-ca.svg)

Một ca từ 08 giờ đến 10 giờ sinh bốn khung 30 phút. Khi phân công, hệ thống kiểm tra chồng giờ của bác sĩ và của phòng riêng biệt. Khung đã phân công hợp lệ mới được đưa vào danh sách tra cứu theo giả định thiết kế.

[Draw.io](so-do-04/ad-06-tao-phan-cong-ca.drawio) · [Nguồn PlantUML](so-do-04/ad-06-tao-phan-cong-ca.puml) · [SVG](so-do-04/ad-06-tao-phan-cong-ca.svg) · [PNG](so-do-04/ad-06-tao-phan-cong-ca.png)

## Hình 4.9 Hoạt động xử lý bác sĩ báo bận

![Hoạt động xử lý bác sĩ báo bận](so-do-05/ad-07-bao-ban.svg)

Sau khi duyệt, mỗi lịch bị ảnh hưởng được phân nhánh theo thời gian báo trước. Đúng 24 giờ thuộc nhánh hủy và gửi email. Dưới 24 giờ lễ tân gọi xin lỗi và hẹn lại. Mỗi vòng loại một lịch khỏi tập chưa xét, kể cả khi cần theo dõi liên hệ thất bại [ĐX]. Cách tính nếu duyệt muộn và xử lý chưa liên lạc được cần nhóm chốt.

[Draw.io](so-do-05/ad-07-bao-ban.drawio) · [Nguồn PlantUML](so-do-05/ad-07-bao-ban.puml) · [SVG](so-do-05/ad-07-bao-ban.svg) · [PNG](so-do-05/ad-07-bao-ban.png)
