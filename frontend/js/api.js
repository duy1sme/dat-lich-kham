/**
 * Lớp gọi API dùng chung cho toàn bộ Frontend (theo docs/api.md).
 * Hỗ trợ 3 chế độ qua localStorage('dlk_api_mode'):
 *  - 'auto' (mặc định): thử gọi API thật, nếu Backend chưa có endpoint (404 / lỗi mạng / Spring Security ngày 1) thì tự chuyển sang MockApi.
 *  - 'real': chỉ gọi API thật, hiển thị lỗi thật rõ ràng.
 *  - 'mock': chỉ dùng MockApi (dữ liệu giả lưu trong localStorage).
 */
(function (global) {
  const MODE_KEY = 'dlk_api_mode';
  let resolvedSource = null; // 'real' | 'mock'

  class ApiError extends Error {
    constructor(status, maLoi, thongBao, truongLoi) {
      super(thongBao || 'Có lỗi xảy ra.');
      this.status = status;
      this.maLoi = maLoi || 'LOI_HE_THONG';
      this.thongBao = thongBao || 'Có lỗi xảy ra.';
      this.truongLoi = truongLoi || null;
    }
  }

  function getMode() {
    const m = localStorage.getItem(MODE_KEY);
    return ['auto', 'real', 'mock'].includes(m) ? m : 'auto';
  }

  function setMode(mode) {
    if (['auto', 'real', 'mock'].includes(mode)) {
      localStorage.setItem(MODE_KEY, mode);
      resolvedSource = null;
    }
  }

  function getResolvedSource() {
    const m = getMode();
    if (m === 'mock') return 'mock';
    if (m === 'real') return 'real';
    if (global.location.protocol === 'file:') return 'mock';
    return resolvedSource || 'auto';
  }

  function buildQuery(params) {
    if (!params) return '';
    const qs = new URLSearchParams();
    Object.entries(params).forEach(([k, v]) => {
      if (v !== undefined && v !== null && String(v).trim() !== '') {
        qs.set(k, String(v).trim());
      }
    });
    const str = qs.toString();
    return str ? `?${str}` : '';
  }

  async function callMock(method, path, body) {
    try {
      resolvedSource = 'mock';
      return await global.MockApi.handle(method, path, body);
    } catch (e) {
      throw new ApiError(e.status || 400, e.maLoi, e.thongBao, e.truongLoi);
    }
  }

  async function request(method, path, body) {
    const mode = getMode();
    if (mode === 'mock' || (mode === 'auto' && global.location.protocol === 'file:')) {
      return callMock(method, path, body);
    }
    if (mode === 'auto' && resolvedSource === 'mock') {
      return callMock(method, path, body);
    }

    const opts = {
      method,
      credentials: 'same-origin',
      headers: {}
    };
    if (body !== undefined && body !== null) {
      opts.headers['Content-Type'] = 'application/json';
      opts.body = JSON.stringify(body);
    }

    let res;
    try {
      res = await fetch(path, opts);
    } catch (networkErr) {
      if (mode === 'auto') {
        return callMock(method, path, body);
      }
      throw new ApiError(0, 'MAT_KET_NOI', 'Không kết nối được tới máy chủ Backend.');
    }

    const contentType = res.headers.get('content-type') || '';
    let data = null;
    if (res.status !== 204) {
      if (contentType.includes('application/json')) {
        try { data = await res.json(); } catch (_) {}
      } else {
        try {
          const text = await res.text();
          if (text && text.trim().startsWith('{')) data = JSON.parse(text);
        } catch (_) {}
      }
    }

    // Nếu backend mới ở khung ngày 1 (trả 404 hoặc 401/403 mặc định không có maLoi)
    const isRealApiError = data && typeof data === 'object' && 'maLoi' in data;
    const isStubSecurityOrMissing =
      !res.ok &&
      !isRealApiError &&
      (res.status === 404 || res.status === 401 || res.status === 403 || res.status === 405);

    if (mode === 'auto' && isStubSecurityOrMissing) {
      return callMock(method, path, body);
    }

    if (!res.ok) {
      if (isRealApiError) {
        resolvedSource = 'real';
        throw new ApiError(res.status, data.maLoi, data.thongBao, data.truongLoi);
      }
      const fallbackMsg =
        res.status === 401 ? 'Bạn chưa đăng nhập hoặc phiên đã hết hạn.' :
        res.status === 403 ? 'Bạn không có quyền thực hiện thao tác này.' :
        res.status === 404 ? 'Không tìm thấy dữ liệu yêu cầu.' :
        `Lỗi máy chủ (${res.status}).`;
      throw new ApiError(res.status, 'LOI_API', fallbackMsg);
    }

    if (path !== '/api/health') {
      resolvedSource = 'real';
    }
    return data;
  }

  const Api = {
    ApiError,
    getMode,
    setMode,
    getResolvedSource,
    request,

    public: {
      health: () => request('GET', '/api/health'),
      specialties: () => request('GET', '/api/chuyen-khoa'),
      doctors: (filters) => request('GET', `/api/bac-si${buildQuery(filters)}`),
      doctor: (id) => request('GET', `/api/bac-si/${id}`),
      slots: (doctorId, ngay) => request('GET', `/api/bac-si/${doctorId}/khung-gio${buildQuery({ ngay })}`),
      doctorReviews: (doctorId) => request('GET', `/api/bac-si/${doctorId}/danh-gia`)
    },

    auth: {
      register: (payload) => request('POST', '/api/auth/dang-ky', payload),
      login: (payload) => request('POST', '/api/auth/dang-nhap', payload),
      logout: () => request('POST', '/api/auth/dang-xuat'),
      me: () => request('GET', '/api/auth/toi'),
      forgotPassword: (payload) => request('POST', '/api/auth/quen-mat-khau', payload),
      resetPassword: (payload) => request('POST', '/api/auth/dat-lai-mat-khau', payload)
    },

    patient: {
      getProfile: () => request('GET', '/api/benh-nhan/ho-so'),
      updateProfile: (payload) => request('PUT', '/api/benh-nhan/ho-so', payload),
      createAppointment: (payload) => request('POST', '/api/lich-hen', payload),
      rescheduleAppointment: (id, khungGioMoiId) => request('PUT', `/api/lich-hen/${id}/doi`, { khungGioMoiId }),
      cancelAppointment: (id, lyDo) => request('POST', `/api/lich-hen/${id}/huy`, { lyDo }),
      myAppointments: (trangThai) => request('GET', `/api/lich-hen/cua-toi${buildQuery({ trangThai })}`),
      getAppointment: (id) => request('GET', `/api/lich-hen/${id}`)
    },

    staff: {
      searchPatients: (tuKhoa) => request('GET', `/api/le-tan/benh-nhan${buildQuery({ tuKhoa })}`),
      createPatient: (payload) => request('POST', '/api/le-tan/benh-nhan', payload),
      appointments: (filters) => request('GET', `/api/le-tan/lich-hen${buildQuery(filters)}`),
      bookForPatient: (payload) => request('POST', '/api/le-tan/lich-hen', payload),
      rescheduleForPatient: (id, khungGioMoiId) => request('PUT', `/api/le-tan/lich-hen/${id}/doi`, { khungGioMoiId }),
      confirm: (id, phienBan) => request('POST', `/api/le-tan/lich-hen/${id}/xac-nhan`,
        phienBan !== undefined && phienBan !== null ? { phienBan } : undefined),
      checkIn: (id) => request('POST', `/api/le-tan/lich-hen/${id}/check-in`),
      createWalkIn: (payload) => request('POST', '/api/le-tan/khach-khong-hen', payload),
      queue: (filters) => request('GET', `/api/le-tan/hang-cho${buildQuery(filters)}`),
      cancel: (id, lyDo) => request('POST', `/api/le-tan/lich-hen/${id}/huy`, { lyDo }),
      callList: (trangThai) => request('GET', `/api/le-tan/can-goi${buildQuery({ trangThai })}`),
      saveCallResult: (id, payload) => request('POST', `/api/le-tan/can-goi/${id}`, payload)
    },

    doctor: {
      schedule: (params) => request('GET', `/api/bac-si/lich-kham${buildQuery(typeof params === 'string' ? { ngay: params } : params)}`),
      shifts: (ngay) => request('GET', `/api/bac-si/ca-lam${buildQuery({ ngay })}`),
      busyRequests: () => request('GET', '/api/bac-si/bao-ban'),
      startVisit: (id) => request('POST', `/api/bac-si/lich-hen/${id}/bat-dau`),
      saveResult: (id, payload) => request('POST', `/api/bac-si/lich-hen/${id}/ket-qua`, payload),
      followUp: (id, payload) => request('POST', `/api/bac-si/lich-hen/${id}/tai-kham`, payload),
      reportBusy: (caLamId, lyDo) => request('POST', '/api/bac-si/bao-ban', { caLamId, lyDo })
    },

    admin: {
      specialties: () => request('GET', '/api/quan-tri/chuyen-khoa'),
      createSpecialty: (payload) => request('POST', '/api/quan-tri/chuyen-khoa', payload),
      updateSpecialty: (id, payload) => request('PUT', `/api/quan-tri/chuyen-khoa/${id}`, payload),
      rooms: () => request('GET', '/api/quan-tri/phong'),
      createRoom: (payload) => request('POST', '/api/quan-tri/phong', payload),
      updateRoom: (id, payload) => request('PUT', `/api/quan-tri/phong/${id}`, payload),
      doctors: () => request('GET', '/api/quan-tri/bac-si'),
      createDoctor: (payload) => request('POST', '/api/quan-tri/bac-si', payload),
      updateDoctor: (id, payload) => request('PUT', `/api/quan-tri/bac-si/${id}`, payload),
      accounts: (vaiTro) => request('GET', `/api/quan-tri/tai-khoan${buildQuery({ vaiTro })}`),
      createAccount: (payload) => request('POST', '/api/quan-tri/tai-khoan', payload),
      updateAccount: (id, payload) => request('PUT', `/api/quan-tri/tai-khoan/${id}`, payload),
      toggleAccount: (id, kichHoat) => request('PUT', `/api/quan-tri/tai-khoan/${id}/kich-hoat`, { kichHoat }),
      previewShifts: (payload) => request('POST', '/api/quan-tri/ca-lam/xem-truoc', payload),
      shifts: (filters) => request('GET', `/api/quan-tri/ca-lam${buildQuery(filters)}`),
      createShift: (payload) => request('POST', '/api/quan-tri/ca-lam', payload),
      shiftSlots: (id) => request('GET', `/api/quan-tri/ca-lam/${id}/khung-gio`),
      assignShift: (id, payload) => request('PUT', `/api/quan-tri/ca-lam/${id}/phan-cong`, payload),
      deleteShift: (id) => request('DELETE', `/api/quan-tri/ca-lam/${id}`),
      busyRequests: (trangThai) => request('GET', `/api/quan-tri/bao-ban${buildQuery({ trangThai })}`),
      approveBusyRequest: (id, payload) => request('POST', `/api/quan-tri/bao-ban/${id}/duyet`, payload)
    },

    review: {
      submit: (payload) => request('POST', '/api/danh-gia', payload)
    }
  };

  global.Api = Api;
})(window);
