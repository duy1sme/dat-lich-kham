# Bàn giao phần phân tích nghiệp vụ · Nhóm 3

**Lê Hải Nam · A50403 · TV1**  
Trường Đại học Thăng Long · Công nghệ phần mềm – CSE1531 · ThS. Tân Văn Sơn  
Ngày rà soát 14/12/2026 · Nhánh ba/tai-lieu · Mốc mã 632ac04 cùng các tệp chưa commit tại máy.

Bộ tài liệu BA đã được đối chiếu. Nhóm còn thiếu bằng chứng cho phần cơ sở dữ liệu, kết quả kiểm thử và demo tích hợp. Sáu mục thuyết trình được giữ theo phân công. Đây là báo cáo chuyên môn của TV1, chưa thay thế quyển tổng hợp của nhóm.

## 1. Những phần được giữ lại

Phạm vi một phòng khám nhiều chuyên khoa, 19 chức năng, 4 yêu cầu phi chức năng, 10 quy tắc, bốn vai trò và dịch vụ gửi thư đã có căn cứ trong tài liệu nhóm. Giữ mã F, cách tách F01 và F05, chín hoạt động, năm hình giao diện minh họa, hướng dẫn từng vai trò, mẫu A50403 và hệ thống màu của slide. Không thêm thanh toán. Không thay đổi các nguyên mẫu của thành viên khác.

## 2. Chênh lệch phát hiện

SRS cũ đặt các phần cùng cấp, một số xử lý và lỗi cần tra chéo. Đặc tả chưa đánh số đầy đủ, thiếu điểm mở rộng và bước trở về. Sơ đồ tổng quan chỉ nối một vai trò với đăng nhập. Hoạt động có nhãn vai trò nhưng chưa chia làn rõ, cần thể hiện bác sĩ thực hiện khám trước khi lưu. Thiếu mô hình lớp, hai tương tác và liên kết đến tiêu chí. Bộ slide chưa bố trí riêng tổng quan và demo. Xem [14 dòng đối chiếu P0–P2](doi-chieu-bai-giang.md).

## 3. Nội dung đã sửa và cơ sở lựa chọn

- SRS theo ba phần, mỗi F có mười trường. Danh sách ưu tiên MoSCoW là [ĐX], không đổi phạm vi hay Sprint đã giao. Tách giả định khỏi dữ kiện nguồn.
- Đặc tả có 12 trường, dùng mã bước cho nhánh a và b. Nêu rõ vai trò người nhận thư, phân biệt SMTP với tác vụ tự động. Giữ đăng nhập trong tiền điều kiện khi phiên hợp lệ đã đủ.
- Phân làn chín Activity. AD04 bàn giao lượt Đã check-in cho AD05. Chỉ lưu kết quả thành công mới hoàn thành. AD07 duyệt trước, xử lý từng lịch, loại lịch đã xét để kết thúc vòng lặp.
- Bổ sung lớp nghiệp vụ và hai sơ đồ tuần tự dưới dạng đề xuất trong Phụ lục A. Không suy diễn cấu trúc bảng, API hoặc lớp Java. RTM nối từ F đến UC, AD, BR, AC và mô hình, có chỉ mục tra ngược. Những cột chưa có bằng chứng được ghi rõ.
- Bổ sung các mốc 29/30/31 ngày, 119/120/121 phút và 1.439/1.440/1.441 phút. Tách bốn mức kiểm thử. Chương 5 của báo cáo có thêm tình huống theo một lịch qua bốn vai trò và bảng các quyết định có thể đổi kết quả nghiệm thu.
- Báo cáo theo sáu chương của TV1, kèm kết luận, tài liệu tham khảo và phụ lục. Giữ 13 slide. Các sơ đồ ở slide 4–8 là trích đoạn vẽ bằng đối tượng PowerPoint cho dễ đọc. Bản đầy đủ nằm trong Word và các tệp Draw.io. Slide 9–12 ghi tình trạng bằng chứng của nhóm.

## 4. Căn cứ đã đối chiếu

