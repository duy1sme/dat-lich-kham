/**
 * Mock API đồng bộ theo docs/api.md (bản 2, F01–F19).
 * Lưu trạng thái vào localStorage để dùng độc lập khi chạy chế độ Mock hoặc chưa có Backend/MySQL.
 */
(function (global) {
  const DB_KEY = 'dlk_mock_db_v2';
  const SESSION_KEY = 'dlk_mock_session_v2';

  function pad(n) {
    return String(n).padStart(2, '0');
  }

  function formatDate(d) {
    return `${d.getFullYear()}-${pad(d.getMonth() + 1)}-${pad(d.getDate())}`;
  }

  function formatDateTime(d) {
    return `${formatDate(d)}T${pad(d.getHours())}:${pad(d.getMinutes())}:${pad(d.getSeconds())}`;
  }

  function addDays(base, days) {
    const d = new Date(base.getTime());
    d.setDate(d.getDate() + days);
    return d;
  }

  function timeToMin(hhmm) {
    const [h, m] = String(hhmm).split(':').map(Number);
    return h * 60 + m;
  }

  function minToTime(min) {
    return `${pad(Math.floor(min / 60))}:${pad(min % 60)}`;
  }

  function generateSlotsForShift(caLamId, startStr, endStr, startSlotIdRef) {
    const slots = [];
    let cur = timeToMin(startStr);
    const end = timeToMin(endStr);
    while (cur + 30 <= end) {
      slots.push({
        id: startSlotIdRef.val++,
        caLamId,
        gioBatDau: minToTime(cur),
        gioKetThuc: minToTime(cur + 30)
      });
      cur += 30;
    }
    return slots;
  }

  function createSeedDb() {
    const now = new Date();
    const today = formatDate(now);
    const tomorrow = formatDate(addDays(now, 1));
    const day2 = formatDate(addDays(now, 2));
    const yesterday = formatDate(addDays(now, -1));

    const accounts = [
      { id: 1, email: 'quantri@test.vn', matKhau: '123456', hoTen: 'Quản trị Test', soDienThoai: '0901000001', vaiTro: 'QUAN_TRI', kichHoat: true, ngayTao: `${yesterday}T08:00:00` },
      { id: 2, email: 'letan@test.vn', matKhau: '123456', hoTen: 'Lễ tân Test', soDienThoai: '0901000002', vaiTro: 'LE_TAN', kichHoat: true, ngayTao: `${yesterday}T08:00:00` },
      { id: 3, email: 'bacsi@test.vn', matKhau: '123456', hoTen: 'BS. Test', soDienThoai: '0901000003', vaiTro: 'BAC_SI', kichHoat: true, ma: 'BS001', chuyenKhoaId: 1, hocVi: 'ThS.BS', gioiThieu: 'Bác sĩ chuyên khoa Nội tổng quát.', ngayTao: `${yesterday}T08:00:00` },
      { id: 4, email: 'benhnhan@test.vn', matKhau: '123456', hoTen: 'Bệnh nhân Test', soDienThoai: '0901000004', vaiTro: 'BENH_NHAN', kichHoat: true, ngayTao: `${yesterday}T08:00:00` },
      { id: 5, email: 'bacsi2@test.vn', matKhau: '123456', hoTen: 'BS. Trần Thị Lan', soDienThoai: '0901000005', vaiTro: 'BAC_SI', kichHoat: true, ma: 'BS002', chuyenKhoaId: 2, hocVi: 'BSCKI', gioiThieu: 'Chuyên khám và điều trị Da liễu.', ngayTao: `${yesterday}T08:00:00` }
    ];

    const patients = [
      { id: 1, taiKhoanId: 4, hoTen: 'Bệnh nhân Test', soDienThoai: '0901000004', email: 'benhnhan@test.vn', ngaySinh: '1999-05-20', gioiTinh: 'NU', diaChi: '12 Giải Phóng, Hà Nội', soBhyt: 'DN4010123456789', tienSuBenh: 'Không dị ứng thuốc' },
      { id: 2, taiKhoanId: null, hoTen: 'Nguyễn Hà My', soDienThoai: '0912345678', email: 'hamy@gmail.com', ngaySinh: '1995-08-12', gioiTinh: 'NU', diaChi: 'Cầu Giấy, Hà Nội', soBhyt: '', tienSuBenh: '' },
      { id: 3, taiKhoanId: null, hoTen: 'Vũ Minh Đức', soDienThoai: '0987654321', email: '', ngaySinh: '1988-02-03', gioiTinh: 'NAM', diaChi: 'Đống Đa, Hà Nội', soBhyt: '', tienSuBenh: 'Viêm xoang mạn' }
    ];

    const specialties = [
      { id: 1, ma: 'NOI', ten: 'Nội tổng quát', moTa: 'Khám và điều trị bệnh nội khoa thường gặp', trieuChung: 'Sốt, ho, đau đầu, mệt mỏi', hoatDong: true },
      { id: 2, ma: 'DL', ten: 'Da liễu', moTa: 'Khám và điều trị các bệnh lý về da', trieuChung: 'Mẩn ngứa, dị ứng, viêm da', hoatDong: true },
      { id: 3, ma: 'TMH', ten: 'Tai Mũi Họng', moTa: 'Nội soi tai mũi họng, điều trị viêm xoang', trieuChung: 'Đau họng, nghẹt mũi, ù tai', hoatDong: true }
    ];

    const rooms = [
      { id: 1, ma: 'P101', ten: 'Phòng 101', ghiChu: 'Tầng 1', hoatDong: true },
      { id: 2, ma: 'P102', ten: 'Phòng 102', ghiChu: 'Tầng 1', hoatDong: true },
      { id: 3, ma: 'P201', ten: 'Phòng 201', ghiChu: 'Tầng 2', hoatDong: true }
    ];

    const shifts = [
      { id: 1, ngay: yesterday, gioBatDau: '08:00', gioKetThuc: '10:00', bacSiId: 3, phongId: 1, trangThai: 'DA_PHAN_CONG' },
      { id: 2, ngay: today, gioBatDau: '08:00', gioKetThuc: '11:00', bacSiId: 3, phongId: 1, trangThai: 'DA_PHAN_CONG' },
      { id: 3, ngay: today, gioBatDau: '13:30', gioKetThuc: '16:30', bacSiId: 3, phongId: 1, trangThai: 'DA_PHAN_CONG' },
      { id: 4, ngay: today, gioBatDau: '08:00', gioKetThuc: '11:00', bacSiId: 5, phongId: 2, trangThai: 'DA_PHAN_CONG' },
      { id: 5, ngay: tomorrow, gioBatDau: '08:00', gioKetThuc: '11:00', bacSiId: 3, phongId: 1, trangThai: 'DA_PHAN_CONG' },
      { id: 6, ngay: tomorrow, gioBatDau: '13:30', gioKetThuc: '16:30', bacSiId: 3, phongId: 1, trangThai: 'DA_PHAN_CONG' },
      { id: 7, ngay: tomorrow, gioBatDau: '17:00', gioKetThuc: '18:00', bacSiId: null, phongId: null, trangThai: 'CHUA_PHAN_CONG' },
      { id: 8, ngay: day2, gioBatDau: '08:00', gioKetThuc: '11:00', bacSiId: 5, phongId: 2, trangThai: 'DA_PHAN_CONG' }
    ];

    const slotIdRef = { val: 1 };
    const slots = [];
    for (const s of shifts) {
      slots.push(...generateSlotsForShift(s.id, s.gioBatDau, s.gioKetThuc, slotIdRef));
    }

    const findSlot = (caLamId, gioBatDau) => slots.find(x => x.caLamId === caLamId && x.gioBatDau === gioBatDau);
    const sPast = findSlot(1, '09:00');
    const sToday1 = findSlot(2, '08:00');
    const sToday2 = findSlot(2, '08:30');
    const sToday3 = findSlot(2, '09:00');
    const sToday4 = findSlot(2, '09:30');
    const sTomorrow1 = findSlot(5, '09:00');
    const sDoc2Today = findSlot(4, '09:00');

    const appointments = [
      {
        id: 101, maLich: `LH${yesterday.slice(2).replace(/-/g, '')}-A101`, benhNhanId: 1, khungGioId: sPast.id,
        loai: 'DAT_TRUOC', taiKhamTuId: null, lyDoKham: 'Khám sức khỏe định kỳ', trangThai: 'HOAN_THANH',
        soThuTu: 1, lyDoHuy: null, phienBan: 2, ngayTao: `${yesterday}T07:30:00`
      },
      {
        id: 102, maLich: `LH${today.slice(2).replace(/-/g, '')}-B102`, benhNhanId: 2, khungGioId: sToday1.id,
        loai: 'DAT_TRUOC', taiKhamTuId: null, lyDoKham: 'Ho khan nhẹ 3 ngày', trangThai: 'HOAN_THANH',
        soThuTu: 1, lyDoHuy: null, phienBan: 2, ngayTao: `${yesterday}T14:00:00`
      },
      {
        id: 103, maLich: `LH${today.slice(2).replace(/-/g, '')}-C103`, benhNhanId: 3, khungGioId: sToday2.id,
        loai: 'DAT_TRUOC', taiKhamTuId: null, lyDoKham: 'Đau đầu, chóng mặt buổi sáng', trangThai: 'DA_CHECK_IN',
        soThuTu: 2, lyDoHuy: null, phienBan: 1, ngayTao: `${yesterday}T15:10:00`
      },
      {
        id: 104, maLich: `LH${today.slice(2).replace(/-/g, '')}-D104`, benhNhanId: 1, khungGioId: sToday3.id,
        loai: 'DAT_TRUOC', taiKhamTuId: null, lyDoKham: 'Đau mỏi vai gáy, kiểm tra định kỳ', trangThai: 'DA_XAC_NHAN',
        soThuTu: null, lyDoHuy: null, phienBan: 1, ngayTao: `${yesterday}T16:20:00`
      },
      {
        id: 105, maLich: `LH${today.slice(2).replace(/-/g, '')}-E105`, benhNhanId: 2, khungGioId: sToday4.id,
        loai: 'DAT_TRUOC', taiKhamTuId: null, lyDoKham: 'Tư vấn xét nghiệm máu', trangThai: 'CHO_XAC_NHAN',
        soThuTu: null, lyDoHuy: null, phienBan: 0, ngayTao: `${today}T00:15:00`
      },
      {
        id: 106, maLich: `LH${tomorrow.slice(2).replace(/-/g, '')}-F106`, benhNhanId: 1, khungGioId: sTomorrow1.id,
        loai: 'DAT_TRUOC', taiKhamTuId: null, lyDoKham: 'Tái khám theo dõi huyết áp', trangThai: 'CHO_XAC_NHAN',
        soThuTu: null, lyDoHuy: null, phienBan: 0, ngayTao: `${today}T00:30:00`
      },
      {
        id: 107, maLich: `LH${today.slice(2).replace(/-/g, '')}-G107`, benhNhanId: 3, khungGioId: sDoc2Today.id,
        loai: 'DAT_TRUOC', taiKhamTuId: null, lyDoKham: 'Dị ứng da vùng cổ', trangThai: 'DA_XAC_NHAN',
        soThuTu: null, lyDoHuy: null, phienBan: 1, ngayTao: `${yesterday}T18:00:00`
      }
    ];

    const results = [
      {
        lichHenId: 101,
        chanDoan: 'Sức khỏe ổn định',
        ketQua: 'Huyết áp 120/80 mmHg, nhịp tim đều',
        loiDan: 'Duy trì chế độ ăn nhạt, tập thể dục 30 phút/ngày. Hẹn kiểm tra lại sau 3 tháng.'
      },
      {
        lichHenId: 102,
        chanDoan: 'Viêm họng cấp nhẹ',
        ketQua: 'Họng đỏ nhẹ, không sốt',
        loiDan: 'Súc miệng nước muối sinh lý, uống đủ nước ấm.'
      }
    ];

    const reviews = [
      { id: 1, lichHenId: 102, soSao: 5, nhanXet: 'Bác sĩ khám kỹ, tư vấn rất dễ hiểu.', ngay: today }
    ];

    const busyRequests = [
      {
        id: 1, bacSiId: 5, caLamId: 4, lyDo: 'Tham gia hội chẩn chuyên khoa đột xuất',
        thoiDiemBao: `${today}T06:00:00`, trangThai: 'CHO_DUYET', thoiDiemDuyet: null, ghiChuDuyet: ''
      }
    ];

    const callItems = [];

    return {
      nextIds: { account: 6, patient: 4, specialty: 4, room: 4, shift: 9, slot: slotIdRef.val, appointment: 108, review: 2, busy: 2, call: 1 },
      accounts, patients, specialties, rooms, shifts, slots, appointments, results, reviews, busyRequests, callItems, resetCodes: {}
    };
  }

  function loadDb() {
    try {
      const raw = localStorage.getItem(DB_KEY);
      if (raw) return JSON.parse(raw);
    } catch (_) {}
    const seed = createSeedDb();
    saveDb(seed);
    return seed;
  }

  function saveDb(db) {
    localStorage.setItem(DB_KEY, JSON.stringify(db));
  }

  function resetDb() {
    const seed = createSeedDb();
    saveDb(seed);
    return seed;
  }

  function getSessionUserId() {
    const v = localStorage.getItem(SESSION_KEY);
    return v ? Number(v) : null;
  }

  function setSessionUserId(id) {
    if (id == null) localStorage.removeItem(SESSION_KEY);
    else localStorage.setItem(SESSION_KEY, String(id));
  }

  function err(status, maLoi, thongBao, truongLoi) {
    const e = { status, maLoi, thongBao };
    if (truongLoi) e.truongLoi = truongLoi;
    throw e;
  }

  function requireAuth(db, roles) {
    const uid = getSessionUserId();
    if (!uid) err(401, 'CHUA_DANG_NHAP', 'Bạn chưa đăng nhập hoặc phiên đã hết hạn.');
    const user = db.accounts.find(a => a.id === uid);
    if (!user || !user.kichHoat) err(401, 'CHUA_DANG_NHAP', 'Phiên đăng nhập không còn hợp lệ.');
    if (roles && !roles.includes(user.vaiTro)) {
      err(403, 'KHONG_CO_QUYEN', 'Bạn không có quyền thực hiện thao tác này.');
    }
    return user;
  }

  function roomLabel(db, phongId) {
    const p = db.rooms.find(r => r.id === phongId);
    return p ? `${p.ma} - ${p.ten}` : '';
  }

  function activeSlotIds(db) {
    return new Set(
      db.appointments
        .filter(a => !['DA_HUY', 'VANG_MAT'].includes(a.trangThai))
        .map(a => a.khungGioId)
    );
  }

  function enrichShift(db, s) {
    const doc = s.bacSiId ? db.accounts.find(a => a.id === s.bacSiId) : null;
    const slotIds = db.slots.filter(sl => sl.caLamId === s.id).map(sl => sl.id);
    const soLich = db.appointments.filter(a => slotIds.includes(a.khungGioId) && !['DA_HUY', 'VANG_MAT'].includes(a.trangThai)).length;
    return {
      id: s.id,
      ngay: s.ngay,
      gioBatDau: s.gioBatDau,
      gioKetThuc: s.gioKetThuc,
      trangThai: s.trangThai,
      bacSiId: s.bacSiId || null,
      bacSi: doc ? doc.hoTen : '',
      phongId: s.phongId || null,
      phong: s.phongId ? roomLabel(db, s.phongId) : '',
      soKhung: slotIds.length,
      soLich
    };
  }

  function enrichAppointment(db, appt) {
    const slot = db.slots.find(s => s.id === appt.khungGioId);
    const shift = slot ? db.shifts.find(c => c.id === slot.caLamId) : null;
    const doc = shift && shift.bacSiId ? db.accounts.find(a => a.id === shift.bacSiId) : null;
    const ck = doc ? db.specialties.find(c => c.id === doc.chuyenKhoaId) : null;
    const patient = db.patients.find(p => p.id === appt.benhNhanId);
    const result = db.results.find(r => r.lichHenId === appt.id) || null;
    const review = db.reviews.find(r => r.lichHenId === appt.id) || null;

    return {
      id: appt.id,
      maLich: appt.maLich,
      trangThai: appt.trangThai,
      loai: appt.loai || 'DAT_TRUOC',
      ngay: shift ? shift.ngay : '',
      gioBatDau: slot ? slot.gioBatDau : '',
      gioKetThuc: slot ? slot.gioKetThuc : '',
      bacSiId: doc ? doc.id : null,
      bacSi: doc ? doc.hoTen : '',
      chuyenKhoa: ck ? ck.ten : '',
      phong: shift && shift.phongId ? roomLabel(db, shift.phongId) : '',
      caLamId: shift ? shift.id : null,
      benhNhanId: appt.benhNhanId,
      hoTenBenhNhan: patient ? patient.hoTen : '',
      soDienThoai: patient ? (patient.soDienThoai || '') : '',
      lyDoKham: appt.lyDoKham || '',
      soThuTu: appt.soThuTu,
      phienBan: appt.phienBan || 0,
      taiKhamTuId: appt.taiKhamTuId || null,
      lyDoHuy: appt.lyDoHuy || null,
      coKetQua: Boolean(result),
      daDanhGia: Boolean(review),
      ketQua: result ? {
        chanDoan: result.chanDoan,
        ketQua: result.ketQua || '',
        loiDan: result.loiDan || '',
        bacSi: doc ? doc.hoTen : '',
        ngay: shift ? shift.ngay : ''
      } : null
    };
  }

  function minutesUntilAppointment(shift, slot) {
    const dt = new Date(`${shift.ngay}T${slot.gioBatDau}:00`);
    return (dt.getTime() - Date.now()) / (1000 * 60);
  }

  function nextMaLich(db, ngay) {
    const prefix = `LH${ngay.slice(2).replace(/-/g, '')}-`;
    const rand = Math.random().toString(36).slice(2, 8).toUpperCase();
    return `${prefix}${rand}`;
  }

  function computeDoctorStats(db, bacSiId) {
    const docApptIds = new Set(
      db.appointments
        .filter(a => {
          const sl = db.slots.find(s => s.id === a.khungGioId);
          const sh = sl ? db.shifts.find(c => c.id === sl.caLamId) : null;
          return sh && sh.bacSiId === bacSiId;
        })
        .map(a => a.id)
    );
    const docReviews = db.reviews.filter(r => docApptIds.has(r.lichHenId));
    const soDanhGia = docReviews.length;
    const diemTrungBinh = soDanhGia
      ? Number((docReviews.reduce((sum, r) => sum + r.soSao, 0) / soDanhGia).toFixed(1))
      : 0;
    return { diemTrungBinh, soDanhGia, docReviews };
  }

  function autoCodeFromName(name, existingCodes) {
    const clean = name.normalize('NFD').replace(/[\u0300-\u036f]/g, '').replace(/đ/g, 'd').replace(/Đ/g, 'D');
    const base = clean.split(/[^A-Za-z0-9]+/).filter(Boolean).map(w => w[0].toUpperCase()).join('') || 'CK';
    let code = base.slice(0, 16);
    for (let i = 2; existingCodes.has(code); i++) code = base.slice(0, 16) + i;
    return code;
  }

  function bookSlot(db, { benhNhanId, khungGioId, lyDoKham, loai, trangThai, taiKhamTuId }) {
    const slot = db.slots.find(s => s.id === Number(khungGioId));
    if (!slot) err(404, 'KHONG_TIM_THAY', 'Không tìm thấy khung giờ.');
    const shift = db.shifts.find(c => c.id === slot.caLamId);
    if (!shift || shift.trangThai !== 'DA_PHAN_CONG') {
      err(409, 'KHUNG_GIO_KHONG_KHA_DUNG', 'Ca khám này chưa mở đặt lịch hoặc đã ngừng nhận.');
    }
    const minLeft = minutesUntilAppointment(shift, slot);
    if (minLeft <= 0) err(409, 'KHUNG_GIO_KHONG_KHA_DUNG', 'Giờ khám này đã qua, vui lòng chọn giờ khác.');
    if (minLeft > 30 * 24 * 60) err(409, 'KHUNG_GIO_KHONG_KHA_DUNG', 'Chỉ đặt được lịch trong vòng 30 ngày tới.');

    const occupied = activeSlotIds(db);
    if (occupied.has(slot.id)) err(409, 'KHUNG_GIO_DA_DAT', 'Khung giờ này vừa có người đặt, vui lòng chọn giờ khác.');

    const sameTime = db.appointments.some(a => {
      if (a.benhNhanId !== benhNhanId || ['DA_HUY', 'VANG_MAT'].includes(a.trangThai)) return false;
      const sl = db.slots.find(x => x.id === a.khungGioId);
      const sh = sl ? db.shifts.find(c => c.id === sl.caLamId) : null;
      return sh && sl && sh.ngay === shift.ngay && sl.gioBatDau === slot.gioBatDau;
    });
    if (sameTime) err(409, 'TRUNG_GIO_BENH_NHAN', 'Bệnh nhân đã có lịch khác vào đúng giờ này.');

    const appt = {
      id: db.nextIds.appointment++,
      maLich: nextMaLich(db, shift.ngay),
      benhNhanId,
      khungGioId: slot.id,
      loai: loai || 'DAT_TRUOC',
      taiKhamTuId: taiKhamTuId || null,
      lyDoKham: (lyDoKham || '').trim(),
      trangThai: trangThai || 'CHO_XAC_NHAN',
      soThuTu: null,
      lyDoHuy: null,
      phienBan: 0,
      ngayTao: formatDateTime(new Date())
    };
    db.appointments.push(appt);
    saveDb(db);
    return enrichAppointment(db, appt);
  }

  async function handle(method, pathWithQuery, body) {
    await new Promise(r => setTimeout(r, 50));

    const [path, queryStr] = pathWithQuery.split('?');
    const params = new URLSearchParams(queryStr || '');
    const db = loadDb();

    if (method === 'GET' && path === '/api/health') {
      return { app: 'OK (Mock)', database: 'LocalStorage' };
    }

    // F01: Auth
    if (method === 'POST' && path === '/api/auth/dang-ky') {
      const { email = '', matKhau = '', hoTen = '', soDienThoai = '' } = body || {};
      const truongLoi = {};
      if (!/^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(email.trim())) truongLoi.email = 'Email không hợp lệ.';
      if (matKhau.length < 6) truongLoi.matKhau = 'Mật khẩu phải có từ 6 đến 50 ký tự.';
      if (!hoTen.trim()) truongLoi.hoTen = 'Vui lòng nhập họ tên.';
      if (soDienThoai && !/^0\d{9,10}$/.test(soDienThoai.trim())) truongLoi.soDienThoai = 'Số điện thoại phải gồm 10–11 chữ số, bắt đầu bằng 0.';
      if (Object.keys(truongLoi).length) err(400, 'DU_LIEU_KHONG_HOP_LE', 'Vui lòng kiểm tra lại thông tin đã nhập.', truongLoi);

      if (db.accounts.some(a => a.email.toLowerCase() === email.trim().toLowerCase())) {
        err(409, 'EMAIL_DA_TON_TAI', 'Email này đã được đăng ký.');
      }
      if (soDienThoai.trim() && db.accounts.some(a => a.soDienThoai === soDienThoai.trim())) {
        err(409, 'SDT_DA_TON_TAI', 'Số điện thoại này đã được dùng cho tài khoản khác.');
      }

      const acc = {
        id: db.nextIds.account++,
        email: email.trim().toLowerCase(),
        matKhau,
        hoTen: hoTen.trim(),
        soDienThoai: soDienThoai.trim(),
        vaiTro: 'BENH_NHAN',
        kichHoat: true,
        ngayTao: formatDateTime(new Date())
      };
      db.accounts.push(acc);
      db.patients.push({
        id: db.nextIds.patient++,
        taiKhoanId: acc.id,
        hoTen: acc.hoTen,
        soDienThoai: acc.soDienThoai,
        email: acc.email,
        ngaySinh: '', gioiTinh: '', diaChi: '', soBhyt: '', tienSuBenh: ''
      });
      saveDb(db);
      return { id: acc.id, email: acc.email, hoTen: acc.hoTen, vaiTro: acc.vaiTro };
    }

    if (method === 'POST' && path === '/api/auth/dang-nhap') {
      const { email = '', matKhau = '' } = body || {};
      const acc = db.accounts.find(a => a.email.toLowerCase() === email.trim().toLowerCase() && a.matKhau === matKhau);
      if (!acc) err(401, 'SAI_TAI_KHOAN', 'Email hoặc mật khẩu không đúng.');
      if (!acc.kichHoat) err(403, 'TAI_KHOAN_BI_KHOA', 'Tài khoản đã bị khoá. Vui lòng liên hệ phòng khám.');
      setSessionUserId(acc.id);
      return { id: acc.id, email: acc.email, hoTen: acc.hoTen, vaiTro: acc.vaiTro };
    }

    if (method === 'POST' && path === '/api/auth/dang-xuat') {
      setSessionUserId(null);
      return null;
    }

    if (method === 'GET' && path === '/api/auth/toi') {
      const u = requireAuth(db);
      return { id: u.id, email: u.email, hoTen: u.hoTen, vaiTro: u.vaiTro };
    }

    if (method === 'POST' && path === '/api/auth/quen-mat-khau') {
      const { dinhDanh = '', kenh = 'EMAIL' } = body || {};
      if (!dinhDanh.trim()) err(400, 'DU_LIEU_KHONG_HOP_LE', 'Vui lòng nhập email hoặc số điện thoại.');
      const s = dinhDanh.trim();
      const tk = kenh === 'SMS'
        ? db.accounts.find(a => a.soDienThoai === s && a.kichHoat)
        : db.accounts.find(a => a.email.toLowerCase() === s.toLowerCase() && a.kichHoat);
      if (tk) {
        const code = '123456';
        db.resetCodes[tk.id] = { code, expiresAt: Date.now() + 15 * 60000, fails: 0, used: false };
        saveDb(db);
        console.info(`[MockApi Quên mật khẩu] Mã xác minh cho ${s}: ${code}`);
      }
      return { thongBao: 'Nếu thông tin đúng, mã xác minh 6 chữ số đã được gửi (Mock demo dùng mã 123456). Mã có hiệu lực trong 15 phút.' };
    }

    if (method === 'POST' && path === '/api/auth/dat-lai-mat-khau') {
      const { dinhDanh = '', maXacMinh = '', matKhauMoi = '' } = body || {};
      if (!dinhDanh.trim() || !maXacMinh.trim() || matKhauMoi.length < 6) {
        err(400, 'DU_LIEU_KHONG_HOP_LE', 'Vui lòng nhập đủ thông tin (mật khẩu tối thiểu 6 ký tự).');
      }
      const s = dinhDanh.trim();
      const tk = s.includes('@')
        ? db.accounts.find(a => a.email.toLowerCase() === s.toLowerCase())
        : db.accounts.find(a => a.soDienThoai === s);
      const entry = tk ? db.resetCodes[tk.id] : null;
      if (!entry || entry.used || Date.now() > entry.expiresAt || entry.fails >= 5) {
        err(400, 'MA_XAC_MINH_SAI', 'Mã xác minh không đúng hoặc đã hết hạn.');
      }
      if (entry.code !== maXacMinh.trim()) {
        entry.fails += 1;
        saveDb(db);
        err(400, 'MA_XAC_MINH_SAI', 'Mã xác minh không đúng hoặc đã hết hạn.');
      }
      entry.used = true;
      tk.matKhau = matKhauMoi;
      saveDb(db);
      return null;
    }

    // F02: Hồ sơ bệnh nhân
    if (method === 'GET' && path === '/api/benh-nhan/ho-so') {
      const u = requireAuth(db, ['BENH_NHAN']);
      const p = db.patients.find(x => x.taiKhoanId === u.id);
      return {
        hoTen: u.hoTen,
        email: u.email,
        soDienThoai: u.soDienThoai || '',
        ngaySinh: p ? (p.ngaySinh || '') : '',
        gioiTinh: p ? (p.gioiTinh || '') : '',
        diaChi: p ? (p.diaChi || '') : '',
        soBhyt: p ? (p.soBhyt || '') : '',
        tienSuBenh: p ? (p.tienSuBenh || '') : ''
      };
    }

    if (method === 'PUT' && path === '/api/benh-nhan/ho-so') {
      const u = requireAuth(db, ['BENH_NHAN']);
      const { hoTen = '', soDienThoai = '', ngaySinh = '', gioiTinh = '', diaChi = '', soBhyt = '', tienSuBenh = '' } = body || {};
      const truongLoi = {};
      if (!hoTen.trim()) truongLoi.hoTen = 'Họ tên không được để trống.';
      if (soDienThoai && !/^0\d{9,10}$/.test(soDienThoai.trim())) truongLoi.soDienThoai = 'Số điện thoại phải gồm 10–11 chữ số, bắt đầu bằng 0.';
      if (Object.keys(truongLoi).length) err(400, 'DU_LIEU_KHONG_HOP_LE', 'Vui lòng kiểm tra lại thông tin đã nhập.', truongLoi);

      u.hoTen = hoTen.trim();
      u.soDienThoai = soDienThoai.trim();
      let p = db.patients.find(x => x.taiKhoanId === u.id);
      if (!p) {
        p = { id: db.nextIds.patient++, taiKhoanId: u.id };
        db.patients.push(p);
      }
      p.hoTen = u.hoTen;
      p.soDienThoai = u.soDienThoai;
      p.email = u.email;
      p.ngaySinh = ngaySinh;
      p.gioiTinh = gioiTinh;
      p.diaChi = diaChi.trim();
      p.soBhyt = soBhyt.trim();
      p.tienSuBenh = tienSuBenh.trim();
      saveDb(db);
      return {
        hoTen: u.hoTen, email: u.email, soDienThoai: u.soDienThoai,
        ngaySinh: p.ngaySinh, gioiTinh: p.gioiTinh, diaChi: p.diaChi, soBhyt: p.soBhyt, tienSuBenh: p.tienSuBenh
      };
    }

    // F03: Tra cứu công khai
    if (method === 'GET' && path === '/api/chuyen-khoa') {
      return db.specialties.filter(s => s.hoatDong !== false);
    }

    if (method === 'GET' && path === '/api/bac-si') {
      const ckId = params.get('chuyenKhoaId') ? Number(params.get('chuyenKhoaId')) : null;
      const ten = (params.get('ten') || '').trim().toLowerCase();
      return db.accounts
        .filter(a => a.vaiTro === 'BAC_SI' && a.kichHoat)
        .filter(a => (!ckId || a.chuyenKhoaId === ckId))
        .filter(a => (!ten || a.hoTen.toLowerCase().includes(ten)))
        .map(a => {
          const ck = db.specialties.find(s => s.id === a.chuyenKhoaId);
          return {
            id: a.id,
            ma: a.ma || `BS${String(a.id).padStart(3, '0')}`,
            hoTen: a.hoTen,
            hocVi: a.hocVi || '',
            chuyenKhoaId: a.chuyenKhoaId,
            chuyenKhoa: ck ? ck.ten : '',
            gioiThieu: a.gioiThieu || ''
          };
        });
    }

    let match = path.match(/^\/api\/bac-si\/(\d+)$/);
    if (method === 'GET' && match) {
      const a = db.accounts.find(x => x.id === Number(match[1]) && x.vaiTro === 'BAC_SI');
      if (!a) err(404, 'KHONG_TIM_THAY', 'Không tìm thấy bác sĩ.');
      const ck = db.specialties.find(s => s.id === a.chuyenKhoaId);
      return {
        id: a.id, ma: a.ma || '', hoTen: a.hoTen, hocVi: a.hocVi || '',
        chuyenKhoaId: a.chuyenKhoaId, chuyenKhoa: ck ? ck.ten : '', gioiThieu: a.gioiThieu || ''
      };
    }

    match = path.match(/^\/api\/bac-si\/(\d+)\/khung-gio$/);
    if (method === 'GET' && match) {
      const bacSiId = Number(match[1]);
      const ngay = params.get('ngay');
      if (!ngay) err(400, 'DU_LIEU_KHONG_HOP_LE', 'Thiếu ngày khám.');
      const occupied = activeSlotIds(db);
      const matchingShifts = db.shifts.filter(s => s.bacSiId === bacSiId && s.ngay === ngay && s.trangThai === 'DA_PHAN_CONG');
      const out = [];
      for (const sh of matchingShifts) {
        const phong = roomLabel(db, sh.phongId);
        const shiftSlots = db.slots.filter(sl => sl.caLamId === sh.id);
        for (const sl of shiftSlots) {
          const minLeft = minutesUntilAppointment(sh, sl);
          if (minLeft > 0 && minLeft <= 30 * 24 * 60) {
            out.push({
              id: sl.id,
              caLamId: sh.id,
              gioBatDau: sl.gioBatDau,
              gioKetThuc: sl.gioKetThuc,
              phong,
              trangThai: occupied.has(sl.id) ? 'DA_DAT' : 'TRONG'
            });
          }
        }
      }
      return out.sort((a, b) => a.gioBatDau.localeCompare(b.gioBatDau));
    }

    match = path.match(/^\/api\/bac-si\/(\d+)\/danh-gia$/);
    if (method === 'GET' && match) {
      const stats = computeDoctorStats(db, Number(match[1]));
      return {
        diemTrungBinh: stats.diemTrungBinh,
        soDanhGia: stats.soDanhGia,
        danhSach: stats.docReviews.slice().reverse().map(r => ({ soSao: r.soSao, nhanXet: r.nhanXet, ngay: r.ngay }))
      };
    }

    // F04–F06: Bệnh nhân
    if (method === 'POST' && path === '/api/lich-hen') {
      const u = requireAuth(db, ['BENH_NHAN']);
      const p = db.patients.find(x => x.taiKhoanId === u.id);
      if (!p) err(404, 'KHONG_TIM_THAY', 'Tài khoản chưa có hồ sơ bệnh nhân.');
      const { khungGioId, lyDoKham = '' } = body || {};
      return bookSlot(db, { benhNhanId: p.id, khungGioId, lyDoKham, loai: 'DAT_TRUOC', trangThai: 'CHO_XAC_NHAN' });
    }

    match = path.match(/^\/api\/lich-hen\/(\d+)\/doi$/);
    if (method === 'PUT' && match) {
      const u = requireAuth(db, ['BENH_NHAN']);
      const p = db.patients.find(x => x.taiKhoanId === u.id);
      const appt = db.appointments.find(a => a.id === Number(match[1]));
      if (!appt) err(404, 'KHONG_TIM_THAY', 'Không tìm thấy lịch hẹn.');
      if (!p || appt.benhNhanId !== p.id) err(403, 'KHONG_CO_QUYEN', 'Bạn không có quyền sửa lịch của người khác.');
      if (!['CHO_XAC_NHAN', 'DA_XAC_NHAN'].includes(appt.trangThai)) {
        err(409, 'SAI_TRANG_THAI', 'Chỉ đổi được lịch đang chờ xác nhận hoặc đã xác nhận.');
      }
      const oldSlot = db.slots.find(s => s.id === appt.khungGioId);
      const oldShift = db.shifts.find(c => c.id === oldSlot.caLamId);
      if (minutesUntilAppointment(oldShift, oldSlot) < 120) {
        err(409, 'QUA_HAN_DOI_HUY', 'Chỉ được đổi hoặc hủy trước giờ khám ít nhất 2 giờ.');
      }
      const newSlot = db.slots.find(s => s.id === Number((body || {}).khungGioMoiId));
      if (!newSlot) err(404, 'KHONG_TIM_THAY', 'Không tìm thấy khung giờ mới.');
      const newShift = db.shifts.find(c => c.id === newSlot.caLamId);
      if (!newShift || newShift.trangThai !== 'DA_PHAN_CONG' || minutesUntilAppointment(newShift, newSlot) <= 0) {
        err(409, 'KHUNG_GIO_KHONG_KHA_DUNG', 'Khung giờ mới không khả dụng.');
      }
      if (activeSlotIds(db).has(newSlot.id)) {
        err(409, 'KHUNG_GIO_DA_DAT', 'Khung giờ này vừa có người đặt.');
      }
      appt.khungGioId = newSlot.id;
      appt.trangThai = 'CHO_XAC_NHAN';
      appt.phienBan = (appt.phienBan || 0) + 1;
      saveDb(db);
      return enrichAppointment(db, appt);
    }

    match = path.match(/^\/api\/lich-hen\/(\d+)\/huy$/);
    if (method === 'POST' && match) {
      const u = requireAuth(db, ['BENH_NHAN']);
      const p = db.patients.find(x => x.taiKhoanId === u.id);
      const appt = db.appointments.find(a => a.id === Number(match[1]));
      if (!appt) err(404, 'KHONG_TIM_THAY', 'Không tìm thấy lịch hẹn.');
      if (!p || appt.benhNhanId !== p.id) err(403, 'KHONG_CO_QUYEN', 'Bạn không có quyền hủy lịch của người khác.');
      if (!['CHO_XAC_NHAN', 'DA_XAC_NHAN'].includes(appt.trangThai)) {
        err(409, 'SAI_TRANG_THAI', 'Lịch này không còn hủy được.');
      }
      const slot = db.slots.find(s => s.id === appt.khungGioId);
      const shift = db.shifts.find(c => c.id === slot.caLamId);
      if (minutesUntilAppointment(shift, slot) < 120) {
        err(409, 'QUA_HAN_DOI_HUY', 'Chỉ được hủy trước giờ khám ít nhất 2 giờ.');
      }
      appt.trangThai = 'DA_HUY';
      appt.lyDoHuy = ((body || {}).lyDo || '').trim() || 'Không ghi lý do';
      appt.phienBan = (appt.phienBan || 0) + 1;
      saveDb(db);
      return enrichAppointment(db, appt);
    }

    if (method === 'GET' && path === '/api/lich-hen/cua-toi') {
      const u = requireAuth(db, ['BENH_NHAN']);
      const p = db.patients.find(x => x.taiKhoanId === u.id);
      if (!p) return [];
      const statusFilter = params.get('trangThai') || '';
      return db.appointments
        .filter(a => a.benhNhanId === p.id)
        .filter(a => !statusFilter || a.trangThai === statusFilter)
        .map(a => enrichAppointment(db, a))
        .sort((a, b) => `${b.ngay} ${b.gioBatDau}`.localeCompare(`${a.ngay} ${a.gioBatDau}`));
    }

    match = path.match(/^\/api\/lich-hen\/(\d+)$/);
    if (method === 'GET' && match) {
      const u = requireAuth(db, ['BENH_NHAN']);
      const p = db.patients.find(x => x.taiKhoanId === u.id);
      const appt = db.appointments.find(a => a.id === Number(match[1]));
      if (!appt) err(404, 'KHONG_TIM_THAY', 'Không tìm thấy lịch hẹn.');
      if (!p || appt.benhNhanId !== p.id) err(403, 'KHONG_CO_QUYEN', 'Bạn không có quyền xem lịch của người khác.');
      return enrichAppointment(db, appt);
    }

    // F08–F10, F18: Lễ tân
    if (method === 'GET' && path === '/api/le-tan/benh-nhan') {
      requireAuth(db, ['LE_TAN']);
      const q = (params.get('tuKhoa') || '').trim().toLowerCase();
      if (!q) return [];
      return db.patients
        .filter(p => (p.hoTen || '').toLowerCase().includes(q)
          || (p.soDienThoai || '').includes(q)
          || (p.email || '').toLowerCase().includes(q))
        .map(p => ({
          id: p.id, hoTen: p.hoTen, soDienThoai: p.soDienThoai || '', email: p.email || '',
          ngaySinh: p.ngaySinh || '', coTaiKhoan: p.taiKhoanId != null
        }));
    }

    if (method === 'POST' && path === '/api/le-tan/benh-nhan') {
      requireAuth(db, ['LE_TAN']);
      const { hoTen = '', soDienThoai = '', email = '', ngaySinh = '', gioiTinh = '' } = body || {};
      const truongLoi = {};
      if (!hoTen.trim()) truongLoi.hoTen = 'Vui lòng nhập họ tên.';
      if (!/^0\d{9,10}$/.test(soDienThoai.trim())) truongLoi.soDienThoai = 'Số điện thoại phải gồm 10–11 chữ số, bắt đầu bằng 0.';
      if (Object.keys(truongLoi).length) err(400, 'DU_LIEU_KHONG_HOP_LE', 'Vui lòng kiểm tra lại thông tin đã nhập.', truongLoi);
      const p = {
        id: db.nextIds.patient++, taiKhoanId: null, hoTen: hoTen.trim(), soDienThoai: soDienThoai.trim(),
        email: email.trim().toLowerCase(), ngaySinh, gioiTinh, diaChi: '', soBhyt: '', tienSuBenh: ''
      };
      db.patients.push(p);
      saveDb(db);
      return { id: p.id, hoTen: p.hoTen, soDienThoai: p.soDienThoai, email: p.email, ngaySinh: p.ngaySinh, coTaiKhoan: false };
    }

    if (method === 'GET' && path === '/api/le-tan/lich-hen') {
      requireAuth(db, ['LE_TAN']);
      const ngay = params.get('ngay') || formatDate(new Date());
      const trangThai = params.get('trangThai') || '';
      const caLamId = params.get('caLamId') ? Number(params.get('caLamId')) : null;
      const tuKhoa = (params.get('tuKhoa') || '').trim().toLowerCase();
      return db.appointments
        .map(a => enrichAppointment(db, a))
        .filter(a => (!ngay || a.ngay === ngay))
        .filter(a => (!trangThai || a.trangThai === trangThai))
        .filter(a => (!caLamId || a.caLamId === caLamId))
        .filter(a => !tuKhoa || a.hoTenBenhNhan.toLowerCase().includes(tuKhoa) || a.soDienThoai.includes(tuKhoa) || a.maLich.toLowerCase().includes(tuKhoa))
        .sort((a, b) => `${a.ngay} ${a.gioBatDau}`.localeCompare(`${b.ngay} ${b.gioBatDau}`));
    }

    if (method === 'POST' && path === '/api/le-tan/lich-hen') {
      requireAuth(db, ['LE_TAN']);
      const { benhNhanId, khungGioId, lyDoKham = '' } = body || {};
      const p = db.patients.find(x => x.id === Number(benhNhanId));
      if (!p) err(404, 'KHONG_TIM_THAY', 'Không tìm thấy hồ sơ bệnh nhân.');
      return bookSlot(db, { benhNhanId: p.id, khungGioId, lyDoKham, loai: 'DAT_TRUOC', trangThai: 'CHO_XAC_NHAN' });
    }

    match = path.match(/^\/api\/le-tan\/lich-hen\/(\d+)\/doi$/);
    if (method === 'PUT' && match) {
      requireAuth(db, ['LE_TAN']);
      const appt = db.appointments.find(a => a.id === Number(match[1]));
      if (!appt) err(404, 'KHONG_TIM_THAY', 'Không tìm thấy lịch hẹn.');
      if (!['CHO_XAC_NHAN', 'DA_XAC_NHAN'].includes(appt.trangThai)) {
        err(409, 'SAI_TRANG_THAI', 'Chỉ đổi được lịch đang chờ xác nhận hoặc đã xác nhận.');
      }
      const newSlot = db.slots.find(s => s.id === Number((body || {}).khungGioMoiId));
      if (!newSlot) err(404, 'KHONG_TIM_THAY', 'Không tìm thấy khung giờ mới.');
      if (activeSlotIds(db).has(newSlot.id)) err(409, 'KHUNG_GIO_DA_DAT', 'Khung giờ này vừa có người đặt.');
      appt.khungGioId = newSlot.id;
      appt.trangThai = 'CHO_XAC_NHAN';
      appt.phienBan = (appt.phienBan || 0) + 1;
      saveDb(db);
      return enrichAppointment(db, appt);
    }

    match = path.match(/^\/api\/le-tan\/lich-hen\/(\d+)\/xac-nhan$/);
    if (method === 'POST' && match) {
      requireAuth(db, ['LE_TAN']);
      const appt = db.appointments.find(a => a.id === Number(match[1]));
      if (!appt) err(404, 'KHONG_TIM_THAY', 'Không tìm thấy lịch hẹn.');
      const phienBan = (body || {}).phienBan;
      if (phienBan !== undefined && phienBan !== null && (appt.phienBan || 0) !== Number(phienBan)) {
        err(409, 'LICH_DA_THAY_DOI', 'Lịch vừa được thay đổi. Vui lòng tải lại.');
      }
      if (appt.trangThai !== 'CHO_XAC_NHAN') {
        err(409, 'SAI_TRANG_THAI', 'Chỉ xác nhận được lịch đang chờ xác nhận.');
      }
      appt.trangThai = 'DA_XAC_NHAN';
      appt.phienBan = (appt.phienBan || 0) + 1;
      saveDb(db);
      return enrichAppointment(db, appt);
    }

    match = path.match(/^\/api\/le-tan\/lich-hen\/(\d+)\/check-in$/);
    if (method === 'POST' && match) {
      requireAuth(db, ['LE_TAN']);
      const appt = db.appointments.find(a => a.id === Number(match[1]));
      if (!appt) err(404, 'KHONG_TIM_THAY', 'Không tìm thấy lịch hẹn.');
      if (appt.trangThai !== 'DA_XAC_NHAN') {
        err(409, 'SAI_TRANG_THAI', 'Chỉ check-in được lịch đã xác nhận.');
      }
      const rich = enrichAppointment(db, appt);
      if (rich.ngay !== formatDate(new Date())) {
        err(409, 'SAI_TRANG_THAI', `Chỉ check-in được trong ngày khám (${rich.ngay}).`);
      }
      const maxNum = db.appointments
        .map(a => enrichAppointment(db, a))
        .filter(a => a.caLamId === rich.caLamId && a.soThuTu != null)
        .reduce((m, x) => Math.max(m, x.soThuTu), 0);
      appt.trangThai = 'DA_CHECK_IN';
      appt.soThuTu = maxNum + 1;
      appt.phienBan = (appt.phienBan || 0) + 1;
      saveDb(db);
      return enrichAppointment(db, appt);
    }

    if (method === 'POST' && path === '/api/le-tan/khach-khong-hen') {
      requireAuth(db, ['LE_TAN']);
      const { benhNhanId, khungGioId, lyDoKham = '' } = body || {};
      const p = db.patients.find(x => x.id === Number(benhNhanId));
      if (!p) err(404, 'KHONG_TIM_THAY', 'Không tìm thấy hồ sơ bệnh nhân.');
      const slot = db.slots.find(s => s.id === Number(khungGioId));
      const shift = slot ? db.shifts.find(c => c.id === slot.caLamId) : null;
      if (shift && shift.ngay !== formatDate(new Date())) {
        err(400, 'DU_LIEU_KHONG_HOP_LE', 'Khách không hẹn chỉ được xếp vào khung giờ của hôm nay.');
      }
      return bookSlot(db, { benhNhanId: p.id, khungGioId, lyDoKham, loai: 'KHONG_HEN', trangThai: 'DA_XAC_NHAN' });
    }

    if (method === 'GET' && path === '/api/le-tan/hang-cho') {
      requireAuth(db, ['LE_TAN']);
      const caLamId = params.get('caLamId') ? Number(params.get('caLamId')) : null;
      const ngay = params.get('ngay') || formatDate(new Date());
      const bacSiId = params.get('bacSiId') ? Number(params.get('bacSiId')) : null;
      return db.appointments
        .map(a => enrichAppointment(db, a))
        .filter(a => a.trangThai === 'DA_CHECK_IN')
        .filter(a => (caLamId ? a.caLamId === caLamId : a.ngay === ngay && (!bacSiId || a.bacSiId === bacSiId)))
        .sort((a, b) => a.gioBatDau.localeCompare(b.gioBatDau) || (a.soThuTu - b.soThuTu));
    }

    match = path.match(/^\/api\/le-tan\/lich-hen\/(\d+)\/huy$/);
    if (method === 'POST' && match) {
      requireAuth(db, ['LE_TAN']);
      const appt = db.appointments.find(a => a.id === Number(match[1]));
      if (!appt) err(404, 'KHONG_TIM_THAY', 'Không tìm thấy lịch hẹn.');
      if (!['CHO_XAC_NHAN', 'DA_XAC_NHAN'].includes(appt.trangThai)) {
        err(409, 'SAI_TRANG_THAI', 'Lịch này không còn hủy được.');
      }
      appt.trangThai = 'DA_HUY';
      appt.lyDoHuy = ((body || {}).lyDo || '').trim() || 'Không ghi lý do';
      appt.phienBan = (appt.phienBan || 0) + 1;
      saveDb(db);
      return enrichAppointment(db, appt);
    }

    if (method === 'GET' && path === '/api/le-tan/can-goi') {
      requireAuth(db, ['LE_TAN']);
      const st = params.get('trangThai') || '';
      const validStates = st ? [st] : ['CAN_GOI', 'CHUA_LIEN_LAC_DUOC'];
      return db.callItems
        .filter(c => validStates.includes(c.trangThai))
        .map(c => {
          const appt = db.appointments.find(a => a.id === c.lichHenId);
          return {
            id: c.id, baoBanId: c.baoBanId, phutBaoTruoc: c.phutBaoTruoc,
            trangThai: c.trangThai, ghiChu: c.ghiChu || '', lichHen: enrichAppointment(db, appt)
          };
        });
    }

    match = path.match(/^\/api\/le-tan\/can-goi\/(\d+)$/);
    if (method === 'POST' && match) {
      requireAuth(db, ['LE_TAN']);
      const item = db.callItems.find(c => c.id === Number(match[1]));
      if (!item) err(404, 'KHONG_TIM_THAY', 'Không tìm thấy việc cần gọi.');
      const { ketQua, ghiChu = '', huyLich = false } = body || {};
      if (!['DA_LIEN_HE', 'CHUA_LIEN_LAC_DUOC'].includes(ketQua)) {
        err(400, 'DU_LIEU_KHONG_HOP_LE', 'Kết quả gọi chỉ là DA_LIEN_HE hoặc CHUA_LIEN_LAC_DUOC.');
      }
      item.trangThai = ketQua;
      item.ghiChu = ghiChu.trim();
      const appt = db.appointments.find(a => a.id === item.lichHenId);
      if (huyLich && appt && ['CHO_XAC_NHAN', 'DA_XAC_NHAN'].includes(appt.trangThai)) {
        appt.trangThai = 'DA_HUY';
        appt.lyDoHuy = 'Bác sĩ bận đột xuất, lễ tân đã liên hệ';
        appt.phienBan = (appt.phienBan || 0) + 1;
      }
      saveDb(db);
      return {
        id: item.id, baoBanId: item.baoBanId, phutBaoTruoc: item.phutBaoTruoc,
        trangThai: item.trangThai, ghiChu: item.ghiChu, lichHen: enrichAppointment(db, appt)
      };
    }

    // F11–F13, F17: Bác sĩ
    if (method === 'GET' && path === '/api/bac-si/ca-lam') {
      const u = requireAuth(db, ['BAC_SI']);
      const ngay = params.get('ngay') || '';
      const todayStr = formatDate(new Date());
      const maxStr = formatDate(addDays(new Date(), 14));
      return db.shifts
        .filter(s => s.bacSiId === u.id)
        .filter(s => (ngay ? s.ngay === ngay : s.ngay >= todayStr && s.ngay <= maxStr))
        .sort((a, b) => `${a.ngay} ${a.gioBatDau}`.localeCompare(`${b.ngay} ${b.gioBatDau}`))
        .map(s => enrichShift(db, s));
    }

    if (method === 'GET' && path === '/api/bac-si/lich-kham') {
      const u = requireAuth(db, ['BAC_SI']);
      const caLamId = params.get('caLamId') ? Number(params.get('caLamId')) : null;
      const ngay = params.get('ngay') || formatDate(new Date());
      if (caLamId) {
        const sh = db.shifts.find(s => s.id === caLamId);
        if (!sh) err(404, 'KHONG_TIM_THAY', 'Không tìm thấy ca.');
        if (sh.bacSiId !== u.id) err(403, 'KHONG_CO_QUYEN', 'Bạn không phụ trách ca này.');
      }
      return db.appointments
        .map(a => enrichAppointment(db, a))
        .filter(a => a.bacSiId === u.id && a.trangThai !== 'DA_HUY')
        .filter(a => (caLamId ? a.caLamId === caLamId : a.ngay === ngay))
        .sort((a, b) => a.gioBatDau.localeCompare(b.gioBatDau) || ((a.soThuTu || 999) - (b.soThuTu || 999)));
    }

    match = path.match(/^\/api\/bac-si\/lich-hen\/(\d+)\/bat-dau$/);
    if (method === 'POST' && match) {
      const u = requireAuth(db, ['BAC_SI']);
      const appt = db.appointments.find(a => a.id === Number(match[1]));
      if (!appt) err(404, 'KHONG_TIM_THAY', 'Không tìm thấy lịch hẹn.');
      const rich = enrichAppointment(db, appt);
      if (rich.bacSiId !== u.id) err(403, 'KHONG_CO_QUYEN', 'Bạn không phụ trách lượt khám này.');
      if (appt.trangThai !== 'DA_CHECK_IN') err(409, 'SAI_TRANG_THAI', 'Chỉ mở lượt khám cho bệnh nhân đã check-in.');
      return rich;
    }

    match = path.match(/^\/api\/bac-si\/lich-hen\/(\d+)\/ket-qua$/);
    if (method === 'POST' && match) {
      const u = requireAuth(db, ['BAC_SI']);
      const appt = db.appointments.find(a => a.id === Number(match[1]));
      if (!appt) err(404, 'KHONG_TIM_THAY', 'Không tìm thấy lịch hẹn.');
      const rich = enrichAppointment(db, appt);
      if (rich.bacSiId !== u.id) err(403, 'KHONG_CO_QUYEN', 'Bạn không phụ trách lượt khám này.');
      if (appt.trangThai !== 'DA_CHECK_IN') err(409, 'SAI_TRANG_THAI', 'Chỉ ghi kết quả cho bệnh nhân đã check-in.');
      const { chanDoan = '', ketQua = '', loiDan = '', trieuChung = '', chiDinh = '', ghiChu = '' } = body || {};
      if (!chanDoan.trim()) {
        err(400, 'DU_LIEU_KHONG_HOP_LE', 'Vui lòng nhập chẩn đoán.', { chanDoan: 'Chẩn đoán là bắt buộc.' });
      }
      const kqText = [ketQua.trim(), trieuChung.trim() ? `Triệu chứng: ${trieuChung.trim()}` : ''].filter(Boolean).join('\n');
      const ldText = [loiDan.trim(), chiDinh.trim() ? `Chỉ định: ${chiDinh.trim()}` : '', ghiChu.trim() ? `Ghi chú: ${ghiChu.trim()}` : ''].filter(Boolean).join('\n');
      db.results = db.results.filter(r => r.lichHenId !== appt.id);
      db.results.push({ lichHenId: appt.id, chanDoan: chanDoan.trim(), ketQua: kqText, loiDan: ldText });
      appt.trangThai = 'HOAN_THANH';
      appt.phienBan = (appt.phienBan || 0) + 1;
      saveDb(db);
      return enrichAppointment(db, appt);
    }

    match = path.match(/^\/api\/bac-si\/lich-hen\/(\d+)\/tai-kham$/);
    if (method === 'POST' && match) {
      const u = requireAuth(db, ['BAC_SI']);
      const prev = db.appointments.find(a => a.id === Number(match[1]));
      if (!prev) err(404, 'KHONG_TIM_THAY', 'Không tìm thấy lịch hẹn.');
      const prevRich = enrichAppointment(db, prev);
      if (prevRich.bacSiId !== u.id) err(403, 'KHONG_CO_QUYEN', 'Bạn không phụ trách lượt khám này.');
      if (prev.trangThai !== 'HOAN_THANH') err(409, 'SAI_TRANG_THAI', 'Chỉ hẹn tái khám sau khi đã ghi kết quả lần khám này.');
      const { khungGioId, ghiChu = '' } = body || {};
      const slot = db.slots.find(s => s.id === Number(khungGioId));
      const sh = slot ? db.shifts.find(c => c.id === slot.caLamId) : null;
      if (!sh || sh.bacSiId !== u.id) err(400, 'DU_LIEU_KHONG_HOP_LE', 'Chỉ hẹn tái khám vào ca của chính bác sĩ.');
      return bookSlot(db, {
        benhNhanId: prev.benhNhanId, khungGioId,
        lyDoKham: ghiChu.trim() || 'Tái khám theo hẹn của bác sĩ',
        loai: 'TAI_KHAM', trangThai: 'CHO_XAC_NHAN', taiKhamTuId: prev.id
      });
    }

    if (method === 'POST' && path === '/api/bac-si/bao-ban') {
      const u = requireAuth(db, ['BAC_SI']);
      const { caLamId, lyDo = '' } = body || {};
      const shift = db.shifts.find(s => s.id === Number(caLamId));
      if (!shift) err(404, 'KHONG_TIM_THAY', 'Không tìm thấy ca.');
      if (shift.bacSiId !== u.id) err(403, 'KHONG_CO_QUYEN', 'Bạn chỉ báo bận được ca của chính mình.');
      if (shift.trangThai !== 'DA_PHAN_CONG') err(409, 'SAI_TRANG_THAI', 'Ca này không ở trạng thái đã phân công.');
      if (!lyDo.trim()) err(400, 'DU_LIEU_KHONG_HOP_LE', 'Vui lòng nhập lý do báo bận.', { lyDo: 'Nhập lý do báo bận.' });
      if (db.busyRequests.some(b => b.caLamId === shift.id && b.trangThai === 'CHO_DUYET')) {
        err(409, 'DA_CO_YEU_CAU', 'Ca này đã có yêu cầu báo bận đang chờ duyệt.');
      }
      const req = {
        id: db.nextIds.busy++, bacSiId: u.id, caLamId: shift.id, lyDo: lyDo.trim(),
        thoiDiemBao: formatDateTime(new Date()), trangThai: 'CHO_DUYET', thoiDiemDuyet: null, ghiChuDuyet: ''
      };
      db.busyRequests.push(req);
      saveDb(db);
      return {
        id: req.id, caLam: enrichShift(db, shift), bacSiId: u.id, bacSi: u.hoTen,
        lyDo: req.lyDo, thoiDiemBao: req.thoiDiemBao, trangThai: req.trangThai,
        thoiDiemDuyet: null, ghiChuDuyet: '', lichAnhHuong: []
      };
    }

    if (method === 'GET' && path === '/api/bac-si/bao-ban') {
      const u = requireAuth(db, ['BAC_SI']);
      return db.busyRequests
        .filter(b => b.bacSiId === u.id)
        .map(b => {
          const sh = db.shifts.find(s => s.id === b.caLamId);
          return {
            id: b.id, caLam: sh ? enrichShift(db, sh) : null, bacSiId: u.id, bacSi: u.hoTen,
            lyDo: b.lyDo, thoiDiemBao: b.thoiDiemBao, trangThai: b.trangThai,
            thoiDiemDuyet: b.thoiDiemDuyet, ghiChuDuyet: b.ghiChuDuyet || '', lichAnhHuong: []
          };
        })
        .sort((a, b) => b.id - a.id);
    }

    // F14–F17: Quản trị
    if (method === 'GET' && path === '/api/quan-tri/chuyen-khoa') {
      requireAuth(db, ['QUAN_TRI']);
      return db.specialties.slice().sort((a, b) => a.ten.localeCompare(b.ten));
    }
    if (method === 'POST' && path === '/api/quan-tri/chuyen-khoa') {
      requireAuth(db, ['QUAN_TRI']);
      const { ma = '', ten = '', moTa = '', trieuChung = '', hoatDong = true } = body || {};
      if (!ten.trim()) err(400, 'DU_LIEU_KHONG_HOP_LE', 'Vui lòng nhập tên chuyên khoa.', { ten: 'Tên chuyên khoa không được trống.' });
      const code = ma.trim() ? ma.trim().toUpperCase() : autoCodeFromName(ten, new Set(db.specialties.map(s => s.ma)));
      if (db.specialties.some(s => s.ma === code || s.ten.toLowerCase() === ten.trim().toLowerCase())) {
        err(409, 'MA_DA_TON_TAI', 'Mã hoặc tên chuyên khoa đã tồn tại.');
      }
      const sp = { id: db.nextIds.specialty++, ma: code, ten: ten.trim(), moTa: moTa.trim(), trieuChung: trieuChung.trim(), hoatDong: hoatDong !== false };
      db.specialties.push(sp);
      saveDb(db);
      return sp;
    }
    match = path.match(/^\/api\/quan-tri\/chuyen-khoa\/(\d+)$/);
    if (method === 'PUT' && match) {
      requireAuth(db, ['QUAN_TRI']);
      const sp = db.specialties.find(s => s.id === Number(match[1]));
      if (!sp) err(404, 'KHONG_TIM_THAY', 'Không tìm thấy chuyên khoa.');
      const { ma, ten = '', moTa = '', trieuChung = '', hoatDong } = body || {};
      if (!ten.trim()) err(400, 'DU_LIEU_KHONG_HOP_LE', 'Vui lòng nhập tên chuyên khoa.');
      if (ma && ma.trim().toUpperCase() !== sp.ma && db.specialties.some(s => s.ma === ma.trim().toUpperCase())) {
        err(409, 'MA_DA_TON_TAI', 'Mã chuyên khoa đã tồn tại.');
      }
      if (ma && ma.trim()) sp.ma = ma.trim().toUpperCase();
      sp.ten = ten.trim();
      sp.moTa = moTa.trim();
      sp.trieuChung = trieuChung.trim();
      if (hoatDong !== undefined && hoatDong !== null) sp.hoatDong = Boolean(hoatDong);
      saveDb(db);
      return sp;
    }

    if (method === 'GET' && path === '/api/quan-tri/phong') {
      requireAuth(db, ['QUAN_TRI']);
      return db.rooms.slice().sort((a, b) => a.ma.localeCompare(b.ma));
    }
    if (method === 'POST' && path === '/api/quan-tri/phong') {
      requireAuth(db, ['QUAN_TRI']);
      const { ma = '', ten = '', ghiChu = '', hoatDong = true } = body || {};
      if (!ma.trim() || !ten.trim()) err(400, 'DU_LIEU_KHONG_HOP_LE', 'Vui lòng nhập mã và tên phòng.');
      const code = ma.trim().toUpperCase();
      if (db.rooms.some(r => r.ma === code)) err(409, 'MA_DA_TON_TAI', 'Mã phòng đã tồn tại.');
      const rm = { id: db.nextIds.room++, ma: code, ten: ten.trim(), ghiChu: ghiChu.trim(), hoatDong: hoatDong !== false };
      db.rooms.push(rm);
      saveDb(db);
      return rm;
    }
    match = path.match(/^\/api\/quan-tri\/phong\/(\d+)$/);
    if (method === 'PUT' && match) {
      requireAuth(db, ['QUAN_TRI']);
      const rm = db.rooms.find(r => r.id === Number(match[1]));
      if (!rm) err(404, 'KHONG_TIM_THAY', 'Không tìm thấy phòng.');
      const { ma = '', ten = '', ghiChu = '', hoatDong } = body || {};
      const code = ma.trim().toUpperCase();
      if (!code || !ten.trim()) err(400, 'DU_LIEU_KHONG_HOP_LE', 'Vui lòng nhập mã và tên phòng.');
      if (db.rooms.some(r => r.ma === code && r.id !== rm.id)) err(409, 'MA_DA_TON_TAI', 'Mã phòng đã tồn tại.');
      rm.ma = code;
      rm.ten = ten.trim();
      rm.ghiChu = ghiChu.trim();
      if (hoatDong !== undefined && hoatDong !== null) rm.hoatDong = Boolean(hoatDong);
      saveDb(db);
      return rm;
    }

    if (method === 'GET' && path === '/api/quan-tri/bac-si') {
      requireAuth(db, ['QUAN_TRI']);
      return db.accounts.filter(a => a.vaiTro === 'BAC_SI').map(a => {
        const ck = db.specialties.find(s => s.id === a.chuyenKhoaId);
        return {
          id: a.id, ma: a.ma || '', hoTen: a.hoTen, hocVi: a.hocVi || '',
          chuyenKhoaId: a.chuyenKhoaId, chuyenKhoa: ck ? ck.ten : '', gioiThieu: a.gioiThieu || '',
          email: a.email, soDienThoai: a.soDienThoai || '', kichHoat: a.kichHoat
        };
      });
    }
    if (method === 'POST' && path === '/api/quan-tri/bac-si') {
      requireAuth(db, ['QUAN_TRI']);
      const { email = '', matKhau = '', hoTen = '', soDienThoai = '', ma = '', chuyenKhoaId, hocVi = '', gioiThieu = '' } = body || {};
      if (!email.trim() || matKhau.length < 6 || !hoTen.trim() || !ma.trim() || !chuyenKhoaId) {
        err(400, 'DU_LIEU_KHONG_HOP_LE', 'Vui lòng nhập đủ thông tin bác sĩ.');
      }
      const code = ma.trim().toUpperCase();
      if (db.accounts.some(a => a.ma === code)) err(409, 'MA_DA_TON_TAI', 'Mã bác sĩ đã tồn tại.');
      if (db.accounts.some(a => a.email.toLowerCase() === email.trim().toLowerCase())) err(409, 'EMAIL_DA_TON_TAI', 'Email đã tồn tại.');
      const acc = {
        id: db.nextIds.account++, email: email.trim().toLowerCase(), matKhau, hoTen: hoTen.trim(),
        soDienThoai: soDienThoai.trim(), vaiTro: 'BAC_SI', kichHoat: true,
        ma: code, chuyenKhoaId: Number(chuyenKhoaId), hocVi: hocVi.trim(), gioiThieu: gioiThieu.trim(), ngayTao: formatDateTime(new Date())
      };
      db.accounts.push(acc);
      saveDb(db);
      const ck = db.specialties.find(s => s.id === acc.chuyenKhoaId);
      return {
        id: acc.id, ma: acc.ma, hoTen: acc.hoTen, hocVi: acc.hocVi,
        chuyenKhoaId: acc.chuyenKhoaId, chuyenKhoa: ck ? ck.ten : '', gioiThieu: acc.gioiThieu,
        email: acc.email, soDienThoai: acc.soDienThoai, kichHoat: acc.kichHoat
      };
    }

    if (method === 'GET' && path === '/api/quan-tri/tai-khoan') {
      requireAuth(db, ['QUAN_TRI']);
      const vaiTro = params.get('vaiTro') || '';
      return db.accounts.filter(a => !vaiTro || a.vaiTro === vaiTro).map(a => ({
        id: a.id, email: a.email, hoTen: a.hoTen, soDienThoai: a.soDienThoai || '',
        vaiTro: a.vaiTro, kichHoat: a.kichHoat, ngayTao: a.ngayTao || ''
      }));
    }
    if (method === 'POST' && path === '/api/quan-tri/tai-khoan') {
      requireAuth(db, ['QUAN_TRI']);
      const { email = '', matKhau = '', hoTen = '', soDienThoai = '', vaiTro = '' } = body || {};
      if (!['LE_TAN', 'QUAN_TRI'].includes(vaiTro)) {
        err(400, 'DU_LIEU_KHONG_HOP_LE', 'Quản trị chỉ tạo tài khoản LE_TAN hoặc QUAN_TRI tại đây.');
      }
      if (!email.trim() || matKhau.length < 6 || !hoTen.trim()) {
        err(400, 'DU_LIEU_KHONG_HOP_LE', 'Vui lòng nhập đủ thông tin tài khoản.');
      }
      if (db.accounts.some(a => a.email.toLowerCase() === email.trim().toLowerCase())) {
        err(409, 'EMAIL_DA_TON_TAI', 'Email này đã được đăng ký.');
      }
      const acc = {
        id: db.nextIds.account++, email: email.trim().toLowerCase(), matKhau, hoTen: hoTen.trim(),
        soDienThoai: soDienThoai.trim(), vaiTro, kichHoat: true, ngayTao: formatDateTime(new Date())
      };
      db.accounts.push(acc);
      saveDb(db);
      return { id: acc.id, email: acc.email, hoTen: acc.hoTen, soDienThoai: acc.soDienThoai, vaiTro: acc.vaiTro, kichHoat: acc.kichHoat, ngayTao: acc.ngayTao };
    }
    match = path.match(/^\/api\/quan-tri\/tai-khoan\/(\d+)\/kich-hoat$/);
    if (method === 'PUT' && match) {
      const u = requireAuth(db, ['QUAN_TRI']);
      const id = Number(match[1]);
      const kichHoat = Boolean((body || {}).kichHoat);
      if (id === u.id && !kichHoat) err(400, 'DU_LIEU_KHONG_HOP_LE', 'Không thể tự khoá tài khoản của chính mình.');
      const acc = db.accounts.find(a => a.id === id);
      if (!acc) err(404, 'KHONG_TIM_THAY', 'Không tìm thấy tài khoản.');
      acc.kichHoat = kichHoat;
      saveDb(db);
      return { id: acc.id, email: acc.email, hoTen: acc.hoTen, soDienThoai: acc.soDienThoai, vaiTro: acc.vaiTro, kichHoat: acc.kichHoat };
    }

    function validateWeeklyShiftRequest(req) {
      const { tuNgay = '', denNgay = '', cacThu = [], gioBatDau = '', gioKetThuc = '', soCa = 1 } = req || {};
      if (!tuNgay || !denNgay || !cacThu.length || !gioBatDau || !gioKetThuc) {
        err(400, 'DU_LIEU_KHONG_HOP_LE', 'Vui lòng nhập đầy đủ thông tin tạo ca.');
      }
      const startM = timeToMin(gioBatDau);
      const endM = timeToMin(gioKetThuc);
      if (endM <= startM) err(400, 'DU_LIEU_KHONG_HOP_LE', 'Giờ kết thúc phải sau giờ bắt đầu.');
      if (startM % 30 !== 0) err(400, 'DU_LIEU_KHONG_HOP_LE', 'Giờ bắt đầu phải ở phút 00 hoặc 30.');
      if ((endM - startM) % 30 !== 0) err(400, 'DU_LIEU_KHONG_HOP_LE', 'Độ dài ca phải là bội số của 30 phút.');
      if (denNgay < tuNgay) err(400, 'DU_LIEU_KHONG_HOP_LE', 'Ngày kết thúc phải sau hoặc bằng ngày bắt đầu.');
      const daysDiff = (new Date(`${denNgay}T00:00:00`) - new Date(`${tuNgay}T00:00:00`)) / 86400000;
      if (daysDiff > 6) err(400, 'DU_LIEU_KHONG_HOP_LE', 'Mỗi lần chỉ tạo ca cho tối đa 7 ngày (một tuần).');
      if (tuNgay < formatDate(new Date())) err(400, 'DU_LIEU_KHONG_HOP_LE', 'Không tạo ca cho ngày đã qua.');
      const dates = [];
      for (let d = new Date(`${tuNgay}T00:00:00`); formatDate(d) <= denNgay; d = addDays(d, 1)) {
        const thu = ((d.getDay() + 6) % 7) + 1;
        if (cacThu.map(Number).includes(thu)) dates.push(formatDate(d));
      }
      if (!dates.length) err(400, 'DU_LIEU_KHONG_HOP_LE', 'Trong khoảng ngày đã chọn không có thứ nào được chọn.');
      return { dates, gioBatDau, gioKetThuc, soCa: Number(soCa) || 1 };
    }

    if (method === 'POST' && path === '/api/quan-tri/ca-lam/xem-truoc') {
      requireAuth(db, ['QUAN_TRI']);
      const { dates, gioBatDau, gioKetThuc, soCa } = validateWeeklyShiftRequest(body);
      const frames = [];
      for (let cur = timeToMin(gioBatDau); cur + 30 <= timeToMin(gioKetThuc); cur += 30) frames.push(minToTime(cur));
      const out = [];
      for (const ngay of dates) {
        for (let i = 0; i < soCa; i++) {
          out.push({ ngay, gioBatDau, gioKetThuc, soKhung: frames.length, cacKhung: frames });
        }
      }
      return out;
    }

    if (method === 'POST' && path === '/api/quan-tri/ca-lam') {
      requireAuth(db, ['QUAN_TRI']);
      const { dates, gioBatDau, gioKetThuc, soCa } = validateWeeklyShiftRequest(body);
      const created = [];
      const slotIdRef = { val: db.nextIds.slot };
      for (const ngay of dates) {
        for (let i = 0; i < soCa; i++) {
          const sh = { id: db.nextIds.shift++, ngay, gioBatDau, gioKetThuc, bacSiId: null, phongId: null, trangThai: 'CHUA_PHAN_CONG' };
          const sls = generateSlotsForShift(sh.id, gioBatDau, gioKetThuc, slotIdRef);
          db.shifts.push(sh);
          db.slots.push(...sls);
          created.push(enrichShift(db, sh));
        }
      }
      db.nextIds.slot = slotIdRef.val;
      saveDb(db);
      return created;
    }

    if (method === 'GET' && path === '/api/quan-tri/ca-lam') {
      requireAuth(db, ['QUAN_TRI']);
      const tuNgay = params.get('tuNgay') || formatDate(new Date());
      const denNgay = params.get('denNgay') || formatDate(addDays(new Date(`${tuNgay}T00:00:00`), 6));
      const trangThai = params.get('trangThai') || '';
      return db.shifts
        .filter(s => s.ngay >= tuNgay && s.ngay <= denNgay)
        .filter(s => !trangThai || s.trangThai === trangThai)
        .sort((a, b) => `${a.ngay} ${a.gioBatDau}`.localeCompare(`${b.ngay} ${b.gioBatDau}`))
        .map(s => enrichShift(db, s));
    }

    match = path.match(/^\/api\/quan-tri\/ca-lam\/(\d+)\/khung-gio$/);
    if (method === 'GET' && match) {
      requireAuth(db, ['QUAN_TRI']);
      const sh = db.shifts.find(s => s.id === Number(match[1]));
      if (!sh) err(404, 'KHONG_TIM_THAY', 'Không tìm thấy ca làm việc.');
      const occupied = activeSlotIds(db);
      const phong = sh.phongId ? roomLabel(db, sh.phongId) : '';
      return db.slots
        .filter(sl => sl.caLamId === sh.id)
        .sort((a, b) => a.gioBatDau.localeCompare(b.gioBatDau))
        .map(sl => ({
          id: sl.id, caLamId: sh.id, gioBatDau: sl.gioBatDau, gioKetThuc: sl.gioKetThuc,
          phong, trangThai: occupied.has(sl.id) ? 'DA_DAT' : 'TRONG'
        }));
    }

    match = path.match(/^\/api\/quan-tri\/ca-lam\/(\d+)\/phan-cong$/);
    if (method === 'PUT' && match) {
      requireAuth(db, ['QUAN_TRI']);
      const sh = db.shifts.find(s => s.id === Number(match[1]));
      if (!sh) err(404, 'KHONG_TIM_THAY', 'Không tìm thấy ca làm việc.');
      if (sh.trangThai === 'NGUNG_NHAN') err(409, 'SAI_TRANG_THAI', 'Ca đã ngừng nhận do bác sĩ báo bận.');
      if (sh.ngay < formatDate(new Date())) err(409, 'SAI_TRANG_THAI', 'Không phân công ca đã qua.');
      const { bacSiId, phongId } = body || {};
      const doc = db.accounts.find(a => a.id === Number(bacSiId) && a.vaiTro === 'BAC_SI');
      const room = db.rooms.find(r => r.id === Number(phongId));
      if (!doc || !room) err(404, 'KHONG_TIM_THAY', 'Không tìm thấy bác sĩ hoặc phòng.');
      const sStart = timeToMin(sh.gioBatDau);
      const sEnd = timeToMin(sh.gioKetThuc);
      const overlapDoc = db.shifts.some(o => o.id !== sh.id && o.ngay === sh.ngay && o.bacSiId === doc.id && sStart < timeToMin(o.gioKetThuc) && timeToMin(o.gioBatDau) < sEnd);
      if (overlapDoc) err(409, 'TRUNG_BAC_SI', `Bác sĩ ${doc.hoTen} đã có ca khác chồng giờ trong ngày này.`);
      const overlapRoom = db.shifts.some(o => o.id !== sh.id && o.ngay === sh.ngay && o.phongId === room.id && sStart < timeToMin(o.gioKetThuc) && timeToMin(o.gioBatDau) < sEnd);
      if (overlapRoom) err(409, 'TRUNG_PHONG', `Phòng ${room.ma} đã có ca khác chồng giờ trong ngày này.`);
      sh.bacSiId = doc.id;
      sh.phongId = room.id;
      sh.trangThai = 'DA_PHAN_CONG';
      saveDb(db);
      return enrichShift(db, sh);
    }

    match = path.match(/^\/api\/quan-tri\/ca-lam\/(\d+)$/);
    if (method === 'DELETE' && match) {
      requireAuth(db, ['QUAN_TRI']);
      const id = Number(match[1]);
      const idx = db.shifts.findIndex(s => s.id === id);
      if (idx === -1) err(404, 'KHONG_TIM_THAY', 'Không tìm thấy ca.');
      const slotIds = db.slots.filter(sl => sl.caLamId === id).map(sl => sl.id);
      if (db.appointments.some(a => slotIds.includes(a.khungGioId)) || db.busyRequests.some(b => b.caLamId === id)) {
        err(409, 'CA_DA_CO_LICH', 'Ca đã có lịch hẹn hoặc báo bận, không xoá được.');
      }
      db.shifts.splice(idx, 1);
      db.slots = db.slots.filter(sl => sl.caLamId !== id);
      saveDb(db);
      return null;
    }

    if (method === 'GET' && path === '/api/quan-tri/bao-ban') {
      requireAuth(db, ['QUAN_TRI']);
      const trangThai = params.get('trangThai') || '';
      return db.busyRequests
        .filter(b => !trangThai || b.trangThai === trangThai)
        .map(b => {
          const sh = db.shifts.find(s => s.id === b.caLamId);
          const doc = db.accounts.find(a => a.id === b.bacSiId);
          const slotIds = db.slots.filter(sl => sl.caLamId === b.caLamId).map(sl => sl.id);
          const affected = b.trangThai === 'CHO_DUYET'
            ? db.appointments.filter(a => slotIds.includes(a.khungGioId) && ['CHO_XAC_NHAN', 'DA_XAC_NHAN'].includes(a.trangThai)).map(a => enrichAppointment(db, a))
            : [];
          return {
            id: b.id, caLam: sh ? enrichShift(db, sh) : null, bacSiId: b.bacSiId, bacSi: doc ? doc.hoTen : '',
            lyDo: b.lyDo, thoiDiemBao: b.thoiDiemBao, trangThai: b.trangThai,
            thoiDiemDuyet: b.thoiDiemDuyet, ghiChuDuyet: b.ghiChuDuyet || '', lichAnhHuong: affected
          };
        })
        .sort((a, b) => b.id - a.id);
    }

    match = path.match(/^\/api\/quan-tri\/bao-ban\/(\d+)\/duyet$/);
    if (method === 'POST' && match) {
      requireAuth(db, ['QUAN_TRI']);
      const req = db.busyRequests.find(b => b.id === Number(match[1]));
      if (!req) err(404, 'KHONG_TIM_THAY', 'Không tìm thấy yêu cầu báo bận.');
      if (req.trangThai !== 'CHO_DUYET') err(409, 'DA_XU_LY', 'Yêu cầu này đã được xử lý trước đó.');
      const { dongY, ghiChu = '' } = body || {};
      req.thoiDiemDuyet = formatDateTime(new Date());
      req.ghiChuDuyet = ghiChu.trim();
      if (!dongY) {
        req.trangThai = 'TU_CHOI';
        saveDb(db);
        return { trangThai: req.trangThai, soLichHuy: 0, soLichCanGoi: 0 };
      }
      req.trangThai = 'DA_DUYET';
      const sh = db.shifts.find(s => s.id === req.caLamId);
      if (sh) sh.trangThai = 'NGUNG_NHAN';
      const slotIds = db.slots.filter(sl => sl.caLamId === req.caLamId).map(sl => sl.id);
      const affected = db.appointments.filter(a => slotIds.includes(a.khungGioId) && ['CHO_XAC_NHAN', 'DA_XAC_NHAN'].includes(a.trangThai));
      let soLichHuy = 0;
      let soLichCanGoi = 0;
      const reportedAt = new Date(req.thoiDiemBao).getTime();
      for (const a of affected) {
        const sl = db.slots.find(x => x.id === a.khungGioId);
        const apptAt = new Date(`${sh.ngay}T${sl.gioBatDau}:00`).getTime();
        const mins = Math.floor((apptAt - reportedAt) / 60000);
        if (mins >= 1440) {
          a.trangThai = 'DA_HUY';
          a.lyDoHuy = 'Bác sĩ bận đột xuất (báo trước từ 24 giờ)';
          a.phienBan = (a.phienBan || 0) + 1;
          soLichHuy++;
        } else {
          db.callItems.push({ id: db.nextIds.call++, baoBanId: req.id, lichHenId: a.id, phutBaoTruoc: mins, trangThai: 'CAN_GOI', ghiChu: '' });
          soLichCanGoi++;
        }
      }
      saveDb(db);
      return { trangThai: req.trangThai, soLichHuy, soLichCanGoi };
    }

    // F19: Đánh giá
    if (method === 'POST' && path === '/api/danh-gia') {
      const u = requireAuth(db, ['BENH_NHAN']);
      const p = db.patients.find(x => x.taiKhoanId === u.id);
      const { lichHenId, soSao, nhanXet = '' } = body || {};
      const appt = db.appointments.find(a => a.id === Number(lichHenId));
      if (!appt) err(404, 'KHONG_TIM_THAY', 'Không tìm thấy lịch hẹn.');
      if (!p || appt.benhNhanId !== p.id) err(403, 'KHONG_CO_QUYEN', 'Bạn chỉ có thể đánh giá lượt khám của chính mình.');
      if (appt.trangThai !== 'HOAN_THANH') err(409, 'SAI_TRANG_THAI', 'Bạn chỉ có thể đánh giá lượt khám đã hoàn thành.');
      if (db.reviews.some(r => r.lichHenId === appt.id)) err(409, 'DA_DANH_GIA', 'Bạn đã đánh giá lượt khám này rồi.');
      const stars = Number(soSao);
      if (!(stars >= 1 && stars <= 5)) err(400, 'DU_LIEU_KHONG_HOP_LE', 'Vui lòng chọn số sao từ 1 đến 5.');
      const rev = { id: db.nextIds.review++, lichHenId: appt.id, soSao: stars, nhanXet: nhanXet.trim(), ngay: formatDate(new Date()) };
      db.reviews.push(rev);
      saveDb(db);
      return rev;
    }

    err(404, 'KHONG_TIM_THAY', `Mock API chưa hỗ trợ: ${method} ${path}`);
  }

  global.MockApi = { handle, resetDb, formatDate, addDays };
})(window);
