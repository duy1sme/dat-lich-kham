package vn.btl.datlichkham.repository;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import vn.btl.datlichkham.entity.LichHen;
import vn.btl.datlichkham.entity.TrangThaiLich;

public interface LichHenRepository extends JpaRepository<LichHen, Long> {

    /** F06: lich cua 1 benh nhan, moi nhat truoc. */
    @Query("""
            select l from LichHen l
            where l.benhNhan.id = :benhNhanId and (:trangThai is null or l.trangThai = :trangThai)
            order by l.thoiGianKham desc""")
    List<LichHen> cuaBenhNhan(@Param("benhNhanId") Long benhNhanId, @Param("trangThai") TrangThaiLich trangThai);

    /** F03: trong cac khung nay, khung nao dang co lich con hieu luc. */
    @Query("""
            select l.khungGio.id from LichHen l
            where l.khungGio.id in :khungIds and l.trangThai not in :boQua""")
    List<Long> khungDangGiu(@Param("khungIds") Collection<Long> khungIds,
                            @Param("boQua") Collection<TrangThaiLich> boQua);

    /** Le tan loc lich (F08, F09). tuKhoa da o dang "%abc%" chu thuong hoac null. */
    @Query("""
            select l from LichHen l join l.benhNhan b
            where l.thoiGianKham >= :tu and l.thoiGianKham < :den
              and (:trangThai is null or l.trangThai = :trangThai)
              and (:caLamId is null or l.caLam.id = :caLamId)
              and (:tuKhoa is null or lower(b.hoTen) like :tuKhoa or b.soDienThoai like :tuKhoa
                   or lower(l.maLich) like :tuKhoa)
            order by l.thoiGianKham asc, l.id asc""")
    List<LichHen> locChoLeTan(@Param("tu") LocalDateTime tu, @Param("den") LocalDateTime den,
                              @Param("trangThai") TrangThaiLich trangThai, @Param("caLamId") Long caLamId,
                              @Param("tuKhoa") String tuKhoa);

    /** F11: danh sach kham cua 1 ca (bo lich da huy), theo gio hen roi so thu tu. */
    @Query("""
            select l from LichHen l
            where l.caLam.id = :caLamId and l.trangThai <> :boQua
            order by l.thoiGianKham asc, l.soThuTu asc""")
    List<LichHen> trongCa(@Param("caLamId") Long caLamId, @Param("boQua") TrangThaiLich boQua);

    /** F11: tat ca lich cua 1 bac si trong khoang thoi gian. */
    @Query("""
            select l from LichHen l
            where l.caLam.bacSi.id = :bacSiId and l.thoiGianKham >= :tu and l.thoiGianKham < :den
              and l.trangThai <> :boQua
            order by l.thoiGianKham asc, l.soThuTu asc""")
    List<LichHen> cuaBacSi(@Param("bacSiId") Long bacSiId, @Param("tu") LocalDateTime tu,
                           @Param("den") LocalDateTime den, @Param("boQua") TrangThaiLich boQua);

    /** Hang cho (F09): lich theo trang thai trong 1 ca. */
    List<LichHen> findByCaLamIdAndTrangThaiOrderByThoiGianKhamAscSoThuTuAsc(Long caLamId, TrangThaiLich trangThai);

    /** F18: lich con hieu luc trong ca bi bao ban. */
    List<LichHen> findByCaLamIdAndTrangThaiInOrderByThoiGianKhamAsc(Long caLamId, Collection<TrangThaiLich> trangThai);

    List<LichHen> findByThoiGianKhamGreaterThanEqualAndThoiGianKhamLessThanAndTrangThaiIn(LocalDateTime tu, LocalDateTime den, Collection<TrangThaiLich> trangThai);

    long countByCaLamId(Long caLamId);

    long countByCaLamIdAndTrangThaiIn(Long caLamId, Collection<TrangThaiLich> trangThai);

    /** F09: so thu tu lon nhat da cap trong ca. */
    @Query("select coalesce(max(l.soThuTu), 0) from LichHen l where l.caLam.id = :caLamId")
    int soThuTuLonNhat(@Param("caLamId") Long caLamId);

    /** BR10, F09-5: lich chua den kham tinh den het ngay -> VANG_MAT. */
    @Modifying(clearAutomatically = true, flushAutomatically = true)
    @Query("""
            update LichHen l set l.trangThai = :vangMat, l.phienBan = l.phienBan + 1
            where l.thoiGianKham < :den and l.trangThai in :chuaDen""")
    int chuyenVangMat(@Param("den") LocalDateTime den, @Param("vangMat") TrangThaiLich vangMat,
                      @Param("chuaDen") Collection<TrangThaiLich> chuaDen);
}
