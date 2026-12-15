package vn.btl.datlichkham.service;

import java.text.Normalizer;
import java.util.List;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vn.btl.datlichkham.common.Loi;
import vn.btl.datlichkham.dto.BacSiResponse;
import vn.btl.datlichkham.dto.BacSiSuaRequest;
import vn.btl.datlichkham.dto.BacSiTaoRequest;
import vn.btl.datlichkham.dto.ChuyenKhoaRequest;
import vn.btl.datlichkham.dto.ChuyenKhoaResponse;
import vn.btl.datlichkham.dto.PhongRequest;
import vn.btl.datlichkham.dto.PhongResponse;
import vn.btl.datlichkham.dto.TaiKhoanResponse;
import vn.btl.datlichkham.dto.TaiKhoanSuaRequest;
import vn.btl.datlichkham.dto.TaiKhoanTaoRequest;
import vn.btl.datlichkham.entity.BacSi;
import vn.btl.datlichkham.entity.ChuyenKhoa;
import vn.btl.datlichkham.entity.Phong;
import vn.btl.datlichkham.entity.TaiKhoan;
import vn.btl.datlichkham.entity.VaiTro;
import vn.btl.datlichkham.repository.BacSiRepository;
import vn.btl.datlichkham.repository.BenhNhanRepository;
import vn.btl.datlichkham.repository.ChuyenKhoaRepository;
import vn.btl.datlichkham.repository.PhongRepository;
import vn.btl.datlichkham.repository.TaiKhoanRepository;

/** F14: quan tri 4 danh muc - chuyen khoa, phong, bac si, tai khoan. Trung ma -> 409 (F14-3). */
@Service
public class DanhMucService {

    private final ChuyenKhoaRepository chuyenKhoaRepository;
    private final PhongRepository phongRepository;
    private final BacSiRepository bacSiRepository;
    private final TaiKhoanRepository taiKhoanRepository;
    private final BenhNhanRepository benhNhanRepository;
    private final AuthService authService;
    private final PasswordEncoder passwordEncoder;

    public DanhMucService(ChuyenKhoaRepository chuyenKhoaRepository, PhongRepository phongRepository,
                          BacSiRepository bacSiRepository, TaiKhoanRepository taiKhoanRepository,
                          BenhNhanRepository benhNhanRepository, AuthService authService,
                          PasswordEncoder passwordEncoder) {
        this.chuyenKhoaRepository = chuyenKhoaRepository;
        this.phongRepository = phongRepository;
        this.bacSiRepository = bacSiRepository;
        this.taiKhoanRepository = taiKhoanRepository;
        this.benhNhanRepository = benhNhanRepository;
        this.authService = authService;
        this.passwordEncoder = passwordEncoder;
    }

    // ------------------------------------------------------------------ chuyen khoa

    @Transactional(readOnly = true)
    public List<ChuyenKhoaResponse> dsChuyenKhoa() {
        return chuyenKhoaRepository.findAllByOrderByTenAsc().stream().map(ChuyenKhoaResponse::tu).toList();
    }

    @Transactional
    public ChuyenKhoaResponse themChuyenKhoa(ChuyenKhoaRequest r) {
        String ma = (r.ma() == null || r.ma().isBlank()) ? maTuTen(r.ten()) : r.ma().trim().toUpperCase();
        if (chuyenKhoaRepository.existsByMa(ma)) throw trungMa("Mã chuyên khoa đã tồn tại.");
        if (chuyenKhoaRepository.existsByTen(r.ten().trim())) throw trungMa("Tên chuyên khoa đã tồn tại.");
        ChuyenKhoa c = new ChuyenKhoa();
        ganChuyenKhoa(c, ma, r);
        return ChuyenKhoaResponse.tu(chuyenKhoaRepository.save(c));
    }

    @Transactional
    public ChuyenKhoaResponse suaChuyenKhoa(Long id, ChuyenKhoaRequest r) {
        ChuyenKhoa c = chuyenKhoaRepository.findById(id)
                .orElseThrow(() -> Loi.khongTimThay("Không tìm thấy chuyên khoa."));
        String ma = (r.ma() == null || r.ma().isBlank()) ? c.getMa() : r.ma().trim().toUpperCase();
        if (chuyenKhoaRepository.existsByMaAndIdNot(ma, id)) throw trungMa("Mã chuyên khoa đã tồn tại.");
        if (chuyenKhoaRepository.existsByTenAndIdNot(r.ten().trim(), id)) throw trungMa("Tên chuyên khoa đã tồn tại.");
        ganChuyenKhoa(c, ma, r);
        return ChuyenKhoaResponse.tu(chuyenKhoaRepository.save(c));
    }

