package vn.btl.datlichkham.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

/** F07: moi lan gui thu. Khoa (lich, loai, phien ban) chan gui trung; that bai thi thanh_cong = false + loi. */
@Entity
@Table(name = "email_da_gui", uniqueConstraints = @UniqueConstraint(name = "uq_em", columnNames = {"lich_hen_id", "loai", "phien_ban_lich"}))
public class EmailDaGui {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @Column(name = "lich_hen_id", nullable = false) private Long lichHenId;
    @Enumerated(EnumType.STRING) @Column(name = "loai", nullable = false) private LoaiEmail loai;
    @Column(name = "phien_ban_lich", nullable = false) private int phienBanLich;
    @Column(name = "gui_toi", nullable = false, length = 100) private String guiToi;
    @Column(name = "thanh_cong", nullable = false) private boolean thanhCong;
    @Column(name = "loi", length = 255) private String loi;
    @Column(name = "thoi_diem_gui", nullable = false) private LocalDateTime thoiDiemGui;

    protected EmailDaGui() { }

    public EmailDaGui(Long lichHenId, LoaiEmail loai, int phienBan, String email, boolean ok, String loi) {
        this.lichHenId = lichHenId;
        this.loai = loai;
        this.phienBanLich = phienBan;
        capNhat(email, ok, loi);
    }

    /** Gui lai sau lan that bai: ghi de ket qua moi nhat. */
    public void capNhat(String email, boolean ok, String loi) {
        this.guiToi = email;
        this.thanhCong = ok;
        this.loi = loi;
        this.thoiDiemGui = LocalDateTime.now();
    }

    public boolean isThanhCong() { return thanhCong; }
    public String getLoi() { return loi; }
}
