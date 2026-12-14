# ERD: Đặt lịch khám bệnh (bản 2)

GitHub tự vẽ sơ đồ dưới đây. File SQL chạy được: `database/schema.sql`. Mã F, BR theo `docs/SRS.md`.

```mermaid
erDiagram
    tai_khoan ||--o| benh_nhan : "có hồ sơ (BN tự đăng ký)"
    tai_khoan ||--o| bac_si : "là bác sĩ"
    tai_khoan ||--o{ ma_xac_minh : "quên mật khẩu"
    chuyen_khoa ||--o{ bac_si : "thuộc"
    bac_si |o--o{ ca_lam : "được phân công (F16)"
    phong |o--o{ ca_lam : "được phân công (F16)"
    ca_lam ||--|{ khung_gio : "chia khung 30 phút (F15)"
    khung_gio ||--o{ lich_hen : "giữ chỗ (tối đa 1 lịch còn hiệu lực)"
    benh_nhan ||--o{ lich_hen : "có"
    lich_hen |o--o{ lich_hen : "tái khám từ (F13)"
    lich_hen ||--o| ket_qua_kham : "có (F12)"
    lich_hen ||--o| danh_gia : "được đánh giá 1 lần (F19)"
    lich_hen ||--o{ email_da_gui : "gửi thư (F07)"
    ca_lam ||--o{ bao_ban : "báo bận (F17)"
    bao_ban ||--o{ xu_ly_bao_ban : "xét từng lịch (F18)"
    lich_hen ||--o{ xu_ly_bao_ban : "bị ảnh hưởng"

    tai_khoan {
        bigint id PK
        varchar email UK
        varchar mat_khau_hash "BCrypt"
        varchar ho_ten
        varchar so_dien_thoai UK
        enum vai_tro "BENH_NHAN, LE_TAN, BAC_SI, QUAN_TRI"
        boolean kich_hoat
    }
    ma_xac_minh {
        bigint id PK
        bigint tai_khoan_id FK
        enum kenh "EMAIL, SMS"
        varchar ma_hash
        datetime het_han
        tinyint so_lan_sai
        boolean da_dung
    }
    chuyen_khoa {
        bigint id PK
        varchar ma UK
        varchar ten UK
        varchar mo_ta
        varchar trieu_chung
    }
    phong {
        bigint id PK
        varchar ma UK
        varchar ten
    }
    bac_si {
        bigint tai_khoan_id PK,FK
        varchar ma UK
        bigint chuyen_khoa_id FK
        varchar hoc_vi
    }
    benh_nhan {
        bigint id PK
        bigint tai_khoan_id UK,FK "NULL nếu khách chưa có tài khoản"
        varchar ho_ten
        varchar so_dien_thoai
        varchar email
        date ngay_sinh
    }
    ca_lam {
        bigint id PK
        date ngay
        time gio_bat_dau "phút 00 hoặc 30"
        time gio_ket_thuc "bội số 30 phút"
        bigint bac_si_id FK "NULL khi chưa phân công"
        bigint phong_id FK "NULL khi chưa phân công"
        enum trang_thai "CHUA_PHAN_CONG, DA_PHAN_CONG, NGUNG_NHAN"
    }
    khung_gio {
        bigint id PK
        bigint ca_lam_id FK
        time gio_bat_dau
        time gio_ket_thuc
    }
    lich_hen {
        bigint id PK
        varchar ma_lich UK
        bigint benh_nhan_id FK
        bigint khung_gio_id FK
        bigint ca_lam_id FK
        datetime thoi_gian_kham
        enum loai "DAT_TRUOC, KHONG_HEN, TAI_KHAM"
        enum trang_thai
        int so_thu_tu "UK cùng ca_lam_id"
        int phien_ban
        bigint giu_cho_khung UK "tự tính, BR01"
        varchar giu_gio_bn UK "tự tính, BR02"
    }
    ket_qua_kham {
        bigint lich_hen_id PK,FK
        text chan_doan
        text ket_qua
        text loi_dan
    }
    bao_ban {
        bigint id PK
        bigint ca_lam_id FK
        bigint bac_si_id FK
        datetime thoi_diem_bao "mốc 24 giờ"
        enum trang_thai "CHO_DUYET, DA_DUYET, TU_CHOI"
        bigint dang_cho_ca UK "tự tính"
    }
    xu_ly_bao_ban {
        bigint id PK
        bigint bao_ban_id FK
        bigint lich_hen_id FK
        int phut_bao_truoc
        enum nhanh "HUY_EMAIL, GOI_DIEN"
        enum trang_thai
    }
    email_da_gui {
        bigint id PK
        bigint lich_hen_id FK
        enum loai
        int phien_ban_lich
        boolean thanh_cong
    }
    danh_gia {
        bigint id PK
        bigint lich_hen_id UK,FK
        tinyint so_sao "1-5"
    }
```

