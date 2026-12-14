package vn.btl.datlichkham.repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import vn.btl.datlichkham.entity.TaiKhoan;
import vn.btl.datlichkham.entity.VaiTro;

public interface TaiKhoanRepository extends JpaRepository<TaiKhoan, Long> {
    Optional<TaiKhoan> findByEmail(String email);
    Optional<TaiKhoan> findBySoDienThoai(String soDienThoai);
    boolean existsByEmail(String email);
    boolean existsBySoDienThoai(String soDienThoai);
    boolean existsBySoDienThoaiAndIdNot(String soDienThoai, Long id);
    List<TaiKhoan> findByVaiTroOrderByIdAsc(VaiTro vaiTro);
    List<TaiKhoan> findAllByOrderByIdAsc();
}
