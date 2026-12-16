# Thiết kế API: Đặt lịch khám bệnh (bản 2, khớp SRS của TV1)

Người phụ trách: TV2 (Backend). Bảng và cột xem `database/schema.sql`. Mã F, BR, AC lấy theo `docs/SRS.md` và `docs/acceptance.md`.

## Thay đổi so với bản 1 (TV3 cần sửa `api.js`)

| Chỗ đổi | Bản 1 | Bản 2 | Lý do |
|---|---|---|---|
| Quên mật khẩu | Chưa có | `POST /api/auth/quen-mat-khau`, `POST /api/auth/dat-lai-mat-khau` | F01, UC01c |
| Trạng thái | Có `DANG_KHAM` | Bỏ. Đã check-in → Hoàn thành | BR10 |
| `POST /api/bac-si/lich-hen/{id}/bat-dau` | Có, đổi sang `DANG_KHAM` | Chỉ kiểm tra, không đổi trạng thái (xem bảng dưới) | BR10, UC12 bước 2 |
| Kết quả khám | `trieuChung, chanDoan, chiDinh, ghiChu` | `chanDoan, ketQua, loiDan` | F12 |
| Bác sĩ | Có `phongKham` cố định | Phòng theo từng ca | F16, BR09 |
| Danh sách bác sĩ | Có `diemDanhGia`, `soDanhGia` | Có endpoint công khai `/api/bac-si/{id}/danh-gia` |
| Đổi lịch | Tạo lịch mới, hủy lịch cũ | Giữ nguyên lịch, chỉ đổi giờ | SRS mục chuyển trạng thái |
| Xác nhận lịch | Không gửi gì | Gửi `{ "phienBan": 3 }` | F08-2 |
| Báo bận | Lễ tân duyệt | **Quản trị duyệt**, lễ tân gọi điện cho lịch dưới 24 giờ | F17, F18 |
| Vắng mặt | Lễ tân bấm tay | Tự động 23:59 mỗi ngày | BR10, F09-5 |
| Hàng chờ | `?ngay&bacSiId` | `?ngay&caLamId` | F11 |
| Mới | | Phòng, khách không hẹn, tái khám, tìm hồ sơ, tạo ca theo tuần, phân công | F10, F13, F14–F16 |

**Backend vẫn nhận cách gọi của `api.js` bản 1 ở những chỗ sau** (để ghép được ngay, TV3 sửa dần cũng được):

| Cách gọi cũ | Backend xử lý |
|---|---|
| `POST .../xac-nhan` không có body | Xác nhận luôn, bỏ qua bước so phiên bản (mất kiểm tra F08-2, nên gửi `phienBan` khi kịp) |
| `GET /api/le-tan/hang-cho?ngay&bacSiId` | Trả lịch `DA_CHECK_IN` trong ngày của bác sĩ đó. Không gửi gì → hôm nay, mọi bác sĩ |
| `POST /api/bac-si/lich-hen/{id}/bat-dau` | UC12 bước 2: chỉ kiểm tra lịch thuộc ca của bác sĩ và đã check-in, **không đổi trạng thái**. Chưa check-in → `409 SAI_TRANG_THAI` |
| Kết quả `{trieuChung, chanDoan, chiDinh, ghiChu}` | `trieuChung` ghép vào `ketQua`, `chiDinh` + `ghiChu` ghép vào `loiDan` |
| `GET /api/bac-si/ca-lam` không có `ngay` | Trả ca 14 ngày tới (cho ô chọn ca khi báo bận) |
| `POST /api/quan-tri/tai-khoan` với `vaiTro: BAC_SI, chuyenKhoaId, hocVi` | Tạo bác sĩ, mã `BS001`… tự sinh. `phongKham` bị bỏ qua (phòng gán theo ca) |
| `POST /api/quan-tri/chuyen-khoa` chỉ có `ten` | Mã tự sinh từ tên (Răng hàm mặt → `RHM`) |

