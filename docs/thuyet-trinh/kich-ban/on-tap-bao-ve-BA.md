# Ôn bảo vệ · Lê Hải Nam · A50403 · TV1

## Slide 2 · TV1 · Lê Hải Nam · Bài toán

Em xin bắt đầu ở quầy lễ tân. Khi lịch được nhận qua điện thoại rồi ghi sổ, hai người có thể cùng được hẹn một giờ. Bệnh nhân đến nơi phải chờ, còn lễ tân khó xác định ai đã giữ chỗ. Mục tiêu của nhóm là để quầy và người dùng trực tuyến cùng tra cứu một nguồn lịch. Một yêu cầu đặt thành công phải xuất hiện ở danh sách chờ xác nhận và làm giờ vừa chọn hết trống. Ta có thể kiểm tra mục tiêu này bằng hai phiên truy cập.

## Slide 3 · TV1 · Lê Hải Nam · Phạm vi

Hệ thống phục vụ một cơ sở có nhiều chuyên khoa. Bệnh nhân và lễ tân cùng có thể đặt lịch. Bác sĩ xem ca và ghi kết quả. Quản trị viên chuẩn bị ca và phòng. Dịch vụ email hỗ trợ liên lạc. Nhóm xác định 19 yêu cầu chức năng, 4 yêu cầu phi chức năng và 10 quy tắc. Ví dụ, ca 8 đến 10 giờ tạo bốn khung 30 phút. Cùng giờ, hai bác sĩ ở hai phòng có thể nhận hai người khác nhau. Một bệnh nhân không được giữ cả hai lịch. Thanh toán trực tuyến và SMS nằm ngoài phạm vi.

## Slide 4 · TV1 · Lê Hải Nam · Use Case tổng quát

Em chỉ vào đường biên của website trước. Người dùng và dịch vụ SMTP đứng ngoài, các hình elip là mục tiêu mà họ tham gia. Trên hình rút gọn, bệnh nhân và lễ tân cùng nối với đặt lịch. Lễ tân xác nhận, bệnh nhân nhận thư qua dịch vụ email. Bác sĩ khám và có thể gửi báo bận, quản trị viên xét duyệt. Đường nối chỉ sự tham gia, không biểu thị thứ tự thời gian. Báo cáo có một hình tổng quan và bốn hình chi tiết cho 22 ca sử dụng. Đăng nhập là tiền điều kiện của các thao tác cần quyền.

## Slide 5 · TV1 · Lê Hải Nam · Đặc tả UC04

Ở nhóm đặt lịch, em chọn UC04. Trước khi đặt, cần đăng nhập và xác định đúng hồ sơ. Bước 1 đến 4 là chọn khoa, bác sĩ, ngày và xem giờ. Ở bước 5 người đặt chọn khung, nhập lý do và gửi. Bước 6 máy chủ phải kiểm tra quyền, hạn đặt và xung đột khi ghi. Nếu chỗ vừa bị lấy, nhánh 6a báo hết chỗ và quay về bước 4. Khi thành công, bước 7 tạo đúng một lịch Chờ xác nhận. Việc xác nhận thuộc UC08 của lễ tân.

## Slide 6 · TV1 · Lê Hải Nam · Hoạt động đặt lịch

Em đi từ nút đen qua thao tác của người đặt rồi đến kiểm tra của hệ thống. Giờ khám chưa được qua và cách lúc đặt tối đa 30 ngày. Hệ thống còn phải xét chính người bệnh có trùng giờ ở bác sĩ khác hay không. Hai người có thể nhìn thấy cùng một giờ trống. Kết quả chỉ được quyết định khi lưu. Nếu mất chỗ, lượt gửi này dừng và người dùng có thể chọn lại. Nếu giữ được chỗ thì tạo lịch Chờ xác nhận. Đây là hành vi yêu cầu, hiện chưa có bằng chứng máy chủ đã chống trùng.

## Slide 7 · TV1 · Lê Hải Nam · Đổi và hủy

Giả sử bệnh nhân có lịch 10 giờ. Gửi yêu cầu lúc 8 giờ 01 chỉ còn 119 phút, nên cả đổi và hủy đều bị từ chối. Gửi lúc 8 giờ còn đúng 120 phút thì đủ hạn. Lúc 7 giờ 59 cũng đủ. Với hủy, hệ thống chuyển Đã hủy và trả chỗ. Với đổi, cần kiểm tra giờ mới. Nếu có người lấy chỗ trước, lịch cũ vẫn được giữ. Quyền của lễ tân khi sát giờ và việc xác nhận lại sau đổi còn cần thống nhất.

