# Nhật ký hoàn thiện báo cáo của Nhóm 3

Ngày cập nhật 17/12/2026 · Học phần Công nghệ phần mềm CSE1531 · Lớp 261SE30202

## Phiên bản và phạm vi

- Mốc nguồn đồng bộ là [commit d76d71b](https://github.com/duy1sme/dat-lich-kham/tree/d76d71b) trên nhánh `main` (đã bao gồm mã nguồn hoàn chỉnh, đặc tả, `ket_qua_kiem_thu/Testdesign_CNPM_DatLichKhamBenh.xlsx`, `ket_qua_kiem_thu/test-report_2.xlsx` và `test.zip`). Nhánh tài liệu là `ba/tai-lieu`.
- Chuyển báo cáo từ bản cá nhân (`A50403_LeHaiNam_BaoCaoBA_Final`) sang bản báo cáo chung của **Nhóm 3** (`Nhom3_BaoCaoCNPM_Final.docx` và `Nhom3_BaoCaoCNPM_Final.pdf`).

## Tệp bàn giao

| Tệp | Nội dung |
|---|---|
| [Báo cáo Word](Nhom3_BaoCaoCNPM_Final.docx) | Báo cáo 7 chương, 3 phụ lục của Nhóm 3 theo chuẩn định dạng CS102. |
| [Bản PDF](Nhom3_BaoCaoCNPM_Final.pdf) | Xuất trực tiếp từ Word sau khi cập nhật toàn bộ trường tự động (14 trang đầu và 129 trang nội dung đánh số từ Chương 1). |
| [Sơ đồ tổng hợp](SoDoUML_Nhom3_Final.drawio) | 37 trang vẽ bằng Draw.io có đối tượng và đường nối chỉnh sửa được. |
| [Nguồn và ảnh sơ đồ](SoDoUML_Nhom3_Final.zip) | 10 thư mục, 37 bộ Draw.io, SVG và PNG. |
| `DanhSachThayDoi.md` | Nhật ký thay đổi, minh chứng và giới hạn xác minh. |

## Các nội dung đã cập nhật theo yêu cầu

1. **Trang bìa mới theo mẫu khóa luận:** Khung viền đôi xanh navy chỉ áp dụng cho trang 1, tiêu đề Trường Đại học Thăng Long – Khoa Công nghệ Thông tin kèm đường kẻ mảnh và logo TLU, tên học phần `CÔNG NGHỆ PHẦN MỀM – CSE1531`, đề tài `HỆ THỐNG QUẢN LÝ ĐẶT LỊCH KHÁM BỆNH`, `NHÓM THỰC HIỆN: NHÓM 3`, giảng viên hướng dẫn `ThS. Tân Văn Sơn`, danh sách đủ 5 thành viên (`A50059 – Bùi Thế Duy (Nhóm trưởng)`, `A50403 – Lê Hải Nam`, `A50236 – Đàm Quang Dũng`, `A50122 – Phạm Gia Huy`, `A50045 – Nguyễn Quang Hiệp`) và lớp `LHP: 261SE30202`.
2. **Phần mở đầu và kết thúc:** Đã bỏ **Lời cam đoan** và **Tài liệu tham khảo** (gỡ toàn bộ trích dẫn `[1]..[15]` trong văn bản). Cập nhật **Lời cảm ơn**, **Bảng phân công nhiệm vụ** đủ 5 thành viên theo đúng vai trò (`Bùi Thế Duy` – Nhóm trưởng, Tester; `Lê Hải Nam` – BA; `Đàm Quang Dũng` – Frontend; `Phạm Gia Huy` – Backend; `Nguyễn Quang Hiệp` – Tester) và **Lời mở đầu** theo góc nhìn Nhóm 3.
3. **Định dạng CS102 & bảng đen-trắng:** Dùng Times New Roman 13 pt (tiêu đề phần đầu 14 pt), khổ A4 lề trên/dưới 2 cm, trái 3 cm, phải 1,5 cm, giãn dòng 1,3, đầy đủ style `Normal`, `DoanVB`, `Tru`, `Cong`, `Heading 1/2/3` gắn Multilevel List; toàn bộ 75 bảng nội dung đều dùng viền đen không tô màu nền và tự lặp tiêu đề khi sang trang.
4. **Mục lục và danh mục tự động:** `MỤC LỤC`, `DANH MỤC BẢNG BIỂU` và `DANH MỤC HÌNH ẢNH` dùng trường tự động của Word (`TOC`, `Insert Caption`, `Table of Figures`) và đã cập nhật bằng Word trước khi xuất PDF.
5. **Sơ đồ Draw.io và kết quả kiểm thử thực tế:** Toàn bộ 37 sơ đồ trong báo cáo đều lấy từ nguồn Draw.io (gồm `AD01–AD09` đã dựng lại). Chương 6 và Chương 7 đã bổ sung kết quả chạy thực tế từ `ket_qua_kiem_thu/test-report_2.xlsx`: **179/179 TC đã chạy, 138 Đạt (77,1%), 41 Lỗi (`BUG-001` đến `BUG-041`)** trên 5 Sprint.