**Chưa có, TV3 cần sửa hoặc bỏ nút:** `PUT /api/quan-tri/khung-gio/{id}` (khóa khung, SRS không có), `POST /api/le-tan/lich-hen/{id}/vang-mat` (đã tự động), `GET /api/le-tan/bao-ban` + `POST .../xu-ly` (đổi thành quản trị duyệt `GET /api/quan-tri/bao-ban`, `POST /api/quan-tri/bao-ban/{id}/duyet`; lễ tân dùng `GET /api/le-tan/can-goi`), 

## Quy ước chung

- Gốc `http://localhost:8080/api`. JSON, tên trường camelCase. Ngày `yyyy-MM-dd`, giờ `HH:mm`, ngày giờ `yyyy-MM-ddTHH:mm:ss`, **giờ Việt Nam**.
- Đăng nhập bằng session (cookie `JSESSIONID`). Frontend gọi `fetch(url, { credentials: 'same-origin' })`.
- Vai trò: `BENH_NHAN`, `LE_TAN`, `BAC_SI`, `QUAN_TRI`. Sai vai trò → `403`.
- Mọi lỗi trả cùng một dạng:
```json
{ "maLoi": "KHUNG_GIO_DA_DAT", "thongBao": "Khung giờ này vừa có người đặt, vui lòng chọn giờ khác.",
  "truongLoi": { "email": "Email không hợp lệ." } }
```
`truongLoi` chỉ có khi lỗi `400` do nhập sai. Frontend hiện thẳng `thongBao`.

### Bảng mã lỗi

| HTTP | maLoi | Khi nào |
|---|---|---|
| 400 | `DU_LIEU_KHONG_HOP_LE` | Thiếu trường, sai định dạng |
| 400 | `MA_XAC_MINH_SAI` | Mã quên mật khẩu sai, sai quá 5 lần hoặc hết hạn |
| 401 | `CHUA_DANG_NHAP` | Chưa đăng nhập hoặc hết phiên |
| 401 | `SAI_TAI_KHOAN` | Sai email hoặc mật khẩu |
| 403 | `KHONG_CO_QUYEN` | Sai vai trò, xem lịch người khác, ca của bác sĩ khác |
| 403 | `TAI_KHOAN_BI_KHOA` | Tài khoản bị khoá |
| 404 | `KHONG_TIM_THAY` | Không có bản ghi |
| 409 | `EMAIL_DA_TON_TAI`, `SDT_DA_TON_TAI`, `MA_DA_TON_TAI` | Trùng email, số điện thoại, mã danh mục (F14-3) |
| 409 | `KHUNG_GIO_DA_DAT` | Khung đã có người giữ, kể cả 2 người bấm cùng lúc (F04-3, NFR04) |
| 409 | `TRUNG_GIO_BENH_NHAN` | Bệnh nhân đã có lịch khác cùng giờ (BR02, F04-7) |
| 409 | `KHUNG_GIO_KHONG_KHA_DUNG` | Giờ đã qua, quá 30 ngày (BR03), ca chưa phân công hoặc ngừng nhận |
| 409 | `QUA_HAN_DOI_HUY` | Bệnh nhân đổi/hủy khi còn dưới 2 giờ (BR04, F05-3) |
| 409 | `SAI_TRANG_THAI` | Chuyển trạng thái sai thứ tự (BR10) |
| 409 | `LICH_DA_THAY_DOI` | Lịch vừa bị người khác sửa, cần tải lại (F08-2) |
| 409 | `TRUNG_BAC_SI`, `TRUNG_PHONG` | Phân công chồng giờ (BR09, F16-3, F16-4) |
| 409 | `CA_DA_CO_LICH` | Xoá hoặc phân công lại ca đã có lịch |
| 409 | `DA_XU_LY` | Duyệt lại báo bận đã xử lý (F17-4) |