    /** "Noi tong quat" -> "NTQ"; trung thi them so: NTQ2, NTQ3... */
    private String maTuTen(String ten) {
        String khongDau = Normalizer.normalize(ten.trim(), Normalizer.Form.NFD)
                .replaceAll("\\p{M}", "").replace('đ', 'd').replace('Đ', 'D');
        StringBuilder sb = new StringBuilder();
        for (String tu : khongDau.split("[^A-Za-z0-9]+")) {
            if (!tu.isEmpty()) sb.append(Character.toUpperCase(tu.charAt(0)));
        }
        String goc = sb.length() == 0 ? "CK" : sb.toString();
        if (goc.length() > 16) goc = goc.substring(0, 16);
        String ma = goc;
        for (int i = 2; chuyenKhoaRepository.existsByMa(ma); i++) ma = goc + i;
        return ma;
    }

    /** BS001, BS002... chon so nho nhat chua dung. */
    private String maBacSiMoi() {
        String ma;
        int i = (int) bacSiRepository.count() + 1;
        do { ma = String.format("BS%03d", i++); } while (bacSiRepository.existsByMa(ma));
        return ma;
    }

    private static void ganChuyenKhoa(ChuyenKhoa c, String ma, ChuyenKhoaRequest r) {
        c.setMa(ma);
        c.setTen(r.ten().trim());
        c.setMoTa(AuthService.rongThanhNull(r.moTa()));
        c.setTrieuChung(AuthService.rongThanhNull(r.trieuChung()));
        if (r.hoatDong() != null) c.setHoatDong(r.hoatDong());
    }

    // ------------------------------------------------------------------ phong

    @Transactional(readOnly = true)
    public List<PhongResponse> dsPhong() {
        return phongRepository.findAllByOrderByMaAsc().stream().map(PhongResponse::tu).toList();
    }

    @Transactional
    public PhongResponse themPhong(PhongRequest r) {
        String ma = r.ma().trim().toUpperCase();
        if (phongRepository.existsByMa(ma)) throw trungMa("Mã phòng đã tồn tại.");
        Phong p = new Phong();
        ganPhong(p, ma, r);
        return PhongResponse.tu(phongRepository.save(p));
    }

    @Transactional
    public PhongResponse suaPhong(Long id, PhongRequest r) {
        Phong p = phongRepository.findById(id).orElseThrow(() -> Loi.khongTimThay("Không tìm thấy phòng."));
        String ma = r.ma().trim().toUpperCase();
        if (phongRepository.existsByMaAndIdNot(ma, id)) throw trungMa("Mã phòng đã tồn tại.");
        ganPhong(p, ma, r);
        return PhongResponse.tu(phongRepository.save(p));
    }

    private static void ganPhong(Phong p, String ma, PhongRequest r) {
        p.setMa(ma);
        p.setTen(r.ten().trim());
        p.setGhiChu(AuthService.rongThanhNull(r.ghiChu()));
        if (r.hoatDong() != null) p.setHoatDong(r.hoatDong());
    }

    // ------------------------------------------------------------------ bac si

    @Transactional(readOnly = true)
    public List<BacSiResponse> dsBacSi() {
        return bacSiRepository.tatCa().stream().map(BacSiResponse::dayDu).toList();
    }

    /** Tao tai khoan BAC_SI va dong bac_si trong cung transaction. */
    @Transactional
    public BacSiResponse themBacSi(BacSiTaoRequest r) {
        String ma = r.ma().trim().toUpperCase();
        if (bacSiRepository.existsByMa(ma)) throw trungMa("Mã bác sĩ đã tồn tại.");
        ChuyenKhoa ck = layChuyenKhoa(r.chuyenKhoaId());
        TaiKhoan tk = taoTaiKhoan(r.email(), r.matKhau(), r.hoTen(), r.soDienThoai(), VaiTro.BAC_SI);

        BacSi b = new BacSi();
        b.setTaiKhoan(tk);
        b.setMa(ma);
        b.setChuyenKhoa(ck);
        b.setHocVi(AuthService.rongThanhNull(r.hocVi()));
        b.setGioiThieu(AuthService.rongThanhNull(r.gioiThieu()));
        return BacSiResponse.dayDu(bacSiRepository.save(b));
    }

    @Transactional
    public BacSiResponse suaBacSi(Long id, BacSiSuaRequest r) {
        BacSi b = bacSiRepository.findById(id).orElseThrow(() -> Loi.khongTimThay("Không tìm thấy bác sĩ."));
        String ma = r.ma().trim().toUpperCase();
        if (bacSiRepository.existsByMaAndIdNot(ma, id)) throw trungMa("Mã bác sĩ đã tồn tại.");
        capNhatTen(b.getTaiKhoan(), r.hoTen(), r.soDienThoai());
        b.setMa(ma);
        b.setChuyenKhoa(layChuyenKhoa(r.chuyenKhoaId()));
        b.setHocVi(AuthService.rongThanhNull(r.hocVi()));
        b.setGioiThieu(AuthService.rongThanhNull(r.gioiThieu()));
        return BacSiResponse.dayDu(bacSiRepository.save(b));
    }

    // ------------------------------------------------------------------ tai khoan

