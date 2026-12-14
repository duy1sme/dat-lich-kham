package vn.btl.datlichkham.security;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import vn.btl.datlichkham.repository.TaiKhoanRepository;

/** Spring Security goi lop nay de tim tai khoan theo email khi dang nhap. */
@Service
public class NguoiDungService implements UserDetailsService {

    private final TaiKhoanRepository taiKhoanRepository;

    public NguoiDungService(TaiKhoanRepository taiKhoanRepository) {
        this.taiKhoanRepository = taiKhoanRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        String e = email == null ? "" : email.trim().toLowerCase();
        return taiKhoanRepository.findByEmail(e)
                .map(NguoiDung::new)
                .orElseThrow(() -> new UsernameNotFoundException("Khong co tai khoan " + e));
    }
}
