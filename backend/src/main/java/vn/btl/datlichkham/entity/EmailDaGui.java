package vn.btl.datlichkham.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name="email_da_gui", uniqueConstraints=@UniqueConstraint(name="uq_em_lh", columnNames={"lich_hen_id","loai","phien_ban_lich"}))
public class EmailDaGui {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(name="lich_hen_id", nullable=false) private Long lichHenId;
 @Enumerated(EnumType.STRING) @Column(name="loai", nullable=false) private LoaiEmail loai;
 @Column(name="phien_ban_lich", nullable=false) private int phienBanLich;
 @Column(name="gui_toi",nullable=false,length=100) private String guiToi;
 @Column(name="thanh_cong",nullable=false) private boolean thanhCong;
 @Column(name="loi",length=255) private String loi;
 @Column(name="thoi_diem_gui",insertable=false,updatable=false) private LocalDateTime thoiDiemGui;
 protected EmailDaGui() {}
 public EmailDaGui(Long id, LoaiEmail loai, int phienBan, String email, boolean ok, String loi) { this.lichHenId=id;this.loai=loai;this.phienBanLich=phienBan;this.guiToi=email;this.thanhCong=ok;this.loi=loi; }
}
