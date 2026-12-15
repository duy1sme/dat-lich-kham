/*
 * Chay thu toan bo API backend cua TV2 (F01-F18) trong trinh duyet.
 * Cach dung:
 *   1. Xoa database, chay lai database/schema.sql roi database/tai-khoan-thu.sql
 *   2. Chay backend, mo http://localhost:8080, bam F12 -> tab Console
 *   3. Dan toan bo file nay vao Console, Enter. Doi chay xong, xem dong TONG KET cuoi cung.
 * Script tu tao bac si, phong, benh nhan moi bang ma ngau nhien nen chay lai nhieu lan duoc.
 * Can tai khoan quantri@test.vn va letan@test.vn (mat khau 123456) tu file tai-khoan-thu.sql.
 */
(async () => {
  const ketQua = [];
  const goi = async (m, u, b) => {
    const r = await fetch(u, { method: m, credentials: 'same-origin',
      headers: b ? { 'Content-Type': 'application/json' } : {}, body: b ? JSON.stringify(b) : undefined });
    const t = await r.text(); let d = null;
    try { d = t ? JSON.parse(t) : null; } catch (e) { d = t; }
    return { s: r.status, d };
  };
  const kiem = (ten, dung, chiTiet) => {
    ketQua.push({ ten, dung: !!dung });
    console.log((dung ? '%c✔ ' : '%c✘ ') + ten + (dung ? '' : '  → ' + JSON.stringify(chiTiet)),
      dung ? 'color:green' : 'color:red;font-weight:bold');
  };
  const dangNhap = async (email) => {
    await goi('POST', '/api/auth/dang-xuat');
    const r = await goi('POST', '/api/auth/dang-nhap', { email, matKhau: '123456' });
    kiem('Đăng nhập ' + email, r.s === 200, r);
    return r.d;
  };
  const pad = n => String(n).padStart(2, '0');
  const ngay = d => d.getFullYear() + '-' + pad(d.getMonth() + 1) + '-' + pad(d.getDate());
  const congNgay = k => new Date(Date.now() + k * 86400000);
  const thu = d => ((d.getDay() + 6) % 7) + 1; // 1 = thu Hai ... 7 = Chu nhat
  const ma = Math.random().toString(36).slice(2, 7).toUpperCase();
  const sdt = () => '09' + String(Math.floor(Math.random() * 1e8)).padStart(8, '0');
  const homNay = new Date(), mai = congNgay(1), ngayKia = congNgay(2), xa = congNgay(31);
  const taoCa = async (d, bd, kt, soCa = 1) =>
    goi('POST', '/api/quan-tri/ca-lam', { tuNgay: ngay(d), denNgay: ngay(d), cacThu: [thu(d)], gioBatDau: bd, gioKetThuc: kt, soCa });

  console.log('%c=== THỬ API TV2, mã chạy ' + ma + ' ===', 'font-weight:bold');

  // ---------------------------------------------------------------- F01 phan quyen
  await goi('POST', '/api/auth/dang-xuat');
  let r = await goi('GET', '/api/benh-nhan/ho-so');
  kiem('Chưa đăng nhập gọi API → 401 CHUA_DANG_NHAP', r.s === 401 && r.d.maLoi === 'CHUA_DANG_NHAP', r);
  r = await goi('POST', '/api/auth/dang-nhap', { email: 'quantri@test.vn', matKhau: 'sai' });
  kiem('Sai mật khẩu → 401 SAI_TAI_KHOAN (F01-3)', r.s === 401 && r.d.maLoi === 'SAI_TAI_KHOAN', r);

  // ---------------------------------------------------------------- F14 danh muc
  const qt = await dangNhap('quantri@test.vn');
  r = await goi('POST', '/api/quan-tri/chuyen-khoa', { ma: 'CK' + ma, ten: 'Chuyên khoa ' + ma, moTa: 'Thử', trieuChung: 'Ho' });
  kiem('F14 thêm chuyên khoa', r.s === 201, r); const ck = r.d;
  r = await goi('POST', '/api/quan-tri/chuyen-khoa', { ma: 'CK' + ma, ten: 'Khác ' + ma });
  kiem('F14-3 trùng mã chuyên khoa → 409 MA_DA_TON_TAI', r.s === 409 && r.d.maLoi === 'MA_DA_TON_TAI', r);
  const phong = [];
  for (const i of [1, 2, 3]) {
    r = await goi('POST', '/api/quan-tri/phong', { ma: 'P' + ma + i, ten: 'Phòng ' + ma + i });
    kiem('F14 thêm phòng ' + i, r.s === 201, r); phong.push(r.d);
  }
  r = await goi('PUT', '/api/quan-tri/phong/' + phong[0].id, { ma: 'P' + ma + '1', ten: 'Phòng 1 đã sửa' });
  kiem('F14-2 sửa phòng', r.s === 200 && r.d.ten === 'Phòng 1 đã sửa', r);
  const bs = [];
  for (const i of ['A', 'B']) {
    r = await goi('POST', '/api/quan-tri/bac-si', { email: 'bs' + i.toLowerCase() + ma.toLowerCase() + '@test.vn', matKhau: '123456',
      hoTen: 'BS ' + i + ' ' + ma, soDienThoai: sdt(), ma: 'BS' + ma + i, chuyenKhoaId: ck.id, hocVi: 'ThS' });
    kiem('F14 thêm bác sĩ ' + i, r.s === 201, r); bs.push(r.d);
  }
  r = await goi('GET', '/api/quan-tri/tai-khoan?vaiTro=LE_TAN');
  kiem('F14 xem tài khoản lễ tân', r.s === 200 && r.d.length >= 1, r);

  // ---------------------------------------------------------------- F15 tao ca
  r = await goi('POST', '/api/quan-tri/ca-lam/xem-truoc', { tuNgay: ngay(mai), denNgay: ngay(mai), cacThu: [thu(mai)], gioBatDau: '08:00', gioKetThuc: '10:00', soCa: 1 });
  kiem('F15-2 ca 08:00–10:00 → 4 khung 08:00, 08:30, 09:00, 09:30',
    r.s === 200 && r.d[0].soKhung === 4 && r.d[0].cacKhung.join() === '08:00,08:30,09:00,09:30', r);
  r = await taoCa(mai, '10:00', '08:00');
  kiem('F15-3 giờ kết thúc trước giờ bắt đầu → 400', r.s === 400, r);
  r = await taoCa(mai, '08:00', '10:15');
  kiem('F15-4 ca dư 15 phút → 400', r.s === 400, r);
  r = await taoCa(mai, '08:00', '10:00', 2);
  kiem('F15 tạo 2 ca 08:00–10:00 ngày mai', r.s === 201 && r.d.length === 2 && r.d[0].trangThai === 'CHUA_PHAN_CONG', r);
  const [caA, caB] = r.d;
  r = await taoCa(mai, '09:30', '11:00');
  const caChong = r.d[0];
  r = await taoCa(mai, '10:00', '12:00');
  const caNoiTiep = r.d[0];

  // ---------------------------------------------------------------- F16 phan cong
  r = await goi('PUT', `/api/quan-tri/ca-lam/${caA.id}/phan-cong`, { bacSiId: bs[0].id, phongId: phong[0].id });
  kiem('F16-1 phân công ca A cho BS A, phòng 1', r.s === 200 && r.d.trangThai === 'DA_PHAN_CONG', r);
  r = await goi('PUT', `/api/quan-tri/ca-lam/${caB.id}/phan-cong`, { bacSiId: bs[0].id, phongId: phong[1].id });
  kiem('F16-3 cùng bác sĩ, khác phòng, chồng giờ → 409 TRUNG_BAC_SI', r.s === 409 && r.d.maLoi === 'TRUNG_BAC_SI', r);
  r = await goi('PUT', `/api/quan-tri/ca-lam/${caB.id}/phan-cong`, { bacSiId: bs[1].id, phongId: phong[0].id });
  kiem('F16-4 cùng phòng, khác bác sĩ, chồng giờ → 409 TRUNG_PHONG', r.s === 409 && r.d.maLoi === 'TRUNG_PHONG', r);
  r = await goi('PUT', `/api/quan-tri/ca-lam/${caB.id}/phan-cong`, { bacSiId: bs[1].id, phongId: phong[1].id });
  kiem('F16-5 đổi sang tài nguyên rảnh → lưu được', r.s === 200, r);
  r = await goi('PUT', `/api/quan-tri/ca-lam/${caChong.id}/phan-cong`, { bacSiId: bs[0].id, phongId: phong[2].id });
  kiem('F16-6 ca 09:30–11:00 trùng bác sĩ A → 409 TRUNG_BAC_SI', r.s === 409 && r.d.maLoi === 'TRUNG_BAC_SI', r);
  r = await goi('PUT', `/api/quan-tri/ca-lam/${caNoiTiep.id}/phan-cong`, { bacSiId: bs[0].id, phongId: phong[0].id });
  kiem('F16-2 ca nối tiếp 10:00–12:00 cùng bác sĩ, cùng phòng → cho phép', r.s === 200, r);
  r = await goi('GET', `/api/quan-tri/ca-lam/${caChong.id}/khung-gio`);
  const khungChuaPhanCong = r.d[0];

  // ---------------------------------------------------------------- F03 tra cuu
  await goi('POST', '/api/auth/dang-xuat');
  r = await goi('GET', '/api/chuyen-khoa');
  kiem('F03 xem chuyên khoa (không cần đăng nhập)', r.s === 200 && r.d.some(c => c.id === ck.id), r);
  r = await goi('GET', '/api/bac-si?chuyenKhoaId=' + ck.id);
  kiem('F03 lọc bác sĩ theo chuyên khoa', r.s === 200 && r.d.length === 2, r);
  r = await goi('GET', `/api/bac-si/${bs[0].id}/khung-gio?ngay=${ngay(mai)}`);
  const khungA = r.d.filter(k => k.caLamId === caA.id);
  kiem('F03-1 BS A ngày mai có 4 khung TRONG của ca A', r.s === 200 && khungA.length === 4 && khungA.every(k => k.trangThai === 'TRONG'), r);
  r = await goi('GET', `/api/bac-si/${bs[1].id}/khung-gio?ngay=${ngay(mai)}`);
  const khungB = r.d;

  // ---------------------------------------------------------------- F01 dang ky, F02 ho so
  const bn = [];
  for (const i of [1, 2]) {
    const email = 'bn' + i + ma.toLowerCase() + '@test.vn';
    r = await goi('POST', '/api/auth/dang-ky', { email, matKhau: '123456', hoTen: 'Bệnh nhân ' + i + ' ' + ma, soDienThoai: sdt() });
    kiem('F01-1 đăng ký bệnh nhân ' + i, r.s === 201 && r.d.vaiTro === 'BENH_NHAN', r);
    bn.push({ email, id: r.d.id });
  }
  r = await goi('POST', '/api/auth/dang-ky', { email: bn[0].email, matKhau: '123456', hoTen: 'Trùng' });
  kiem('F01-4 đăng ký trùng email → 409', r.s === 409 && r.d.maLoi === 'EMAIL_DA_TON_TAI', r);
  await dangNhap(bn[0].email);
  r = await goi('PUT', '/api/benh-nhan/ho-so', { hoTen: 'Bệnh nhân 1 ' + ma, soDienThoai: '12345' });
  kiem('F02-3 số điện thoại sai → 400', r.s === 400, r);
  r = await goi('PUT', '/api/benh-nhan/ho-so', { hoTen: 'Bệnh nhân 1 ' + ma, soDienThoai: sdt(), ngaySinh: '1999-05-20', gioiTinh: 'NU', diaChi: 'Hà Nội', soBhyt: '', tienSuBenh: '' });
  kiem('F02-1 cập nhật hồ sơ', r.s === 200 && r.d.ngaySinh === '1999-05-20', r);
  r = await goi('GET', '/api/quan-tri/tai-khoan');
  kiem('Bệnh nhân vào API quản trị → 403 (sai vai trò bị chặn)', r.s === 403 && r.d.maLoi === 'KHONG_CO_QUYEN', r);

  // ---------------------------------------------------------------- F04 dat lich
  r = await goi('POST', '/api/lich-hen', { khungGioId: khungA[0].id, lyDoKham: 'Đau đầu' });
  kiem('F04-1 BN1 đặt BS A 08:00 → 201 CHO_XAC_NHAN', r.s === 201 && r.d.trangThai === 'CHO_XAC_NHAN', r);
  const lich1 = r.d;
  const khungB0800 = khungB.find(k => k.gioBatDau === '08:00');
  r = await goi('POST', '/api/lich-hen', { khungGioId: khungB0800.id });
  kiem('F04-7 BN1 đặt BS B cùng 08:00 → 409 TRUNG_GIO_BENH_NHAN', r.s === 409 && r.d.maLoi === 'TRUNG_GIO_BENH_NHAN', r);
  r = await goi('POST', '/api/lich-hen', { khungGioId: khungChuaPhanCong.id });
  kiem('Ca chưa phân công → 409 KHUNG_GIO_KHONG_KHA_DUNG', r.s === 409 && r.d.maLoi === 'KHUNG_GIO_KHONG_KHA_DUNG', r);
  const [r1, r2] = await Promise.all([
    goi('POST', '/api/lich-hen', { khungGioId: khungA[1].id }),
    goi('POST', '/api/lich-hen', { khungGioId: khungA[1].id })]);
  kiem('F04-3/NFR04 2 yêu cầu đồng thời cùng khung → đúng 1 thành công, 1 bị 409',
    [r1.s, r2.s].sort().join() === '201,409', [r1, r2]);
  const lichDongThoi = r1.s === 201 ? r1.d : r2.d;

  await dangNhap(bn[1].email);
  r = await goi('POST', '/api/lich-hen', { khungGioId: khungA[0].id });
  kiem('F04-3 BN2 đặt khung BN1 đã giữ → 409 KHUNG_GIO_DA_DAT', r.s === 409 && r.d.maLoi === 'KHUNG_GIO_DA_DAT', r);
  r = await goi('POST', '/api/lich-hen', { khungGioId: khungB0800.id });
  kiem('F04-8 BN2 đặt BS B 08:00 (khác người, khác bác sĩ) → 201', r.s === 201, r);
  r = await goi('GET', '/api/lich-hen/' + lich1.id);
  kiem('F06-3 BN2 mở lịch của BN1 → 403', r.s === 403, r);
  r = await goi('GET', `/api/bac-si/${bs[0].id}/khung-gio?ngay=${ngay(mai)}`);
  kiem('F03-4 khung đã có người giữ hiện DA_DAT', r.d.find(k => k.id === khungA[0].id).trangThai === 'DA_DAT', r);

  // ---------------------------------------------------------------- F05 doi, huy
  await dangNhap(bn[0].email);
  r = await goi('PUT', `/api/lich-hen/${lich1.id}/doi`, { khungGioMoiId: khungB0800.id });
  kiem('F05-4 đổi sang giờ đã bị chiếm → 409, lịch cũ giữ nguyên', r.s === 409, r);
  r = await goi('GET', '/api/lich-hen/' + lich1.id);
  kiem('F05-4 lịch vẫn ở 08:00', r.d.gioBatDau === '08:00', r);
  r = await goi('PUT', `/api/lich-hen/${lich1.id}/doi`, { khungGioMoiId: khungA[2].id });
  kiem('F05-1 đổi sang 09:00 → 200, chỗ cũ được trả', r.s === 200 && r.d.gioBatDau === '09:00' && r.d.maLich === lich1.maLich, r);
  r = await goi('POST', `/api/lich-hen/${lichDongThoi.id}/huy`, { lyDo: 'Bận' });
  kiem('F05-2 hủy lịch → DA_HUY', r.s === 200 && r.d.trangThai === 'DA_HUY', r);
  r = await goi('POST', `/api/lich-hen/${lichDongThoi.id}/huy`, { lyDo: 'Bận' });
  kiem('F05 hủy lần 2 → 409 SAI_TRANG_THAI', r.s === 409, r);
  r = await goi('GET', '/api/lich-hen/cua-toi');
  kiem('F06-1 lịch của tôi có 2 lịch', r.s === 200 && r.d.length === 2, r);

  // ---------------------------------------------------------------- F04-4 qua 30 ngay
  await dangNhap('quantri@test.vn');
  r = await taoCa(xa, '08:00', '09:00');
  const caXa = r.d[0];
  await goi('PUT', `/api/quan-tri/ca-lam/${caXa.id}/phan-cong`, { bacSiId: bs[0].id, phongId: phong[0].id });
  r = await goi('GET', `/api/quan-tri/ca-lam/${caXa.id}/khung-gio`);
  const khungXa = r.d[0];
  await dangNhap(bn[0].email);
  r = await goi('POST', '/api/lich-hen', { khungGioId: khungXa.id });
  kiem('F04-4 đặt quá 30 ngày → 409 KHUNG_GIO_KHONG_KHA_DUNG', r.s === 409 && r.d.maLoi === 'KHUNG_GIO_KHONG_KHA_DUNG', r);

  // ---------------------------------------------------------------- F08 xac nhan
  await dangNhap('letan@test.vn');
  r = await goi('GET', '/api/le-tan/lich-hen?ngay=' + ngay(mai) + '&tuKhoa=' + ma);
  kiem('Lễ tân xem lịch ngày mai', r.s === 200 && r.d.length >= 2, r);
  const lich1Moi = (await goi('GET', '/api/le-tan/lich-hen?ngay=' + ngay(mai) + '&tuKhoa=' + lich1.maLich)).d[0];
  r = await goi('POST', `/api/le-tan/lich-hen/${lich1.id}/xac-nhan`, { phienBan: 0 });
  kiem('F08-2 xác nhận với phiên bản cũ (BN vừa đổi giờ) → 409 LICH_DA_THAY_DOI', r.s === 409 && r.d.maLoi === 'LICH_DA_THAY_DOI', r);
  r = await goi('POST', `/api/le-tan/lich-hen/${lich1.id}/xac-nhan`, { phienBan: lich1Moi.phienBan });
  kiem('F08-1 xác nhận → DA_XAC_NHAN', r.s === 200 && r.d.trangThai === 'DA_XAC_NHAN', r);
  r = await goi('POST', `/api/le-tan/lich-hen/${lich1.id}/xac-nhan`, { phienBan: r.d.phienBan });
  kiem('F08-4 bấm xác nhận lần 2 → 409 SAI_TRANG_THAI', r.s === 409 && r.d.maLoi === 'SAI_TRANG_THAI', r);
  r = await goi('POST', `/api/le-tan/lich-hen/${lichDongThoi.id}/xac-nhan`, { phienBan: 99 });
  kiem('F08-3 lịch đã hủy → không xác nhận', r.s === 409, r);
  r = await goi('POST', `/api/le-tan/lich-hen/${lich1.id}/check-in`);
  kiem('F09 check-in lịch của ngày mai → 409 (chỉ check-in trong ngày)', r.s === 409, r);

  // ---------------------------------------------------------------- F09, F10, F11, F12, F13 trong hom nay
  const now = new Date();
  const phutBd = Math.ceil((now.getHours() * 60 + now.getMinutes() + 1) / 30) * 30;
  if (phutBd + 60 <= 23 * 60 + 30) {
    const bd = pad(Math.floor(phutBd / 60)) + ':' + pad(phutBd % 60);
    const kt = pad(Math.floor((phutBd + 60) / 60)) + ':' + pad((phutBd + 60) % 60);
    await dangNhap('quantri@test.vn');
    r = await taoCa(homNay, bd, kt);
    const caNay = r.d[0];
    r = await goi('PUT', `/api/quan-tri/ca-lam/${caNay.id}/phan-cong`, { bacSiId: bs[0].id, phongId: phong[2].id });
    kiem('Tạo và phân công ca hôm nay ' + bd, r.s === 200, r);
    const khungNay = (await goi('GET', `/api/quan-tri/ca-lam/${caNay.id}/khung-gio`)).d;

    await dangNhap(bn[0].email);
    let lichNay = null;
    if (khungNay.length > 1) {
      r = await goi('POST', '/api/lich-hen', { khungGioId: khungNay[1].id, lyDoKham: 'Khám hôm nay' });
      kiem('BN1 đặt khung hôm nay', r.s === 201, r); lichNay = r.d;
    }

    await dangNhap('letan@test.vn');
    r = await goi('POST', '/api/le-tan/benh-nhan', { hoTen: 'Khách vãng lai ' + ma, soDienThoai: sdt() });
    kiem('F10 tạo hồ sơ khách không hẹn', r.s === 201 && r.d.coTaiKhoan === false, r);
    const khach = r.d;
    r = await goi('GET', '/api/le-tan/benh-nhan?tuKhoa=' + encodeURIComponent('vãng lai ' + ma));
    kiem('F10 tìm lại hồ sơ khách', r.s === 200 && r.d.length === 1, r);
    r = await goi('POST', '/api/le-tan/khach-khong-hen', { benhNhanId: khach.id, khungGioId: khungA[3].id });
    kiem('F10 khách không hẹn chỉ được xếp khung hôm nay → 400', r.s === 400, r);
    r = await goi('POST', '/api/le-tan/khach-khong-hen', { benhNhanId: khach.id, khungGioId: khungNay[0].id, lyDoKham: 'Sốt' });
    kiem('F10-1 xếp khách vào khung trống hôm nay → DA_XAC_NHAN', r.s === 201 && r.d.trangThai === 'DA_XAC_NHAN' && r.d.loai === 'KHONG_HEN', r);
    const lichKhach = r.d;
    r = await goi('POST', `/api/le-tan/lich-hen/${lichKhach.id}/check-in`);
    kiem('F09-1 check-in → số thứ tự 1', r.s === 200 && r.d.trangThai === 'DA_CHECK_IN' && r.d.soThuTu === 1, r);
    r = await goi('POST', `/api/le-tan/lich-hen/${lichKhach.id}/check-in`);
    kiem('F09-3 check-in lần 2 → 409, không cấp số thứ 2', r.s === 409, r);
    if (lichNay) {
      r = await goi('POST', `/api/le-tan/lich-hen/${lichNay.id}/check-in`);
      kiem('F09 lịch chưa xác nhận không check-in được', r.s === 409, r);
      await goi('POST', `/api/le-tan/lich-hen/${lichNay.id}/xac-nhan`, { phienBan: lichNay.phienBan });
      r = await goi('POST', `/api/le-tan/lich-hen/${lichNay.id}/check-in`);
      kiem('F09 check-in lịch thứ 2 → số thứ tự 2', r.s === 200 && r.d.soThuTu === 2, r);
    }
    r = await goi('GET', '/api/le-tan/hang-cho?caLamId=' + caNay.id);
    kiem('F09 hàng chờ của ca có đúng số người đã check-in', r.s === 200 && r.d.length === (lichNay ? 2 : 1), r);

    await dangNhap('bsb' + ma.toLowerCase() + '@test.vn');
    r = await goi('GET', '/api/bac-si/lich-kham?caLamId=' + caNay.id);
    kiem('F11-3 BS B xem danh sách ca của BS A → 403', r.s === 403, r);
    r = await goi('POST', `/api/bac-si/lich-hen/${lichKhach.id}/ket-qua`, { chanDoan: 'X' });
    kiem('F12-3 BS B ghi kết quả lượt của BS A → 403', r.s === 403, r);

    await dangNhap('bsa' + ma.toLowerCase() + '@test.vn');
    r = await goi('GET', '/api/bac-si/ca-lam?ngay=' + ngay(homNay));
    kiem('F11-1 BS A xem ca hôm nay', r.s === 200 && r.d.some(c => c.id === caNay.id), r);
    r = await goi('GET', '/api/bac-si/lich-kham?caLamId=' + caNay.id);
    kiem('F11-1 danh sách bệnh nhân trong ca', r.s === 200 && r.d.length === (lichNay ? 2 : 1), r);
    r = await goi('POST', `/api/bac-si/lich-hen/${lich1.id}/ket-qua`, { chanDoan: 'X' });
    kiem('F12 lịch chưa check-in → 409', r.s === 409, r);
    if (lichNay) {
      r = await goi('POST', `/api/bac-si/lich-hen/${lichNay.id}/ket-qua`, { chanDoan: 'Viêm họng', ketQua: 'Họng đỏ', loiDan: 'Uống nhiều nước' });
      kiem('F12-1 ghi kết quả → HOAN_THANH', r.s === 200 && r.d.trangThai === 'HOAN_THANH' && r.d.coKetQua, r);
      r = await goi('POST', `/api/bac-si/lich-hen/${lichNay.id}/tai-kham`, { khungGioId: khungA[2].id });
      kiem('F13-3 tái khám trùng giờ BN đã có (09:00 mai) → 409', r.s === 409, r);
      r = await goi('POST', `/api/bac-si/lich-hen/${lichNay.id}/tai-kham`, { khungGioId: khungA[1].id, ghiChu: 'Tái khám sau 1 ngày' });
      kiem('F13-1 hẹn tái khám → lịch TAI_KHAM mới liên kết lần trước', r.s === 201 && r.d.loai === 'TAI_KHAM' && r.d.taiKhamTuId === lichNay.id, r);

      await dangNhap(bn[0].email);
      r = await goi('GET', '/api/lich-hen/' + lichNay.id);
      kiem('F06-1 BN xem được kết quả và lời dặn', r.s === 200 && r.d.ketQua && r.d.ketQua.loiDan === 'Uống nhiều nước', r);
    }
  } else {
    console.log('(Bỏ qua phần check-in, khám hôm nay vì đã quá 23:00. Chạy lại vào ban ngày.)');
  }

  // ---------------------------------------------------------------- F17, F18 bao ban
  await dangNhap('quantri@test.vn');
  r = await taoCa(ngayKia, '08:00', '09:00');
  const caKia = r.d[0];
  await goi('PUT', `/api/quan-tri/ca-lam/${caKia.id}/phan-cong`, { bacSiId: bs[0].id, phongId: phong[0].id });
  const khungKia = (await goi('GET', `/api/quan-tri/ca-lam/${caKia.id}/khung-gio`)).d;
  await dangNhap(bn[1].email);
  r = await goi('POST', '/api/lich-hen', { khungGioId: khungKia[0].id });
  kiem('BN2 đặt lịch ngày kia (cách hơn 24 giờ)', r.s === 201, r);
  const lichKia = r.d;

  await dangNhap('bsb' + ma.toLowerCase() + '@test.vn');
  r = await goi('POST', '/api/bac-si/bao-ban', { caLamId: caA.id, lyDo: 'Thử' });
  kiem('F17 BS B báo bận ca của BS A → 403', r.s === 403, r);
  await dangNhap('bsa' + ma.toLowerCase() + '@test.vn');
  r = await goi('POST', '/api/bac-si/bao-ban', { caLamId: caA.id, lyDo: 'Ốm' });
  kiem('F17 BS A báo bận ca ngày mai', r.s === 201 && r.d.trangThai === 'CHO_DUYET', r);
  const bbMai = r.d;
  r = await goi('POST', '/api/bac-si/bao-ban', { caLamId: caA.id, lyDo: 'Ốm' });
  kiem('F17 báo bận lần 2 khi đang chờ → 409', r.s === 409, r);
  r = await goi('POST', '/api/bac-si/bao-ban', { caLamId: caKia.id, lyDo: 'Đi hội thảo' });
  const bbKia = r.d;
  r = await goi('POST', `/api/quan-tri/bao-ban/${bbMai.id}/duyet`, { dongY: true });
  kiem('F17-3 bác sĩ tự duyệt → 403', r.s === 403, r);

  await dangNhap('quantri@test.vn');
  r = await goi('GET', '/api/quan-tri/bao-ban?trangThai=CHO_DUYET');
  kiem('F17-1 QT xem báo bận kèm lịch ảnh hưởng',
    r.s === 200 && r.d.find(b => b.id === bbMai.id).lichAnhHuong.length >= 1, r);
  // Lich cua BN1 luc 09:00 ngay mai: con duoi 24 gio thi vao danh sach goi, tu 24 gio thi bi huy
  const gioLich1 = new Date(mai.getFullYear(), mai.getMonth(), mai.getDate(), 9, 0);
  const lich1PhaiGoi = (gioLich1 - Date.now()) / 60000 < 1440;
  r = await goi('POST', `/api/quan-tri/bao-ban/${bbMai.id}/duyet`, { dongY: true });
  kiem('F18 duyệt báo bận ca ngày mai: xét đủ mọi lịch trong ca',
    r.s === 200 && r.d.trangThai === 'DA_DUYET' && r.d.soLichHuy + r.d.soLichCanGoi >= 1, r);
  r = await goi('POST', `/api/quan-tri/bao-ban/${bbMai.id}/duyet`, { dongY: true });
  kiem('F17-4 duyệt lại → 409 DA_XU_LY', r.s === 409 && r.d.maLoi === 'DA_XU_LY', r);
  r = await goi('POST', `/api/quan-tri/bao-ban/${bbKia.id}/duyet`, { dongY: true });
  kiem('F18-1 ca ngày kia báo trước từ 24 giờ → hủy lịch', r.s === 200 && r.d.soLichHuy === 1 && r.d.soLichCanGoi === 0, r);

  await dangNhap(bn[1].email);
  r = await goi('GET', '/api/lich-hen/' + lichKia.id);
  kiem('F18-1 lịch của BN2 đã DA_HUY', r.d.trangThai === 'DA_HUY', r);
  r = await goi('POST', '/api/lich-hen', { khungGioId: khungA[3].id });
  kiem('F18 ca đã ngừng nhận → không đặt thêm được', r.s === 409 && r.d.maLoi === 'KHUNG_GIO_KHONG_KHA_DUNG', r);

  await dangNhap('letan@test.vn');
  r = await goi('GET', '/api/le-tan/can-goi');
  const viec = r.d.find(v => v.lichHen.id === lich1.id);
  if (lich1PhaiGoi) {
    kiem('F18-2 lịch BN1 (báo trước dưới 24 giờ) có trong danh sách lễ tân cần gọi', r.s === 200 && !!viec, r);
  } else {
    kiem('F18-1 lịch BN1 (báo trước từ 24 giờ) không vào danh sách gọi', r.s === 200 && !viec, r);
  }
  if (viec) {
    r = await goi('POST', '/api/le-tan/can-goi/' + viec.id, { ketQua: 'CHUA_LIEN_LAC_DUOC', ghiChu: 'Không nghe máy' });
    kiem('F18-3 gọi không được → giữ việc cần gọi, lịch chưa hủy',
      r.s === 200 && r.d.trangThai === 'CHUA_LIEN_LAC_DUOC' && r.d.lichHen.trangThai !== 'DA_HUY', r);
    r = await goi('POST', '/api/le-tan/can-goi/' + viec.id, { ketQua: 'DA_LIEN_HE', ghiChu: 'Hẹn ngày khác', huyLich: true });
    kiem('F18 gọi được, hủy lịch', r.s === 200 && r.d.lichHen.trangThai === 'DA_HUY', r);
  }

  // ---------------------------------------------------------------- F01 quen mat khau
  r = await goi('POST', '/api/auth/quen-mat-khau', { dinhDanh: 'khongcoai@test.vn', kenh: 'EMAIL' });
  const tbChung = r.d && r.d.thongBao;
  r = await goi('POST', '/api/auth/quen-mat-khau', { dinhDanh: bn[0].email, kenh: 'EMAIL' });
  kiem('F01-2 quên mật khẩu: cùng một thông báo dù email có hay không', r.s === 200 && r.d.thongBao === tbChung, r);
  r = await goi('POST', '/api/auth/dat-lai-mat-khau', { dinhDanh: bn[0].email, maXacMinh: '000000', matKhauMoi: 'matkhaumoi' });
  kiem('F01-5 mã xác minh sai → 400 MA_XAC_MINH_SAI', r.s === 400 && r.d.maLoi === 'MA_XAC_MINH_SAI', r);
  await goi('POST', '/api/auth/dang-xuat');

  // ---------------------------------------------------------------- Du lieu mau + tuong thich frontend ban 1
  // Can chay database/tai-khoan-thu.sql ban moi (co ca 7 ngay cho BS001).
  r = await goi('GET', '/api/bac-si');
  const bs001 = r.d.find(b => b.ma === 'BS001');
  kiem('Dữ liệu mẫu: có bác sĩ BS001', r.s === 200 && !!bs001, r);
  if (bs001) {
    r = await goi('GET', `/api/bac-si/${bs001.id}/khung-gio?ngay=${ngay(mai)}`);
    kiem('Dữ liệu mẫu: BS001 ngày mai có 12 khung (2 ca × 6)', r.s === 200 && r.d.length === 12, r);
    const khungMau = r.d.find(k => k.trangThai === 'TRONG');
    const emailMau = 'bnmau' + ma.toLowerCase() + '@test.vn';
    await goi('POST', '/api/auth/dang-xuat');
    await goi('POST', '/api/auth/dang-ky', { email: emailMau, matKhau: '123456', hoTen: 'BN mẫu ' + ma, soDienThoai: sdt() });
    await dangNhap(emailMau);
    r = await goi('POST', '/api/lich-hen', { khungGioId: khungMau.id });
    kiem('Đặt lịch vào ca của dữ liệu mẫu', r.s === 201, r); const lichMau = r.d;

    await dangNhap('letan@test.vn');
    r = await goi('POST', `/api/le-tan/lich-hen/${lichMau.id}/xac-nhan`);
    kiem('Tương thích: xác nhận không gửi phienBan → vẫn xác nhận được', r.s === 200 && r.d.trangThai === 'DA_XAC_NHAN', r);
    r = await goi('GET', `/api/le-tan/hang-cho?ngay=${ngay(homNay)}&bacSiId=${bs001.id}`);
    kiem('Tương thích: hàng chờ lọc theo ngày + bác sĩ (không cần caLamId)', r.s === 200 && Array.isArray(r.d), r);
    r = await goi('GET', '/api/le-tan/hang-cho');
    kiem('Tương thích: hàng chờ không tham số → hôm nay', r.s === 200 && Array.isArray(r.d), r);

    await dangNhap('bacsi@test.vn');
    r = await goi('GET', '/api/bac-si/ca-lam');
    kiem('Tương thích: bác sĩ xem ca không chọn ngày → ca 14 ngày tới', r.s === 200 && r.d.length >= 12, r);
    r = await goi('POST', `/api/bac-si/lich-hen/${lichMau.id}/bat-dau`);
    kiem('UC12 mở lượt khi bệnh nhân chưa check-in → 409 SAI_TRANG_THAI', r.s === 409 && r.d.maLoi === 'SAI_TRANG_THAI', r);
  }

  await dangNhap('quantri@test.vn');
  r = await goi('POST', '/api/quan-tri/chuyen-khoa', { ten: 'Răng hàm mặt ' + ma });
  kiem('Tương thích: thêm chuyên khoa không gửi mã → tự sinh mã', r.s === 201 && /^RHM/.test(r.d.ma), r);
  r = await goi('POST', '/api/quan-tri/tai-khoan', { email: 'bsc' + ma.toLowerCase() + '@test.vn', matKhau: '123456',
    hoTen: 'BS C ' + ma, soDienThoai: sdt(), vaiTro: 'BAC_SI', chuyenKhoaId: ck.id, hocVi: 'BS' });
  kiem('Tương thích: tạo bác sĩ ở màn tài khoản (tự sinh mã BS)', r.s === 201 && r.d.vaiTro === 'BAC_SI', r);
  r = await goi('POST', '/api/quan-tri/tai-khoan', { email: 'bsd' + ma.toLowerCase() + '@test.vn', matKhau: '123456',
    hoTen: 'BS D ' + ma, vaiTro: 'BAC_SI' });
  kiem('Tạo bác sĩ thiếu chuyên khoa → 400', r.s === 400, r);
  await goi('POST', '/api/auth/dang-xuat');

  const dat = ketQua.filter(k => k.dung).length;
  console.log(`%c=== TỔNG KẾT: ${dat}/${ketQua.length} đạt ===`, 'font-size:14px;font-weight:bold;color:' + (dat === ketQua.length ? 'green' : 'red'));
  if (dat !== ketQua.length) console.table(ketQua.filter(k => !k.dung));
})();
