package vn.btl.datlichkham.entity;

import jakarta.persistence.CascadeType;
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
import jakarta.persistence.OneToMany;
import jakarta.persistence.OrderBy;
import jakarta.persistence.Table;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Ca lam viec. F15 tao ca (CHUA_PHAN_CONG), F16 gan bac si + phong (DA_PHAN_CONG),
 * F17 bao ban duoc duyet (NGUNG_NHAN).
 */
@Entity
@Table(name = "ca_lam")
public class CaLam {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "ngay", nullable = false)
    private LocalDate ngay;

    @Column(name = "gio_bat_dau", nullable = false)
    private LocalTime gioBatDau;

    @Column(name = "gio_ket_thuc", nullable = false)
    private LocalTime gioKetThuc;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "bac_si_id")
    private BacSi bacSi;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "phong_id")
    private Phong phong;

    @Enumerated(EnumType.STRING)
    @Column(name = "trang_thai", nullable = false)
    private TrangThaiCa trangThai = TrangThaiCa.CHUA_PHAN_CONG;

    @Column(name = "tao_boi", nullable = false)
    private Long taoBoi;

    @OneToMany(mappedBy = "caLam", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("gioBatDau ASC")
    private List<KhungGio> cacKhung = new ArrayList<>();

    public Long getId() { return id; }
    public LocalDate getNgay() { return ngay; }
    public void setNgay(LocalDate ngay) { this.ngay = ngay; }
    public LocalTime getGioBatDau() { return gioBatDau; }
    public void setGioBatDau(LocalTime gioBatDau) { this.gioBatDau = gioBatDau; }
    public LocalTime getGioKetThuc() { return gioKetThuc; }
    public void setGioKetThuc(LocalTime gioKetThuc) { this.gioKetThuc = gioKetThuc; }
    public BacSi getBacSi() { return bacSi; }
    public void setBacSi(BacSi bacSi) { this.bacSi = bacSi; }
    public Phong getPhong() { return phong; }
    public void setPhong(Phong phong) { this.phong = phong; }
    public TrangThaiCa getTrangThai() { return trangThai; }
    public void setTrangThai(TrangThaiCa trangThai) { this.trangThai = trangThai; }
    public Long getTaoBoi() { return taoBoi; }
    public void setTaoBoi(Long taoBoi) { this.taoBoi = taoBoi; }
    public List<KhungGio> getCacKhung() { return cacKhung; }

    public void themKhung(KhungGio k) {
        k.setCaLam(this);
        cacKhung.add(k);
    }

    public LocalDateTime batDauLuc() { return LocalDateTime.of(ngay, gioBatDau); }
}
