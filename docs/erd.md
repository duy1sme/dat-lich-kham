# ERD: Đặt lịch khám bệnh

GitHub tự vẽ sơ đồ dưới đây. File SQL chạy được: `database/schema.sql`.

```mermaid
erDiagram
    tai_khoan ||--o| benh_nhan : "là (vai trò BENH_NHAN)"
    tai_khoan ||--o| bac_si : "là (vai trò BAC_SI)"
    chuyen_khoa ||--o{ bac_si : "có"
    bac_si ||--o{ ca_lam : "làm"
    tai_khoan ||--o{ ca_lam : "quản trị tạo"
    ca_lam ||--|{ khung_gio : "chia thành"
    khung_gio ||--o{ lich_hen : "được đặt (tối đa 1 lịch còn hiệu lực)"
    benh_nhan ||--o{ lich_hen : "đặt"
    lich_hen |o--o| lich_hen : "đổi từ"
    lich_hen ||--o| ket_qua_kham : "có"
    lich_hen ||--o| danh_gia : "được đánh giá 1 lần"
    lich_hen ||--o{ email_da_gui : "gửi"
    bac_si ||--o{ bao_ban : "báo bận"
    ca_lam ||--o{ bao_ban : "cho ca"

    tai_khoan {
        bigint id PK
        varchar email UK
        varchar mat_khau_hash
        varchar ho_ten
        varchar so_dien_thoai
        enum vai_tro "BENH_NHAN, LE_TAN, BAC_SI, QUAN_TRI"
        boolean kich_hoat
    }
    benh_nhan {
        bigint tai_khoan_id PK,FK
        date ngay_sinh
        enum gioi_tinh
        varchar dia_chi
        varchar so_bhyt
        text tien_su_benh
    }
    chuyen_khoa {
        bigint id PK
        varchar ten UK
    }
    bac_si {
        bigint tai_khoan_id PK,FK
        bigint chuyen_khoa_id FK
        varchar hoc_vi
        varchar phong_kham
    }
    ca_lam {
        bigint id PK
        bigint bac_si_id FK
        date ngay
        time gio_bat_dau
        time gio_ket_thuc
        smallint thoi_luong_phut
        enum trang_thai "MO, BAC_SI_BAN, DA_DONG"
        bigint tao_boi FK
    }
    khung_gio {
        bigint id PK
        bigint ca_lam_id FK
        time gio_bat_dau
        time gio_ket_thuc
        enum trang_thai "TRONG, DA_DAT, KHOA"
    }
    lich_hen {
        bigint id PK
        varchar ma_lich UK
        bigint benh_nhan_id FK
        bigint khung_gio_id FK
        enum trang_thai
        int so_thu_tu
        bigint doi_tu_id FK
        bigint giu_cho_khung UK "tự tính, chống đặt trùng"
    }
    ket_qua_kham {
        bigint lich_hen_id PK,FK
        text chan_doan
        text chi_dinh
    }
    danh_gia {
        bigint id PK
        bigint lich_hen_id UK,FK
        tinyint so_sao "1-5"
        varchar nhan_xet
    }
    email_da_gui {
        bigint id PK
        bigint lich_hen_id FK
        enum loai "UK cùng lich_hen_id"
        boolean thanh_cong
    }
    bao_ban {
        bigint id PK
        bigint bac_si_id FK
        bigint ca_lam_id FK
        varchar ly_do
        enum trang_thai
    }
```

## Trạng thái lịch hẹn

```mermaid
stateDiagram-v2
    [*] --> CHO_XAC_NHAN : Bệnh nhân đặt (F04)
    CHO_XAC_NHAN --> DA_XAC_NHAN : Lễ tân xác nhận (F08)
    DA_XAC_NHAN --> DA_CHECK_IN : Check-in, cấp số thứ tự (F09)
    DA_CHECK_IN --> DANG_KHAM : Bác sĩ gọi khám (F12)
    DANG_KHAM --> HOAN_THANH : Bác sĩ nhập kết quả (F13)
    CHO_XAC_NHAN --> DA_HUY : Hủy (F05, F18)
    DA_XAC_NHAN --> DA_HUY : Hủy (F05, F18)
    DA_XAC_NHAN --> VANG_MAT : Quá giờ không đến
    HOAN_THANH --> [*]
```

## Ba quyết định thiết kế cần giải thích được khi bảo vệ

1. **Chống 2 người đặt cùng một khung giờ.** Bảng `lich_hen` có cột tự tính `giu_cho_khung`. Khi lịch còn hiệu lực, cột này bằng `khung_gio_id`. Khi lịch đã hủy hoặc vắng mặt, nó bằng `NULL`. Cột có ràng buộc `UNIQUE`, mà MySQL cho phép nhiều giá trị `NULL`. Kết quả: hai lịch còn hiệu lực không thể trùng khung giờ, còn lịch đã hủy thì nhả khung giờ ra cho người khác đặt. Hai request đến cùng lúc thì MySQL chỉ cho một cái chèn được, cái kia nhận lỗi 1062 và API trả `409`.
2. **Bệnh nhân và bác sĩ tách bảng khỏi `tai_khoan`, quan hệ 1-1.** Đăng nhập chỉ cần một bảng. Thông tin riêng của từng vai trò nằm ở bảng riêng, không để cột trống lung tung.
3. **Email không gửi trùng.** Bảng `email_da_gui` có `UNIQUE (lich_hen_id, loai)`, nên mỗi lịch chỉ được gửi tối đa một email cho mỗi loại (xác nhận, nhắc lịch...).
