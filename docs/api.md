# Thiết kế API: Đặt lịch khám bệnh

Người phụ trách: TV2 (Backend). Giao cho TV3 (Frontend) hạn ngày 2.
Tên bảng và cột xem `database/schema.sql`. Mã chức năng F01–F19 đối chiếu với `docs/01-phantich.md` của TV1.

## Quy ước chung

- Gốc: `http://localhost:8080/api`. Frontend do Spring Boot phục vụ cùng địa chỉ nên không cần cấu hình CORS.
- Dữ liệu gửi và nhận là JSON (`Content-Type: application/json`). Tên trường dạng camelCase.
- Ngày `yyyy-MM-dd`, giờ `HH:mm`, ngày giờ `yyyy-MM-dd'T'HH:mm:ss`. Múi giờ Asia/Ho_Chi_Minh.
- **Đăng nhập bằng session.** Gọi `POST /api/auth/dang-nhap` xong, trình duyệt tự giữ cookie `JSESSIONID`. Các lần gọi sau dùng `fetch(url, { credentials: 'same-origin' })`.
- Vai trò: `BENH_NHAN`, `LE_TAN`, `BAC_SI`, `QUAN_TRI`. Gọi sai vai trò → `403`.

### Lỗi trả về (mọi API dùng chung một dạng)

```json
{ "maLoi": "KHUNG_GIO_DA_DAT", "thongBao": "Khung giờ này vừa có người đặt, vui lòng chọn giờ khác." }
```

| HTTP | maLoi | Khi nào |
|---|---|---|
| 400 | `DU_LIEU_KHONG_HOP_LE` | Thiếu trường, sai định dạng. Có thêm `"truongLoi": {"email": "Email không hợp lệ"}` |
| 401 | `CHUA_DANG_NHAP` | Chưa đăng nhập hoặc session hết hạn |
| 401 | `SAI_TAI_KHOAN` | Sai email hoặc mật khẩu |
| 403 | `KHONG_CO_QUYEN` | Sai vai trò, hoặc xem lịch của người khác |
| 404 | `KHONG_TIM_THAY` | Không có bản ghi |
| 409 | `EMAIL_DA_TON_TAI` | Đăng ký trùng email |
| 409 | `KHUNG_GIO_DA_DAT` | Khung giờ đã có người đặt (kể cả khi 2 người bấm cùng lúc) |
| 409 | `KHUNG_GIO_KHONG_KHA_DUNG` | Khung giờ bị khoá, đã qua, hoặc ca bị hủy |
| 409 | `QUA_HAN_HUY` | Hủy hoặc đổi khi còn dưới 2 giờ đến giờ khám |
| 409 | `SAI_TRANG_THAI` | Chuyển trạng thái sai thứ tự (vd check-in lịch chưa xác nhận) |
| 409 | `DA_DANH_GIA` | Đánh giá lần thứ 2 |
| 409 | `CHUA_HOAN_THANH` | Đánh giá lịch chưa khám xong |

---

## F01: Đăng ký, đăng nhập, phân quyền

### `POST /api/auth/dang-ky` (ai cũng gọi được, chỉ tạo bệnh nhân)
```json
{ "email": "an@gmail.com", "matKhau": "123456", "hoTen": "Nguyễn Văn An", "soDienThoai": "0901234567" }
```
`201` → `{ "id": 5, "email": "an@gmail.com", "hoTen": "Nguyễn Văn An", "vaiTro": "BENH_NHAN" }`
Lỗi: `400`, `409 EMAIL_DA_TON_TAI`. Mật khẩu tối thiểu 6 ký tự.

### `POST /api/auth/dang-nhap`
```json
{ "email": "an@gmail.com", "matKhau": "123456" }
```
`200` → `{ "id": 5, "hoTen": "Nguyễn Văn An", "vaiTro": "BENH_NHAN" }` (frontend dựa vào `vaiTro` để hiện menu)
Lỗi: `401 SAI_TAI_KHOAN`; tài khoản bị khoá → `403 KHONG_CO_QUYEN`.

### `POST /api/auth/dang-xuat` → `204`
### `GET /api/auth/toi` → `200` như kết quả đăng nhập, hoặc `401` nếu chưa đăng nhập

## F02: Hồ sơ bệnh nhân (`BENH_NHAN`)

### `GET /api/benh-nhan/ho-so`
`200` →
```json
{ "hoTen": "Nguyễn Văn An", "email": "an@gmail.com", "soDienThoai": "0901234567",
  "ngaySinh": "1999-05-20", "gioiTinh": "NAM", "diaChi": "Hà Nội", "soBhyt": "DN4010123456789", "tienSuBenh": "" }
```
### `PUT /api/benh-nhan/ho-so`: gửi các trường như trên trừ `email` → `200` trả hồ sơ mới

## F03: Tra cứu (ai cũng gọi được)

### `GET /api/chuyen-khoa`
`200` → `[ { "id": 1, "ten": "Nội tổng quát" } ]`

