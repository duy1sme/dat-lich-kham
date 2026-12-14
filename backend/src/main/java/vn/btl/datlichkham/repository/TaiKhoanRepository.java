package vn.btl.datlichkham.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import vn.btl.datlichkham.entity.TaiKhoan;

public interface TaiKhoanRepository extends JpaRepository<TaiKhoan, Long> {
    Optional<TaiKhoan> findByEmail(String email);
    boolean existsByEmail(String email);
}
