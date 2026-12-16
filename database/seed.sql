-- Du lieu toi thieu de TV2 tu chay thu API va de nhom mo frontend thay du 4 vai tro (khong thay seed.sql cua TV4).
-- Mat khau cua ca 4 tai khoan deu la 123456 (chuoi BCrypt ben duoi).
SET NAMES utf8mb4; -- de tieng Viet khong bi loi font khi chay bang dong lenh mysql
USE dat_lich_kham;

INSERT IGNORE INTO tai_khoan (email, mat_khau_hash, ho_ten, so_dien_thoai, vai_tro) VALUES
 ('quantri@test.vn',  '$2a$10$AgBqG0rc5iK7IsqJqDYMSuSxf4pPipoZU/goU66NUrTKb18WpVvke', 'Quản trị Test',  '0901000001', 'QUAN_TRI'),
 ('letan@test.vn',    '$2a$10$AgBqG0rc5iK7IsqJqDYMSuSxf4pPipoZU/goU66NUrTKb18WpVvke', 'Lễ tân Test',    '0901000002', 'LE_TAN'),
 ('bacsi@test.vn',    '$2a$10$AgBqG0rc5iK7IsqJqDYMSuSxf4pPipoZU/goU66NUrTKb18WpVvke', 'BS. Test',       '0901000003', 'BAC_SI'),
 ('benhnhan@test.vn', '$2a$10$AgBqG0rc5iK7IsqJqDYMSuSxf4pPipoZU/goU66NUrTKb18WpVvke', 'Bệnh nhân Test', '0901000004', 'BENH_NHAN');

INSERT IGNORE INTO benh_nhan (tai_khoan_id, ho_ten, so_dien_thoai, email)
SELECT id, ho_ten, so_dien_thoai, email FROM tai_khoan WHERE email = 'benhnhan@test.vn';

INSERT IGNORE INTO chuyen_khoa (ma, ten, mo_ta, trieu_chung) VALUES
 ('NOI', 'Nội tổng quát', 'Khám và điều trị bệnh nội khoa thường gặp', 'Sốt, ho, đau đầu, mệt mỏi');

INSERT IGNORE INTO phong (ma, ten) VALUES ('P101', 'Phòng 101'), ('P102', 'Phòng 102');

INSERT IGNORE INTO bac_si (tai_khoan_id, ma, chuyen_khoa_id, hoc_vi)
SELECT t.id, 'BS001', c.id, 'ThS.BS' FROM tai_khoan t, chuyen_khoa c
WHERE t.email = 'bacsi@test.vn' AND c.ma = 'NOI';

-- -------------------------------------------------------------
-- Ca lam + khung gio cho 7 ngay toi (tinh tu ngay chay file, nen chay lai luc nao cung con ngay tuong lai).
-- BS001 o P101: ca sang 08:00-11:00 (6 khung), ca chieu 13:30-16:30 (6 khung), da phan cong.
-- Them 1 ca CHUA_PHAN_CONG moi ngay 17:00-18:00 de man quan tri thu phan cong (F16).
-- Muon co ca moi thi chay lai file tu dau (sau schema.sql) hoac tao ca o man quan tri.
-- -------------------------------------------------------------
INSERT IGNORE INTO ca_lam (ngay, gio_bat_dau, gio_ket_thuc, bac_si_id, phong_id, trang_thai, tao_boi)
WITH RECURSIVE ngay_toi (n) AS (SELECT 0 UNION ALL SELECT n + 1 FROM ngay_toi WHERE n < 6)
SELECT DATE_ADD(CURDATE(), INTERVAL d.n DAY), c.bd, c.kt,
       IF(c.phan_cong, b.tai_khoan_id, NULL), IF(c.phan_cong, p.id, NULL),
       IF(c.phan_cong, 'DA_PHAN_CONG', 'CHUA_PHAN_CONG'), q.id
FROM ngay_toi d
CROSS JOIN (SELECT '08:00:00' bd, '11:00:00' kt, TRUE phan_cong
            UNION ALL SELECT '13:30:00', '16:30:00', TRUE
            UNION ALL SELECT '17:00:00', '18:00:00', FALSE) c
JOIN bac_si b   ON b.ma = 'BS001'
JOIN phong p    ON p.ma = 'P101'
JOIN tai_khoan q ON q.email = 'quantri@test.vn'
WHERE NOT EXISTS (SELECT 1 FROM ca_lam old WHERE old.ngay=DATE_ADD(CURDATE(), INTERVAL d.n DAY) AND old.gio_bat_dau=c.bd AND old.gio_ket_thuc=c.kt);

-- Sinh khung 30 phut cho moi ca vua tao (giong CaLamService lam khi tao ca qua API).
INSERT IGNORE INTO khung_gio (ca_lam_id, gio_bat_dau, gio_ket_thuc)
WITH RECURSIVE so (i) AS (SELECT 0 UNION ALL SELECT i + 1 FROM so WHERE i < 47)
SELECT c.id,
       ADDTIME(c.gio_bat_dau, SEC_TO_TIME(so.i * 1800)),
       ADDTIME(c.gio_bat_dau, SEC_TO_TIME((so.i + 1) * 1800))
FROM ca_lam c
JOIN so ON ADDTIME(c.gio_bat_dau, SEC_TO_TIME((so.i + 1) * 1800)) <= c.gio_ket_thuc
WHERE NOT EXISTS (SELECT 1 FROM khung_gio k WHERE k.ca_lam_id = c.id);