## Slide 8 · TV1 · Lê Hải Nam · Báo bận

Em đọc từ bác sĩ báo bận đến quản trị viên duyệt. Từ chối thì giữ nguyên. Sau duyệt, hệ thống xét từng lịch còn hiệu lực. Ví dụ báo lúc 9 giờ hôm nay và duyệt ngay. Lịch 8 giờ 30 ngày mai còn 23 giờ 30, lễ tân gọi xin lỗi và hẹn lại. Lịch 9 giờ ngày mai đủ 24 giờ, hệ thống hủy và gửi email mời đặt lại. Xử lý xong một lịch thì quay về kiểm tra danh sách. Mốc khi duyệt muộn chưa chốt. Sau phần luồng nghiệp vụ, em xin chuyển cho Huy trình bày dữ liệu.

## Cách đọc hình trong báo cáo

Đọc tác nhân trước, sau đó chỉ mục tiêu trong biên, dùng đặc tả để giải thích điều kiện. Với Activity, đọc từ chấm đen, qua hành động bo góc theo mũi tên trong từng làn, đọc điều kiện trong ngoặc vuông tại hình thoi, kết thúc ở chấm có vòng ngoài. Hình thoi nhiều đầu vào gộp các nhánh loại trừ. Đường liền trong Use Case chỉ sự tham gia. Đường đứt dọc trong Sequence là đường sống, mũi tên liền gọi xử lý và mũi tên đứt trả kết quả. Khung alt chọn nhánh, loop lặp theo lịch. Trong sơ đồ lớp, đọc tên, thuộc tính, thao tác và bội số ở từng đầu. 0..1 là tối đa một, 1 là đúng một, 0..* là không hoặc nhiều, 1..* là ít nhất một.

