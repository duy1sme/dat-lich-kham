package vn.btl.datlichkham.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import vn.btl.datlichkham.entity.KhungGio;

public interface KhungGioRepository extends JpaRepository<KhungGio, Long> {
    List<KhungGio> findByCaLamIdInOrderByGioBatDauAsc(List<Long> caLamIds);
}
