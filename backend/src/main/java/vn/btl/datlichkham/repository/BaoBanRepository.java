package vn.btl.datlichkham.repository;

import jakarta.persistence.LockModeType;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import vn.btl.datlichkham.entity.BaoBan;
import vn.btl.datlichkham.entity.TrangThaiBaoBan;

public interface BaoBanRepository extends JpaRepository<BaoBan, Long> {

    List<BaoBan> findByBacSiIdOrderByThoiDiemBaoDesc(Long bacSiId);

    @Query("""
            select b from BaoBan b
            where (:trangThai is null or b.trangThai = :trangThai)
            order by b.thoiDiemBao desc""")
    List<BaoBan> locTheoTrangThai(@Param("trangThai") TrangThaiBaoBan trangThai);

    /** Khoa dong khi duyet: 2 quan tri bam cung luc thi chi 1 nguoi xu ly (F17-4). */
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select b from BaoBan b where b.id = :id")
    Optional<BaoBan> khoaDeDuyet(@Param("id") Long id);

    long countByCaLamId(Long caLamId);
}
