package vn.btl.datlichkham.service;

import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vn.btl.datlichkham.common.ApiException;
import vn.btl.datlichkham.common.Loi;
import vn.btl.datlichkham.dto.DangKyRequest;
import vn.btl.datlichkham.dto.NguoiDungResponse;
import vn.btl.datlichkham.entity.BenhNhan;
import vn.btl.datlichkham.entity.TaiKhoan;
import vn.btl.datlichkham.entity.VaiTro;
import vn.btl.datlichkham.repository.BenhNhanRepository;
import vn.btl.datlichkham.repository.TaiKhoanRepository;

/** Nghiep vu tai khoan (F01). */
@Service
public class AuthService {

    private final TaiKhoanRepository taiKhoanRepository;
    private final BenhNhanRepository benhNhanRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(TaiKhoanRepository taiKhoanRepository,
                       BenhNhanRepository benhNhanRepository,
                       PasswordEncoder passwordEncoder) {
        this.taiKhoanRepository = taiKhoanRepository;
        this.benhNhanRepository = benhNhanRepository;
        this.passwordEncoder = passwordEncoder;
    }

    /**
     * Dang ky benh nhan: tao 1 dong tai_khoan + 1 dong benh_nhan trong cung transaction.
     * Loi giua chung thi ca 2 deu khong duoc luu.
     */
    @Transactional
    public NguoiDungResponse dangKy(DangKyRequest req) {
        String email = chuanEmail(req.email());
        String sdt = rongThanhNull(req.soDienThoai());
        kiemTraEmailMoi(email);
        if (sdt != null && taiKhoanRepository.existsBySoDienThoai(sdt)) {
            throw Loi.xungDot("SDT_DA_TON_TAI", "Số điện thoại này đã được dùng cho tài khoản khác.");
        }

        TaiKhoan tk = new TaiKhoan();
        tk.setEmail(email);
        tk.setMatKhauHash(passwordEncoder.encode(req.matKhau()));
        tk.setHoTen(req.hoTen().trim());
        tk.setSoDienThoai(sdt);
        tk.setVaiTro(VaiTro.BENH_NHAN); // khong cho tu chon vai tro
        tk.setKichHoat(true);
        tk = taiKhoanRepository.save(tk);

        BenhNhan bn = new BenhNhan();
        bn.setTaiKhoanId(tk.getId());
        bn.setHoTen(tk.getHoTen());
        bn.setSoDienThoai(sdt);
        bn.setEmail(email);
        benhNhanRepository.save(bn);
        return NguoiDungResponse.tu(tk);
    }

    @Transactional(readOnly = true)
    public NguoiDungResponse layThongTin(Long taiKhoanId) {
        return taiKhoanRepository.findById(taiKhoanId)
                .map(NguoiDungResponse::tu)
                .orElseThrow(() -> new ApiException(HttpStatus.UNAUTHORIZED, "CHUA_DANG_NHAP",
                        "Bạn chưa đăng nhập hoặc phiên đã hết hạn."));
    }

    void kiemTraEmailMoi(String email) {
        if (taiKhoanRepository.existsByEmail(email)) {
            throw Loi.xungDot("EMAIL_DA_TON_TAI",
                    "Email này đã được đăng ký. Vui lòng đăng nhập hoặc dùng email khác.");
        }
    }

    static String chuanEmail(String email) {
        return email == null ? "" : email.trim().toLowerCase();
    }

    static String rongThanhNull(String s) {
        return (s == null || s.isBlank()) ? null : s.trim();
    }
}
