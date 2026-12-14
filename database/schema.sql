-- =============================================================
-- CSDL: Đặt lịch khám bệnh (MySQL 8)
-- Người phụ trách: TV2 (Backend)
-- Chạy tay:  mysql -u root -p < database/schema.sql
-- Chạy lại nhiều lần không lỗi (dùng IF NOT EXISTS).
-- Muốn xoá sạch để tạo lại: DROP DATABASE dat_lich_kham; rồi chạy lại file.
-- =============================================================

CREATE DATABASE IF NOT EXISTS dat_lich_kham
  CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE dat_lich_kham;

-- -------------------------------------------------------------
-- 1. Tài khoản và phân quyền (F01)
--    4 vai trò: bệnh nhân, lễ tân, bác sĩ, quản trị
-- -------------------------------------------------------------
CREATE TABLE IF NOT EXISTS tai_khoan (
  id              BIGINT AUTO_INCREMENT PRIMARY KEY,
  email           VARCHAR(100) NOT NULL UNIQUE,
  mat_khau_hash   VARCHAR(100) NOT NULL,          -- BCrypt, không lưu mật khẩu thô
  ho_ten          VARCHAR(100) NOT NULL,
  so_dien_thoai   VARCHAR(15),
  vai_tro         ENUM('BENH_NHAN','LE_TAN','BAC_SI','QUAN_TRI') NOT NULL,
  kich_hoat       BOOLEAN NOT NULL DEFAULT TRUE,
  ngay_tao        DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB;

-- -------------------------------------------------------------
-- 2. Hồ sơ bệnh nhân (F02) — 1-1 với tai_khoan
-- -------------------------------------------------------------
CREATE TABLE IF NOT EXISTS benh_nhan (
  tai_khoan_id    BIGINT PRIMARY KEY,
  ngay_sinh       DATE,
  gioi_tinh       ENUM('NAM','NU','KHAC'),
  dia_chi         VARCHAR(255),
  so_bhyt         VARCHAR(20),
  tien_su_benh    TEXT,
  CONSTRAINT fk_bn_tk FOREIGN KEY (tai_khoan_id) REFERENCES tai_khoan(id)
) ENGINE=InnoDB;

-- -------------------------------------------------------------
-- 3. Chuyên khoa và bác sĩ (F03 tra cứu)
-- -------------------------------------------------------------
CREATE TABLE IF NOT EXISTS chuyen_khoa (
  id              BIGINT AUTO_INCREMENT PRIMARY KEY,
  ten             VARCHAR(100) NOT NULL UNIQUE,
  mo_ta           VARCHAR(255)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS bac_si (
  tai_khoan_id    BIGINT PRIMARY KEY,
  chuyen_khoa_id  BIGINT NOT NULL,
  hoc_vi          VARCHAR(50),                    -- ThS, TS, BSCKI...
  phong_kham      VARCHAR(20),
  gioi_thieu      TEXT,
  CONSTRAINT fk_bs_tk FOREIGN KEY (tai_khoan_id)   REFERENCES tai_khoan(id),
  CONSTRAINT fk_bs_ck FOREIGN KEY (chuyen_khoa_id) REFERENCES chuyen_khoa(id)
) ENGINE=InnoDB;

-- -------------------------------------------------------------
-- 4. Ca làm việc và khung giờ (F14–F16, quản trị tạo)
--    1 ca = 1 bác sĩ, 1 buổi. Tạo ca xong hệ thống sinh các khung giờ
--    theo thoi_luong_phut (vd 08:00–11:00, 30 phút → 6 khung).
-- -------------------------------------------------------------
CREATE TABLE IF NOT EXISTS ca_lam (
  id               BIGINT AUTO_INCREMENT PRIMARY KEY,
  bac_si_id        BIGINT NOT NULL,
  ngay             DATE NOT NULL,
  gio_bat_dau      TIME NOT NULL,
  gio_ket_thuc     TIME NOT NULL,
  thoi_luong_phut  SMALLINT NOT NULL DEFAULT 30,
  trang_thai       ENUM('MO','BAC_SI_BAN','DA_DONG') NOT NULL DEFAULT 'MO',
  tao_boi          BIGINT NOT NULL,               -- tài khoản quản trị
  ngay_tao         DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  CONSTRAINT fk_ca_bs  FOREIGN KEY (bac_si_id) REFERENCES bac_si(tai_khoan_id),
  CONSTRAINT fk_ca_tao FOREIGN KEY (tao_boi)   REFERENCES tai_khoan(id),
  CONSTRAINT uq_ca UNIQUE (bac_si_id, ngay, gio_bat_dau),
  CONSTRAINT ck_ca_gio CHECK (gio_ket_thuc > gio_bat_dau),
  CONSTRAINT ck_ca_tl  CHECK (thoi_luong_phut BETWEEN 5 AND 120)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS khung_gio (
  id              BIGINT AUTO_INCREMENT PRIMARY KEY,
  ca_lam_id       BIGINT NOT NULL,
  gio_bat_dau     TIME NOT NULL,
  gio_ket_thuc    TIME NOT NULL,
  trang_thai      ENUM('TRONG','DA_DAT','KHOA') NOT NULL DEFAULT 'TRONG',  -- KHOA: bác sĩ bận
  CONSTRAINT fk_kg_ca FOREIGN KEY (ca_lam_id) REFERENCES ca_lam(id),
  CONSTRAINT uq_kg UNIQUE (ca_lam_id, gio_bat_dau)
) ENGINE=InnoDB;

-- -------------------------------------------------------------
-- 5. Lịch hẹn (F04 đặt, F05 đổi/hủy, F06 lịch sử, F08–F13 xử lý)
--    Luồng trạng thái:
--    CHO_XAC_NHAN -> DA_XAC_NHAN -> DA_CHECK_IN -> DANG_KHAM -> HOAN_THANH
--    Nhánh phụ: -> DA_HUY (bệnh nhân/lễ tân hủy), -> VANG_MAT
-- -------------------------------------------------------------
CREATE TABLE IF NOT EXISTS lich_hen (
  id              BIGINT AUTO_INCREMENT PRIMARY KEY,
  ma_lich         VARCHAR(20) NOT NULL UNIQUE,    -- vd LH20261214-0001, in trên email
  benh_nhan_id    BIGINT NOT NULL,
  khung_gio_id    BIGINT NOT NULL,
  ly_do_kham      VARCHAR(255),
  trang_thai      ENUM('CHO_XAC_NHAN','DA_XAC_NHAN','DA_CHECK_IN','DANG_KHAM',
                       'HOAN_THANH','DA_HUY','VANG_MAT') NOT NULL DEFAULT 'CHO_XAC_NHAN',
  so_thu_tu       INT,                            -- lễ tân cấp khi check-in (F09, F10)
  ly_do_huy       VARCHAR(255),
  huy_boi         BIGINT,                         -- tài khoản bấm hủy
  thoi_diem_huy   DATETIME,
  doi_tu_id       BIGINT,                         -- F05: lịch cũ nếu đây là lịch đổi
  ngay_tao        DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  ngay_cap_nhat   DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,

  -- CHỐNG ĐẶT TRÙNG: cột tự tính, bằng khung_gio_id khi lịch còn hiệu lực,
  -- bằng NULL khi đã hủy/vắng. UNIQUE cho phép nhiều NULL, nên:
  --   * 2 lịch còn hiệu lực KHÔNG thể cùng 1 khung giờ (MySQL chặn ở mức CSDL)
  --   * Hủy xong thì khung giờ được đặt lại bình thường
  giu_cho_khung   BIGINT GENERATED ALWAYS AS (
                    CASE WHEN trang_thai IN ('DA_HUY','VANG_MAT') THEN NULL
                         ELSE khung_gio_id END) STORED,

  CONSTRAINT fk_lh_bn   FOREIGN KEY (benh_nhan_id) REFERENCES benh_nhan(tai_khoan_id),
  CONSTRAINT fk_lh_kg   FOREIGN KEY (khung_gio_id) REFERENCES khung_gio(id),
  CONSTRAINT fk_lh_huy  FOREIGN KEY (huy_boi)      REFERENCES tai_khoan(id),
  CONSTRAINT fk_lh_doi  FOREIGN KEY (doi_tu_id)    REFERENCES lich_hen(id),
  CONSTRAINT uq_lh_giu_cho UNIQUE (giu_cho_khung),
  INDEX idx_lh_bn (benh_nhan_id, trang_thai)
) ENGINE=InnoDB;

-- -------------------------------------------------------------
-- 6. Kết quả khám (F12, F13) — 1-1 với lịch hẹn
-- -------------------------------------------------------------
CREATE TABLE IF NOT EXISTS ket_qua_kham (
  lich_hen_id     BIGINT PRIMARY KEY,
  trieu_chung     TEXT,
  chan_doan       TEXT NOT NULL,
  chi_dinh        TEXT,                           -- thuốc, xét nghiệm, hẹn tái khám
  ghi_chu         TEXT,
  ngay_tao        DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  CONSTRAINT fk_kq_lh FOREIGN KEY (lich_hen_id) REFERENCES lich_hen(id)
) ENGINE=InnoDB;

-- -------------------------------------------------------------
-- 7. Bác sĩ báo bận (F17) và lễ tân xử lý (F18)
-- -------------------------------------------------------------
CREATE TABLE IF NOT EXISTS bao_ban (
  id              BIGINT AUTO_INCREMENT PRIMARY KEY,
  bac_si_id       BIGINT NOT NULL,
  ca_lam_id       BIGINT NOT NULL,
  ly_do           VARCHAR(255) NOT NULL,
  trang_thai      ENUM('CHO_XU_LY','DA_XU_LY','TU_CHOI') NOT NULL DEFAULT 'CHO_XU_LY',
  xu_ly_boi       BIGINT,                         -- lễ tân
  ngay_tao        DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  CONSTRAINT fk_bb_bs FOREIGN KEY (bac_si_id) REFERENCES bac_si(tai_khoan_id),
  CONSTRAINT fk_bb_ca FOREIGN KEY (ca_lam_id) REFERENCES ca_lam(id),
  CONSTRAINT fk_bb_xl FOREIGN KEY (xu_ly_boi) REFERENCES tai_khoan(id)
) ENGINE=InnoDB;

-- -------------------------------------------------------------
-- 8. Email đã gửi (F07) — UNIQUE để không gửi trùng
-- -------------------------------------------------------------
CREATE TABLE IF NOT EXISTS email_da_gui (
  id              BIGINT AUTO_INCREMENT PRIMARY KEY,
  lich_hen_id     BIGINT NOT NULL,
  loai            ENUM('XAC_NHAN','NHAC_LICH','HUY_LICH','DOI_LICH') NOT NULL,
  gui_toi         VARCHAR(100) NOT NULL,
  thanh_cong      BOOLEAN NOT NULL,
  loi             VARCHAR(255),
  thoi_diem_gui   DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  CONSTRAINT fk_em_lh FOREIGN KEY (lich_hen_id) REFERENCES lich_hen(id),
  CONSTRAINT uq_em UNIQUE (lich_hen_id, loai)
) ENGINE=InnoDB;

-- -------------------------------------------------------------
-- 9. Đánh giá (F19) — mỗi lịch hoàn thành chỉ được đánh giá 1 lần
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
