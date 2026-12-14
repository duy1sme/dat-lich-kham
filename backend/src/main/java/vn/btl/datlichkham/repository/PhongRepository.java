package vn.btl.datlichkham.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import vn.btl.datlichkham.entity.Phong;

public interface PhongRepository extends JpaRepository<Phong, Long> {
    List<Phong> findAllByOrderByMaAsc();
    boolean existsByMa(String ma);
    boolean existsByMaAndIdNot(String ma, Long id);
}
