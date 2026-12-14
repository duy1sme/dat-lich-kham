package vn.btl.datlichkham.repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import vn.btl.datlichkham.entity.BenhNhan;

public interface BenhNhanRepository extends JpaRepository<BenhNhan, Long> {

    Optional<BenhNhan> findByTaiKhoanId(Long taiKhoanId);

    /** Le tan tim ho so theo ten, so dien thoai hoac email (F04-2, F10). */
    @Query("""
            select b from BenhNhan b
            where lower(b.hoTen) like :tuKhoa
               or b.soDienThoai like :tuKhoa
               or lower(b.email) like :tuKhoa
            order by b.hoTen asc""")
    List<BenhNhan> timKiem(@Param("tuKhoa") String tuKhoa);
}