- **Hình 2.1 Use Case tổng quát** — Hình trình bày các luồng tiêu biểu của bốn vai trò. Bệnh nhân và lễ tân dùng chung chức năng đặt lịch. Bác sĩ và quản trị viên cùng tham gia báo bận. Dịch vụ SMTP hỗ trợ gửi thư và nằm ngoài biên ứng dụng.
- **Hình 2.2 Use Case tài khoản và hồ sơ bệnh nhân** — F01 được tách thành đăng ký, đăng nhập và quên mật khẩu. Quyền đăng nhập và khôi phục thuộc bốn vai trò. Sơ đồ thể hiện phương án bệnh nhân tự đăng ký. Hồ sơ, kết quả và đánh giá gắn với bệnh nhân sở hữu dữ liệu.
- **Hình 2.3 Use Case đặt lịch và tiếp nhận** — Bệnh nhân tự thao tác lịch hoặc được lễ tân hỗ trợ. Đổi và hủy có kết quả khác nhau nên tách thành UC05a và UC05b. Sau khi đặt, lễ tân xác nhận và chỉ check-in khi bệnh nhân đến. Hệ thống gửi email theo sự kiện và theo lịch nhắc.
- **Hình 2.4 Use Case nghiệp vụ bác sĩ** — Bác sĩ xem danh sách theo ca, ghi kết quả và hẹn tái khám. Báo bận cần quản trị viên duyệt. UC17 xuất hiện ở nhóm bác sĩ và quản trị vì hai vai trò cùng tham gia một nghiệp vụ.
- **Hình 2.5 Use Case quản trị ca và báo bận** — Quản trị viên duy trì danh mục, tạo ca, phân công bác sĩ và phòng. Khi duyệt báo bận, hệ thống tự xử lý nhóm đủ 24 giờ qua SMTP và giao nhóm dưới 24 giờ cho lễ tân liên hệ.
- **Hình 4.1 Hoạt động đăng ký** — Luồng thể hiện phương án bệnh nhân tự đăng ký, kiểm tra dữ liệu và kết quả tạo tài khoản. Cấp tài khoản nhân viên, trường bắt buộc và quy tắc định danh cần nhóm chốt.
- **Hình 4.2 Hoạt động đăng nhập** — Hệ thống xác thực và xác định vai trò trước khi tạo phiên. Nhánh xác thực thất bại kết thúc với thông báo. Luồng quên mật khẩu được đặc tả ở UC01c.
- **Hình 4.3 Hoạt động đặt lịch khám** — Hệ thống kiểm tra thời hạn 30 ngày, trùng giờ của bệnh nhân và quyền giữ khung tại thời điểm lưu. Giữ chỗ thành công mới tạo lịch Chờ xác nhận. Mỗi bác sĩ chỉ nhận một người trong một khung 30 phút.
- **Hình 4.4 Hoạt động đổi lịch khám** — Bệnh nhân đủ mốc 2 giờ mới được chọn giờ khác. Phương án thiết kế giữ lịch cũ đến khi giữ thành công chỗ mới. Quyền đổi sát giờ của lễ tân và trạng thái sau khi đổi còn chờ nhóm chốt.
- **Hình 4.5 Hoạt động hủy lịch khám** — Mốc đúng 2 giờ thuộc nhánh cho phép bệnh nhân hủy nếu đủ điều kiện khác. Hủy thành công trả chỗ và chuyển sang Đã hủy. Lịch đã hủy sẽ không thành Vắng mặt khi chốt ngày.
- **Hình 4.6 Hoạt động xác nhận và tiếp nhận lịch khám** — Xác nhận lịch và check-in là hai thao tác. Xác nhận phát sinh email. Check-in diễn ra khi bệnh nhân đến và chỉ cấp một số. Khách đến trực tiếp xử lý theo UC10 với khung còn trống và ưu tiên người có hẹn đến đúng giờ.
- **Hình 4.7 Hoạt động quản lý lịch khám của bác sĩ** — Bác sĩ chỉ xem và xử lý lượt thuộc ca mình. Sau AD04, bác sĩ thực hiện khám và nhập chẩn đoán, kết quả, lời dặn. Lưu kết quả thành công mới chuyển Hoàn thành. Bước tái khám là tùy nhu cầu. Việc tạo lịch độc lập hay ghi lời dặn chờ nhóm xác nhận.
- **Hình 4.8 Hoạt động tạo và phân công ca** — Một ca từ 08 giờ đến 10 giờ sinh bốn khung 30 phút. Khi phân công, hệ thống kiểm tra chồng giờ của bác sĩ và của phòng riêng biệt. Khung đã phân công hợp lệ mới được đưa vào danh sách tra cứu theo giả định thiết kế.
- **Hình 4.9 Hoạt động xử lý bác sĩ báo bận** — Sau khi duyệt, mỗi lịch bị ảnh hưởng được phân nhánh theo thời gian báo trước. Đúng 24 giờ thuộc nhánh hủy và gửi email. Dưới 24 giờ lễ tân gọi xin lỗi và hẹn lại. Mỗi vòng loại một lịch khỏi tập chưa xét, kể cả khi cần theo dõi liên hệ thất bại [ĐX]. Cách tính nếu duyệt muộn và xử lý chưa liên lạc được cần nhóm chốt.
- **Lớp nghiệp vụ phòng khám** — Một ca có tối đa một bác sĩ và một phòng trước khi mở đặt. Mỗi khung thuộc một ca và có thể liên quan đến nhiều lịch trong lịch sử, nhưng chỉ có một lịch giữ chỗ tại cùng thời điểm. Kết quả và đánh giá là tùy chọn trước khi hoàn thành. Mô hình chọn các khái niệm chính, không mô tả khóa, bảng hoặc lớp Java.
- **Đặt lịch khám · UC04** — Người đặt chọn giờ từ danh sách có thể thay đổi. Lúc ghi, hệ thống cần bảo đảm kiểm tra và giữ chỗ trong một thao tác nguyên tử [ĐX]. Nếu hai người cùng chọn, chỉ người giữ được chỗ nhận lịch Chờ xác nhận.
- **Báo bận và xử lý từng lịch · UC17, UC18** — Quản trị viên quyết định trước khi hệ thống xử lý. Nhánh duyệt lặp trên tập hữu hạn. Với từng lịch, hệ thống chọn một trong hai cách liên hệ theo mốc 24 giờ. Chưa chốt cách tính khi duyệt muộn hoặc khi không liên hệ được.

## Truy vết và giới hạn

