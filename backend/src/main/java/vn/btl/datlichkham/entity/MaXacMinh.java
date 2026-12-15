package vn.btl.datlichkham.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

/** Ma xac minh quen mat khau (F01, UC01c). Chi luu ban bam cua ma. */
@Entity
@Table(name = "ma_xac_minh")
public class MaXacMinh {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "tai_khoan_id", nullable = false)
    private Long taiKhoanId;

    @Enumerated(EnumType.STRING)
    @Column(name = "kenh", nullable = false)
    private KenhXacMinh kenh;

    @Column(name = "ma_hash", nullable = false, length = 100)
    private String maHash;

    @Column(name = "het_han", nullable = false)
    private LocalDateTime hetHan;

    @Column(name = "so_lan_sai", nullable = false)
    private int soLanSai;

    @Column(name = "da_dung", nullable = false)
    private boolean daDung;

    @Column(name = "ngay_tao", nullable = false)
    private LocalDateTime ngayTao;

    protected MaXacMinh() { }

    public MaXacMinh(Long taiKhoanId, KenhXacMinh kenh, String maHash, LocalDateTime ngayTao, LocalDateTime hetHan) {
        this.taiKhoanId = taiKhoanId;
        this.kenh = kenh;
        this.maHash = maHash;
        this.ngayTao = ngayTao;
        this.hetHan = hetHan;
    }

    public Long getId() { return id; }
    public Long getTaiKhoanId() { return taiKhoanId; }
    public KenhXacMinh getKenh() { return kenh; }
    public String getMaHash() { return maHash; }
    public LocalDateTime getHetHan() { return hetHan; }
    public int getSoLanSai() { return soLanSai; }
    public boolean isDaDung() { return daDung; }
    public LocalDateTime getNgayTao() { return ngayTao; }

    public void tangLanSai() { this.soLanSai++; }
    public void danhDauDaDung() { this.daDung = true; }
}
