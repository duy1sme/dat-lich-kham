/*
 * Chay thu F07 (email) va F19 (danh gia) trong trinh duyet, voi email THAT cua ban.
 * Cach dung:
 *   1. Cau hinh MAIL_USERNAME, MAIL_PASSWORD (Gmail App Password) trong backend/application-local.properties.
 *      Muon thu thu nhac lich ngay (khong doi 09:00) thi them dong: app.email.nhac-cron=0 * * * * *
 *   2. Chay database/schema.sql roi database/seed.sql, chay backend, mo http://localhost:8080
 *   3. Sua EMAIL_THAT ben duoi thanh Gmail cua ban, F12 -> Console, dan ca file, Enter.
 *   4. Mo hop thu Gmail, so voi danh sach "THU PHAI NHAN" in ra cuoi cung.
 * Phan F19 can kham xong trong ngay: chay truoc 16:00 (con khung trong hom nay cua BS001).
 */
(async () => {
  const EMAIL_THAT = 'phamtuanhuy00@gmail.com';   // <-- SUA DONG NAY

  if (EMAIL_THAT.startsWith('ten.cua.ban')) { console.error('Hãy sửa EMAIL_THAT thành Gmail của bạn rồi chạy lại.'); return; }
  const ketQua = [], thuPhaiNhan = [];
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
    if (r.s !== 200) console.warn('Không đăng nhập được ' + email, r);
  };
  const pad = n => String(n).padStart(2, '0');
  const ngay = d => d.getFullYear() + '-' + pad(d.getMonth() + 1) + '-' + pad(d.getDate());
  const congNgay = k => new Date(Date.now() + k * 86400000);
  const ma = Math.random().toString(36).slice(2, 6);
  // Gmail bo qua phan sau dau +, nen moi lan chay la 1 tai khoan moi nhung thu van ve cung hop thu
  const [ten, mien] = EMAIL_THAT.split('@');
  const emailBn = `${ten}+dlk${ma}@${mien}`;

  console.log('%c=== THỬ F07/F19, bệnh nhân ' + emailBn + ' ===', 'font-weight:bold');
  let r = await goi('GET', '/api/bac-si');
  const bs = r.d.find(b => b.ma === 'BS001');
  if (!bs) { console.error('Chưa có BS001: hãy chạy database/seed.sql'); return; }
  const khungTrong = async (d) => (await goi('GET', `/api/bac-si/${bs.id}/khung-gio?ngay=${ngay(d)}`)).d.filter(k => k.trangThai === 'TRONG');

  await goi('POST', '/api/auth/dang-xuat');
  r = await goi('POST', '/api/auth/dang-ky', { email: emailBn, matKhau: '123456', hoTen: 'Thử email ' + ma });
  kiem('Đăng ký bệnh nhân dùng email thật', r.s === 201, r);

  // F07-1 xac nhan
  await dangNhap(emailBn);
  let kh = await khungTrong(congNgay(2));
  r = await goi('POST', '/api/lich-hen', { khungGioId: kh[0].id, lyDoKham: 'Thử F07' });
  const lich = r.d;
  await dangNhap('letan@test.vn');
  r = await goi('POST', `/api/le-tan/lich-hen/${lich.id}/xac-nhan`, { phienBan: lich.phienBan });
  kiem('F07-1 lễ tân xác nhận → 200 ngay, không phải chờ gửi thư', r.s === 200, r);
  thuPhaiNhan.push(`Xác nhận lịch khám: mã ${lich.maLich}, ${lich.gioBatDau} ngày ${lich.ngay}, bác sĩ ${lich.bacSi}`);
  r = await goi('POST', `/api/le-tan/lich-hen/${lich.id}/xac-nhan`, { phienBan: r.d.phienBan });
  kiem('F07-3 xác nhận lần 2 → 409 (không có thư thứ hai)', r.s === 409, r);

  // Doi gio roi xac nhan lai -> thu moi
  await dangNhap(emailBn);
  kh = await khungTrong(congNgay(2));
  r = await goi('PUT', `/api/lich-hen/${lich.id}/doi`, { khungGioMoiId: kh[0].id });
  const sauDoi = r.d;
  await dangNhap('letan@test.vn');
  r = await goi('POST', `/api/le-tan/lich-hen/${lich.id}/xac-nhan`, { phienBan: sauDoi.phienBan });
  kiem('Đổi giờ rồi xác nhận lại → 200', r.s === 200, r);
  thuPhaiNhan.push(`Xác nhận lịch khám (lần 2, giờ mới): mã ${lich.maLich}, ${sauDoi.gioBatDau} ngày ${sauDoi.ngay}`);

  // Huy lich
  await dangNhap(emailBn);
  r = await goi('POST', `/api/lich-hen/${lich.id}/huy`, { lyDo: 'Thử hủy ' + ma });
  kiem('Bệnh nhân hủy lịch → 200', r.s === 200 && r.d.trangThai === 'DA_HUY', r);
  thuPhaiNhan.push(`Thông báo hủy lịch khám: mã ${lich.maLich}, lý do "Thử hủy ${ma}"`);

  // Lich ngay mai, da xac nhan -> thu nhac (09:00 hoac theo app.email.nhac-cron)
  kh = await khungTrong(congNgay(1));
  r = await goi('POST', '/api/lich-hen', { khungGioId: kh[0].id });
  const lichMai = r.d;
  await dangNhap('letan@test.vn');
  r = await goi('POST', `/api/le-tan/lich-hen/${lichMai.id}/xac-nhan`, { phienBan: lichMai.phienBan });
  kiem('Lịch ngày mai đã xác nhận (để thử thư nhắc)', r.s === 200, r);
  thuPhaiNhan.push(`Xác nhận lịch khám: mã ${lichMai.maLich}, ${lichMai.gioBatDau} ngày ${lichMai.ngay}`);
  thuPhaiNhan.push(`Nhắc lịch khám ngày mai: mã ${lichMai.maLich} (lúc 09:00, hoặc trong 1 phút nếu đặt app.email.nhac-cron). Chỉ 1 thư dù tác vụ chạy nhiều lần`);

  // F19: kham xong trong ngay roi danh gia
  await dangNhap(emailBn);
  kh = (await khungTrong(new Date())).filter(k => k.gioBatDau > new Date().toTimeString().slice(0, 5));
  if (!kh.length) {
    console.warn('Bỏ qua F19: hôm nay BS001 không còn khung trống. Chạy lại trước 16:00.');
  } else {
    r = await goi('POST', '/api/lich-hen', { khungGioId: kh[0].id });
    const lichKham = r.d;
    r = await goi('POST', '/api/danh-gia', { lichHenId: lichKham.id, soSao: 5 });
    kiem('F19-3 đánh giá lịch chưa khám → 409 SAI_TRANG_THAI', r.s === 409 && r.d.maLoi === 'SAI_TRANG_THAI', r);
    await dangNhap('letan@test.vn');
    r = await goi('POST', `/api/le-tan/lich-hen/${lichKham.id}/xac-nhan`, { phienBan: lichKham.phienBan });
    thuPhaiNhan.push(`Xác nhận lịch khám: mã ${lichKham.maLich}, hôm nay ${lichKham.gioBatDau}`);
    r = await goi('POST', `/api/le-tan/lich-hen/${lichKham.id}/check-in`);
    kiem('Check-in lịch hôm nay', r.s === 200, r);
    await dangNhap('bacsi@test.vn');
    r = await goi('POST', `/api/bac-si/lich-hen/${lichKham.id}/ket-qua`, { chanDoan: 'Cảm cúm', ketQua: 'Sốt nhẹ', loiDan: 'Nghỉ ngơi' });
    kiem('Bác sĩ lưu kết quả → HOAN_THANH', r.s === 200 && r.d.trangThai === 'HOAN_THANH', r);
    r = await goi('POST', '/api/danh-gia', { lichHenId: lichKham.id, soSao: 5 });
    kiem('F19 bác sĩ tự đánh giá → 403', r.s === 403, r);

    await dangNhap(emailBn);
    for (const [sao, nx, ten] of [[0, null, 'soSao=0'], [6, null, 'soSao=6'], [4, 'x'.repeat(501), 'nhận xét 501 ký tự']]) {
      r = await goi('POST', '/api/danh-gia', { lichHenId: lichKham.id, soSao: sao, nhanXet: nx });
      kiem(`F19-5 ${ten} → 400`, r.s === 400, r);
    }
    r = await goi('POST', '/api/danh-gia', { lichHenId: lichKham.id, soSao: 4, nhanXet: 'Bác sĩ tận tình' });
    kiem('F19-1 đánh giá hợp lệ → 201, có ngày tạo', r.s === 201 && r.d.soSao === 4 && !!r.d.ngayTao, r);
    r = await goi('POST', '/api/danh-gia', { lichHenId: lichKham.id, soSao: 3 });
    kiem('F19-2 gửi lần 2 → 409 DA_DANH_GIA', r.s === 409 && r.d.maLoi === 'DA_DANH_GIA', r);
    r = await goi('GET', '/api/lich-hen/cua-toi?trangThai=HOAN_THANH');
    kiem('F19-7 lịch có daDanhGia = true', r.s === 200 && r.d.find(l => l.id === lichKham.id)?.daDanhGia === true, r);

    await dangNhap('benhnhan@test.vn');
    r = await goi('POST', '/api/danh-gia', { lichHenId: lichKham.id, soSao: 1 });
    kiem('F19-4 bệnh nhân khác đánh giá → 403 KHONG_CO_QUYEN', r.s === 403 && r.d.maLoi === 'KHONG_CO_QUYEN', r);
    await goi('POST', '/api/auth/dang-xuat');
    r = await goi('GET', `/api/bac-si/${bs.id}/danh-gia`);
    kiem('F19-6 khách chưa đăng nhập xem đánh giá của BS001', r.s === 200 && r.d.some(d => d.lichHenId === lichKham.id), r);
  }
  await goi('POST', '/api/auth/dang-xuat');

  const dat = ketQua.filter(k => k.dung).length;
  console.log(`%c=== TỔNG KẾT API: ${dat}/${ketQua.length} đạt ===`, 'font-size:14px;font-weight:bold;color:' + (dat === ketQua.length ? 'green' : 'red'));
  console.log('%cTHƯ PHẢI NHẬN trong ' + EMAIL_THAT + ' (xem cả mục Spam). Mỗi thư phải có mã lịch, ngày giờ, bác sĩ, chuyên khoa, phòng:', 'font-weight:bold');
  thuPhaiNhan.forEach((t, i) => console.log(`${i + 1}. ${t}`));
  console.log('Kiểm tra thêm trong MySQL: SELECT * FROM email_da_gui ORDER BY id DESC;  (thanh_cong = 1, không có dòng trùng)');
})();