## Trạng thái lịch hẹn (BR10)

```mermaid
stateDiagram-v2
    [*] --> CHO_XAC_NHAN : Đặt (F04), tái khám (F13)
    [*] --> DA_XAC_NHAN : Khách không hẹn (F10)
    CHO_XAC_NHAN --> DA_XAC_NHAN : Lễ tân xác nhận (F08)
    DA_XAC_NHAN --> CHO_XAC_NHAN : Đổi giờ (F05) [ĐX]
    DA_XAC_NHAN --> DA_CHECK_IN : Check-in, cấp số (F09)
    DA_CHECK_IN --> HOAN_THANH : Bác sĩ ghi kết quả (F12)
    CHO_XAC_NHAN --> DA_HUY : Hủy (F05) hoặc báo bận ≥ 24 giờ (F18)
    DA_XAC_NHAN --> DA_HUY : Hủy (F05) hoặc báo bận ≥ 24 giờ (F18)
    CHO_XAC_NHAN --> VANG_MAT : 23:59 cuối ngày
    DA_XAC_NHAN --> VANG_MAT : 23:59 cuối ngày
    HOAN_THANH --> [*]
```

## Các quyết định thiết kế cần giải thích được khi bảo vệ

1. **Chống đặt trùng khung (BR01, NFR04).**
   - Cột tự tính `giu_cho_khung` bằng `khung_gio_id` khi lịch còn hiệu lực, bằng `NULL` khi đã hủy hoặc vắng.
   - Cột này có ràng buộc `UNIQUE`, mà MySQL cho phép nhiều `NULL`.
   - Kết quả: 2 request cùng lúc thì MySQL chỉ nhận 1 lịch, request kia nhận lỗi và API trả `409 KHUNG_GIO_DA_DAT`.
2. **Một bệnh nhân không có 2 lịch cùng giờ (BR02).**
   - Cột tự tính `giu_gio_bn` = `benh_nhan_id@thoi_gian_kham`, cũng `UNIQUE`.
   - Mọi ca bắt đầu ở phút 00 hoặc 30 và dài bội số 30 phút, nên mọi khung đều thẳng hàng. Hai lịch "trùng giờ" thì bắt đầu cùng lúc, chỉ cần so bằng nhau là đủ.
3. **Hồ sơ tách khỏi tài khoản.**
   - Bảng `benh_nhan` có id riêng, `tai_khoan_id` có thể `NULL`.
   - Nhờ vậy khách không hẹn (F10) vẫn có hồ sơ dù chưa đăng ký tài khoản.
4. **Ca tạo trước, phân công sau (F15, F16).**
   - Ca mới tạo ở `CHUA_PHAN_CONG`, bệnh nhân chưa đặt được.
   - Gán bác sĩ và phòng xong mới mở đặt.
   - Chồng giờ (BR09) kiểm tra trong code theo công thức `bắt đầu A < kết thúc B` **và** `bắt đầu B < kết thúc A`. Ca nối tiếp (A kết thúc đúng lúc B bắt đầu) không bị tính là chồng.
5. **Báo bận xét từng lịch đúng một lần (F18-8).**
   - Bảng `xu_ly_bao_ban` có `UNIQUE (bao_ban_id, lich_hen_id)`.
   - Mỗi ca chỉ có một yêu cầu đang chờ duyệt, nhờ cột tự tính `dang_cho_ca`.
6. **Mốc thời gian.**
   - Mọi phép tính dùng đồng hồ giờ Việt Nam (`Clock` trong Spring), nên TV5 có thể cố định giờ khi kiểm thử biên: 119/120 phút, 1439/1440 phút, đúng 30 ngày.
