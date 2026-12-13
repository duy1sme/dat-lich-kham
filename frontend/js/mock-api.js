/**
 * Mock API đầy đủ cho toàn bộ F01–F19 theo docs/api.md.
 * Lưu trạng thái vào localStorage để dùng độc lập khi Backend chưa hoàn thiện.
 */
(function (global) {
  const DB_KEY = 'dlk_mock_db_v1';
  const SESSION_KEY = 'dlk_mock_session_v1';

  function pad(n) {
    return String(n).padStart(2, '0');
  }

  function formatDate(d) {
    return `${d.getFullYear()}-${pad(d.getMonth() + 1)}-${pad(d.getDate())}`;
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

  function generateSlotsForShift(caLamId, startStr, endStr, durationMin, startSlotIdRef) {
    const slots = [];
    let cur = timeToMin(startStr);
    const end = timeToMin(endStr);
    while (cur + durationMin <= end) {
      slots.push({
        id: startSlotIdRef.val++,
        caLamId,
        gioBatDau: minToTime(cur),
        gioKetThuc: minToTime(cur + durationMin),
        trangThai: 'TRONG'
      });
      cur += durationMin;
    }
    return slots;
  }

  function createSeedDb() {
    const now = new Date();
    const today = formatDate(now);
    const tomorrow = formatDate(addDays(now, 1));
    const day2 = formatDate(addDays(now, 2));
    const day3 = formatDate(addDays(now, 3));
    const yesterday = formatDate(addDays(now, -1));

    const accounts = [
      { id: 1, email: 'quantri@anbinh.vn', matKhau: '123456', hoTen: 'Lê Thanh Hà', soDienThoai: '0901000001', vaiTro: 'QUAN_TRI', kichHoat: true },
      { id: 2, email: 'bacsi@anbinh.vn', matKhau: '123456', hoTen: 'BS. Phan Minh An', soDienThoai: '0901000002', vaiTro: 'BAC_SI', kichHoat: true, chuyenKhoaId: 1, hocVi: 'ThS.BS', phongKham: 'P.101' },
      { id: 3, email: 'bacsi2@anbinh.vn', matKhau: '123456', hoTen: 'BS. Trần Thị Lan', soDienThoai: '0901000003', vaiTro: 'BAC_SI', kichHoat: true, chuyenKhoaId: 2, hocVi: 'BSCKI', phongKham: 'P.204' },
      { id: 4, email: 'bacsi3@anbinh.vn', matKhau: '123456', hoTen: 'BS. Nguyễn Hoàng Nam', soDienThoai: '0901000004', vaiTro: 'BAC_SI', kichHoat: true, chuyenKhoaId: 3, hocVi: 'TS.BS', phongKham: 'P.302' },
      { id: 5, email: 'letan@anbinh.vn', matKhau: '123456', hoTen: 'Trần Nhật Vy', soDienThoai: '0901000005', vaiTro: 'LE_TAN', kichHoat: true },
      { id: 6, email: 'benhnhan@anbinh.vn', matKhau: '123456', hoTen: 'Lê Bảo An', soDienThoai: '0901234567', vaiTro: 'BENH_NHAN', kichHoat: true, ngaySinh: '1999-05-20', gioiTinh: 'NU', diaChi: '12 Giải Phóng, Hà Nội', soBhyt: 'DN4010123456789', tienSuBenh: 'Không dị ứng thuốc' },
      { id: 7, email: 'hamy@gmail.com', matKhau: '123456', hoTen: 'Nguyễn Hà My', soDienThoai: '0912345678', vaiTro: 'BENH_NHAN', kichHoat: true, ngaySinh: '1995-08-12', gioiTinh: 'NU', diaChi: 'Cầu Giấy, Hà Nội', soBhyt: '', tienSuBenh: '' },
      { id: 8, email: 'minhduc@gmail.com', matKhau: '123456', hoTen: 'Vũ Minh Đức', soDienThoai: '0987654321', vaiTro: 'BENH_NHAN', kichHoat: true, ngaySinh: '1988-02-03', gioiTinh: 'NAM', diaChi: 'Đống Đa, Hà Nội', soBhyt: '', tienSuBenh: 'Viêm xoang mạn' }
    ];

    const specialties = [
      { id: 1, ten: 'Nội tổng quát', moTa: 'Khám tổng quát, tim mạch, tiêu hóa, hô hấp' },
      { id: 2, ten: 'Da liễu', moTa: 'Khám và điều trị các bệnh lý về da' },
      { id: 3, ten: 'Tai Mũi Họng', moTa: 'Nội soi tai mũi họng, điều trị viêm xoang' },
      { id: 4, ten: 'Nhi khoa', moTa: 'Khám và tư vấn dinh dưỡng cho trẻ em' }
    ];

    const shifts = [
      { id: 1, bacSiId: 2, ngay: yesterday, gioBatDau: '08:00', gioKetThuc: '10:00', thoiLuongPhut: 30, trangThai: 'MO' },
      { id: 2, bacSiId: 2, ngay: today, gioBatDau: '08:00', gioKetThuc: '11:30', thoiLuongPhut: 30, trangThai: 'MO' },
      { id: 3, bacSiId: 2, ngay: today, gioBatDau: '13:30', gioKetThuc: '17:00', thoiLuongPhut: 30, trangThai: 'MO' },
      { id: 4, bacSiId: 3, ngay: today, gioBatDau: '08:00', gioKetThuc: '11:00', thoiLuongPhut: 30, trangThai: 'MO' },
      { id: 5, bacSiId: 2, ngay: tomorrow, gioBatDau: '08:00', gioKetThuc: '11:30', thoiLuongPhut: 30, trangThai: 'MO' },
      { id: 6, bacSiId: 3, ngay: tomorrow, gioBatDau: '13:30', gioKetThuc: '16:30', thoiLuongPhut: 30, trangThai: 'MO' },
      { id: 7, bacSiId: 4, ngay: day2, gioBatDau: '08:00', gioKetThuc: '11:00', thoiLuongPhut: 30, trangThai: 'MO' },
      { id: 8, bacSiId: 2, ngay: day3, gioBatDau: '08:00', gioKetThuc: '11:00', thoiLuongPhut: 30, trangThai: 'MO' }
    ];

    const slotIdRef = { val: 1 };
    const slots = [];
    for (const s of shifts) {
      slots.push(...generateSlotsForShift(s.id, s.gioBatDau, s.gioKetThuc, s.thoiLuongPhut, slotIdRef));
    }

    // Tìm một số slot cụ thể để gắn lịch hẹn mẫu
    const findSlot = (caLamId, gioBatDau) => slots.find(x => x.caLamId === caLamId && x.gioBatDau === gioBatDau);

    const sPast = findSlot(1, '09:00');
    const sToday1 = findSlot(2, '08:00');
    const sToday2 = findSlot(2, '08:30');
    const sToday3 = findSlot(2, '09:00');
    const sToday4 = findSlot(2, '09:30');
    const sTomorrow1 = findSlot(5, '09:00');
    const sDoc2Today = findSlot(4, '09:00');

    [sPast, sToday1, sToday2, sToday3, sToday4, sTomorrow1, sDoc2Today].forEach(sl => {
      if (sl) sl.trangThai = 'DA_DAT';
    });

    const appointments = [
      {
        id: 101,
        maLich: `LH${yesterday.replace(/-/g, '')}-0001`,
        benhNhanId: 6,
        khungGioId: sPast.id,
        lyDoKham: 'Khám sức khỏe định kỳ và đo huyết áp',
        trangThai: 'HOAN_THANH',
        soThuTu: 1,
        lyDoHuy: null,
        doiTuId: null,
        ngayTao: `${yesterday}T07:30:00`
      },
      {
        id: 102,
        maLich: `LH${today.replace(/-/g, '')}-0001`,
        benhNhanId: 7,
        khungGioId: sToday1.id,
        lyDoKham: 'Ho khan nhẹ 3 ngày',
        trangThai: 'HOAN_THANH',
        soThuTu: 1,
        lyDoHuy: null,
        doiTuId: null,
        ngayTao: `${yesterday}T14:00:00`
      },
      {
        id: 103,
        maLich: `LH${today.replace(/-/g, '')}-0002`,
        benhNhanId: 8,
        khungGioId: sToday2.id,
        lyDoKham: 'Đau đầu, chóng mặt buổi sáng',
        trangThai: 'DA_CHECK_IN',
        soThuTu: 2,
        lyDoHuy: null,
        doiTuId: null,
        ngayTao: `${yesterday}T15:10:00`
      },
      {
        id: 104,
        maLich: `LH${today.replace(/-/g, '')}-0003`,
        benhNhanId: 6,
        khungGioId: sToday3.id,
        lyDoKham: 'Đau mỏi vai gáy, kiểm tra định kỳ',
        trangThai: 'DA_XAC_NHAN',
        soThuTu: null,
        lyDoHuy: null,
        doiTuId: null,
        ngayTao: `${yesterday}T16:20:00`
      },
      {
        id: 105,
        maLich: `LH${today.replace(/-/g, '')}-0004`,
        benhNhanId: 7,
        khungGioId: sToday4.id,
        lyDoKham: 'Tư vấn xét nghiệm máu',
        trangThai: 'CHO_XAC_NHAN',
        soThuTu: null,
        lyDoHuy: null,
        doiTuId: null,
        ngayTao: `${today}T00:15:00`
      },
      {
        id: 106,
        maLich: `LH${tomorrow.replace(/-/g, '')}-0001`,
        benhNhanId: 6,
        khungGioId: sTomorrow1.id,
        lyDoKham: 'Tái khám theo dõi huyết áp',
        trangThai: 'CHO_XAC_NHAN',
        soThuTu: null,
        lyDoHuy: null,
        doiTuId: null,
        ngayTao: `${today}T00:30:00`
      },
      {
        id: 107,
        maLich: `LH${today.replace(/-/g, '')}-0005`,
        benhNhanId: 8,
        khungGioId: sDoc2Today.id,
        lyDoKham: 'Dị ứng da vùng cổ',
        trangThai: 'DA_XAC_NHAN',
        soThuTu: null,
        lyDoHuy: null,
        doiTuId: null,
        ngayTao: `${yesterday}T18:00:00`
      }
    ];

    const results = [
      {
        lichHenId: 101,
        trieuChung: 'Huyết áp 120/80 mmHg, nhịp tim đều',
        chanDoan: 'Sức khỏe ổn định',
        chiDinh: 'Duy trì chế độ ăn nhạt, tập thể dục 30 phút/ngày',
        ghiChu: 'Hẹn kiểm tra lại sau 3 tháng'
      },
      {
        lichHenId: 102,
        trieuChung: 'Họng đỏ nhẹ, không sốt',
        chanDoan: 'Viêm họng cấp nhẹ',
        chiDinh: 'Súc miệng nước muối sinh lý, uống đủ nước ấm',
        ghiChu: 'Tái khám nếu sốt trên 38.5°C'
      }
    ];

    const reviews = [
      { id: 1, lichHenId: 102, soSao: 5, nhanXet: 'Bác sĩ Phan Minh An khám kỹ, tư vấn rất dễ hiểu.', ngay: today }
    ];

    const busyRequests = [
      {
        id: 1,
        bacSiId: 3,
        caLamId: 4,
        lyDo: 'Tham gia hội chẩn chuyên khoa đột xuất',
        trangThai: 'CHO_XU_LY',
        xuLyBoi: null,
        ngayTao: `${today}T06:00:00`
      }
    ];

    return {
      nextIds: { account: 9, specialty: 5, shift: 9, slot: slotIdRef.val, appointment: 108, review: 2, busy: 2 },
      accounts,
      specialties,
      shifts,
      slots,
      appointments,
      results,
      reviews,
      busyRequests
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
    if (!uid) err(401, 'CHUA_DANG_NHAP', 'Vui lòng đăng nhập để tiếp tục.');
    const user = db.accounts.find(a => a.id === uid);
    if (!user || !user.kichHoat) err(401, 'CHUA_DANG_NHAP', 'Phiên đăng nhập không còn hợp lệ.');
    if (roles && !roles.includes(user.vaiTro)) {
      err(403, 'KHONG_CO_QUYEN', 'Bạn không có quyền thực hiện chức năng này.');
    }
    return user;
  }

  function enrichAppointment(db, appt) {
    const slot = db.slots.find(s => s.id === appt.khungGioId);
    const shift = slot ? db.shifts.find(c => c.id === slot.caLamId) : null;
    const doc = shift ? db.accounts.find(a => a.id === shift.bacSiId) : null;
    const ck = doc ? db.specialties.find(c => c.id === doc.chuyenKhoaId) : null;
    const patient = db.accounts.find(a => a.id === appt.benhNhanId);
    const result = db.results.find(r => r.lichHenId === appt.id) || null;
    const review = db.reviews.find(r => r.lichHenId === appt.id) || null;

    return {
      id: appt.id,
      maLich: appt.maLich,
      trangThai: appt.trangThai,
      ngay: shift ? shift.ngay : '',
      gioBatDau: slot ? slot.gioBatDau : '',
      gioKetThuc: slot ? slot.gioKetThuc : '',
      bacSiId: doc ? doc.id : null,
      bacSi: doc ? doc.hoTen : '',
      chuyenKhoa: ck ? ck.ten : '',
      phongKham: doc ? doc.phongKham : '',
      lyDoKham: appt.lyDoKham || '',
      lyDoHuy: appt.lyDoHuy || '',
      soThuTu: appt.soThuTu,
      doiTuId: appt.doiTuId,
      hoTen: patient ? patient.hoTen : '',
      soDienThoai: patient ? patient.soDienThoai : '',
      daDanhGia: Boolean(review),
      danhGia: review,
      ketQua: result
    };
  }

  function hoursUntilAppointment(shift, slot) {
    const dt = new Date(`${shift.ngay}T${slot.gioBatDau}:00`);
    return (dt.getTime() - Date.now()) / (1000 * 60 * 60);
  }

  function nextMaLich(db, ngay) {
    const prefix = `LH${ngay.replace(/-/g, '')}-`;
    const count = db.appointments.filter(a => a.maLich.startsWith(prefix)).length + 1;
    return `${prefix}${String(count).padStart(4, '0')}`;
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

  async function handle(method, pathWithQuery, body) {
    // Giả lập độ trễ mạng nhẹ
    await new Promise(r => setTimeout(r, 60));

    const [path, queryStr] = pathWithQuery.split('?');
    const params = new URLSearchParams(queryStr || '');
    const db = loadDb();

    // Health
    if (method === 'GET' && path === '/api/health') {
      return { app: 'OK (Mock)', database: 'LocalStorage' };
    }

    // F01: Auth
    if (method === 'POST' && path === '/api/auth/dang-ky') {
      const { email = '', matKhau = '', hoTen = '', soDienThoai = '' } = body || {};
      const truongLoi = {};
      if (!/^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(email.trim())) truongLoi.email = 'Email không hợp lệ.';
      if (matKhau.length < 6) truongLoi.matKhau = 'Mật khẩu phải có ít nhất 6 ký tự.';
      if (!hoTen.trim()) truongLoi.hoTen = 'Vui lòng nhập họ tên.';
      if (soDienThoai && !/^0\d{9,10}$/.test(soDienThoai.trim())) truongLoi.soDienThoai = 'Số điện thoại phải gồm 10–11 chữ số, bắt đầu bằng 0.';
      if (Object.keys(truongLoi).length) err(400, 'DU_LIEU_KHONG_HOP_LE', 'Dữ liệu đăng ký chưa hợp lệ.', truongLoi);

      if (db.accounts.some(a => a.email.toLowerCase() === email.trim().toLowerCase())) {
        err(409, 'EMAIL_DA_TON_TAI', 'Email này đã được đăng ký.');
      }

      const acc = {
        id: db.nextIds.account++,
        email: email.trim().toLowerCase(),
        matKhau,
        hoTen: hoTen.trim(),
        soDienThoai: soDienThoai.trim(),
        vaiTro: 'BENH_NHAN',
        kichHoat: true,
        ngaySinh: '',
        gioiTinh: 'KHAC',
        diaChi: '',
        soBhyt: '',
        tienSuBenh: ''
      };
      db.accounts.push(acc);
      saveDb(db);
      return { id: acc.id, email: acc.email, hoTen: acc.hoTen, vaiTro: acc.vaiTro };
    }

    if (method === 'POST' && path === '/api/auth/dang-nhap') {
      const { email = '', matKhau = '' } = body || {};
      const acc = db.accounts.find(a => a.email.toLowerCase() === email.trim().toLowerCase() && a.matKhau === matKhau);
      if (!acc) err(401, 'SAI_TAI_KHOAN', 'Thông tin đăng nhập chưa đúng. Vui lòng thử lại.');
      if (!acc.kichHoat) err(403, 'KHONG_CO_QUYEN', 'Tài khoản đã bị khóa. Vui lòng liên hệ quản trị viên.');
      setSessionUserId(acc.id);
      return { id: acc.id, hoTen: acc.hoTen, vaiTro: acc.vaiTro };
    }

    if (method === 'POST' && path === '/api/auth/dang-xuat') {
      setSessionUserId(null);
      return null;
    }

    if (method === 'GET' && path === '/api/auth/toi') {
      const u = requireAuth(db);
      return { id: u.id, hoTen: u.hoTen, vaiTro: u.vaiTro };
    }

    // F02: Hồ sơ bệnh nhân
    if (method === 'GET' && path === '/api/benh-nhan/ho-so') {
      const u = requireAuth(db, ['BENH_NHAN']);
      return {
        hoTen: u.hoTen,
        email: u.email,
        soDienThoai: u.soDienThoai || '',
        ngaySinh: u.ngaySinh || '',
        gioiTinh: u.gioiTinh || 'NAM',
        diaChi: u.diaChi || '',
        soBhyt: u.soBhyt || '',
        tienSuBenh: u.tienSuBenh || ''
      };
    }

    if (method === 'PUT' && path === '/api/benh-nhan/ho-so') {
      const u = requireAuth(db, ['BENH_NHAN']);
      const { hoTen = '', soDienThoai = '', ngaySinh = '', gioiTinh = 'NAM', diaChi = '', soBhyt = '', tienSuBenh = '' } = body || {};
      const truongLoi = {};
      if (!hoTen.trim()) truongLoi.hoTen = 'Họ tên không được để trống.';
      if (soDienThoai && !/^0\d{9,10}$/.test(soDienThoai.trim())) truongLoi.soDienThoai = 'Vui lòng kiểm tra số điện thoại.';
      if (Object.keys(truongLoi).length) err(400, 'DU_LIEU_KHONG_HOP_LE', 'Dữ liệu hồ sơ chưa hợp lệ.', truongLoi);

      u.hoTen = hoTen.trim();
      u.soDienThoai = soDienThoai.trim();
      u.ngaySinh = ngaySinh;
      u.gioiTinh = gioiTinh;
      u.diaChi = diaChi.trim();
      u.soBhyt = soBhyt.trim();
      u.tienSuBenh = tienSuBenh.trim();
      saveDb(db);
      return {
        hoTen: u.hoTen,
        email: u.email,
        soDienThoai: u.soDienThoai,
        ngaySinh: u.ngaySinh,
        gioiTinh: u.gioiTinh,
        diaChi: u.diaChi,
        soBhyt: u.soBhyt,
        tienSuBenh: u.tienSuBenh
      };
    }

    // F03: Tra cứu công khai
    if (method === 'GET' && path === '/api/chuyen-khoa') {
      return db.specialties.slice();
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
          const stats = computeDoctorStats(db, a.id);
          return {
            id: a.id,
            hoTen: a.hoTen,
            hocVi: a.hocVi || '',
            chuyenKhoaId: a.chuyenKhoaId,
            chuyenKhoa: ck ? ck.ten : '',
            phongKham: a.phongKham || '',
            diemDanhGia: stats.diemTrungBinh,
            soDanhGia: stats.soDanhGia
          };
        });
    }

    let match = path.match(/^\/api\/bac-si\/(\d+)\/khung-gio$/);
    if (method === 'GET' && match) {
      const bacSiId = Number(match[1]);
      const ngay = params.get('ngay');
      if (!ngay) err(400, 'DU_LIEU_KHONG_HOP_LE', 'Thiếu ngày khám.');
      const shiftIds = db.shifts
        .filter(s => s.bacSiId === bacSiId && s.ngay === ngay && s.trangThai === 'MO')
        .map(s => s.id);
      return db.slots
        .filter(sl => shiftIds.includes(sl.caLamId))
        .sort((a, b) => a.gioBatDau.localeCompare(b.gioBatDau))
        .map(sl => ({
          id: sl.id,
          gioBatDau: sl.gioBatDau,
          gioKetThuc: sl.gioKetThuc,
          trangThai: sl.trangThai
        }));
    }

    match = path.match(/^\/api\/bac-si\/(\d+)\/danh-gia$/);
    if (method === 'GET' && match) {
      const bacSiId = Number(match[1]);
      const stats = computeDoctorStats(db, bacSiId);
      return {
        diemTrungBinh: stats.diemTrungBinh,
        soDanhGia: stats.soDanhGia,
        danhSach: stats.docReviews
          .slice()
          .reverse()
          .map(r => ({ soSao: r.soSao, nhanXet: r.nhanXet, ngay: r.ngay }))
      };
    }

    // F04–F06: Lịch hẹn bệnh nhân
    if (method === 'POST' && path === '/api/lich-hen') {
      const u = requireAuth(db, ['BENH_NHAN']);
      const { khungGioId, lyDoKham = '' } = body || {};
      const slot = db.slots.find(s => s.id === Number(khungGioId));
      if (!slot) err(404, 'KHONG_TIM_THAY', 'Không tìm thấy khung giờ đã chọn.');
      const shift = db.shifts.find(c => c.id === slot.caLamId);
      if (!shift || shift.trangThai !== 'MO' || slot.trangThai === 'KHOA') {
        err(409, 'KHUNG_GIO_KHONG_KHA_DUNG', 'Khung giờ này hiện không khả dụng.');
      }
      if (slot.trangThai === 'DA_DAT') {
        err(409, 'KHUNG_GIO_DA_DAT', 'Khung giờ này vừa có người đặt, vui lòng chọn giờ khác.');
      }
      if (hoursUntilAppointment(shift, slot) < 0) {
        err(409, 'KHUNG_GIO_KHONG_KHA_DUNG', 'Giờ khám đã qua, vui lòng chọn khung giờ khác.');
      }

      slot.trangThai = 'DA_DAT';
      const appt = {
        id: db.nextIds.appointment++,
        maLich: nextMaLich(db, shift.ngay),
        benhNhanId: u.id,
        khungGioId: slot.id,
        lyDoKham: lyDoKham.trim(),
        trangThai: 'CHO_XAC_NHAN',
        soThuTu: null,
        lyDoHuy: null,
        doiTuId: null,
        ngayTao: new Date().toISOString().slice(0, 19)
      };
      db.appointments.push(appt);
      saveDb(db);
      return enrichAppointment(db, appt);
    }

    match = path.match(/^\/api\/lich-hen\/(\d+)\/doi$/);
    if (method === 'PUT' && match) {
      const u = requireAuth(db, ['BENH_NHAN']);
      const id = Number(match[1]);
      const appt = db.appointments.find(a => a.id === id);
      if (!appt) err(404, 'KHONG_TIM_THAY', 'Không tìm thấy lịch hẹn.');
      if (appt.benhNhanId !== u.id) err(403, 'KHONG_CO_QUYEN', 'Bạn không có quyền đổi lịch hẹn này.');
      if (!['CHO_XAC_NHAN', 'DA_XAC_NHAN'].includes(appt.trangThai)) {
        err(409, 'SAI_TRANG_THAI', 'Chỉ được đổi lịch khi đang chờ xác nhận hoặc đã xác nhận.');
      }

      const oldSlot = db.slots.find(s => s.id === appt.khungGioId);
      const oldShift = db.shifts.find(c => c.id === oldSlot.caLamId);
      if (hoursUntilAppointment(oldShift, oldSlot) < 2) {
        err(409, 'QUA_HAN_HUY', 'Chỉ được đổi hoặc hủy trước giờ khám ít nhất 2 giờ.');
      }

      const newSlot = db.slots.find(s => s.id === Number((body || {}).khungGioMoiId));
      if (!newSlot) err(404, 'KHONG_TIM_THAY', 'Không tìm thấy khung giờ mới.');
      const newShift = db.shifts.find(c => c.id === newSlot.caLamId);
      if (!newShift || newShift.trangThai !== 'MO' || newSlot.trangThai === 'KHOA') {
        err(409, 'KHUNG_GIO_KHONG_KHA_DUNG', 'Khung giờ mới không khả dụng.');
      }
      if (newSlot.trangThai === 'DA_DAT') {
        err(409, 'KHUNG_GIO_DA_DAT', 'Khung giờ mới đã có người đặt.');
      }

      oldSlot.trangThai = 'TRONG';
      appt.trangThai = 'DA_HUY';
      appt.lyDoHuy = 'Đổi sang khung giờ mới';

      newSlot.trangThai = 'DA_DAT';
      const newAppt = {
        id: db.nextIds.appointment++,
        maLich: nextMaLich(db, newShift.ngay),
        benhNhanId: u.id,
        khungGioId: newSlot.id,
        lyDoKham: appt.lyDoKham,
        trangThai: 'CHO_XAC_NHAN',
        soThuTu: null,
        lyDoHuy: null,
        doiTuId: appt.id,
        ngayTao: new Date().toISOString().slice(0, 19)
      };
      db.appointments.push(newAppt);
      saveDb(db);
      return enrichAppointment(db, newAppt);
    }

    match = path.match(/^\/api\/lich-hen\/(\d+)\/huy$/);
    if (method === 'POST' && match) {
      const u = requireAuth(db, ['BENH_NHAN']);
      const id = Number(match[1]);
      const appt = db.appointments.find(a => a.id === id);
      if (!appt) err(404, 'KHONG_TIM_THAY', 'Không tìm thấy lịch hẹn.');
      if (appt.benhNhanId !== u.id) err(403, 'KHONG_CO_QUYEN', 'Bạn không có quyền hủy lịch hẹn này.');
      if (!['CHO_XAC_NHAN', 'DA_XAC_NHAN'].includes(appt.trangThai)) {
        err(409, 'SAI_TRANG_THAI', 'Lịch hẹn hiện tại không thể hủy.');
      }
      const slot = db.slots.find(s => s.id === appt.khungGioId);
      const shift = db.shifts.find(c => c.id === slot.caLamId);
      if (hoursUntilAppointment(shift, slot) < 2) {
        err(409, 'QUA_HAN_HUY', 'Chỉ được hủy trước giờ khám ít nhất 2 giờ.');
      }
      appt.trangThai = 'DA_HUY';
      appt.lyDoHuy = ((body || {}).lyDo || '').trim() || 'Bệnh nhân hủy lịch';
      if (slot.trangThai === 'DA_DAT') slot.trangThai = 'TRONG';
      saveDb(db);
      return { id: appt.id, trangThai: appt.trangThai };
    }

    if (method === 'GET' && path === '/api/lich-hen/cua-toi') {
      const u = requireAuth(db, ['BENH_NHAN']);
      const statusFilter = params.get('trangThai') || '';
      return db.appointments
        .filter(a => a.benhNhanId === u.id)
        .filter(a => !statusFilter || a.trangThai === statusFilter)
        .map(a => enrichAppointment(db, a))
        .sort((a, b) => b.id - a.id);
    }

    match = path.match(/^\/api\/lich-hen\/(\d+)$/);
    if (method === 'GET' && match) {
      const u = requireAuth(db);
      const id = Number(match[1]);
      const appt = db.appointments.find(a => a.id === id);
      if (!appt) err(404, 'KHONG_TIM_THAY', 'Không tìm thấy lịch hẹn.');
      const rich = enrichAppointment(db, appt);
      const allowed =
        u.vaiTro === 'LE_TAN' ||
        (u.vaiTro === 'BENH_NHAN' && appt.benhNhanId === u.id) ||
        (u.vaiTro === 'BAC_SI' && rich.bacSiId === u.id);
      if (!allowed) err(403, 'KHONG_CO_QUYEN', 'Bạn không có quyền xem lịch hẹn này.');
      return rich;
    }

    // F08–F10, F18: Lễ tân
    if (method === 'GET' && path === '/api/le-tan/lich-hen') {
      requireAuth(db, ['LE_TAN']);
      const ngay = params.get('ngay') || '';
      const trangThai = params.get('trangThai') || '';
      const bacSiId = params.get('bacSiId') ? Number(params.get('bacSiId')) : null;
      return db.appointments
        .map(a => enrichAppointment(db, a))
        .filter(a => (!ngay || a.ngay === ngay))
        .filter(a => (!trangThai || a.trangThai === trangThai))
        .filter(a => (!bacSiId || a.bacSiId === bacSiId))
        .sort((a, b) => `${a.ngay} ${a.gioBatDau}`.localeCompare(`${b.ngay} ${b.gioBatDau}`));
    }

    match = path.match(/^\/api\/le-tan\/lich-hen\/(\d+)\/xac-nhan$/);
    if (method === 'POST' && match) {
      requireAuth(db, ['LE_TAN']);
      const appt = db.appointments.find(a => a.id === Number(match[1]));
      if (!appt) err(404, 'KHONG_TIM_THAY', 'Không tìm thấy lịch hẹn.');
      if (appt.trangThai !== 'CHO_XAC_NHAN') {
        err(409, 'SAI_TRANG_THAI', 'Chỉ có thể xác nhận lịch đang ở trạng thái Chờ xác nhận.');
      }
      appt.trangThai = 'DA_XAC_NHAN';
      saveDb(db);
      return { id: appt.id, trangThai: appt.trangThai };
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
      const sameDocDay = db.appointments
        .map(a => enrichAppointment(db, a))
        .filter(a => a.bacSiId === rich.bacSiId && a.ngay === rich.ngay && a.soThuTu != null);
      const maxNum = sameDocDay.reduce((m, x) => Math.max(m, x.soThuTu), 0);
      appt.trangThai = 'DA_CHECK_IN';
      appt.soThuTu = maxNum + 1;
      saveDb(db);
      return { id: appt.id, trangThai: appt.trangThai, soThuTu: appt.soThuTu };
    }

    if (method === 'GET' && path === '/api/le-tan/hang-cho') {
      requireAuth(db, ['LE_TAN']);
      const ngay = params.get('ngay') || '';
      const bacSiId = params.get('bacSiId') ? Number(params.get('bacSiId')) : null;
      return db.appointments
        .map(a => enrichAppointment(db, a))
        .filter(a => a.soThuTu != null)
        .filter(a => (!ngay || a.ngay === ngay))
        .filter(a => (!bacSiId || a.bacSiId === bacSiId))
        .sort((a, b) => a.soThuTu - b.soThuTu);
    }

    match = path.match(/^\/api\/le-tan\/lich-hen\/(\d+)\/vang-mat$/);
    if (method === 'POST' && match) {
      requireAuth(db, ['LE_TAN']);
      const appt = db.appointments.find(a => a.id === Number(match[1]));
      if (!appt) err(404, 'KHONG_TIM_THAY', 'Không tìm thấy lịch hẹn.');
      if (!['CHO_XAC_NHAN', 'DA_XAC_NHAN', 'DA_CHECK_IN'].includes(appt.trangThai)) {
        err(409, 'SAI_TRANG_THAI', 'Không thể đánh dấu vắng mặt cho trạng thái hiện tại.');
      }
      appt.trangThai = 'VANG_MAT';
      const slot = db.slots.find(s => s.id === appt.khungGioId);
      if (slot && slot.trangThai === 'DA_DAT') slot.trangThai = 'TRONG';
      saveDb(db);
      return { id: appt.id, trangThai: appt.trangThai };
    }

    match = path.match(/^\/api\/le-tan\/lich-hen\/(\d+)\/huy$/);
    if (method === 'POST' && match) {
      requireAuth(db, ['LE_TAN']);
      const appt = db.appointments.find(a => a.id === Number(match[1]));
      if (!appt) err(404, 'KHONG_TIM_THAY', 'Không tìm thấy lịch hẹn.');
      if (['HOAN_THANH', 'DA_HUY'].includes(appt.trangThai)) {
        err(409, 'SAI_TRANG_THAI', 'Không thể hủy lịch hẹn này.');
      }
      appt.trangThai = 'DA_HUY';
      appt.lyDoHuy = ((body || {}).lyDo || '').trim() || 'Lễ tân hủy theo yêu cầu';
      const slot = db.slots.find(s => s.id === appt.khungGioId);
      if (slot && slot.trangThai === 'DA_DAT') slot.trangThai = 'TRONG';
      saveDb(db);
      return { id: appt.id, trangThai: appt.trangThai };
    }

    if (method === 'GET' && path === '/api/le-tan/bao-ban') {
      requireAuth(db, ['LE_TAN']);
      const status = params.get('trangThai') || '';
      return db.busyRequests
        .filter(b => !status || b.trangThai === status)
        .map(b => {
          const doc = db.accounts.find(a => a.id === b.bacSiId);
          const shift = db.shifts.find(s => s.id === b.caLamId);
          const shiftSlotIds = db.slots.filter(sl => sl.caLamId === b.caLamId).map(sl => sl.id);
          const affected = db.appointments.filter(
            a => shiftSlotIds.includes(a.khungGioId) && !['DA_HUY', 'VANG_MAT', 'HOAN_THANH'].includes(a.trangThai)
          ).length;
          return {
            id: b.id,
            bacSi: doc ? doc.hoTen : '',
            caLamId: b.caLamId,
            ngay: shift ? shift.ngay : '',
            gioBatDau: shift ? shift.gioBatDau : '',
            gioKetThuc: shift ? shift.gioKetThuc : '',
            lyDo: b.lyDo,
            trangThai: b.trangThai,
            soLichBiAnhHuong: affected
          };
        })
        .sort((a, b) => b.id - a.id);
    }

    match = path.match(/^\/api\/le-tan\/bao-ban\/(\d+)\/xu-ly$/);
    if (method === 'POST' && match) {
      const u = requireAuth(db, ['LE_TAN']);
      const req = db.busyRequests.find(b => b.id === Number(match[1]));
      if (!req) err(404, 'KHONG_TIM_THAY', 'Không tìm thấy yêu cầu báo bận.');
      if (req.trangThai !== 'CHO_XU_LY') err(409, 'SAI_TRANG_THAI', 'Yêu cầu báo bận này đã được xử lý.');
      const dongY = Boolean((body || {}).dongY);
      req.xuLyBoi = u.id;
      let cancelledCount = 0;
      if (dongY) {
        req.trangThai = 'DA_XU_LY';
        const shift = db.shifts.find(s => s.id === req.caLamId);
        if (shift) shift.trangThai = 'BAC_SI_BAN';
        const shiftSlots = db.slots.filter(sl => sl.caLamId === req.caLamId);
        const shiftSlotIds = shiftSlots.map(sl => sl.id);
        shiftSlots.forEach(sl => { sl.trangThai = 'KHOA'; });
        db.appointments.forEach(a => {
          if (shiftSlotIds.includes(a.khungGioId) && !['DA_HUY', 'VANG_MAT', 'HOAN_THANH'].includes(a.trangThai)) {
            a.trangThai = 'DA_HUY';
            a.lyDoHuy = `Bác sĩ báo bận: ${req.lyDo}`;
            cancelledCount++;
          }
        });
      } else {
        req.trangThai = 'TU_CHOI';
      }
      saveDb(db);
      return { id: req.id, trangThai: req.trangThai, soLichDaHuy: cancelledCount };
    }

    // F11–F13, F17: Bác sĩ
    if (method === 'GET' && path === '/api/bac-si/lich-kham') {
      const u = requireAuth(db, ['BAC_SI']);
      const ngay = params.get('ngay') || '';
      return db.appointments
        .map(a => enrichAppointment(db, a))
        .filter(a => a.bacSiId === u.id)
        .filter(a => (!ngay || a.ngay === ngay))
        .sort((a, b) => {
          if (a.soThuTu != null && b.soThuTu != null) return a.soThuTu - b.soThuTu;
          if (a.soThuTu != null) return -1;
          if (b.soThuTu != null) return 1;
          return a.gioBatDau.localeCompare(b.gioBatDau);
        });
    }

    if (method === 'GET' && path === '/api/bac-si/ca-lam') {
      const u = requireAuth(db, ['BAC_SI']);
      return db.shifts
        .filter(s => s.bacSiId === u.id)
        .sort((a, b) => `${a.ngay} ${a.gioBatDau}`.localeCompare(`${b.ngay} ${b.gioBatDau}`));
    }

    if (method === 'GET' && path === '/api/bac-si/bao-ban') {
      const u = requireAuth(db, ['BAC_SI']);
      return db.busyRequests
        .filter(b => b.bacSiId === u.id)
        .map(b => {
          const shift = db.shifts.find(s => s.id === b.caLamId);
          return {
            id: b.id,
            caLamId: b.caLamId,
            ngay: shift ? shift.ngay : '',
            gioBatDau: shift ? shift.gioBatDau : '',
            gioKetThuc: shift ? shift.gioKetThuc : '',
            lyDo: b.lyDo,
            trangThai: b.trangThai
          };
        })
        .sort((a, b) => b.id - a.id);
    }

    match = path.match(/^\/api\/bac-si\/lich-hen\/(\d+)\/bat-dau$/);
    if (method === 'POST' && match) {
      const u = requireAuth(db, ['BAC_SI']);
      const appt = db.appointments.find(a => a.id === Number(match[1]));
      if (!appt) err(404, 'KHONG_TIM_THAY', 'Không tìm thấy lịch khám.');
      const rich = enrichAppointment(db, appt);
      if (rich.bacSiId !== u.id) err(403, 'KHONG_CO_QUYEN', 'Bạn không phụ trách lượt khám này.');
      if (appt.trangThai !== 'DA_CHECK_IN') err(409, 'SAI_TRANG_THAI', 'Bệnh nhân chưa check-in.');
      appt.trangThai = 'DANG_KHAM';
      saveDb(db);
      return { id: appt.id, trangThai: appt.trangThai };
    }

    match = path.match(/^\/api\/bac-si\/lich-hen\/(\d+)\/ket-qua$/);
    if (method === 'POST' && match) {
      const u = requireAuth(db, ['BAC_SI']);
      const appt = db.appointments.find(a => a.id === Number(match[1]));
      if (!appt) err(404, 'KHONG_TIM_THAY', 'Không tìm thấy lịch khám.');
      const rich = enrichAppointment(db, appt);
      if (rich.bacSiId !== u.id) err(403, 'KHONG_CO_QUYEN', 'Bạn không phụ trách lượt khám này.');
      if (!['DA_CHECK_IN', 'DANG_KHAM'].includes(appt.trangThai)) {
        err(409, 'SAI_TRANG_THAI', 'Chỉ nhập kết quả cho lượt đang khám hoặc đã check-in.');
      }
      const { trieuChung = '', chanDoan = '', chiDinh = '', ghiChu = '' } = body || {};
      if (!chanDoan.trim()) {
        err(400, 'DU_LIEU_KHONG_HOP_LE', 'Vui lòng nhập chẩn đoán.', { chanDoan: 'Chẩn đoán là bắt buộc.' });
      }
      const existing = db.results.find(r => r.lichHenId === appt.id);
      if (existing) {
        existing.trieuChung = trieuChung.trim();
        existing.chanDoan = chanDoan.trim();
        existing.chiDinh = chiDinh.trim();
        existing.ghiChu = ghiChu.trim();
      } else {
        db.results.push({
          lichHenId: appt.id,
          trieuChung: trieuChung.trim(),
          chanDoan: chanDoan.trim(),
          chiDinh: chiDinh.trim(),
          ghiChu: ghiChu.trim()
        });
      }
      appt.trangThai = 'HOAN_THANH';
      saveDb(db);
      return { id: appt.id, trangThai: appt.trangThai };
    }

    if (method === 'POST' && path === '/api/bac-si/bao-ban') {
      const u = requireAuth(db, ['BAC_SI']);
      const { caLamId, lyDo = '' } = body || {};
      const shift = db.shifts.find(s => s.id === Number(caLamId));
      if (!shift) err(404, 'KHONG_TIM_THAY', 'Không tìm thấy ca làm.');
      if (shift.bacSiId !== u.id) err(403, 'KHONG_CO_QUYEN', 'Bạn chỉ được báo bận ca của chính mình.');
      if (!lyDo.trim()) err(400, 'DU_LIEU_KHONG_HOP_LE', 'Vui lòng nhập lý do báo bận.', { lyDo: 'Nhập lý do báo bận.' });

      const req = {
        id: db.nextIds.busy++,
        bacSiId: u.id,
        caLamId: shift.id,
        lyDo: lyDo.trim(),
        trangThai: 'CHO_XU_LY',
        xuLyBoi: null,
        ngayTao: new Date().toISOString().slice(0, 19)
      };
      db.busyRequests.push(req);
      saveDb(db);
      return { id: req.id, trangThai: req.trangThai };
    }

    // F14–F16: Quản trị
    if (method === 'GET' && path === '/api/quan-tri/ca-lam') {
      requireAuth(db, ['QUAN_TRI']);
      const tuNgay = params.get('tuNgay') || '';
      const denNgay = params.get('denNgay') || '';
      const bacSiId = params.get('bacSiId') ? Number(params.get('bacSiId')) : null;
      return db.shifts
        .filter(s => (!tuNgay || s.ngay >= tuNgay))
        .filter(s => (!denNgay || s.ngay <= denNgay))
        .filter(s => (!bacSiId || s.bacSiId === bacSiId))
        .map(s => {
          const doc = db.accounts.find(a => a.id === s.bacSiId);
          const slotCount = db.slots.filter(sl => sl.caLamId === s.id).length;
          return {
            ...s,
            bacSi: doc ? doc.hoTen : '',
            phongKham: doc ? doc.phongKham : '',
            soKhungGio: slotCount
          };
        })
        .sort((a, b) => `${b.ngay} ${b.gioBatDau}`.localeCompare(`${a.ngay} ${a.gioBatDau}`));
    }

    if (method === 'POST' && path === '/api/quan-tri/ca-lam') {
      requireAuth(db, ['QUAN_TRI']);
      const { bacSiId, ngay, gioBatDau, gioKetThuc, thoiLuongPhut = 30 } = body || {};
      const truongLoi = {};
      if (!bacSiId) truongLoi.bacSiId = 'Chọn bác sĩ.';
      if (!ngay) truongLoi.ngay = 'Chọn ngày.';
      if (!gioBatDau) truongLoi.gioBatDau = 'Chọn giờ bắt đầu.';
      if (!gioKetThuc) truongLoi.gioKetThuc = 'Chọn giờ kết thúc.';
      if (Object.keys(truongLoi).length) err(400, 'DU_LIEU_KHONG_HOP_LE', 'Vui lòng điền đủ thông tin ca làm.', truongLoi);

      if (ngay < formatDate(new Date())) {
        err(400, 'DU_LIEU_KHONG_HOP_LE', 'Không thể tạo ca cho ngày đã qua.', { ngay: 'Ngày phải từ hôm nay trở đi.' });
      }
      if (timeToMin(gioKetThuc) <= timeToMin(gioBatDau)) {
        err(400, 'DU_LIEU_KHONG_HOP_LE', 'Giờ kết thúc phải sau giờ bắt đầu.', { gioKetThuc: 'Giờ kết thúc phải sau giờ bắt đầu.' });
      }
      const overlap = db.shifts.some(s =>
        s.bacSiId === Number(bacSiId) &&
        s.ngay === ngay &&
        s.trangThai !== 'BAC_SI_BAN' &&
        timeToMin(gioBatDau) < timeToMin(s.gioKetThuc) &&
        timeToMin(gioKetThuc) > timeToMin(s.gioBatDau)
      );
      if (overlap) {
        err(409, 'TRUNG_CA_LAM', 'Bác sĩ đã có ca làm chồng giờ trong ngày này.');
      }

      const shift = {
        id: db.nextIds.shift++,
        bacSiId: Number(bacSiId),
        ngay,
        gioBatDau,
        gioKetThuc,
        thoiLuongPhut: Number(thoiLuongPhut) || 30,
        trangThai: 'MO'
      };
      const slotIdRef = { val: db.nextIds.slot };
      const newSlots = generateSlotsForShift(shift.id, shift.gioBatDau, shift.gioKetThuc, shift.thoiLuongPhut, slotIdRef);
      db.nextIds.slot = slotIdRef.val;
      db.shifts.push(shift);
      db.slots.push(...newSlots);
      saveDb(db);
      const doc = db.accounts.find(a => a.id === shift.bacSiId);
      return {
        ...shift,
        bacSi: doc ? doc.hoTen : '',
        phongKham: doc ? doc.phongKham : '',
        soKhungGio: newSlots.length
      };
    }

    match = path.match(/^\/api\/quan-tri\/ca-lam\/(\d+)$/);
    if (method === 'DELETE' && match) {
      requireAuth(db, ['QUAN_TRI']);
      const id = Number(match[1]);
      const idx = db.shifts.findIndex(s => s.id === id);
      if (idx === -1) err(404, 'KHONG_TIM_THAY', 'Không tìm thấy ca làm.');
      const slotIds = db.slots.filter(sl => sl.caLamId === id).map(sl => sl.id);
      const hasBooking = db.appointments.some(a => slotIds.includes(a.khungGioId) && a.trangThai !== 'DA_HUY');
      if (hasBooking) err(409, 'CA_CO_LICH', 'Không thể xóa ca đã có bệnh nhân đặt lịch.');
      db.shifts.splice(idx, 1);
      db.slots = db.slots.filter(sl => sl.caLamId !== id);
      saveDb(db);
      return null;
    }

    match = path.match(/^\/api\/quan-tri\/ca-lam\/(\d+)\/khung-gio$/);
    if (method === 'GET' && match) {
      requireAuth(db, ['QUAN_TRI']);
      const id = Number(match[1]);
      return db.slots.filter(sl => sl.caLamId === id).sort((a, b) => a.gioBatDau.localeCompare(b.gioBatDau));
    }

    match = path.match(/^\/api\/quan-tri\/khung-gio\/(\d+)$/);
    if (method === 'PUT' && match) {
      requireAuth(db, ['QUAN_TRI']);
      const slot = db.slots.find(sl => sl.id === Number(match[1]));
      if (!slot) err(404, 'KHONG_TIM_THAY', 'Không tìm thấy khung giờ.');
      const trangThai = (body || {}).trangThai;
      if (slot.trangThai === 'DA_DAT') err(409, 'KHUNG_GIO_DA_DAT', 'Khung giờ đã có người đặt, không thể khóa.');
      if (!['TRONG', 'KHOA'].includes(trangThai)) err(400, 'DU_LIEU_KHONG_HOP_LE', 'Trạng thái khung giờ không hợp lệ.');
      slot.trangThai = trangThai;
      saveDb(db);
      return slot;
    }

    if (method === 'GET' && path === '/api/quan-tri/tai-khoan') {
      requireAuth(db, ['QUAN_TRI']);
      const vaiTro = params.get('vaiTro') || '';
      return db.accounts
        .filter(a => !vaiTro || a.vaiTro === vaiTro)
        .map(a => {
          const ck = db.specialties.find(s => s.id === a.chuyenKhoaId);
          return {
            id: a.id,
            email: a.email,
            hoTen: a.hoTen,
            soDienThoai: a.soDienThoai || '',
            vaiTro: a.vaiTro,
            kichHoat: a.kichHoat,
            chuyenKhoaId: a.chuyenKhoaId || null,
            chuyenKhoa: ck ? ck.ten : '',
            hocVi: a.hocVi || '',
            phongKham: a.phongKham || ''
          };
        });
    }

    if (method === 'POST' && path === '/api/quan-tri/tai-khoan') {
      requireAuth(db, ['QUAN_TRI']);
      const { email = '', matKhau = '', hoTen = '', soDienThoai = '', vaiTro = '', chuyenKhoaId, hocVi = '', phongKham = '' } = body || {};
      const truongLoi = {};
      if (!/^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(email.trim())) truongLoi.email = 'Email không hợp lệ.';
      if (matKhau.length < 6) truongLoi.matKhau = 'Mật khẩu tối thiểu 6 ký tự.';
      if (!hoTen.trim()) truongLoi.hoTen = 'Nhập họ tên.';
      if (!['BENH_NHAN', 'LE_TAN', 'BAC_SI', 'QUAN_TRI'].includes(vaiTro)) truongLoi.vaiTro = 'Chọn vai trò hợp lệ.';
      if (vaiTro === 'BAC_SI' && !chuyenKhoaId) truongLoi.chuyenKhoaId = 'Bác sĩ phải thuộc một chuyên khoa.';
      if (Object.keys(truongLoi).length) err(400, 'DU_LIEU_KHONG_HOP_LE', 'Dữ liệu tạo tài khoản chưa hợp lệ.', truongLoi);
      if (db.accounts.some(a => a.email.toLowerCase() === email.trim().toLowerCase())) {
        err(409, 'EMAIL_DA_TON_TAI', 'Email đã tồn tại trong hệ thống.');
      }

      const acc = {
        id: db.nextIds.account++,
        email: email.trim().toLowerCase(),
        matKhau,
        hoTen: hoTen.trim(),
        soDienThoai: soDienThoai.trim(),
        vaiTro,
        kichHoat: true,
        chuyenKhoaId: vaiTro === 'BAC_SI' ? Number(chuyenKhoaId) : null,
        hocVi: vaiTro === 'BAC_SI' ? hocVi.trim() : '',
        phongKham: vaiTro === 'BAC_SI' ? phongKham.trim() : ''
      };
      db.accounts.push(acc);
      saveDb(db);
      return { id: acc.id, email: acc.email, hoTen: acc.hoTen, vaiTro: acc.vaiTro, kichHoat: acc.kichHoat };
    }

    match = path.match(/^\/api\/quan-tri\/tai-khoan\/(\d+)\/kich-hoat$/);
    if (method === 'PUT' && match) {
      requireAuth(db, ['QUAN_TRI']);
      const acc = db.accounts.find(a => a.id === Number(match[1]));
      if (!acc) err(404, 'KHONG_TIM_THAY', 'Không tìm thấy tài khoản.');
      acc.kichHoat = Boolean((body || {}).kichHoat);
      saveDb(db);
      return { id: acc.id, kichHoat: acc.kichHoat };
    }

    if (method === 'POST' && path === '/api/quan-tri/chuyen-khoa') {
      requireAuth(db, ['QUAN_TRI']);
      const { ten = '', moTa = '' } = body || {};
      if (!ten.trim()) err(400, 'DU_LIEU_KHONG_HOP_LE', 'Nhập tên chuyên khoa.', { ten: 'Tên chuyên khoa không được trống.' });
      if (db.specialties.some(s => s.ten.toLowerCase() === ten.trim().toLowerCase())) {
        err(409, 'CHUYEN_KHOA_DA_TON_TAI', 'Chuyên khoa này đã tồn tại.');
      }
      const sp = { id: db.nextIds.specialty++, ten: ten.trim(), moTa: moTa.trim() };
      db.specialties.push(sp);
      saveDb(db);
      return sp;
    }

    // F19: Đánh giá
    if (method === 'POST' && path === '/api/danh-gia') {
      const u = requireAuth(db, ['BENH_NHAN']);
      const { lichHenId, soSao, nhanXet = '' } = body || {};
      const appt = db.appointments.find(a => a.id === Number(lichHenId));
      if (!appt) err(404, 'KHONG_TIM_THAY', 'Không tìm thấy lịch hẹn.');
      if (appt.benhNhanId !== u.id) err(403, 'KHONG_CO_QUYEN', 'Bạn chỉ có thể đánh giá lượt khám của chính mình.');
      if (appt.trangThai !== 'HOAN_THANH') {
        err(409, 'CHUA_HOAN_THANH', 'Bạn chỉ có thể đánh giá lượt khám đã hoàn thành.');
      }
      if (db.reviews.some(r => r.lichHenId === appt.id)) {
        err(409, 'DA_DANH_GIA', 'Bạn đã đánh giá lượt khám này rồi.');
      }
      const stars = Number(soSao);
      if (!(stars >= 1 && stars <= 5)) {
        err(400, 'DU_LIEU_KHONG_HOP_LE', 'Vui lòng chọn số sao từ 1 đến 5.', { soSao: 'Chọn 1–5 sao.' });
      }
      const rev = {
        id: db.nextIds.review++,
        lichHenId: appt.id,
        soSao: stars,
        nhanXet: nhanXet.trim(),
        ngay: formatDate(new Date())
      };
      db.reviews.push(rev);
      saveDb(db);
      return rev;
    }

    err(404, 'KHONG_TIM_THAY', `Mock API chưa hỗ trợ: ${method} ${path}`);
  }

  global.MockApi = { handle, resetDb, formatDate, addDays };
})(window);
