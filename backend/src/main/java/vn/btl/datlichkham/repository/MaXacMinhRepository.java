package vn.btl.datlichkham.repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import vn.btl.datlichkham.entity.MaXacMinh;

public interface MaXacMinhRepository extends JpaRepository<MaXacMinh, Long> {
    Optional<MaXacMinh> findFirstByTaiKhoanIdOrderByNgayTaoDesc(Long taiKhoanId);
    List<MaXacMinh> findByTaiKhoanIdAndDaDungFalse(Long taiKhoanId);
}
