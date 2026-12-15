package vn.btl.datlichkham.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.context.SecurityContextRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import vn.btl.datlichkham.common.LoiResponse;
import vn.btl.datlichkham.dto.DangKyRequest;
import vn.btl.datlichkham.dto.DangNhapRequest;
import vn.btl.datlichkham.dto.DatLaiMatKhauRequest;
import vn.btl.datlichkham.dto.NguoiDungResponse;
import vn.btl.datlichkham.dto.QuenMatKhauRequest;
import vn.btl.datlichkham.dto.ThongBaoResponse;
import vn.btl.datlichkham.security.NguoiDung;
import vn.btl.datlichkham.service.AuthService;
import vn.btl.datlichkham.service.QuenMatKhauService;

/**
 * F01: dang ky, dang nhap, xem ai dang dang nhap.
 * Dang xuat (POST /api/auth/dang-xuat) do SecurityConfig xu ly.
 */
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;
    private final AuthenticationManager authenticationManager;
    private final SecurityContextRepository securityContextRepository;
    private final QuenMatKhauService quenMatKhauService;

    public AuthController(AuthService authService,
                          AuthenticationManager authenticationManager,
                          SecurityContextRepository securityContextRepository,
                          QuenMatKhauService quenMatKhauService) {
        this.authService = authService;
        this.authenticationManager = authenticationManager;
        this.securityContextRepository = securityContextRepository;
        this.quenMatKhauService = quenMatKhauService;
    }

    @PostMapping("/dang-ky")
    public ResponseEntity<NguoiDungResponse> dangKy(@Valid @RequestBody DangKyRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(authService.dangKy(req));
    }

    /**
     * Kiem tra email + mat khau. Dung thi luu vao session -> trinh duyet nhan cookie JSESSIONID.
     * Sai -> BadCredentialsException -> GlobalExceptionHandler tra 401 SAI_TAI_KHOAN.
     * Tai khoan bi khoa -> DisabledException -> 403 TAI_KHOAN_BI_KHOA.
     */
    @PostMapping("/dang-nhap")
    public NguoiDungResponse dangNhap(@Valid @RequestBody DangNhapRequest req,
                                      HttpServletRequest request, HttpServletResponse response) {
        Authentication auth = authenticationManager.authenticate(
                UsernamePasswordAuthenticationToken.unauthenticated(
                        req.email().trim().toLowerCase(), req.matKhau()));

        // Doi session id moi sau khi dang nhap (chong chiem phien)
        request.getSession(true);
        request.changeSessionId();

        SecurityContext context = SecurityContextHolder.createEmptyContext();
        context.setAuthentication(auth);
        SecurityContextHolder.setContext(context);
        securityContextRepository.saveContext(context, request, response);

        NguoiDung nd = (NguoiDung) auth.getPrincipal();
        return authService.layThongTin(nd.getId());
    }

    /** Frontend goi khi mo trang de biet ai dang dang nhap. Chua dang nhap -> 401. */
    @GetMapping("/toi")
    public ResponseEntity<?> toi(@AuthenticationPrincipal NguoiDung nd) {
        if (nd == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(new LoiResponse(
                    "CHUA_DANG_NHAP", "Bạn chưa đăng nhập hoặc phiên đã hết hạn."));
        }
        return ResponseEntity.ok(authService.layThongTin(nd.getId()));
    }

    /** UC01c buoc 1: gui ma 6 chu so qua email hoac SMS. Luon tra cung 1 thong bao. */
    @PostMapping("/quen-mat-khau")
    public ThongBaoResponse quenMatKhau(@Valid @RequestBody QuenMatKhauRequest req) {
        return quenMatKhauService.guiMa(req);
    }

    /** UC01c buoc 2: nhap ma + mat khau moi. Sai -> 400 MA_XAC_MINH_SAI (F01-5). */
    @PostMapping("/dat-lai-mat-khau")
    public ResponseEntity<Void> datLaiMatKhau(@Valid @RequestBody DatLaiMatKhauRequest req) {
        quenMatKhauService.datLai(req);
        return ResponseEntity.noContent().build();
    }
}