Theo [RTM](../../RTM.md), F04 → UC04 → AD01 → BR01–03, BR10 → F04-1 đến F04-10 → SD01. Khi phát hiện hai lịch cùng giờ, tra ngược F04-10 để kiểm tra yêu cầu và NFR04. Chưa có dữ liệu nối đến API nghiệp vụ, bảng hoặc mã kiểm thử. Trình bày đây là yêu cầu thiết kế. Các trang quản trị, đánh giá hiện là mẫu tĩnh.

## Bài toán và SRS

**1. Bài toán cốt lõi là gì?**

Quầy và bệnh nhân trực tuyến cần nhìn cùng một lịch để tránh hẹn hai người vào một khung.

**2. Vì sao giới hạn một cơ sở?**

Đề bài mô tả một phòng khám nhiều chuyên khoa. Chưa có nghiệp vụ điều phối giữa chi nhánh.

**3. Thanh toán có thuộc phần đặt lịch?**

Không có chức năng thanh toán trực tuyến trong phạm vi đã chốt.

**4. SRS dùng để làm gì?**

F04 mô tả người đặt, dữ liệu, xử lý và kết quả để lập trình và nghiệm thu cùng hiểu một cách. Xem Ch.4 tr.20–28.

**5. Yêu cầu chức năng khác phi chức năng thế nào?**

Tạo một lịch là F04. Hai yêu cầu đồng thời chỉ giữ một chỗ là ràng buộc toàn vẹn NFR04.

**6. Đo tốc độ thế nào?**

NFR02 yêu cầu dưới 3 giây khi demo. Cần ghi thiết bị, dữ liệu, điểm đo và kết quả. Chưa có số đo.

**7. Vì sao có [ĐX]?**

Để phân biệt quyết định chưa thống nhất như tạo lịch tái khám độc lập với yêu cầu đã chốt.

**8. MoSCoW có loại bỏ F19 không?**

Không. Could have chỉ đề xuất thứ tự ưu tiên cho đánh giá sau khám. Xem Ch.4 tr.35.

**9. Vì sao 19 F lại có 22 UC?**

F01 có ba mục tiêu nên thêm hai, F05 có hai mục tiêu nên thêm một.

## Mô hình và quyền

**10. Actor có phải luôn là người?**

SMTP là dịch vụ ngoài tham gia gửi thư. Bộ lập lịch nằm trong ứng dụng. Xem Ch.5 tr.22.

**11. Use Case khác Activity ở đâu?**

UC04 cho biết ai đặt lịch và mục tiêu gì. AD01 cho biết điều kiện nào dẫn đến thành công hay từ chối.

**12. Vì sao không nối mọi UC với đăng nhập?**

Phiên có thể đã tồn tại. Yêu cầu phiên hợp lệ là tiền điều kiện, không buộc đăng nhập lại. Ch.5 tr.23.

**13. Mũi tên include chỉ về đâu?**

Từ ca dùng đến hành vi bắt buộc dùng chung. Nhóm chưa cần tách một thao tác nội bộ như kiểm tra giờ thành UC.

**14. Extend khác gì nhánh thay thế?**

Extend hướng từ UC mở rộng tới UC gốc tại điểm mở rộng. Mất chỗ là nhánh 6a bên trong UC04. Ch.5 tr.21–23.

**15. Tại sao không dùng kế thừa giữa BN và LT?**

Cùng đặt được lịch không có nghĩa LT có mọi quyền riêng của BN, chẳng hạn đánh giá lần khám.

**16. Vì sao UC17 có hai vai trò?**

BS đề nghị nghỉ ca, QT xét duyệt. BS không tự duyệt.

**17. Đặt xong đã được xác nhận chưa?**

Chưa. UC04 tạo Chờ xác nhận, UC08 mới chuyển Đã xác nhận.

**18. Khi nào được cấp số?**

LT kiểm tra đúng người, đúng lịch đã xác nhận và chưa có số. Phạm vi đánh số còn chờ chốt.

**19. Khi nào ghi Vắng mặt?**

Cuối ngày, lịch còn chờ hoặc đã xác nhận nhưng chưa check-in. Không đổi lịch đã hủy.

**20. Lưu kết quả lỗi thì sao?**

Giữ Đã check-in. BS phải lưu thành công mới chuyển Hoàn thành.

**21. Tái khám có chắc tạo lịch mới?**

