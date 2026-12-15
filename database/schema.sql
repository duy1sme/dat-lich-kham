-- =============================================================
-- CSDL: Đặt lịch khám bệnh (MySQL 8) - bản 2, khớp SRS của TV1
-- Người phụ trách: TV2 (Backend)
-- Chạy tay:  mysql -u root -p < database/schema.sql
-- Chạy lại nhiều lần không lỗi (IF NOT EXISTS).
-- Đổi cấu trúc so với bản cũ thì phải xoá database rồi chạy lại:
--   DROP DATABASE dat_lich_kham;
-- Mã F, BR trong chú thích lấy theo docs/SRS.md.
-- =============================================================

CREATE DATABASE IF NOT EXISTS dat_lich_kham
  CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE dat_lich_kham;

-- -------------------------------------------------------------
-- 1. Tài khoản (F01): 4 vai trò.
--    Bệnh nhân tự đăng ký; bác sĩ, lễ tân, quản trị do QT tạo (F14).
--    Số điện thoại UNIQUE để khôi phục mật khẩu qua SMS.
-- -------------------------------------------------------------
CREATE TABLE IF NOT EXISTS tai_khoan (
  id              BIGINT AUTO_INCREMENT PRIMARY KEY,
  email           VARCHAR(100) NOT NULL UNIQUE,
  mat_khau_hash   VARCHAR(100) NOT NULL,          -- BCrypt (NFR01)
  ho_ten          VARCHAR(100) NOT NULL,
  so_dien_thoai   VARCHAR(15) UNIQUE,
  vai_tro         ENUM('BENH_NHAN','LE_TAN','BAC_SI','QUAN_TRI') NOT NULL,
  kich_hoat       BOOLEAN NOT NULL DEFAULT TRUE,
  ngay_tao        DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB;

-- -------------------------------------------------------------
-- 2. Mã xác minh quên mật khẩu (F01, UC01c): gửi qua email hoặc SMS.
--    Chỉ lưu bản băm của mã; hết hạn sau 15 phút; tối đa 5 lần nhập sai.
-- -------------------------------------------------------------
CREATE TABLE IF NOT EXISTS ma_xac_minh (
  id              BIGINT AUTO_INCREMENT PRIMARY KEY,
  tai_khoan_id    BIGINT NOT NULL,
  kenh            ENUM('EMAIL','SMS') NOT NULL,
  ma_hash         VARCHAR(100) NOT NULL,
  het_han         DATETIME NOT NULL,
  so_lan_sai      TINYINT NOT NULL DEFAULT 0,
  da_dung         BOOLEAN NOT NULL DEFAULT FALSE,
  ngay_tao        DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  CONSTRAINT fk_mxm_tk FOREIGN KEY (tai_khoan_id) REFERENCES tai_khoan(id),
  INDEX idx_mxm_tk (tai_khoan_id, da_dung)
) ENGINE=InnoDB;

-- -------------------------------------------------------------
-- 3. Danh mục (F14): chuyên khoa, phòng, bác sĩ, tài khoản.
-- -------------------------------------------------------------
CREATE TABLE IF NOT EXISTS chuyen_khoa (
  id              BIGINT AUTO_INCREMENT PRIMARY KEY,
  ma              VARCHAR(20)  NOT NULL UNIQUE,   -- vd NOI, NHI
  ten             VARCHAR(100) NOT NULL UNIQUE,
  mo_ta           VARCHAR(500),
  trieu_chung     VARCHAR(500),                   -- triệu chứng thường gặp (F03)
  hoat_dong       BOOLEAN NOT NULL DEFAULT TRUE
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS phong (
  id              BIGINT AUTO_INCREMENT PRIMARY KEY,
  ma              VARCHAR(20)  NOT NULL UNIQUE,   -- vd P101
  ten             VARCHAR(100) NOT NULL,
  ghi_chu         VARCHAR(255),
  hoat_dong       BOOLEAN NOT NULL DEFAULT TRUE
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS bac_si (
  tai_khoan_id    BIGINT PRIMARY KEY,
  ma              VARCHAR(20) NOT NULL UNIQUE,    -- mã bác sĩ, vd BS001
  chuyen_khoa_id  BIGINT NOT NULL,
  hoc_vi          VARCHAR(50),
  gioi_thieu      VARCHAR(1000),
  CONSTRAINT fk_bs_tk FOREIGN KEY (tai_khoan_id)   REFERENCES tai_khoan(id),
  CONSTRAINT fk_bs_ck FOREIGN KEY (chuyen_khoa_id) REFERENCES chuyen_khoa(id)
) ENGINE=InnoDB;

-- -------------------------------------------------------------
-- 4. Hồ sơ bệnh nhân (F02, F10).
--    Có id riêng: khách không hẹn (F10) có hồ sơ nhưng chưa có tài khoản.
--    Bệnh nhân tự đăng ký thì tai_khoan_id trỏ tới tài khoản của họ.
-- -------------------------------------------------------------
CREATE TABLE IF NOT EXISTS benh_nhan (
  id              BIGINT AUTO_INCREMENT PRIMARY KEY,
  tai_khoan_id    BIGINT UNIQUE,                  -- NULL: khách chưa có tài khoản
  ho_ten          VARCHAR(100) NOT NULL,
  so_dien_thoai   VARCHAR(15),
  email           VARCHAR(100),
  ngay_sinh       DATE,
  gioi_tinh       ENUM('NAM','NU','KHAC'),
  dia_chi         VARCHAR(255),
  so_bhyt         VARCHAR(20),
  tien_su_benh    TEXT,
  ngay_tao        DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  CONSTRAINT fk_bn_tk FOREIGN KEY (tai_khoan_id) REFERENCES tai_khoan(id),
  INDEX idx_bn_sdt (so_dien_thoai)
) ENGINE=InnoDB;

-- -------------------------------------------------------------
-- 5. Ca làm việc (F15) và phân công (F16).
--    F15: QT tạo ca theo tuần, chưa có bác sĩ/phòng (CHUA_PHAN_CONG).
--    F16: QT gán bác sĩ + phòng -> DA_PHAN_CONG, lúc này mới mở đặt.
--    F17/F18: báo bận được duyệt -> NGUNG_NHAN.
--    BR01: giờ bắt đầu ở phút 00 hoặc 30, độ dài là bội số 30 phút.
--    BR09 (bác sĩ, phòng không chồng ca) kiểm tra trong PhanCongService.
-- -------------------------------------------------------------
CREATE TABLE IF NOT EXISTS ca_lam (
  id              BIGINT AUTO_INCREMENT PRIMARY KEY,
  ngay            DATE NOT NULL,
  gio_bat_dau     TIME NOT NULL,
  gio_ket_thuc    TIME NOT NULL,
  bac_si_id       BIGINT,
  phong_id        BIGINT,
  trang_thai      ENUM('CHUA_PHAN_CONG','DA_PHAN_CONG','NGUNG_NHAN') NOT NULL DEFAULT 'CHUA_PHAN_CONG',
  tao_boi         BIGINT NOT NULL,
  ngay_tao        DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  CONSTRAINT fk_ca_bs  FOREIGN KEY (bac_si_id) REFERENCES bac_si(tai_khoan_id),
  CONSTRAINT fk_ca_ph  FOREIGN KEY (phong_id)  REFERENCES phong(id),
  CONSTRAINT fk_ca_tao FOREIGN KEY (tao_boi)   REFERENCES tai_khoan(id),
  CONSTRAINT ck_ca_gio   CHECK (gio_ket_thuc > gio_bat_dau),
  CONSTRAINT ck_ca_phut  CHECK (MINUTE(gio_bat_dau) IN (0, 30) AND SECOND(gio_bat_dau) = 0),
  CONSTRAINT ck_ca_boi30 CHECK (MOD(TIME_TO_SEC(gio_ket_thuc) - TIME_TO_SEC(gio_bat_dau), 1800) = 0),
  CONSTRAINT ck_ca_pc    CHECK (trang_thai = 'CHUA_PHAN_CONG' OR (bac_si_id IS NOT NULL AND phong_id IS NOT NULL)),
  INDEX idx_ca_ngay (ngay),
  INDEX idx_ca_bs_ngay (bac_si_id, ngay),
  INDEX idx_ca_ph_ngay (phong_id, ngay)
) ENGINE=InnoDB;

-- Khung 30 phút sinh tự động khi tạo ca (F15-2: ca 08:00-10:00 -> 4 khung)
CREATE TABLE IF NOT EXISTS khung_gio (
  id              BIGINT AUTO_INCREMENT PRIMARY KEY,
  ca_lam_id       BIGINT NOT NULL,
  gio_bat_dau     TIME NOT NULL,
  gio_ket_thuc    TIME NOT NULL,
  CONSTRAINT fk_kg_ca FOREIGN KEY (ca_lam_id) REFERENCES ca_lam(id) ON DELETE CASCADE,
  CONSTRAINT uq_kg UNIQUE (ca_lam_id, gio_bat_dau)
) ENGINE=InnoDB;

-- -------------------------------------------------------------
-- 6. Lịch hẹn (F04-F06, F08-F13).
--    BR10: CHO_XAC_NHAN -> DA_XAC_NHAN -> DA_CHECK_IN -> HOAN_THANH
--          Hủy -> DA_HUY. Cuối ngày chưa check-in -> VANG_MAT.
--    ca_lam_id và thoi_gian_kham chép từ khung giờ để kiểm tra nhanh;
--    khi đổi lịch (F05) cập nhật cả 3 cột khung_gio_id, ca_lam_id, thoi_gian_kham.
-- -------------------------------------------------------------
CREATE TABLE IF NOT EXISTS lich_hen (
  id              BIGINT AUTO_INCREMENT PRIMARY KEY,
  ma_lich         VARCHAR(20) NOT NULL UNIQUE,    -- vd LH20261220-0007
  benh_nhan_id    BIGINT NOT NULL,
  khung_gio_id    BIGINT NOT NULL,
  ca_lam_id       BIGINT NOT NULL,
  thoi_gian_kham  DATETIME NOT NULL,
  loai            ENUM('DAT_TRUOC','KHONG_HEN','TAI_KHAM') NOT NULL DEFAULT 'DAT_TRUOC',
  tai_kham_tu_id  BIGINT,                         -- F13: lần khám trước
  ly_do_kham      VARCHAR(255),
  trang_thai      ENUM('CHO_XAC_NHAN','DA_XAC_NHAN','DA_CHECK_IN','HOAN_THANH','DA_HUY','VANG_MAT')
                  NOT NULL DEFAULT 'CHO_XAC_NHAN',
  so_thu_tu       INT,                            -- F09: cấp khi check-in, đếm theo ca
  nguoi_tao_id    BIGINT NOT NULL,                -- BN tự đặt, LT đặt hộ, BS hẹn tái khám
  ly_do_huy       VARCHAR(255),
  huy_boi         BIGINT,
  thoi_diem_huy   DATETIME,
  phien_ban       INT NOT NULL DEFAULT 0,         -- tăng mỗi lần sửa; chặn lưu đè (F08-2)
  ngay_tao        DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  ngay_cap_nhat   DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,

  -- BR01 + NFR04: một khung chỉ có 1 lịch còn hiệu lực.
  -- Cột tự tính = khung_gio_id khi lịch còn hiệu lực, = NULL khi đã hủy/vắng.
  -- UNIQUE cho phép nhiều NULL -> hủy xong khung được đặt lại.
  giu_cho_khung   BIGINT GENERATED ALWAYS AS (
                    CASE WHEN trang_thai IN ('DA_HUY','VANG_MAT') THEN NULL
                         ELSE khung_gio_id END) STORED,
  -- BR02: một bệnh nhân không có 2 lịch còn hiệu lực cùng giờ, kể cả khác bác sĩ.
  giu_gio_bn      VARCHAR(40) GENERATED ALWAYS AS (
                    CASE WHEN trang_thai IN ('DA_HUY','VANG_MAT') THEN NULL
                         ELSE CONCAT(benh_nhan_id, '@', CAST(thoi_gian_kham AS CHAR)) END) STORED,

  CONSTRAINT fk_lh_bn   FOREIGN KEY (benh_nhan_id)   REFERENCES benh_nhan(id),
  CONSTRAINT fk_lh_kg   FOREIGN KEY (khung_gio_id)   REFERENCES khung_gio(id),
  CONSTRAINT fk_lh_ca   FOREIGN KEY (ca_lam_id)      REFERENCES ca_lam(id),
  CONSTRAINT fk_lh_tk   FOREIGN KEY (tai_kham_tu_id) REFERENCES lich_hen(id),
  CONSTRAINT fk_lh_tao  FOREIGN KEY (nguoi_tao_id)   REFERENCES tai_khoan(id),
  CONSTRAINT fk_lh_huy  FOREIGN KEY (huy_boi)        REFERENCES tai_khoan(id),
  CONSTRAINT uq_lh_giu_cho UNIQUE (giu_cho_khung),
  CONSTRAINT uq_lh_bn_gio  UNIQUE (giu_gio_bn),
  CONSTRAINT uq_lh_stt     UNIQUE (ca_lam_id, so_thu_tu),   -- F09-3: không cấp 2 số trùng
  INDEX idx_lh_bn (benh_nhan_id, trang_thai),
  INDEX idx_lh_ngay (thoi_gian_kham, trang_thai)
) ENGINE=InnoDB;

-- -------------------------------------------------------------
-- 7. Kết quả khám (F12) - 1-1 với lịch hẹn
-- -------------------------------------------------------------
CREATE TABLE IF NOT EXISTS ket_qua_kham (
  lich_hen_id     BIGINT PRIMARY KEY,
  chan_doan       TEXT NOT NULL,
  ket_qua         TEXT,
  loi_dan         TEXT,
  bac_si_id       BIGINT NOT NULL,
  ngay_tao        DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  CONSTRAINT fk_kq_lh FOREIGN KEY (lich_hen_id) REFERENCES lich_hen(id),
  CONSTRAINT fk_kq_bs FOREIGN KEY (bac_si_id)   REFERENCES bac_si(tai_khoan_id)
) ENGINE=InnoDB;

-- -------------------------------------------------------------
-- 8. Báo bận (F17): BS gửi, QT duyệt hoặc từ chối đúng một lần.
--    Mỗi ca chỉ có 1 yêu cầu đang chờ duyệt.
-- -------------------------------------------------------------
CREATE TABLE IF NOT EXISTS bao_ban (
  id               BIGINT AUTO_INCREMENT PRIMARY KEY,
  ca_lam_id        BIGINT NOT NULL,
  bac_si_id        BIGINT NOT NULL,
  ly_do            VARCHAR(255) NOT NULL,
  thoi_diem_bao    DATETIME NOT NULL,             -- mốc tính 24 giờ (BR06, BR07)
  trang_thai       ENUM('CHO_DUYET','DA_DUYET','TU_CHOI') NOT NULL DEFAULT 'CHO_DUYET',
  nguoi_duyet_id   BIGINT,
  thoi_diem_duyet  DATETIME,
  ghi_chu_duyet    VARCHAR(255),
  dang_cho_ca      BIGINT GENERATED ALWAYS AS (
                     CASE WHEN trang_thai = 'CHO_DUYET' THEN ca_lam_id ELSE NULL END) STORED,
  CONSTRAINT fk_bb_ca FOREIGN KEY (ca_lam_id)      REFERENCES ca_lam(id),
  CONSTRAINT fk_bb_bs FOREIGN KEY (bac_si_id)      REFERENCES bac_si(tai_khoan_id),
  CONSTRAINT fk_bb_qt FOREIGN KEY (nguoi_duyet_id) REFERENCES tai_khoan(id),
  CONSTRAINT uq_bb_cho UNIQUE (dang_cho_ca)
) ENGINE=InnoDB;

-- -------------------------------------------------------------
-- 9. Xử lý từng lịch bị ảnh hưởng (F18). Mỗi lịch chỉ xét 1 lần (F18-8).
--    phut_bao_truoc >= 1440 -> HUY_EMAIL; < 1440 -> GOI_DIEN (LT gọi).
-- -------------------------------------------------------------
CREATE TABLE IF NOT EXISTS xu_ly_bao_ban (
  id              BIGINT AUTO_INCREMENT PRIMARY KEY,
  bao_ban_id      BIGINT NOT NULL,
  lich_hen_id     BIGINT NOT NULL,
  phut_bao_truoc  INT NOT NULL,
  nhanh           ENUM('HUY_EMAIL','GOI_DIEN') NOT NULL,
  trang_thai      ENUM('DA_HUY_CHO_EMAIL','CAN_GOI','DA_LIEN_HE','CHUA_LIEN_LAC_DUOC') NOT NULL,
  ghi_chu         VARCHAR(255),
  nguoi_xu_ly_id  BIGINT,
  cap_nhat_luc    DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  CONSTRAINT fk_xl_bb FOREIGN KEY (bao_ban_id)     REFERENCES bao_ban(id),
  CONSTRAINT fk_xl_lh FOREIGN KEY (lich_hen_id)    REFERENCES lich_hen(id),
  CONSTRAINT fk_xl_nv FOREIGN KEY (nguoi_xu_ly_id) REFERENCES tai_khoan(id),
  CONSTRAINT uq_xl UNIQUE (bao_ban_id, lich_hen_id)
) ENGINE=InnoDB;

-- -------------------------------------------------------------
-- 10. Email đã gửi (F07, TV5). Không gửi trùng cùng loại cho cùng phiên bản lịch (F07-3).
-- -------------------------------------------------------------
CREATE TABLE IF NOT EXISTS email_da_gui (
  id              BIGINT AUTO_INCREMENT PRIMARY KEY,
  lich_hen_id     BIGINT NOT NULL,
  loai            ENUM('XAC_NHAN','NHAC_LICH','HUY_LICH','MOI_DAT_LAI') NOT NULL,
  phien_ban_lich  INT NOT NULL,
  gui_toi         VARCHAR(100) NOT NULL,
  thanh_cong      BOOLEAN NOT NULL,
  loi             VARCHAR(255),
  thoi_diem_gui   DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  CONSTRAINT fk_em_lh FOREIGN KEY (lich_hen_id) REFERENCES lich_hen(id),
  CONSTRAINT uq_em UNIQUE (lich_hen_id, loai, phien_ban_lich)
) ENGINE=InnoDB;

-- -------------------------------------------------------------
-- 11. Đánh giá (F19, TV5): mỗi lịch hoàn thành tối đa 1 đánh giá.
-- -------------------------------------------------------------
CREATE TABLE IF NOT EXISTS danh_gia (
  id              BIGINT AUTO_INCREMENT PRIMARY KEY,
  lich_hen_id     BIGINT NOT NULL UNIQUE,
  so_sao          TINYINT NOT NULL,
  nhan_xet        VARCHAR(500),
  ngay_tao        DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  CONSTRAINT fk_dg_lh FOREIGN KEY (lich_hen_id) REFERENCES lich_hen(id),
  CONSTRAINT ck_dg_sao CHECK (so_sao BETWEEN 1 AND 5)
) ENGINE=InnoDB;
