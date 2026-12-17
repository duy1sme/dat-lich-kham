# Nhật ký hoàn thiện báo cáo của Nhóm 3

Ngày cập nhật 17/12/2026 · Học phần Công nghệ phần mềm CSE1531 · Lớp 261SE30202

## Phiên bản và phạm vi

- Mốc nguồn đồng bộ là [commit d76d71b](https://github.com/duy1sme/dat-lich-kham/tree/d76d71b) trên nhánh `main` (đã bao gồm mã nguồn hoàn chỉnh, đặc tả, `ket_qua_kiem_thu/Testdesign_CNPM_DatLichKhamBenh.xlsx`, `ket_qua_kiem_thu/test-report_2.xlsx` và `test.zip`). Nhánh tài liệu là `ba/tai-lieu`.
- Chuyển báo cáo từ bản cá nhân (`A50403_LeHaiNam_BaoCaoBA_Final`) sang bản báo cáo chung của **Nhóm 3** (`Nhom3_BaoCaoCNPM_Final.docx` và `Nhom3_BaoCaoCNPM_Final.pdf`).

## Tệp bàn giao

| Tệp | Nội dung |
|---|---|
| [Báo cáo Word](Nhom3_BaoCaoCNPM_Final.docx) | Báo cáo 7 chương, 3 phụ lục của Nhóm 3 theo chuẩn định dạng CS102. |
| [Bản PDF](Nhom3_BaoCaoCNPM_Final.pdf) | Xuất trực tiếp từ Word sau khi cập nhật toàn bộ trường tự động (14 trang đầu và 118 trang nội dung đánh số từ Chương 1, tổng 132 trang). |
| [Sơ đồ tổng hợp](SoDoUML_Nhom3_Final.drawio) | 37 trang vẽ bằng Draw.io có đối tượng và đường nối chỉnh sửa được. |
| [Nguồn và ảnh sơ đồ](SoDoUML_Nhom3_Final.zip) | 10 thư mục, 37 bộ Draw.io, SVG và PNG. |
| `DanhSachThayDoi.md` | Nhật ký thay đổi, minh chứng và kết quả xác minh. |

## Các nội dung đã cập nhật và rà soát

1. **Trang bìa đúng mẫu báo cáo đính kèm & sửa lỗi tràn khung sang Chương 1:**
   - Dựng lại trang bìa theo mẫu báo cáo `BÁO CÁO BÀI TẬP`: khung viền đôi đen đối xứng (`thinThickSmallGap` / `thickThinSmallGap`, `sz="24"`, `color="000000"`, `display="firstPage"`, căn cân đều theo khối chữ) **chỉ áp dụng cho trang 1**, gỡ hoàn toàn `<w:pgBorders>` ở Section 1 trở đi để `CHƯƠNG 1` và các trang nội dung không bị dính khung bìa.
   - Đầy đủ thông tin: `BỘ GIÁO DỤC VÀ ĐÀO TẠO`, `TRƯỜNG ĐẠI HỌC THĂNG LONG`, đường kẻ mảnh dài 2,5 cm, logo TLU, `BÁO CÁO BÀI TẬP LỚN / CÔNG NGHỆ PHẦN MỀM`, `HỆ THỐNG QUẢN LÝ / ĐẶT LỊCH KHÁM BỆNH`, bảng thông tin 2 cột không viền in hoa đậm gồm `GIẢNG VIÊN HƯỚNG DẪN: THS. TÂN VĂN SƠN`, `NHÓM: 3`, đủ 5 sinh viên (`A50059 – BÙI THẾ DUY (NHÓM TRƯỞNG)`, `A50403 – LÊ HẢI NAM`, `A50236 – ĐÀM QUANG DŨNG`, `A50122 – PHẠM GIA HUY`, `A50045 – NGUYỄN QUANG HIỆP`), `MÔN: CÔNG NGHỆ PHẦN MỀM (CSE1531)`, `LỚP: 261SE30202`, và `HÀ NỘI – 2026` gọn trong trang 1.
2. **Mục lục và danh mục tự động cập nhật trong Word (`<w:sdt>`):**
   - Bọc cả 3 khối `MỤC LỤC` (`TOC \o "1-3" \h \z \u \t "BA End,1"`), `DANH MỤC BẢNG BIỂU` (`TOC \h \z \c "Bảng"`) và `DANH MỤC HÌNH ẢNH` (`TOC \h \z \c "Hình"`) bằng Content Control chuẩn của Word (`<w:sdt>` / `docPartGallery="Table of Contents"`), cho phép bấm trực tiếp nút **Update Table...** trên khung mục lục khi mở trong Microsoft Word.
   - Đổi toàn bộ nhãn tự động sang tiếng Việt (`SEQ Bảng` = 73 bảng, `SEQ Hình` = 44 hình, `STYLEREF 1 \s` = 99 trường) và xác minh 232/232 liên kết (`PAGEREF`) trỏ đúng trang đích.
3. **Chuẩn hóa toàn bộ Style theo CS102 & bảng đen-trắng:**
   - Khổ A4 dọc (`21 × 29,7 cm`), lề trên/dưới `2 cm`, trái `3 cm`, phải `1,5 cm`, Header/Footer `1 cm`.
   - Times New Roman 13 pt đen `#000000`, giãn dòng `1,3`, đầy đủ style `Normal`, `DoanVB` (thụt dòng đầu `1 cm`), `Tru` (bullet `−` ở `1 cm`, chữ/tab `1,5 cm`, thụt treo `0,5 cm`), `Cong` (bullet `+` ở `1,5 cm`, chữ/tab `2 cm`, thụt treo `0,5 cm`), `Heading 1/2/3` gắn Multilevel List (`CHƯƠNG 1.` / `1.1.` / `1.1.1.`, tab `3 / 1 / 1,25 cm`), `Caption` (13 pt nghiêng căn giữa `6/6 pt`), `TOC 1/2/3` và `Table of Figures`.
   - Toàn bộ 75 bảng nội dung đều đen-trắng (0 ô tô màu `w:shd`), tự lặp tiêu đề (`tblHeader=true`) và không cắt ngang dòng (`cantSplit`).
4. **Xử lý liền mạch dàn trang & loại bỏ khoảng trống thừa:**
   - Gỡ các chuỗi `keep_with_next` dài trên đoạn dẫn trước hình, bỏ các lệnh ngắt trang cứng thừa ở Chương 5 và Chương 7, điều chỉnh chiều cao tối đa hợp lý cho `BFD01`, `ARC01` và các sơ đồ để loại bỏ khoảng trống nửa trang trước mục `3.4`, Chương 4 và Chương 5.
   - Gọn toàn bộ `PHỤ LỤC C` trên 1 trang cuối (trang 118), loại bỏ trang trắng sau `MỤC LỤC` và 2 dòng tràn cuối Chương 5 (0 trang trắng trong toàn bộ 132 trang).
5. **Phần mở đầu, nội dung nghiệp vụ, sơ đồ Draw.io và kiểm thử thực tế:**
   - Không có **Lời cam đoan** và không có **Tài liệu tham khảo** (0 trích dẫn `[1]..[15]`).
   - Giữ đủ 5 thành viên trong **Bảng phân công nhiệm vụ**, 22 đặc tả UC (đủ 15 trường), 97 mã AC, 114 thuộc tính từ điển dữ liệu, 37 sơ đồ Draw.io và kết quả kiểm thử thực tế từ `ket_qua_kiem_thu/test-report_2.xlsx` (**179/179 TC đã chạy: 138 Đạt / 77,1%, 41 Lỗi `BUG-001`–`BUG-041`**).