F13 yêu cầu hẹn tái khám. Lịch riêng hay lời dặn vẫn cần nhóm duyệt.

## Quy tắc và ca biên

**22. Ca 8 đến 10 giờ có mấy khung?**

Bốn khung, bắt đầu lúc 8 giờ, 8 giờ 30, 9 giờ và 9 giờ 30.

**23. Vì sao phải kiểm tra cả phòng?**

Hai bác sĩ khác nhau vẫn không thể cùng dùng một phòng trùng ca. BR09 chặn từng loại xung đột.

**24. Hai bác sĩ khác nhau có thể nhận cùng BN lúc 9 giờ?**

Không. BR02 bảo vệ cả thời gian của bệnh nhân.

**25. Vì sao tra cứu thấy trống vẫn đặt lỗi?**

Dữ liệu có thể thay đổi giữa tra cứu và ghi. Nhánh 6a yêu cầu tải lại khung.

**26. Chống trùng đồng thời bằng cách nào?**

Đề xuất kiểm tra và giữ chỗ nguyên tử ở máy chủ. Cách khóa cụ thể chờ TV2. F04-10 yêu cầu tải lại thấy đúng một lịch.

**27. Đúng 30 ngày có đặt được không?**

Có nếu còn chỗ và thỏa điều kiện khác. Quy đổi sang khoảng thời gian thực theo giờ Việt Nam là [ĐX].

**28. Hẹn 10 giờ, 8 giờ 01 có đổi được không?**

BN chỉ còn 119 phút nên không được. Đúng 8 giờ đủ 120 phút. Ch.7 tr.20–21.

**29. Đổi giờ mới thất bại thì sao?**

Không trả chỗ cũ trước khi giữ được chỗ mới. Cần kiểm tra lại lịch sau lỗi.

**30. LT có được bỏ qua hạn hai giờ?**

BR04 quy định cho BN. Chưa có căn cứ để khẳng định quyền ngoại lệ của LT.

## Phản biện nâng cao

**31. Mốc 24 giờ áp dụng cho ai?**

Áp dụng với báo bận của BS sau khi QT duyệt. Từ 24 giờ hủy và email, dưới mốc đó LT gọi.

**32. Duyệt muộn làm đổi nhánh thì tính sao?**

BA đề xuất tính từ lúc báo đến từng giờ khám. Cần nhóm quyết định, nên ca biên cho duyệt ngay.

**33. Nhắc ngày trước có phải đúng 24 giờ?**

Không. BR05 xét ngày liền trước. BR06 và BR07 xét khoảng báo trước của từng lịch.

**34. Làm sao kết thúc vòng lặp báo bận?**

Mỗi lượt loại một lịch khỏi tập cần xét. Lỗi liên hệ được ghi riêng [ĐX]. Hết tập thì dừng.

**35. Vì sao không dùng fork và join?**

Hai nhánh gọi và gửi thư loại trừ nhau cho cùng một lịch. Dùng quyết định và gộp luồng.

**36. CD01 khác ERD thế nào?**

Lớp Ca có thuộc tính và thao tác phân công. ERD mô tả dữ liệu và quan hệ lưu trữ do TV2 thiết kế. Xem Ch.5 tr.24–26.

**37. Bội số nhiều lịch cho một khung có trái BR01?**

Có thể giữ lịch sử lịch đã hủy. Chỉ một lịch được giữ chỗ tại cùng thời điểm.

**38. RTM giúp gì khi sửa quy tắc?**

Từ BR04 tra UC05a và UC05b rồi AD02, AD03 và F05-7. Chiều ngược, từ tiêu chí tìm lại F05. Ch.4 tr.31–32, Ch.5 tr.32–35.

**39. Tiêu chí chấp nhận có phải kết quả kiểm thử?**

Không. AC nêu kỳ vọng. Cần mã ca, bản chạy, dữ liệu và kết quả thực tế mới kết luận. Ch.7 tr.18–21.

**40. Có thể dùng health để chứng minh đặt lịch?**

Chỉ đối chiếu được tình trạng ứng dụng và kết nối dữ liệu. Chưa chứng minh có bảng lịch hay giao dịch đặt.

**41. Thiếu gì để bảo vệ đủ sáu phần?**

Cần ERD và schema của Huy, kết quả kiểm thử của Hiệp và Duy, bản tích hợp để Dũng demo trực tiếp.
