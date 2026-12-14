package vn.btl.datlichkham.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import vn.btl.datlichkham.entity.BacSi;

public interface BacSiRepository extends JpaRepository<BacSi, Long> {

    boolean existsByMa(String ma);
    boolean existsByMaAndIdNot(String ma, Long id);

    /** F03: bac si dang hoat dong, loc theo chuyen khoa va ten (khong bat buoc). */
    @Query("""
            select b from BacSi b join fetch b.taiKhoan t join fetch b.chuyenKhoa c
            where t.kichHoat = true
              and (:chuyenKhoaId is null or c.id = :chuyenKhoaId)
              and (:ten is null or lower(t.hoTen) like :ten)
            order by t.hoTen asc""")
    List<BacSi> traCuu(@Param("chuyenKhoaId") Long chuyenKhoaId, @Param("ten") String ten);

    @Query("select b from BacSi b join fetch b.taiKhoan join fetch b.chuyenKhoa order by b.ma asc")
    List<BacSi> tatCa();
}
