/**
 * Tiện ích giao diện, phân quyền menu theo vai trò, thông báo lỗi, modal.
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

  function addDaysIso(days) {
    const d = new Date();
    d.setDate(d.getDate() + days);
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
      case 'BENH_NHAN': return `${prefix}patient/dashboard.html`;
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
          { id: 'patient-dashboard', label: 'Tổng quan', href: `${p}patient/dashboard.html` },
          { id: 'patient-book', label: 'Đặt lịch khám', href: `${p}patient/index.html` },
          { id: 'patient-records', label: 'Lịch khám của tôi', href: `${p}patient/appointments.html` },
          { id: 'review', label: 'Đánh giá sau khám', href: `${p}review/index.html` },
          { id: 'patient-profile', label: 'Hồ sơ cá nhân', href: `${p}patient/profile.html` }
        ];
      case 'LE_TAN':
        return [
          { id: 'staff-main', label: 'Tổng quan & tiếp nhận', href: `${p}staff/index.html` },
          { id: 'staff-walkin', label: 'Bệnh nhân vãng lai', href: `${p}staff/index.html#khong-hen` },
          { id: 'staff-queue', label: 'Danh sách hàng chờ', href: `${p}staff/index.html#hang-cho` },
          { id: 'staff-call', label: 'Xử lý báo bận', href: `${p}staff/index.html#can-goi` }
        ];
      case 'BAC_SI':
        return [
          { id: 'doctor-main', label: 'Tổng quan & lịch khám', href: `${p}doctor/index.html` },
          { id: 'doctor-busy', label: 'Báo bận ca làm', href: `${p}doctor/index.html#bao-ban` },
          { id: 'doctor-reviews', label: 'Đánh giá bệnh nhân', href: `${p}doctor/index.html#danh-gia` }
        ];
      case 'QUAN_TRI':
        return [
          { id: 'admin-shifts', label: 'Tổng quan & ca làm', href: `${p}admin/index.html` },
          { id: 'admin-busy', label: 'Duyệt yêu cầu báo bận', href: `${p}admin/index.html#bao-ban` },
          { id: 'admin-catalog', label: 'Phòng & chuyên khoa', href: `${p}admin/index.html#danh-muc` },
          { id: 'admin-accounts', label: 'Tài khoản & bác sĩ', href: `${p}admin/index.html#tai-khoan` }
        ];
      default:
        return [{ id: 'home', label: 'Trang chủ', href: `${p}index.html` }];
    }
  }

  function renderHeader(user, options) {
    const { root = '', activeNav = '' } = options || {};
    const p = root ? `${root}/` : '';
    const menus = menuForUser(user, root);
    const navHtml = user ? '' : menus
      .map(m => `<a href="${m.href}" class="${m.id === activeNav ? 'active' : ''}" data-nav-id="${m.id}">${esc(m.label)}</a>`)
      .join('');

    const initial = user && user.hoTen ? user.hoTen.trim().split(/\s+/).pop().charAt(0).toUpperCase() : '?';
    // Đã đăng nhập: tên và nút đăng xuất nằm ở thanh bên (sidebar), không lặp ở đầu trang
    const rightHtml = user
      ? ''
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
        <span>Phòng khám An Bình</span>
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

  function renderPatientSidebar(user, options) {
    const { root = '', activeNav = '' } = options || {};
    const p = root ? `${root}/` : '';
    const menus = menuForUser(user, root);
    document.body.classList.add('workspace-layout');
    if (user.vaiTro === 'BENH_NHAN') document.body.classList.add('patient-layout');
    document.body.dataset.role = user.vaiTro;
    const old = document.getElementById('patient-sidebar');
    if (old) old.remove();
    const aside = document.createElement('aside');
    aside.id = 'patient-sidebar';
    aside.className = 'patient-sidebar';
    aside.innerHTML = `
      <div class="sidebar-user">
        <span class="sidebar-avatar">${esc((user.hoTen || 'B').trim().split(/\s+/).pop().charAt(0).toUpperCase())}</span>
        <div><strong>${esc(user.hoTen || 'Bệnh nhân')}</strong><small>${esc(ROLE_LABELS[user.vaiTro] || 'Tài khoản')}</small></div>
      </div>
      <nav aria-label="Điều hướng khu vực làm việc">${menus.map(m => `<a href="${m.href}" class="${m.id === activeNav ? 'active' : ''}" data-nav-id="${m.id}">${esc(m.label)}</a>`).join('')}</nav>
      <div class="sidebar-bottom"><a href="#" id="sidebar-logout">Đăng xuất</a></div>`;
    const main = document.querySelector('main');
    if (main) document.body.insertBefore(aside, main);
    // Mục thanh bên trỏ tới một mục trong cùng trang: đổi mục không cuộn trang
  aside.querySelectorAll('nav a[href*="#"]').forEach(a => {
    a.addEventListener('click', (e) => {
      const url = new URL(a.href, global.location.href);
      if (url.pathname !== global.location.pathname) return;
      e.preventDefault();
      global.history.replaceState(null, '', url.hash || url.pathname);
      global.dispatchEvent(new HashChangeEvent('hashchange'));
    });
  });
  const logout = aside.querySelector('#sidebar-logout');
    logout.addEventListener('click', async (e) => {
      e.preventDefault();
      try { await global.Api.auth.logout(); } catch (_) {}
      global.location.href = `${p}auth/login.html`;
    });
  }

  function renderFooter() {
    const el = document.getElementById('app-footer');
    if (!el) return;
    el.className = 'app-footer';
    el.innerHTML = `
      <div class="footer-inner">
        <span>Phòng khám An Bình, Đặt lịch khám trực tuyến</span>
      </div>
    `;
  }

  // Đổi tab hoặc mục thanh bên trong cùng trang: đưa nội dung về đầu trang,
  // tránh việc trang bị kẹp vị trí cuộn khi nội dung tab mới đang tải
  document.addEventListener('click', (e) => {
    if (e.target.closest('.tabs .tab-btn, .patient-sidebar nav a[href*="#"]')) {
      global.scrollTo(0, 0);
    }
  });

  function updateFooterSource() {}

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

    if (user && ['BENH_NHAN', 'LE_TAN', 'BAC_SI', 'QUAN_TRI'].includes(user.vaiTro)) renderPatientSidebar(user, { root, activeNav });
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
    const ld = ketQua.loiDan || [ketQua.chiDinh, ketQua.ghiChu].filter(Boolean).join(', ') || '—';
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
    addDaysIso,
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