### Lịch hẹn trả về (dùng chung, gọi là `LichHen`)
```json
{ "id": 7, "maLich": "LH261220-K7QM", "trangThai": "CHO_XAC_NHAN", "loai": "DAT_TRUOC",
  "ngay": "2026-12-21", "gioBatDau": "09:00", "gioKetThuc": "09:30",
  "bacSiId": 2, "bacSi": "BS. Phan Minh An", "chuyenKhoa": "Nội tổng quát", "phong": "P101 - Phòng 101",
  "caLamId": 12, "benhNhanId": 5, "hoTenBenhNhan": "Lê Bảo An", "soDienThoai": "0901234567",
  "lyDoKham": "Đau đầu", "soThuTu": null, "phienBan": 0, "taiKhamTuId": null, "lyDoHuy": null,
  "coKetQua": false, "daDanhGia": false, "ketQua": null }
```
`ketQua` khi đã khám: `{ "chanDoan": "...", "ketQua": "...", "loiDan": "...", "bacSi": "...", "ngay": "2026-12-21" }`.

---

## F01: Tài khoản

| Phương thức | Đường dẫn | Ai gọi | Gửi | Trả về |
|---|---|---|---|---|
| POST | `/api/auth/dang-ky` | Ai cũng được | `{email, matKhau, hoTen, soDienThoai?}` | `201 {id, email, hoTen, vaiTro:"BENH_NHAN"}`. Lỗi `409 EMAIL_DA_TON_TAI`, `409 SDT_DA_TON_TAI` |
| POST | `/api/auth/dang-nhap` | Ai cũng được | `{email, matKhau}` | `200 {id, email, hoTen, vaiTro}`. Lỗi `401 SAI_TAI_KHOAN`, `403 TAI_KHOAN_BI_KHOA` |
| POST | `/api/auth/dang-xuat` | Đã đăng nhập | | `204` |
| GET | `/api/auth/toi` | Ai cũng được | | `200 {id, email, hoTen, vaiTro}` hoặc `401` |
| POST | `/api/auth/quen-mat-khau` | Ai cũng được | `{dinhDanh, kenh}` | `200 {thongBao}` |
| POST | `/api/auth/dat-lai-mat-khau` | Ai cũng được | `{dinhDanh, maXacMinh, matKhauMoi}` | `204`. Lỗi `400 MA_XAC_MINH_SAI` |

**Quên mật khẩu (UC01c)** gồm 2 bước:
1. `quen-mat-khau`:
   - Gửi `{ "dinhDanh": "an@gmail.com", "kenh": "EMAIL" }` hoặc `{ "dinhDanh": "0901234567", "kenh": "SMS" }`.
   - Hệ thống tạo mã 6 chữ số, hiệu lực 15 phút, rồi gửi qua kênh đã chọn.
   - **Luôn trả `200` cùng một thông báo**, kể cả khi email hoặc số điện thoại không tồn tại, để người lạ không dò được ai có tài khoản.
   - Mỗi tài khoản chỉ được xin mã 1 lần trong 60 giây.
2. `dat-lai-mat-khau`:
   - Nhập đúng mã thì đổi mật khẩu và vô hiệu mã.
   - Sai quá 5 lần, mã hết hạn hoặc đã dùng → `400 MA_XAC_MINH_SAI` (F01-5).
   - Không tự đăng nhập sau khi đổi; người dùng phải đăng nhập lại.

**SMS:** SRS của TV1 đang ghi SMS "ngoài phạm vi". Nhóm đã chốt dùng email hoặc SMS qua cổng SMS, nên TV1 cần sửa mục phạm vi. Backend gửi SMS qua interface `CongSms`:
- Bản mặc định chỉ **ghi mã ra log** để demo.
- Khi có tài khoản cổng SMS thật (eSMS, SpeedSMS...), viết thêm 1 lớp cài interface này.

## F02: Hồ sơ (`BENH_NHAN`)

| Phương thức | Đường dẫn | Gửi | Trả về |
|---|---|---|---|
| GET | `/api/benh-nhan/ho-so` | | `{hoTen, email, soDienThoai, ngaySinh, gioiTinh, diaChi, soBhyt, tienSuBenh}` (trường trống là `""`) |
| PUT | `/api/benh-nhan/ho-so` | như trên, trừ `email` | hồ sơ mới. Sai số điện thoại → `400`, dữ liệu cũ giữ nguyên (F02-3) |

