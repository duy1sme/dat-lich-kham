# Quản lí đặt lịch khám bệnh

Website đặt lịch trước, giảm chờ đợi, quản lí ca và tránh trùng lịch.
Backend Spring Boot 4.1 (Java), frontend HTML/CSS/JavaScript, CSDL MySQL.

## Cần cài
- JDK 17 trở lên
- MySQL 8 (đang chạy ở cổng 3306)
- IntelliJ IDEA (có sẵn Maven) hoặc Maven 3.9
- Git

## Chạy lần đầu
1. `git clone <link repo>`
2. Copy `backend/application-local.properties.example` thành `backend/application-local.properties`, điền mật khẩu MySQL.
3. IntelliJ: mở thư mục `backend`, chạy `DatLichKhamApplication`.
   Hoặc dòng lệnh: `cd backend` rồi `mvn spring-boot:run`
4. Mở http://localhost:8080. Thấy `Backend: OK | Database: OK` là xong.

Database `dat_lich_kham` được tạo tự động nhưng **cần chạy SQL schema và seed** trước khi đăng nhập:

1. Mở MySQL Workbench/SSMS tương đương, chạy `database/schema.sql`.
2. Chạy `database/seed.sql` để tạo tài khoản demo, chuyên khoa, phòng, bác sĩ và ca mẫu. Script dùng `INSERT IGNORE` và kiểm tra ca đã tồn tại để hạn chế trùng khi chạy lại.
3. Tài khoản demo (mật khẩu chung `123456`): `quantri@test.vn`, `letan@test.vn`, `bacsi@test.vn`, `benhnhan@test.vn`.

**Email F07:** điền `MAIL_USERNAME` và `MAIL_PASSWORD` (Gmail App Password) trong `backend/application-local.properties` hoặc biến môi trường. Nếu chưa cấu hình SMTP, các API chính vẫn chạy nhưng email sẽ không được gửi.

Mở giao diện qua `http://localhost:8080`, không mở file HTML trực tiếp. API mặc định chạy chế độ `real`; chỉ chuyển `Api.setMode('mock')` khi cần demo giao diện độc lập.

## Thư mục
| Thư mục | Nội dung | Phụ trách |
| --- | --- | --- |
| `backend/` | API Spring Boot | TV2, TV5 |
| `frontend/` | Giao diện | TV3, TV1 |
| `database/` | schema.sql, seed.sql | TV2, TV4 |
| `docs/` | Phân tích, use case, activity, phác thảo | TV1 |
| `tests/` | Test design, test report | TV4, TV5 |

## Nhánh
| Người | Nhánh |
| --- | --- |
| TV1 BA | `ba/tai-lieu` |
| TV2 Backend | `dev/backend` |
| TV3 Frontend | `dev/frontend` |
| TV4 Tester | `test/kiem-thu` |
| TV5 Trưởng nhóm | `lead/tich-hop` |

Không push thẳng vào `main`. Tạo pull request, được review rồi mới merge.

```bash
git checkout -b <tên-nhánh>     # chỉ lần đầu
git add .
git commit -m "F04: mo ta ngan"
git fetch origin
git merge origin/main
git push -u origin <tên-nhánh>  # rồi tạo pull request trên GitHub
```
