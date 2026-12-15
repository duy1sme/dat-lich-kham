package vn.btl.datlichkham.repository;

import java.util.Collection;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import vn.btl.datlichkham.entity.NhanhXuLy;
import vn.btl.datlichkham.entity.TrangThaiXuLy;
import vn.btl.datlichkham.entity.XuLyBaoBan;

public interface XuLyBaoBanRepository extends JpaRepository<XuLyBaoBan, Long> {
    List<XuLyBaoBan> findByNhanhAndTrangThaiInOrderByIdAsc(NhanhXuLy nhanh, Collection<TrangThaiXuLy> trangThai);
}