## F03: Tra cứu (ai cũng gọi được)

| Phương thức | Đường dẫn | Trả về |
|---|---|---|
| GET | `/api/chuyen-khoa` | `[{id, ma, ten, moTa, trieuChung}]` (chỉ chuyên khoa đang hoạt động) |
| GET | `/api/bac-si?chuyenKhoaId=1&ten=lan` | `[{id, ma, hoTen, hocVi, chuyenKhoaId, chuyenKhoa, gioiThieu}]` |
| GET | `/api/bac-si/{id}` | 1 bác sĩ |
| GET | `/api/bac-si/{id}/khung-gio?ngay=2026-12-21` | `[{id, caLamId, gioBatDau, gioKetThuc, phong, trangThai}]`, `trangThai` là `TRONG` hoặc `DA_DAT` |

Chỉ trả khung của ca **đã phân công** (BR09). Không trả khung đã qua giờ hoặc quá 30 ngày (BR03). Khung `DA_DAT` vẫn hiện nhưng không chọn được (F03-4). Hết chỗ thì trả mảng rỗng `[]` (F03-3).

## F04–F06: Lịch của bệnh nhân (`BENH_NHAN`)

| Phương thức | Đường dẫn | Gửi | Trả về |
|---|---|---|---|
| POST | `/api/lich-hen` | `{khungGioId, lyDoKham}` | `201 LichHen` ở trạng thái `CHO_XAC_NHAN` |
| PUT | `/api/lich-hen/{id}/doi` | `{khungGioMoiId}` | `200 LichHen` |
| POST | `/api/lich-hen/{id}/huy` | `{lyDo}` | `200 LichHen` ở trạng thái `DA_HUY` |
| GET | `/api/lich-hen/cua-toi?trangThai=HOAN_THANH` | | `[LichHen]`, mới nhất trước. Chưa có lịch → `[]` |
| GET | `/api/lich-hen/{id}` | | `LichHen` kèm `ketQua`. Lịch người khác → `403` (F06-3) |

**Quy tắc khi đặt (F04):**
- **BR03:** chỉ đặt giờ chưa qua và cách lúc gửi không quá 30 ngày. Đúng 30 ngày vẫn được, thêm 1 phút bị từ chối (F04-5).
- **BR01/NFR04:** một khung chỉ 1 lịch. Ràng buộc UNIQUE trong MySQL chặn, nên 2 request cùng lúc thì 1 cái nhận `409 KHUNG_GIO_DA_DAT`.
- **BR02:** bệnh nhân đã có lịch cùng giờ, kể cả khác bác sĩ → `409 TRUNG_GIO_BENH_NHAN`.

**Quy tắc khi đổi, hủy (F05, BR04):**
- Bệnh nhân phải còn **ít nhất 120 phút** trước giờ khám. Đúng 120 phút vẫn được, 119 phút bị từ chối (F05-5, F05-7).
- Chỉ đổi hoặc hủy được lịch `CHO_XAC_NHAN` hoặc `DA_XAC_NHAN`.
- Giờ mới bị chiếm thì lịch cũ giữ nguyên (F05-4).
- Sau khi đổi, lịch quay về `CHO_XAC_NHAN` để lễ tân xác nhận lại và gửi thư mới. [ĐX] — nhóm cần chốt.

## F08–F10, F04–F05 đặt hộ, F18 gọi điện: Lễ tân (`LE_TAN`)