### `GET /api/bac-si?chuyenKhoaId=1&ten=lan`
`200` →
```json
[ { "id": 2, "hoTen": "BS. Trần Thị Lan", "hocVi": "ThS", "chuyenKhoa": "Nội tổng quát",
    "phongKham": "P.204", "diemDanhGia": 4.6, "soDanhGia": 12 } ]
```

### `GET /api/bac-si/{id}/khung-gio?ngay=2026-12-20`
Chỉ trả khung giờ của ca có trạng thái `MO`, chưa qua giờ.
```json
[ { "id": 31, "gioBatDau": "08:00", "gioKetThuc": "08:30", "trangThai": "TRONG" },
  { "id": 32, "gioBatDau": "08:30", "gioKetThuc": "09:00", "trangThai": "DA_DAT" } ]
```

## F04–F06: Lịch hẹn của bệnh nhân (`BENH_NHAN`)

### `POST /api/lich-hen` (F04 đặt lịch)
```json
{ "khungGioId": 31, "lyDoKham": "Đau đầu kéo dài" }
```
`201` →
```json
{ "id": 100, "maLich": "LH20261220-0001", "trangThai": "CHO_XAC_NHAN",
  "ngay": "2026-12-20", "gioBatDau": "08:00", "bacSi": "BS. Trần Thị Lan", "phongKham": "P.204" }
```
Lỗi: `409 KHUNG_GIO_DA_DAT`, `409 KHUNG_GIO_KHONG_KHA_DUNG`.
Quy tắc: 2 request cùng khung giờ thì chỉ 1 thành công. Ràng buộc `UNIQUE (giu_cho_khung)` trong CSDL chặn việc này; backend bắt `DataIntegrityViolationException` rồi trả `409`.

### `PUT /api/lich-hen/{id}/doi` (F05 đổi lịch)
```json
{ "khungGioMoiId": 35 }
```
`200` → lịch mới (lịch cũ chuyển `DA_HUY`, lịch mới có `doiTuId` = id cũ). Hai việc làm trong cùng một transaction.
Lỗi: `409 QUA_HAN_HUY`, `409 KHUNG_GIO_DA_DAT`, `409 SAI_TRANG_THAI` (chỉ đổi được khi `CHO_XAC_NHAN` hoặc `DA_XAC_NHAN`).

### `POST /api/lich-hen/{id}/huy` (F05 hủy)
```json
{ "lyDo": "Bận việc đột xuất" }
```
`200` → `{ "id": 100, "trangThai": "DA_HUY" }`
Quy tắc: phải hủy **trước giờ khám ít nhất 2 giờ**, nếu không trả `409 QUA_HAN_HUY` với thông báo "Chỉ được hủy trước giờ khám ít nhất 2 giờ." (khớp TC-F05-01).

### `GET /api/lich-hen/cua-toi?trangThai=HOAN_THANH` (F06 lịch sử; bỏ `trangThai` để lấy tất cả)
`200` → mảng lịch hẹn, mới nhất trước. Mỗi phần tử như kết quả `POST /api/lich-hen`, thêm `"daDanhGia": true/false` và `"ketQua"` (nếu đã khám).

### `GET /api/lich-hen/{id}` → chi tiết 1 lịch (chỉ chủ lịch, lễ tân, bác sĩ của lịch đó)

## F07: Email (không có API riêng)
Backend tự gửi:
- khi lễ tân xác nhận: loại `XAC_NHAN`;
- 24 giờ trước giờ khám: loại `NHAC_LICH`, dùng `@Scheduled` chạy mỗi 15 phút;
- khi lịch bị hủy hoặc đổi: loại `HUY_LICH`, `DOI_LICH`.

Ghi vào bảng `email_da_gui`. Ràng buộc `UNIQUE (lich_hen_id, loai)` đảm bảo không gửi trùng.

## F08–F10, F18: Lễ tân (`LE_TAN`)

| Phương thức | Đường dẫn | Việc | Gửi | Trả về |
|---|---|---|---|---|
| GET | `/api/le-tan/lich-hen?ngay=2026-12-20&trangThai=CHO_XAC_NHAN&bacSiId=2` | Danh sách lịch trong ngày | | mảng lịch, kèm tên và số điện thoại bệnh nhân |
| POST | `/api/le-tan/lich-hen/{id}/xac-nhan` | F08 xác nhận | | `{id, trangThai: "DA_XAC_NHAN"}` |
| POST | `/api/le-tan/lich-hen/{id}/check-in` | F09 check-in | | `{id, trangThai: "DA_CHECK_IN", soThuTu: 3}` |
| GET | `/api/le-tan/hang-cho?ngay=2026-12-20&bacSiId=2` | F10 hàng chờ theo số thứ tự | | `[{soThuTu, maLich, hoTen, trangThai}]` |
| POST | `/api/le-tan/lich-hen/{id}/vang-mat` | Đánh dấu vắng | | `{id, trangThai: "VANG_MAT"}` |
| POST | `/api/le-tan/lich-hen/{id}/huy` | F18 lễ tân hủy | `{lyDo}` | `{id, trangThai: "DA_HUY"}` (không áp mốc 2 giờ) |
| GET | `/api/le-tan/bao-ban?trangThai=CHO_XU_LY` | F18 xem báo bận | | `[{id, bacSi, ngay, gioBatDau, lyDo, soLichBiAnhHuong}]` |
| POST | `/api/le-tan/bao-ban/{id}/xu-ly` | F18 duyệt báo bận | `{dongY: true}` | `{id, trangThai, soLichDaHuy}` |

