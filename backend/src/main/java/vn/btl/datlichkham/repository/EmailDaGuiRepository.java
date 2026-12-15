package vn.btl.datlichkham.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import vn.btl.datlichkham.entity.EmailDaGui;
import vn.btl.datlichkham.entity.LoaiEmail;
public interface EmailDaGuiRepository extends JpaRepository<EmailDaGui,Long> {
 boolean existsByLichHenIdAndLoaiAndPhienBanLich(Long id, LoaiEmail loai, int phienBan);
}