| Phương thức | Đường dẫn | Gửi | Việc |
|---|---|---|---|
| GET | `/api/le-tan/benh-nhan?tuKhoa=0901` | | Tìm hồ sơ theo tên, số điện thoại, email → `[{id, hoTen, soDienThoai, email, ngaySinh, coTaiKhoan}]` |
| POST | `/api/le-tan/benh-nhan` | `{hoTen, soDienThoai, email?, ngaySinh?, gioiTinh?}` | Tạo hồ sơ cho khách mới (F10) → `201` |
| GET | `/api/le-tan/lich-hen?ngay=&trangThai=&caLamId=&tuKhoa=` | | Danh sách lịch → `[LichHen]` |
| POST | `/api/le-tan/lich-hen` | `{benhNhanId, khungGioId, lyDoKham}` | F04 đặt hộ (F04-2) |
| PUT | `/api/le-tan/lich-hen/{id}/doi` | `{khungGioMoiId}` | F05 đổi hộ, không áp mốc 2 giờ [ĐX] |
| POST | `/api/le-tan/lich-hen/{id}/huy` | `{lyDo}` | F05 hủy hộ, không áp mốc 2 giờ [ĐX] |
| POST | `/api/le-tan/lich-hen/{id}/xac-nhan` | `{phienBan}` (nên gửi; thiếu thì bỏ qua bước so) | F08: `CHO_XAC_NHAN` → `DA_XAC_NHAN`, phát sự kiện gửi thư (F07). Phiên bản khác → `409 LICH_DA_THAY_DOI` |
| POST | `/api/le-tan/lich-hen/{id}/check-in` | | F09: `DA_XAC_NHAN` → `DA_CHECK_IN` và cấp `soThuTu`. Chỉ trong ngày khám. Lần 2 → `409 SAI_TRANG_THAI` |
| POST | `/api/le-tan/khach-khong-hen` | `{benhNhanId, khungGioId, lyDoKham}` | F10: lịch `KHONG_HEN` ở `DA_XAC_NHAN`, chỉ khung trống của hôm nay. Lễ tân check-in tiếp |
| GET | `/api/le-tan/hang-cho?caLamId=12` | | Danh sách khám của ca: lịch `DA_CHECK_IN` xếp theo giờ hẹn rồi số thứ tự. Không có `caLamId` thì lọc `?ngay=&bacSiId=` (mặc định hôm nay) |
| GET | `/api/le-tan/can-goi?trangThai=CAN_GOI` | | F18: lịch báo bận dưới 24 giờ → `[{id, lichHen, phutBaoTruoc, trangThai, ghiChu}]` |
| POST | `/api/le-tan/can-goi/{id}` | `{ketQua, ghiChu, huyLich}` | Ghi kết quả gọi. `ketQua` là `DA_LIEN_HE` hoặc `CHUA_LIEN_LAC_DUOC`. `huyLich:true` thì hủy lịch luôn |

- **Số thứ tự (F09):** đếm theo từng ca, bắt đầu từ 1, mỗi lịch chỉ một số (UNIQUE trong MySQL).
- **BR08:** khách không hẹn chỉ lấy khung còn trống, nên không chiếm giờ của người đã hẹn. Danh sách khám xếp theo giờ hẹn.
- **Vắng mặt (BR10, F09-5):** 23:59 mỗi ngày, hệ thống tự chuyển lịch `CHO_XAC_NHAN`/`DA_XAC_NHAN` trong ngày thành `VANG_MAT`.

## F11–F13, F17: Bác sĩ (`BAC_SI`)

| Phương thức | Đường dẫn | Gửi | Việc |
|---|---|---|---|
| GET | `/api/bac-si/ca-lam?ngay=2026-12-21` | | F11: ca của tôi trong ngày → `[{id, ngay, gioBatDau, gioKetThuc, phong, trangThai, soLich}]`. Ngày nghỉ → `[]`. Bỏ `ngay` → ca 14 ngày tới |
| GET | `/api/bac-si/lich-kham?caLamId=12` | | F11: bệnh nhân trong ca → `[LichHen]`. Ca bác sĩ khác → `403` (F11-3) |
| GET | `/api/bac-si/lich-kham?ngay=2026-12-21` | | Tất cả bệnh nhân của tôi trong ngày |
| POST | `/api/bac-si/lich-hen/{id}/ket-qua` | `{chanDoan, ketQua, loiDan}` | F12: chỉ lịch `DA_CHECK_IN` thuộc ca của tôi → `HOAN_THANH` |
| POST | `/api/bac-si/lich-hen/{id}/tai-kham` | `{khungGioId, ghiChu}` | F13: tạo lịch `TAI_KHAM` mới ở `CHO_XAC_NHAN`, liên kết lần trước. Chỉ khung trong ca của tôi |
| POST | `/api/bac-si/bao-ban` | `{caLamId, lyDo}` | F17: gửi báo bận cho ca của tôi chưa diễn ra → `201` |
| GET | `/api/bac-si/bao-ban` | | Các yêu cầu báo bận của tôi |

