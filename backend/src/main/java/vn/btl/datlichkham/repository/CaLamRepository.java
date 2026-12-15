package vn.btl.datlichkham.repository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import vn.btl.datlichkham.entity.CaLam;
import vn.btl.datlichkham.entity.TrangThaiCa;

public interface CaLamRepository extends JpaRepository<CaLam, Long> {

    @Query("""
            select c from CaLam c
            where c.ngay between :tuNgay and :denNgay
              and (:trangThai is null or c.trangThai = :trangThai)
            order by c.ngay asc, c.gioBatDau asc, c.id asc""")
    List<CaLam> timTheoKhoang(@Param("tuNgay") LocalDate tuNgay, @Param("denNgay") LocalDate denNgay,
                              @Param("trangThai") TrangThaiCa trangThai);

    /** F11: ca cua 1 bac si trong 1 ngay. */
    List<CaLam> findByBacSiIdAndNgayOrderByGioBatDauAsc(Long bacSiId, LocalDate ngay);

    List<CaLam> findByBacSiIdAndNgayBetweenOrderByNgayAscGioBatDauAsc(Long bacSiId, LocalDate tu, LocalDate den);

    /** F03: ca da phan cong cua bac si trong ngay. */
    List<CaLam> findByBacSiIdAndNgayAndTrangThaiOrderByGioBatDauAsc(Long bacSiId, LocalDate ngay, TrangThaiCa trangThai);

    /**
     * BR09: dem ca khac cua cung bac si chong gio.
     * Chong gio khi: batDau < ketThucKhac va batDauKhac < ketThuc. Ca noi tiep khong tinh (F16-2).
     */
    @Query("""
            select count(c) from CaLam c
            where c.id <> :caId and c.ngay = :ngay and c.bacSi.id = :bacSiId
              and c.gioBatDau < :gioKetThuc and :gioBatDau < c.gioKetThuc""")
    long demChongGioBacSi(@Param("caId") Long caId, @Param("ngay") LocalDate ngay, @Param("bacSiId") Long bacSiId,
                          @Param("gioBatDau") LocalTime gioBatDau, @Param("gioKetThuc") LocalTime gioKetThuc);

    @Query("""
            select count(c) from CaLam c
            where c.id <> :caId and c.ngay = :ngay and c.phong.id = :phongId
              and c.gioBatDau < :gioKetThuc and :gioBatDau < c.gioKetThuc""")
    long demChongGioPhong(@Param("caId") Long caId, @Param("ngay") LocalDate ngay, @Param("phongId") Long phongId,
                          @Param("gioBatDau") LocalTime gioBatDau, @Param("gioKetThuc") LocalTime gioKetThuc);
}
