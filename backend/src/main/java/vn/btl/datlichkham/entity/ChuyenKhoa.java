package vn.btl.datlichkham.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/** Danh muc chuyen khoa (F14), hien mo ta va trieu chung khi tra cuu (F03). */
@Entity
@Table(name = "chuyen_khoa")
public class ChuyenKhoa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "ma", nullable = false, unique = true, length = 20)
    private String ma;

    @Column(name = "ten", nullable = false, unique = true, length = 100)
    private String ten;

    @Column(name = "mo_ta", length = 500)
    private String moTa;

    @Column(name = "trieu_chung", length = 500)
    private String trieuChung;

    @Column(name = "hoat_dong", nullable = false)
    private boolean hoatDong = true;

    public Long getId() { return id; }
    public String getMa() { return ma; }
    public void setMa(String ma) { this.ma = ma; }
    public String getTen() { return ten; }
    public void setTen(String ten) { this.ten = ten; }
    public String getMoTa() { return moTa; }
    public void setMoTa(String moTa) { this.moTa = moTa; }
    public String getTrieuChung() { return trieuChung; }
    public void setTrieuChung(String trieuChung) { this.trieuChung = trieuChung; }
    public boolean isHoatDong() { return hoatDong; }
    public void setHoatDong(boolean hoatDong) { this.hoatDong = hoatDong; }
}
