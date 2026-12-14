package vn.btl.datlichkham.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import vn.btl.datlichkham.entity.ChuyenKhoa;

public interface ChuyenKhoaRepository extends JpaRepository<ChuyenKhoa, Long> {
    List<ChuyenKhoa> findByHoatDongTrueOrderByTenAsc();
    List<ChuyenKhoa> findAllByOrderByTenAsc();
    boolean existsByMa(String ma);
    boolean existsByTen(String ten);
    boolean existsByMaAndIdNot(String ma, Long id);
    boolean existsByTenAndIdNot(String ten, Long id);
}