## F14–F17: Quản trị (`QUAN_TRI`)

**F14 – 4 danh mục** (GET danh sách, POST thêm, PUT `/{id}` sửa):

| Danh mục | Đường dẫn | Trường gửi |
|---|---|---|
| Chuyên khoa | `/api/quan-tri/chuyen-khoa` | `{ma, ten, moTa, trieuChung, hoatDong}` |
| Phòng | `/api/quan-tri/phong` | `{ma, ten, ghiChu, hoatDong}` |
| Bác sĩ | `/api/quan-tri/bac-si` | POST `{email, matKhau, hoTen, soDienThoai, ma, chuyenKhoaId, hocVi, gioiThieu}`, PUT như trên trừ `email`, `matKhau` |
| Tài khoản | `/api/quan-tri/tai-khoan?vaiTro=LE_TAN` | POST `{email, matKhau, hoTen, soDienThoai, vaiTro}` (chỉ `LE_TAN` hoặc `QUAN_TRI`), PUT `{hoTen, soDienThoai}`, PUT `/{id}/kich-hoat` `{kichHoat}` |

Trùng `ma`, `email` hoặc số điện thoại → `409` (F14-3).

**F15 – Tạo ca theo tuần.** Hai API nhận cùng một dữ liệu gửi:
- `POST /api/quan-tri/ca-lam/xem-truoc`: chỉ xem trước, không lưu.
- `POST /api/quan-tri/ca-lam`: lưu thật.
```json
{ "tuNgay": "2026-12-21", "denNgay": "2026-12-27", "cacThu": [1, 2, 3, 4, 5],
  "gioBatDau": "08:00", "gioKetThuc": "10:00", "soCa": 2 }
```
- `cacThu`: số thứ trong tuần, 1 = thứ Hai … 7 = Chủ nhật.
- `soCa`: số ca giống nhau ở mỗi ngày (mỗi bác sĩ cần một ca).
- Kết quả trả về: `[{ngay, gioBatDau, gioKetThuc, soKhung, cacKhung:["08:00","08:30","09:00","09:30"]}]`. Ca 08:00–10:00 sinh 4 khung (F15-2).

Lỗi:
- Giờ kết thúc không sau giờ bắt đầu → `400` (F15-3).
- Độ dài ca không chia hết cho 30 phút, hoặc giờ bắt đầu không ở phút 00/30 → `400` (F15-4).
- Khoảng ngày dài quá 7 ngày, hoặc có ngày đã qua → `400`.

| Phương thức | Đường dẫn | Việc |
|---|---|---|
| GET | `/api/quan-tri/ca-lam?tuNgay=&denNgay=&trangThai=` | Danh sách ca `[{id, ngay, gioBatDau, gioKetThuc, trangThai, bacSiId, bacSi, phongId, phong, soKhung, soLich}]` |
| GET | `/api/quan-tri/ca-lam/{id}/khung-gio` | Khung của ca và trạng thái |
| PUT | `/api/quan-tri/ca-lam/{id}/phan-cong` | F16: `{bacSiId, phongId}`. Bác sĩ hoặc phòng đã có ca chồng giờ → `409 TRUNG_BAC_SI` / `TRUNG_PHONG`, giữ phân công cũ. Hai ca nối tiếp (08–10 và 10–12) được phép (F16-2) |
| DELETE | `/api/quan-tri/ca-lam/{id}` | Chỉ xoá ca chưa có lịch nào |

