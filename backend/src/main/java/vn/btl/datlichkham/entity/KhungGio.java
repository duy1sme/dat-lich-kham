package vn.btl.datlichkham.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.LocalDateTime;
import java.time.LocalTime;

/** Khung 30 phut trong ca (BR01). */
@Entity
@Table(name = "khung_gio")
public class KhungGio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "ca_lam_id", nullable = false)
    private CaLam caLam;

    @Column(name = "gio_bat_dau", nullable = false)
    private LocalTime gioBatDau;

    @Column(name = "gio_ket_thuc", nullable = false)
    private LocalTime gioKetThuc;

    protected KhungGio() { }

    public KhungGio(LocalTime gioBatDau, LocalTime gioKetThuc) {
        this.gioBatDau = gioBatDau;
        this.gioKetThuc = gioKetThuc;
    }

    public Long getId() { return id; }
    public CaLam getCaLam() { return caLam; }
    void setCaLam(CaLam caLam) { this.caLam = caLam; }
    public LocalTime getGioBatDau() { return gioBatDau; }
    public LocalTime getGioKetThuc() { return gioKetThuc; }

    /** Ngay gio bat dau kham cua khung. */
    public LocalDateTime thoiGian() { return LocalDateTime.of(caLam.getNgay(), gioBatDau); }
}