    @Transactional(readOnly = true)
    public List<TaiKhoanResponse> dsTaiKhoan(VaiTro vaiTro) {
        List<TaiKhoan> ds = vaiTro == null ? taiKhoanRepository.findAllByOrderByIdAsc()
                : taiKhoanRepository.findByVaiTroOrderByIdAsc(vaiTro);
        return ds.stream().map(TaiKhoanResponse::tu).toList();
    }

    /**
     * Tao LE_TAN, QUAN_TRI. BAC_SI cung duoc neu gui chuyenKhoaId (ma bac si tu sinh neu bo trong).
     * Benh nhan tu dang ky, khong tao o day.
     */
    @Transactional
    public TaiKhoanResponse themTaiKhoan(TaiKhoanTaoRequest r) {
        if (r.vaiTro() == VaiTro.BAC_SI) {
            if (r.chuyenKhoaId() == null) throw Loi.duLieuSai("Tạo bác sĩ cần chọn chuyên khoa.");
            String ma = (r.maBacSi() == null || r.maBacSi().isBlank()) ? maBacSiMoi() : r.maBacSi();
            BacSiResponse b = themBacSi(new BacSiTaoRequest(r.email(), r.matKhau(), r.hoTen(), r.soDienThoai(),
                    ma, r.chuyenKhoaId(), r.hocVi(), null));
            return TaiKhoanResponse.tu(layTaiKhoan(b.id()));
        }
        if (r.vaiTro() != VaiTro.LE_TAN && r.vaiTro() != VaiTro.QUAN_TRI) {
            throw Loi.duLieuSai("Bệnh nhân tự đăng ký tài khoản, quản trị không tạo ở đây.");
        }
        return TaiKhoanResponse.tu(taoTaiKhoan(r.email(), r.matKhau(), r.hoTen(), r.soDienThoai(), r.vaiTro()));
    }

    @Transactional
    public TaiKhoanResponse suaTaiKhoan(Long id, TaiKhoanSuaRequest r) {
        TaiKhoan tk = layTaiKhoan(id);
        capNhatTen(tk, r.hoTen(), r.soDienThoai());
        return TaiKhoanResponse.tu(tk);
    }

    @Transactional
    public TaiKhoanResponse kichHoat(Long id, boolean kichHoat, Long nguoiThucHienId) {
        if (id.equals(nguoiThucHienId) && !kichHoat) {
            throw Loi.duLieuSai("Không thể tự khoá tài khoản của chính mình.");
        }
        TaiKhoan tk = layTaiKhoan(id);
        tk.setKichHoat(kichHoat);
        return TaiKhoanResponse.tu(tk);
    }

    // ------------------------------------------------------------------ dung chung

    private TaiKhoan taoTaiKhoan(String email, String matKhau, String hoTen, String soDienThoai, VaiTro vaiTro) {
        String e = AuthService.chuanEmail(email);
        authService.kiemTraEmailMoi(e);
        String sdt = AuthService.rongThanhNull(soDienThoai);
        if (sdt != null && taiKhoanRepository.existsBySoDienThoai(sdt)) {
            throw Loi.xungDot("SDT_DA_TON_TAI", "Số điện thoại này đã được dùng cho tài khoản khác.");
        }
        TaiKhoan tk = new TaiKhoan();
        tk.setEmail(e);
        tk.setMatKhauHash(passwordEncoder.encode(matKhau));
        tk.setHoTen(hoTen.trim());
        tk.setSoDienThoai(sdt);
        tk.setVaiTro(vaiTro);
        tk.setKichHoat(true);
        return taiKhoanRepository.save(tk);
    }

    /** Doi ten/so dien thoai; voi benh nhan thi cap nhat ca ho so cho khop. */
    private void capNhatTen(TaiKhoan tk, String hoTen, String soDienThoai) {
        String sdt = AuthService.rongThanhNull(soDienThoai);
        if (sdt != null && taiKhoanRepository.existsBySoDienThoaiAndIdNot(sdt, tk.getId())) {
            throw Loi.xungDot("SDT_DA_TON_TAI", "Số điện thoại này đã được dùng cho tài khoản khác.");
        }
        tk.setHoTen(hoTen.trim());
        tk.setSoDienThoai(sdt);
        if (tk.getVaiTro() == VaiTro.BENH_NHAN) {
            benhNhanRepository.findByTaiKhoanId(tk.getId()).ifPresent(bn -> {
                bn.setHoTen(tk.getHoTen());
                bn.setSoDienThoai(sdt);
            });
        }
    }

    private TaiKhoan layTaiKhoan(Long id) {
        return taiKhoanRepository.findById(id).orElseThrow(() -> Loi.khongTimThay("Không tìm thấy tài khoản."));
    }

    private ChuyenKhoa layChuyenKhoa(Long id) {
        return chuyenKhoaRepository.findById(id).orElseThrow(() -> Loi.khongTimThay("Không tìm thấy chuyên khoa."));
    }

    private static RuntimeException trungMa(String thongBao) {
        return Loi.xungDot("MA_DA_TON_TAI", thongBao);
    }
}