**F17 – Duyệt báo bận:**

| Phương thức | Đường dẫn | Gửi | Việc |
|---|---|---|---|
| GET | `/api/quan-tri/bao-ban?trangThai=CHO_DUYET` | | `[{id, caLam, bacSi, lyDo, thoiDiemBao, trangThai, lichAnhHuong:[LichHen]}]` |
| POST | `/api/quan-tri/bao-ban/{id}/duyet` | `{dongY, ghiChu}` | Duyệt hoặc từ chối đúng một lần. Lần 2 → `409 DA_XU_LY` (F17-4) |

**Khi `dongY: true`, hệ thống xử lý F18 ngay trong cùng thao tác:**
1. Ca chuyển `NGUNG_NHAN`, không nhận đặt thêm.
2. Với mỗi lịch `CHO_XAC_NHAN`/`DA_XAC_NHAN` của ca, tính `phútBáoTrước` = giờ khám − thời điểm bác sĩ **gửi** báo bận:
   - **≥ 1440 phút (24 giờ):** hủy lịch, phát sự kiện gửi thư mời đặt lại (BR06).
   - **< 1440 phút:** đưa vào danh sách lễ tân gọi điện (BR07, F18-2).
3. Mỗi lịch chỉ được xét một lần (F18-8).

Trả về `{trangThai, soLichHuy, soLichCanGoi}`. Khi `dongY: false`: ca và lịch giữ nguyên (F17-2).

## Email (F07)
Backend gửi email sau khi transaction đã commit. Cần cấu hình `MAIL_USERNAME` và `MAIL_PASSWORD` (Gmail App Password) trong `application-local.properties` hoặc biến môi trường. Các loại thư gồm xác nhận lịch sau F08, thông báo hủy lịch sau F05/F18 và nhắc lịch lúc 09:00 ngày trước ngày khám. Bảng `email_da_gui` lưu dấu gửi thành công với khóa duy nhất theo lịch/loại/phiên bản để tránh gửi trùng. Nếu SMTP chưa cấu hình hoặc bệnh nhân chưa có email, hệ thống bỏ qua gửi thư; các luồng đặt lịch vẫn hoạt động.

- Thư gửi ở luồng riêng (`@Async`): API xác nhận/hủy trả về ngay, không chờ SMTP. SMTP không trả lời quá 5 giây thì bỏ (timeout trong `application.properties`).
- Nội dung thư: mã lịch, giờ và ngày khám, bác sĩ, chuyên khoa, phòng (F07-1).
- Gửi lỗi vẫn ghi `email_da_gui` với `thanh_cong = 0` và `loi` (F07-4). Thư nhắc bị lỗi sẽ được gửi lại ở lần chạy sau của tác vụ; thư xác nhận/hủy bị lỗi chỉ được ghi lại, chưa tự gửi lại. Thư đã gửi thành công thì không gửi lại (F07-3).
- Thư nhắc: chỉ lịch `DA_XAC_NHAN` của ngày mai. Giờ chạy mặc định 09:00, đổi được bằng `app.email.nhac-cron` (khi kiểm thử đặt `0 * * * * *` để chạy mỗi phút).

## F19: Đánh giá sau khám
- `POST /api/danh-gia` (vai trò `BENH_NHAN`): `{lichHenId, soSao, nhanXet?}`. Chỉ chủ sở hữu lượt khám ở trạng thái `HOAN_THANH` được gửi; `soSao` từ 1 đến 5, nhận xét tối đa 500 ký tự. Trả `201`; gửi lần hai trả `409 DA_DANH_GIA`.
- `GET /api/bac-si/{id}/danh-gia` (công khai): danh sách đánh giá của bác sĩ.
- API danh sách lịch hẹn trả thêm `daDanhGia` để giao diện phân biệt lượt đã/chưa đánh giá. Bảng `danh_gia` có UNIQUE trên `lich_hen_id` và CHECK `so_sao BETWEEN 1 AND 5` để bảo vệ ở tầng CSDL.
