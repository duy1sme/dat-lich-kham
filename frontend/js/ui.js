/**
 * Tiện ích giao diện, phân quyền menu theo vai trò (F01), thông báo lỗi, modal.
 */
(function (global) {
  const ROLE_LABELS = {
    BENH_NHAN: 'Bệnh nhân',
    LE_TAN: 'Lễ tân',
    BAC_SI: 'Bác sĩ',
    QUAN_TRI: 'Quản trị viên'
  };

  const STATUS_META = {
    CHO_XAC_NHAN: { label: 'Chờ xác nhận', cls: 'badge-amber' },
    DA_XAC_NHAN: { label: 'Đã xác nhận', cls: 'badge-blue' },
    DA_CHECK_IN: { label: 'Đã check-in', cls: 'badge-green' },
    HOAN_THANH: { label: 'Hoàn thành', cls: 'badge-green' },
    DA_HUY: { label: 'Đã hủy', cls: 'badge-muted' },
    VANG_MAT: { label: 'Vắng mặt', cls: 'badge-danger' },
    CHUA_PHAN_CONG: { label: 'Chưa phân công', cls: 'badge-amber' },
    DA_PHAN_CONG: { label: 'Đã phân công', cls: 'badge-green' },
    NGUNG_NHAN: { label: 'Ngừng nhận', cls: 'badge-danger' },
    TRONG: { label: 'Còn trống', cls: 'badge-green' },
    DA_DAT: { label: 'Đã đặt', cls: 'badge-blue' },
    CHO_DUYET: { label: 'Chờ duyệt', cls: 'badge-amber' },
    DA_DUYET: { label: 'Đã duyệt', cls: 'badge-green' },
    TU_CHOI: { label: 'Từ chối', cls: 'badge-muted' },
    CAN_GOI: { label: 'Cần gọi', cls: 'badge-amber' },
    CHUA_LIEN_LAC_DUOC: { label: 'Chưa liên lạc được', cls: 'badge-danger' },
    DA_LIEN_HE: { label: 'Đã liên hệ', cls: 'badge-green' },
    DA_HUY_CHO_EMAIL: { label: 'Đã hủy (email)', cls: 'badge-muted' }
  };

  function esc(str) {
    return String(str ?? '')
      .replace(/&/g, '&amp;')
      .replace(/</g, '&lt;')
      .replace(/>/g, '&gt;')
      .replace(/"/g, '&quot;')
      .replace(/'/g, '&#39;');
  }

  function statusBadge(code) {
    const m = STATUS_META[code] || { label: code || '—', cls: 'badge-muted' };
    return `<span class="badge ${m.cls}">${esc(m.label)}</span>`;
  }

  function todayIso() {
    const d = new Date();
    const pad = n => String(n).padStart(2, '0');
    return `${d.getFullYear()}-${pad(d.getMonth() + 1)}-${pad(d.getDate())}`;
  }

  function formatDateVi(iso) {
    if (!iso) return '—';
    const parts = String(iso).split('-');
    if (parts.length !== 3) return iso;
    return `${parts[2]}/${parts[1]}/${parts[0]}`;
  }

  function homeForRole(role, root = '') {
    const prefix = root ? `${root}/` : '';
    switch (role) {
      case 'BENH_NHAN': return `${prefix}patient/index.html`;
      case 'LE_TAN': return `${prefix}staff/index.html`;
      case 'BAC_SI': return `${prefix}doctor/index.html`;
      case 'QUAN_TRI': return `${prefix}admin/index.html`;
      default: return `${prefix}index.html`;
    }
  }

  function formatDoctorName(hocVi, hoTen) {
    const name = String(hoTen || '').trim();
    const deg = String(hocVi || '').trim();
    if (!deg) return name;
    if (/BS$/i.test(deg) && /^BS\.?\s+/i.test(name)) {
      return `${deg} ${name.replace(/^BS\.?\s+/i, '')}`;
    }
    return `${deg} ${name}`;
  }

  function menuForUser(user, root = '') {
    const p = root ? `${root}/` : '';
    if (!user) {
      return [
        { id: 'home', label: 'Tra cứu bác sĩ', href: `${p}index.html` }
      ];
    }
    switch (user.vaiTro) {
      case 'BENH_NHAN':
        return [
          { id: 'patient-book', label: 'Đặt lịch khám', href: `${p}patient/index.html` },
          { id: 'patient-list', label: 'Lịch của tôi', href: `${p}patient/appointments.html` },
          { id: 'patient-profile', label: 'Hồ sơ cá nhân', href: `${p}patient/profile.html` },
          { id: 'review', label: 'Đánh giá', href: `${p}review/index.html` }
        ];
      case 'LE_TAN':
        return [
          { id: 'staff-main', label: 'Tiếp nhận & Lịch hẹn', href: `${p}staff/index.html` },
          { id: 'staff-walkin', label: 'Khách không hẹn', href: `${p}staff/index.html#khong-hen` },
          { id: 'staff-queue', label: 'Hàng chờ', href: `${p}staff/index.html#hang-cho` },
          { id: 'staff-call', label: 'Cần gọi báo bận', href: `${p}staff/index.html#can-goi` }
        ];
      case 'BAC_SI':
        return [
          { id: 'doctor-main', label: 'Lịch khám của tôi', href: `${p}doctor/index.html` },
          { id: 'doctor-busy', label: 'Báo bận', href: `${p}doctor/index.html#bao-ban` },
          { id: 'doctor-reviews', label: 'Đánh giá của tôi', href: `${p}doctor/index.html#danh-gia` }
        ];
      case 'QUAN_TRI':
        return [
          { id: 'admin-shifts', label: 'Ca làm & Phân công', href: `${p}admin/index.html` },
          { id: 'admin-busy', label: 'Duyệt báo bận', href: `${p}admin/index.html#bao-ban` },
          { id: 'admin-catalog', label: 'Phòng & Chuyên khoa', href: `${p}admin/index.html#danh-muc` },
          { id: 'admin-accounts', label: 'Tài khoản & Bác sĩ', href: `${p}admin/index.html#tai-khoan` }
        ];
      default:
        return [{ id: 'home', label: 'Trang chủ', href: `${p}index.html` }];
    }
  }

  function renderHeader(user, options) {
    const { root = '', activeNav = '' } = options || {};
    const p = root ? `${root}/` : '';
    const menus = menuForUser(user, root);
    const navHtml = menus
      .map(m => `<a href="${m.href}" class="${m.id === activeNav ? 'active' : ''}" data-nav-id="${m.id}">${esc(m.label)}</a>`)
      .join('');

    const initial = user && user.hoTen ? user.hoTen.trim().split(/\s+/).pop().charAt(0).toUpperCase() : '?';
    const rightHtml = user
      ? `
        <div class="profile-pill">
          <span class="avatar">${esc(initial)}</span>
          <div class="profile-meta">
            <span>${esc(user.hoTen)}</span>
            <small>${esc(ROLE_LABELS[user.vaiTro] || user.vaiTro)}</small>
          </div>
          <button type="button" class="btn-light btn-sm" id="btn-logout">Đăng xuất</button>
        </div>`
      : `
        <div class="actions-row">
          <a class="btn btn-light btn-sm" href="${p}auth/login.html">Đăng nhập</a>
          <a class="btn btn-sm" href="${p}auth/register.html">Đăng ký</a>
        </div>`;

    const el = document.getElementById('app-header');
    if (!el) return;
    el.className = 'app-header';
    el.innerHTML = `
      <a class="brand" href="${user ? homeForRole(user.vaiTro, root) : `${p}index.html`}">
        <span class="brand-icon" aria-hidden="true">
          <svg xmlns="http://www.w3.org/2000/svg" width="22" height="22" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.2" stroke-linecap="round" stroke-linejoin="round">
            <path d="M2 9.5a5.5 5.5 0 0 1 9.591-3.676.56.56 0 0 0 .818 0A5.49 5.49 0 0 1 22 9.5c0 2.29-1.5 4-3 5.5l-5.492 5.313a2 2 0 0 1-3 .019L5 15c-1.5-1.5-3-3.2-3-5.5"/>
            <path d="M3.22 13H9.5l.5-1 2 4.5 2-7 1.5 3.5h5.27"/>
          </svg>
        </span>
        <span>An Bình</span>
      </a>
      <nav class="app-nav" aria-label="Điều hướng chính">${navHtml}</nav>
      <div class="header-right">${rightHtml}</div>
    `;

    const logoutBtn = document.getElementById('btn-logout');
    if (logoutBtn) {
      logoutBtn.addEventListener('click', async () => {
        try { await global.Api.auth.logout(); } catch (_) {}
        global.location.href = `${p}auth/login.html`;
      });
    }
  }

  function renderFooter() {
    const el = document.getElementById('app-footer');
    if (!el) return;
    el.className = 'app-footer';
    const mode = global.Api.getMode();
    const source = global.Api.getResolvedSource();
    const sourceText = source === 'real' ? 'API thật' : source === 'mock' ? 'Dữ liệu giả (Local)' : 'Tự động';

    el.innerHTML = `
      <div class="footer-inner">
        <span>Phòng khám An Bình · Hệ thống đặt lịch khám bệnh</span>
        <div class="actions-row">
          <label class="mode-pill" style="margin:0; font-weight:400;">
            <span>Nguồn dữ liệu (<strong id="api-source-label">${esc(sourceText)}</strong>):</span>
            <select id="api-mode-select" aria-label="Chế độ API">
              <option value="auto" ${mode === 'auto' ? 'selected' : ''}>Tự động</option>
              <option value="mock" ${mode === 'mock' ? 'selected' : ''}>Dữ liệu giả</option>
              <option value="real" ${mode === 'real' ? 'selected' : ''}>API thật</option>
            </select>
          </label>
          <button type="button" class="btn-light btn-sm" id="btn-reset-mock" title="Khôi phục dữ liệu mẫu ban đầu">Khôi phục mẫu</button>
        </div>
      </div>
    `;

    const select = document.getElementById('api-mode-select');
    if (select) {
      select.addEventListener('change', () => {
        global.Api.setMode(select.value);
        global.location.reload();
      });
    }
    const resetBtn = document.getElementById('btn-reset-mock');
    if (resetBtn) {
      resetBtn.addEventListener('click', () => {
        if (global.MockApi) {
          global.MockApi.resetDb();
          global.location.reload();
        }
      });
    }
  }

  function updateFooterSource() {
    const label = document.getElementById('api-source-label');
    if (!label) return;
    const s = global.Api.getResolvedSource();
    label.textContent = s === 'real' ? 'API thật' : s === 'mock' ? 'Dữ liệu giả (Local)' : 'Tự động';
  }

  async function initPage(options) {
    const { root = '', activeNav = '', allowedRoles = null, redirectIfLoggedIn = false } = options || {};
    const p = root ? `${root}/` : '';
    let user = null;
    try {
      user = await global.Api.auth.me();
    } catch (_) {
      user = null;
    }

    renderHeader(user, { root, activeNav });
    renderFooter();
    updateFooterSource();

    if (redirectIfLoggedIn && user) {
      global.location.href = homeForRole(user.vaiTro, root);
      return null;
    }

    if (allowedRoles && allowedRoles.length) {
      if (!user) {
        const nextUrl = encodeURIComponent(global.location.pathname + global.location.search + global.location.hash);
        global.location.href = `${p}auth/login.html?next=${nextUrl}`;
        return null;
      }
      if (!allowedRoles.includes(user.vaiTro)) {
        const main = document.querySelector('main');
        if (main) {
          main.innerHTML = `
            <div class="card" style="max-width:560px;margin:32px auto;text-align:center;">
              <h2>Không có quyền truy cập (403)</h2>
              <p class="subtitle">Tài khoản <strong>${esc(user.hoTen)}</strong> (${esc(ROLE_LABELS[user.vaiTro] || user.vaiTro)}) không được phép mở trang này.</p>
              <div class="actions-row" style="justify-content:center;margin-top:18px;">
                <a class="btn" href="${homeForRole(user.vaiTro, root)}">Về trang của tôi</a>
              </div>
            </div>
          `;
        }
        throw new Error('FORBIDDEN_ROLE');
      }
    }

    return user;
  }

  function showAlert(elOrId, type, message) {
    const el = typeof elOrId === 'string' ? document.getElementById(elOrId) : elOrId;
    if (!el) return;
    if (!message) {
      el.className = 'alert';
      el.textContent = '';
      return;
    }
    el.className = `alert alert-${type}`;
    el.textContent = message;
  }

  function clearFieldErrors(formEl) {
    if (!formEl) return;
    formEl.querySelectorAll('.is-invalid').forEach(el => el.classList.remove('is-invalid'));
    formEl.querySelectorAll('.field-error').forEach(el => { el.textContent = ''; });
  }

  function applyFieldErrors(formEl, truongLoi) {
    if (!formEl || !truongLoi) return;
    Object.entries(truongLoi).forEach(([field, msg]) => {
      const input = formEl.querySelector(`[name="${field}"]`);
      if (input) input.classList.add('is-invalid');
      const errEl = formEl.querySelector(`[data-error-for="${field}"]`);
      if (errEl) errEl.textContent = msg;
    });
  }

  function showApiError(alertId, formEl, err) {
    clearFieldErrors(formEl);
    if (err && err.truongLoi) applyFieldErrors(formEl, err.truongLoi);
    const msg = (err && err.thongBao) ? err.thongBao : 'Thao tác thất bại. Vui lòng thử lại.';
    showAlert(alertId, 'error', msg);
  }

  function patientName(a) {
    return (a && (a.hoTenBenhNhan || a.hoTen)) || '';
  }

  function roomName(a) {
    return (a && (a.phong || a.phongKham)) || '—';
  }

  function renderResultHtml(ketQua, title = 'Kết quả khám bệnh') {
    if (!ketQua) return '';
    const kq = ketQua.ketQua || ketQua.trieuChung || '—';
    const ld = ketQua.loiDan || [ketQua.chiDinh, ketQua.ghiChu].filter(Boolean).join(' · ') || '—';
    return `
      <div style="margin-top:16px;padding:14px;border-radius:12px;background:var(--primary-soft);">
        <strong>${esc(title)}</strong>
        <div class="detail-row"><small>Chẩn đoán</small><strong>${esc(ketQua.chanDoan)}</strong></div>
        <div class="detail-row"><small>Kết quả khám</small><strong>${esc(kq)}</strong></div>
        <div class="detail-row"><small>Lời dặn</small><strong>${esc(ld)}</strong></div>
      </div>
    `;
  }

  global.UI = {
    ROLE_LABELS,
    esc,
    statusBadge,
    formatDoctorName,
    patientName,
    roomName,
    renderResultHtml,
    todayIso,
    formatDateVi,
    homeForRole,
    initPage,
    updateFooterSource,
    showAlert,
    clearFieldErrors,
    applyFieldErrors,
    showApiError
  };
})(window);
