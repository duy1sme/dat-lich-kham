package vn.btl.datlichkham.repository;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import vn.btl.datlichkham.entity.DanhGia;
public interface DanhGiaRepository extends JpaRepository<DanhGia,Long> {
 Optional<DanhGia> findByLichHenId(Long lichHenId);
 boolean existsByLichHenId(Long lichHenId);
 @Query(value="SELECT d.* FROM danh_gia d JOIN lich_hen l ON l.id=d.lich_hen_id JOIN ca_lam c ON c.id=l.ca_lam_id WHERE c.bac_si_id=:bacSiId ORDER BY d.ngay_tao DESC", nativeQuery=true)
 List<DanhGia> cuaBacSi(@Param("bacSiId") Long bacSiId);
}
