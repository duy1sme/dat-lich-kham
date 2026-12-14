package vn.btl.datlichkham.security;

import java.util.Collection;
import java.util.List;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import vn.btl.datlichkham.entity.TaiKhoan;
import vn.btl.datlichkham.entity.VaiTro;

/**
 * Nguoi dang dang nhap, luu trong session.
 * Trong controller lay ra bang: @AuthenticationPrincipal NguoiDung nguoiDung
 */
public class NguoiDung implements UserDetails {

    private final Long id;
    private final String email;
    private final String matKhauHash;
    private final VaiTro vaiTro;
    private final boolean kichHoat;

    public NguoiDung(TaiKhoan tk) {
        this.id = tk.getId();
        this.email = tk.getEmail();
        this.matKhauHash = tk.getMatKhauHash();
        this.vaiTro = tk.getVaiTro();
        this.kichHoat = tk.isKichHoat();
    }

    public Long getId() { return id; }
    public VaiTro getVaiTro() { return vaiTro; }

    /** Spring Security can tien to ROLE_ de dung hasRole("BENH_NHAN"). */
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority("ROLE_" + vaiTro.name()));
    }

    @Override public String getPassword() { return matKhauHash; }
    @Override public String getUsername() { return email; }
    @Override public boolean isEnabled() { return kichHoat; }
}