Trang tính từ đầu từng PDF trong thư mục “mãu và data bài giảng”. Có tám chương 1, 2, 4–9, không có tệp Chương 3. Các bản trùng của ba tài liệu nhóm và bản ở Downloads có cùng nội dung theo SHA-256. Ưu tiên sáu nội dung bảo vệ và phạm vi nhóm, dùng phương pháp bài giảng khi áp dụng cho đề tài, tra mã nguồn để đánh giá mức triển khai.

| Tài liệu | Trang PDF | Áp dụng |
|---|---|---|
| BTL Quản lí đặt lịch khám bệnh, Tổng quan đề tài, Phân công nhóm 5 người | 1–4, 1–2, 1–6 tương ứng | Phạm vi, quy tắc và trách nhiệm. Nguồn từng F ở bảng đối chiếu. |
| Ch.1 Phần mềm và kỹ nghệ phần mềm | 5–6 | Tiêu chí tổng thể và quyển báo cáo nhóm. Cần ghép các phần chuyên môn khi nộp chung. |
| Ch.2 Tiến trình phần mềm | 14–15 | Tách đặc tả, thiết kế, cài đặt và kiểm thử. |
| Ch.4 Kỹ nghệ yêu cầu | 20–28, 31–32, 35, 37 | Cấu trúc, chất lượng SRS, truy vết hai chiều, MoSCoW và tác động thay đổi. |
| Ch.5 Kỹ nghệ mô hình hoá hệ thống | 20–23, 24–27, 32–35, 39 | Bảng 5.1, biên, tác nhân, sơ đồ lớp, tuần tự và RTM. |
| Ch.6 Thiết kế phần mềm, tái sử dụng | 43 | Phân biệt mô hình phân tích với thiết kế kỹ thuật của nhóm. |
| Ch.7 Cài đặt và kiểm thử phần mềm | 18–21, 44 | Phân lớp, biên, mức kiểm thử, minh chứng cần nhận. |
| Ch.8 Tiến hoá phần mềm | 46 | Phần quản lý thay đổi, phiên bản và bảo trì thuộc hồ sơ chung. |
| Ch.9 Ứng dụng công cụ AI trong công nghệ phần mềm | 33, 35 | Kiểm tra đầu ra chung, lịch sử Git, kiểm thử và trình diễn. |
| [OMG UML 2.5.1](https://www.omg.org/spec/UML/2.5.1) | Chương 15, 17 và 18 của chuẩn | Nguồn bổ sung cho ký pháp, nhất là nút hoạt động và phân làn. |

## 5. Danh sách tệp

So với 99 tệp docs trước đợt sửa, có 18 tệp mới và 69 tệp thay đổi theo nội dung nhị phân. Không mất tệp cũ. Danh sách từng đường dẫn ở cuối trang. Bản dự phòng trước chỉnh sửa nằm tại target/ba-review/before.zip trong máy làm việc. Bản này nằm ngoài bộ nộp, có thể mất khi dọn thư mục build.

## 6. Kiểm tra thực tế

| Phạm vi | Kết quả quan sát |
|---|---|
| Tài liệu yêu cầu | Đủ F01–F19, NFR01–04, BR01–10. 22 dòng RTM theo UC. 97 mã tiêu chí riêng xuất hiện trong báo cáo. Đây là thiết kế, chưa chạy nghiệp vụ. |
| UML | 5 Use Case, 9 Activity, 1 lớp và 2 tuần tự. Mỗi hình có Draw.io, SVG, PNG và PlantUML. Đã đọc mô hình đối tượng, kiểm tra các đầu nối, tính tới được nút kết thúc và điều kiện nhánh trong 9 Activity. Đã so khớp liên kết Use Case và kiểm tra cú pháp 17 nguồn PlantUML bằng Java. Ảnh xuất từ mô hình Draw.io qua trình kết xuất diagrams.net cục bộ. |
| Word và PDF | Word mở, cập nhật trường và xuất 86 trang A4, gồm 6 trang đầu và 80 trang đánh số. 22 hình nghiệp vụ, thêm logo bìa, 75 bảng. So khớp 22 bảng đặc tả với dữ liệu nguồn. Kiểm tra đủ 62 mục lục, 22 mục hình và 75 mục bảng theo số trang thực. Có đủ 5 wireframe và hướng dẫn 4 vai trò. |
| Trình bày | Đã render và xem các trang dạng thu nhỏ, kiểm tra riêng các vị trí cần sửa. Đã chỉnh đường nối lớp, nhãn nhánh, trang trắng, phần cuối mục lục, vị trí chú thích demo và nền slide cuối. Lần kiểm tra cuối không ghi nhận trang trắng, hình vượt lề, lỗi tham chiếu hoặc thuật ngữ lạc đề đã rà. |
| PowerPoint | Đã mở và xuất bằng PowerPoint. Đã xem 13 trang PDF. 13 ghi chú khớp lời thoại Markdown và kịch bản PDF 5 trang. Phần Nam từ slide 2 đến 8 khớp tài liệu ôn gồm 41 câu hỏi. |
| Giới hạn | Chưa chạy thử nghiệm chức năng, chưa đo hiệu năng, chưa có bài test đồng thời hay demo tích hợp. Không kết luận đạt nghiệm thu. Không cài thêm công cụ, sửa backend, database, frontend, bộ test, commit, push hoặc merge. |

## 7. Các vấn đề còn tồn tại

- Cần chốt tự đăng ký, khôi phục mật khẩu, trường bắt buộc, cách tính 30 ngày và quyền thao tác sát giờ của LT. Xác nhận lại sau đổi, thời điểm gửi nhắc, lịch cùng ngày, phạm vi cấp số và quy trình khách trực tiếp cũng còn mở.
- Chốt lịch tái khám độc lập hay lời dặn, thời điểm mở khung, quy tắc ca lẻ, trường hợp duyệt báo bận muộn, liên lạc thất bại, thời điểm hủy nhánh gấp và thang đánh giá. Xem SRS mục 2.6 và báo cáo mục 5.28.
- GET /api/health và trang trạng thái chỉ cho thấy có mã kiểm tra kết nối. Chưa có bằng chứng chạy các chức năng F01–F19. Mẫu tĩnh không được dùng làm demo. Các liên kết thật tới API, bảng và Test Case còn chờ dữ liệu.
- Hình thu nhỏ dùng cho rà bố cục, chưa kiểm chứng trên máy chiếu hoặc bản in giấy. Bộ tài liệu trong máy chưa được đưa lên remote.

## 8. Phần cần các thành viên bổ sung

| Người phụ trách | Đầu ra cần nhận và vị trí cập nhật |
|---|---|
| TV2 · Phạm Gia Huy · A50122 | ERD, schema và API nghiệp vụ, cơ chế ngăn trùng và phân quyền. Đối chiếu RTM và slide 9. |
| TV3 · Đàm Quang Dũng · A50236 | Bản tích hợp, dữ liệu và tài khoản demo an toàn theo bốn vai trò, xác minh hướng dẫn bằng màn hình thật. Cập nhật slide 11–12. |
| TV4 · Nguyễn Quang Hiệp · A50045 | Mã Test Case, dữ liệu, điều kiện chạy, kết quả và lỗi để nối RTM, thay phần minh chứng còn thiếu ở slide 10. |
| TV5 · Bùi Thế Duy · A50059 | Phối hợp thiết kế dữ liệu, kiểm thử tích hợp, duyệt [ĐX], tổng hợp hồ sơ nhóm. Đối chiếu yêu cầu test tự động, CI, độ bao phủ, phiên bản, bảo trì và nhật ký công cụ theo các hạng mục bài giảng. Chốt mở đầu, kết luận và khả năng demo. |

## 9. Mở sản phẩm

- [Word](../bao-cao/Bao-cao-BA-Le-Hai-Nam-A50403.docx) · [PDF báo cáo](../bao-cao/Bao-cao-BA-Le-Hai-Nam-A50403.pdf)
- [Phân tích](../01-phan-tich.md) · [SRS](../SRS.md) · [Nguồn từng F](../doi-chieu.md) · [Tiêu chí](../acceptance.md) · [RTM](../RTM.md)
- [Sơ đồ Use Case](../02-usecase/README.md) · [Đặc tả](../02-usecase/dac-ta-usecase.md) · [Activity](../03-activity/README.md) · [Lớp và tuần tự](../phu-luc/README.md)
- [Wireframe](../wireframe/README.md) · [Hướng dẫn](../huong-dan.md)
- [PowerPoint](../thuyet-trinh/slides/slide.pptx) · [PDF slide](../thuyet-trinh/slides/slide.pdf) · [Lời thoại](../thuyet-trinh/kich-ban/kich-ban.md) · [Kịch bản PDF](../thuyet-trinh/kich-ban/Kich-ban-BA.pdf) · [Ôn tập BA](../thuyet-trinh/kich-ban/on-tap-bao-ve-BA.md)

### Tệp mới

- [bao-cao/Bao-cao-BA-Le-Hai-Nam-A50403.pdf](../bao-cao/Bao-cao-BA-Le-Hai-Nam-A50403.pdf)
- [phu-luc/cd-01.drawio](../phu-luc/cd-01.drawio)
- [phu-luc/cd-01.png](../phu-luc/cd-01.png)
- [phu-luc/cd-01.puml](../phu-luc/cd-01.puml)
- [phu-luc/cd-01.svg](../phu-luc/cd-01.svg)
- [phu-luc/README.md](../phu-luc/README.md)
- [phu-luc/sd-01.drawio](../phu-luc/sd-01.drawio)
- [phu-luc/sd-01.png](../phu-luc/sd-01.png)
- [phu-luc/sd-01.puml](../phu-luc/sd-01.puml)
- [phu-luc/sd-01.svg](../phu-luc/sd-01.svg)
- [phu-luc/sd-02.drawio](../phu-luc/sd-02.drawio)
- [phu-luc/sd-02.png](../phu-luc/sd-02.png)
- [phu-luc/sd-02.puml](../phu-luc/sd-02.puml)
- [phu-luc/sd-02.svg](../phu-luc/sd-02.svg)
- [review/bao-cao-sau-chinh-sua.md](../review/bao-cao-sau-chinh-sua.md)
- [review/doi-chieu-bai-giang.md](../review/doi-chieu-bai-giang.md)
- [RTM.md](../RTM.md)
- [thuyet-trinh/kich-ban/on-tap-bao-ve-BA.md](../thuyet-trinh/kich-ban/on-tap-bao-ve-BA.md)

### Tệp đã sửa

- [01-phan-tich.md](../01-phan-tich.md)
- [02-usecase/dac-ta-usecase.md](../02-usecase/dac-ta-usecase.md)
- [02-usecase/README.md](../02-usecase/README.md)
- [02-usecase/so-do/uc-00-tong-quat.drawio](../02-usecase/so-do/uc-00-tong-quat.drawio)
- [02-usecase/so-do/uc-00-tong-quat.png](../02-usecase/so-do/uc-00-tong-quat.png)
- [02-usecase/so-do/uc-00-tong-quat.puml](../02-usecase/so-do/uc-00-tong-quat.puml)
- [02-usecase/so-do/uc-00-tong-quat.svg](../02-usecase/so-do/uc-00-tong-quat.svg)
- [02-usecase/so-do/uc-01-tai-khoan-benh-nhan.drawio](../02-usecase/so-do/uc-01-tai-khoan-benh-nhan.drawio)
- [02-usecase/so-do/uc-01-tai-khoan-benh-nhan.png](../02-usecase/so-do/uc-01-tai-khoan-benh-nhan.png)
- [02-usecase/so-do/uc-01-tai-khoan-benh-nhan.puml](../02-usecase/so-do/uc-01-tai-khoan-benh-nhan.puml)
- [02-usecase/so-do/uc-01-tai-khoan-benh-nhan.svg](../02-usecase/so-do/uc-01-tai-khoan-benh-nhan.svg)
- [02-usecase/so-do/uc-02-dat-lich-tiep-nhan.drawio](../02-usecase/so-do/uc-02-dat-lich-tiep-nhan.drawio)
- [02-usecase/so-do/uc-02-dat-lich-tiep-nhan.png](../02-usecase/so-do/uc-02-dat-lich-tiep-nhan.png)
- [02-usecase/so-do/uc-02-dat-lich-tiep-nhan.puml](../02-usecase/so-do/uc-02-dat-lich-tiep-nhan.puml)
- [02-usecase/so-do/uc-02-dat-lich-tiep-nhan.svg](../02-usecase/so-do/uc-02-dat-lich-tiep-nhan.svg)
- [02-usecase/so-do/uc-03-bac-si.drawio](../02-usecase/so-do/uc-03-bac-si.drawio)
- [02-usecase/so-do/uc-03-bac-si.png](../02-usecase/so-do/uc-03-bac-si.png)
- [02-usecase/so-do/uc-03-bac-si.puml](../02-usecase/so-do/uc-03-bac-si.puml)
- [02-usecase/so-do/uc-03-bac-si.svg](../02-usecase/so-do/uc-03-bac-si.svg)
- [02-usecase/so-do/uc-04-quan-tri-ca-bao-ban.drawio](../02-usecase/so-do/uc-04-quan-tri-ca-bao-ban.drawio)
- [02-usecase/so-do/uc-04-quan-tri-ca-bao-ban.png](../02-usecase/so-do/uc-04-quan-tri-ca-bao-ban.png)
- [02-usecase/so-do/uc-04-quan-tri-ca-bao-ban.puml](../02-usecase/so-do/uc-04-quan-tri-ca-bao-ban.puml)
- [02-usecase/so-do/uc-04-quan-tri-ca-bao-ban.svg](../02-usecase/so-do/uc-04-quan-tri-ca-bao-ban.svg)
- [03-activity/README.md](../03-activity/README.md)
- [03-activity/so-do-01/ad-01-dat-lich.drawio](../03-activity/so-do-01/ad-01-dat-lich.drawio)
- [03-activity/so-do-01/ad-01-dat-lich.png](../03-activity/so-do-01/ad-01-dat-lich.png)
- [03-activity/so-do-01/ad-01-dat-lich.puml](../03-activity/so-do-01/ad-01-dat-lich.puml)
- [03-activity/so-do-01/ad-01-dat-lich.svg](../03-activity/so-do-01/ad-01-dat-lich.svg)
- [03-activity/so-do-02/ad-02-doi-lich.drawio](../03-activity/so-do-02/ad-02-doi-lich.drawio)
- [03-activity/so-do-02/ad-02-doi-lich.png](../03-activity/so-do-02/ad-02-doi-lich.png)
- [03-activity/so-do-02/ad-02-doi-lich.puml](../03-activity/so-do-02/ad-02-doi-lich.puml)
- [03-activity/so-do-02/ad-02-doi-lich.svg](../03-activity/so-do-02/ad-02-doi-lich.svg)
- [03-activity/so-do-02/ad-03-huy-lich.drawio](../03-activity/so-do-02/ad-03-huy-lich.drawio)
- [03-activity/so-do-02/ad-03-huy-lich.png](../03-activity/so-do-02/ad-03-huy-lich.png)
- [03-activity/so-do-02/ad-03-huy-lich.puml](../03-activity/so-do-02/ad-03-huy-lich.puml)
- [03-activity/so-do-02/ad-03-huy-lich.svg](../03-activity/so-do-02/ad-03-huy-lich.svg)
- [03-activity/so-do-03/ad-04-tiep-nhan.drawio](../03-activity/so-do-03/ad-04-tiep-nhan.drawio)
- [03-activity/so-do-03/ad-04-tiep-nhan.png](../03-activity/so-do-03/ad-04-tiep-nhan.png)
- [03-activity/so-do-03/ad-04-tiep-nhan.puml](../03-activity/so-do-03/ad-04-tiep-nhan.puml)
- [03-activity/so-do-03/ad-04-tiep-nhan.svg](../03-activity/so-do-03/ad-04-tiep-nhan.svg)
- [03-activity/so-do-03/ad-05-lich-bac-si.drawio](../03-activity/so-do-03/ad-05-lich-bac-si.drawio)
- [03-activity/so-do-03/ad-05-lich-bac-si.png](../03-activity/so-do-03/ad-05-lich-bac-si.png)
- [03-activity/so-do-03/ad-05-lich-bac-si.puml](../03-activity/so-do-03/ad-05-lich-bac-si.puml)
- [03-activity/so-do-03/ad-05-lich-bac-si.svg](../03-activity/so-do-03/ad-05-lich-bac-si.svg)
- [03-activity/so-do-04/ad-06-tao-phan-cong-ca.drawio](../03-activity/so-do-04/ad-06-tao-phan-cong-ca.drawio)
- [03-activity/so-do-04/ad-06-tao-phan-cong-ca.png](../03-activity/so-do-04/ad-06-tao-phan-cong-ca.png)
- [03-activity/so-do-04/ad-06-tao-phan-cong-ca.puml](../03-activity/so-do-04/ad-06-tao-phan-cong-ca.puml)
- [03-activity/so-do-04/ad-06-tao-phan-cong-ca.svg](../03-activity/so-do-04/ad-06-tao-phan-cong-ca.svg)
- [03-activity/so-do-05/ad-07-bao-ban.drawio](../03-activity/so-do-05/ad-07-bao-ban.drawio)
- [03-activity/so-do-05/ad-07-bao-ban.png](../03-activity/so-do-05/ad-07-bao-ban.png)
- [03-activity/so-do-05/ad-07-bao-ban.puml](../03-activity/so-do-05/ad-07-bao-ban.puml)
- [03-activity/so-do-05/ad-07-bao-ban.svg](../03-activity/so-do-05/ad-07-bao-ban.svg)
- [03-activity/so-do-06/ad-08-dang-ky.drawio](../03-activity/so-do-06/ad-08-dang-ky.drawio)
- [03-activity/so-do-06/ad-08-dang-ky.png](../03-activity/so-do-06/ad-08-dang-ky.png)
- [03-activity/so-do-06/ad-08-dang-ky.puml](../03-activity/so-do-06/ad-08-dang-ky.puml)
- [03-activity/so-do-06/ad-08-dang-ky.svg](../03-activity/so-do-06/ad-08-dang-ky.svg)
- [03-activity/so-do-06/ad-09-dang-nhap.drawio](../03-activity/so-do-06/ad-09-dang-nhap.drawio)
- [03-activity/so-do-06/ad-09-dang-nhap.png](../03-activity/so-do-06/ad-09-dang-nhap.png)
- [03-activity/so-do-06/ad-09-dang-nhap.puml](../03-activity/so-do-06/ad-09-dang-nhap.puml)
- [03-activity/so-do-06/ad-09-dang-nhap.svg](../03-activity/so-do-06/ad-09-dang-nhap.svg)
- [acceptance.md](../acceptance.md)
- [bao-cao/Bao-cao-BA-Le-Hai-Nam-A50403.docx](../bao-cao/Bao-cao-BA-Le-Hai-Nam-A50403.docx)
- [huong-dan.md](../huong-dan.md)
- [SRS.md](../SRS.md)
- [thuyet-trinh/kich-ban/Kich-ban-BA.pdf](../thuyet-trinh/kich-ban/Kich-ban-BA.pdf)
- [thuyet-trinh/kich-ban/kich-ban.md](../thuyet-trinh/kich-ban/kich-ban.md)
- [thuyet-trinh/README.md](../thuyet-trinh/README.md)
- [thuyet-trinh/slides/slide.pdf](../thuyet-trinh/slides/slide.pdf)
- [thuyet-trinh/slides/slide.pptx](../thuyet-trinh/slides/slide.pptx)
