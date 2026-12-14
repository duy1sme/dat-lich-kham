USE dat_lich_kham;
-- 4 tai khoan thu, mat khau deu la 123456
INSERT INTO tai_khoan (email, mat_khau_hash, ho_ten, so_dien_thoai, vai_tro) VALUES
 ('quantri@test.vn',  '$2a$10$AgBqG0rc5iK7IsqJqDYMSuSxf4pPipoZU/goU66NUrTKb18WpVvke', 'Quản trị Test', '0901000001', 'QUAN_TRI'),
 ('letan@test.vn',    '$2a$10$AgBqG0rc5iK7IsqJqDYMSuSxf4pPipoZU/goU66NUrTKb18WpVvke', 'Lễ tân Test',   '0901000002', 'LE_TAN'),
 ('bacsi@test.vn',    '$2a$10$AgBqG0rc5iK7IsqJqDYMSuSxf4pPipoZU/goU66NUrTKb18WpVvke', 'BS. Test',      '0901000003', 'BAC_SI'),
 ('benhnhan@test.vn', '$2a$10$AgBqG0rc5iK7IsqJqDYMSuSxf4pPipoZU/goU66NUrTKb18WpVvke', 'Bệnh nhân Test','0901000004', 'BENH_NHAN');
INSERT INTO benh_nhan (tai_khoan_id) SELECT id FROM tai_khoan WHERE email = 'benhnhan@test.vn';
