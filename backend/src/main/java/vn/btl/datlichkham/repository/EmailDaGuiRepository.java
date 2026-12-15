package vn.btl.datlichkham.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import vn.btl.datlichkham.entity.EmailDaGui;
import vn.btl.datlichkham.entity.LoaiEmail;

public interface EmailDaGuiRepository extends JpaRepository<EmailDaGui, Long> {
    Optional<EmailDaGui> findByLichHenIdAndLoaiAndPhienBanLich(Long lichHenId, LoaiEmail loai, int phienBan);
}
