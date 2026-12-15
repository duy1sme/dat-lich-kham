package vn.btl.datlichkham.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

/** Bao ban (F17): bac si gui, quan tri duyet hoac tu choi dung 1 lan. */
@Entity
@Table(name = "bao_ban")
public class BaoBan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "ca_lam_id", nullable = false)
    private CaLam caLam;

    @Column(name = "bac_si_id", nullable = false)
    private Long bacSiId;

    @Column(name = "ly_do", nullable = false, length = 255)
    private String lyDo;

    /** Moc tinh 24 gio (BR06, BR07). */
    @Column(name = "thoi_diem_bao", nullable = false)
    private LocalDateTime thoiDiemBao;

    @Enumerated(EnumType.STRING)
    @Column(name = "trang_thai", nullable = false)
    private TrangThaiBaoBan trangThai = TrangThaiBaoBan.CHO_DUYET;

    @Column(name = "nguoi_duyet_id")
    private Long nguoiDuyetId;

    @Column(name = "thoi_diem_duyet")
    private LocalDateTime thoiDiemDuyet;

    @Column(name = "ghi_chu_duyet", length = 255)
    private String ghiChuDuyet;

    public Long getId() { return id; }
    public CaLam getCaLam() { return caLam; }
    public void setCaLam(CaLam caLam) { this.caLam = caLam; }
    public Long getBacSiId() { return bacSiId; }
    public void setBacSiId(Long bacSiId) { this.bacSiId = bacSiId; }
    public String getLyDo() { return lyDo; }
    public void setLyDo(String lyDo) { this.lyDo = lyDo; }
    public LocalDateTime getThoiDiemBao() { return thoiDiemBao; }
    public void setThoiDiemBao(LocalDateTime thoiDiemBao) { this.thoiDiemBao = thoiDiemBao; }
    public TrangThaiBaoBan getTrangThai() { return trangThai; }
    public Long getNguoiDuyetId() { return nguoiDuyetId; }
    public LocalDateTime getThoiDiemDuyet() { return thoiDiemDuyet; }
    public String getGhiChuDuyet() { return ghiChuDuyet; }

    public void quyetDinh(boolean dongY, Long nguoiDuyet, LocalDateTime luc, String ghiChu) {
        this.trangThai = dongY ? TrangThaiBaoBan.DA_DUYET : TrangThaiBaoBan.TU_CHOI;
        this.nguoiDuyetId = nguoiDuyet;
        this.thoiDiemDuyet = luc;
        this.ghiChuDuyet = ghiChu;
    }
}