Số thứ tự: cấp theo thứ tự check-in, đếm riêng cho từng bác sĩ trong từng ngày, bắt đầu từ 1.
Sai thứ tự trạng thái → `409 SAI_TRANG_THAI`.

## F11–F13, F17: Bác sĩ (`BAC_SI`)

| Phương thức | Đường dẫn | Việc | Gửi | Trả về |
|---|---|---|---|---|
| GET | `/api/bac-si/lich-kham?ngay=2026-12-20` | F11 lịch khám của tôi | | mảng lịch theo `soThuTu` |
| POST | `/api/bac-si/lich-hen/{id}/bat-dau` | F12 gọi khám | | `{id, trangThai: "DANG_KHAM"}` |
| POST | `/api/bac-si/lich-hen/{id}/ket-qua` | F13 nhập kết quả, kết thúc | `{trieuChung, chanDoan, chiDinh, ghiChu}` | `{id, trangThai: "HOAN_THANH"}` |
| POST | `/api/bac-si/bao-ban` | F17 báo bận một ca | `{caLamId, lyDo}` | `201 {id, trangThai: "CHO_XU_LY"}` |

Bác sĩ chỉ thao tác được lịch của chính mình (khác → `403`). Thiếu `chanDoan` → `400`.
**[CẦN TV1 CHỐT] Mốc 24 giờ cho F17/F18.** Đề xuất: báo bận trước giờ ca **từ 24 giờ trở lên** thì khoá ca và hủy lịch ngay, gửi email cho bệnh nhân. Báo bận **dưới 24 giờ** thì vào hàng chờ cho lễ tân xử lý (gọi điện cho bệnh nhân).

## F14–F16: Quản trị (`QUAN_TRI`)

### `POST /api/quan-tri/ca-lam` (F14 tạo ca, F15 tự sinh khung giờ)
```json
{ "bacSiId": 2, "ngay": "2026-12-20", "gioBatDau": "08:00", "gioKetThuc": "11:00", "thoiLuongPhut": 30 }
```
`201` → `{ "id": 7, ..., "soKhungGio": 6 }`
Lỗi: `400` nếu giờ kết thúc không sau giờ bắt đầu hoặc ngày đã qua; `409` nếu ca trùng giờ với ca khác của cùng bác sĩ.

| Phương thức | Đường dẫn | Việc |
|---|---|---|
| GET | `/api/quan-tri/ca-lam?tuNgay=&denNgay=&bacSiId=` | Danh sách ca |
| DELETE | `/api/quan-tri/ca-lam/{id}` | Xoá ca chưa có lịch đặt (có lịch → `409`) |
| GET | `/api/quan-tri/ca-lam/{id}/khung-gio` | F15 xem khung giờ của ca |
| PUT | `/api/quan-tri/khung-gio/{id}` | F15 khoá/mở: `{ "trangThai": "KHOA" }` |
| GET | `/api/quan-tri/tai-khoan?vaiTro=BAC_SI` | F16 danh sách tài khoản |
| POST | `/api/quan-tri/tai-khoan` | F16 tạo bác sĩ/lễ tân: `{email, matKhau, hoTen, vaiTro, chuyenKhoaId?, hocVi?, phongKham?}` |
| PUT | `/api/quan-tri/tai-khoan/{id}/kich-hoat` | F16 khoá/mở: `{ "kichHoat": false }` |
| POST | `/api/quan-tri/chuyen-khoa` | Thêm chuyên khoa: `{ten, moTa}` |

## F19: Đánh giá (TV5 viết mã)

### `POST /api/danh-gia` (`BENH_NHAN`)
```json
{ "lichHenId": 100, "soSao": 5, "nhanXet": "Bác sĩ tận tình" }
```
`201`. Lỗi: `409 CHUA_HOAN_THANH`, `409 DA_DANH_GIA`, `400` nếu `soSao` ngoài 1–5, `403` nếu không phải lịch của mình.

### `GET /api/bac-si/{id}/danh-gia` (ai cũng gọi được)
`200` → `{ "diemTrungBinh": 4.6, "soDanhGia": 12, "danhSach": [ { "soSao": 5, "nhanXet": "...", "ngay": "2026-12-20" } ] }`
