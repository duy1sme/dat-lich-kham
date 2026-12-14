package vn.btl.datlichkham.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

/** Bac si (F14). Khoa chinh = id tai khoan cua bac si (quan he 1-1). */
@Entity
@Table(name = "bac_si")
public class BacSi {

    @Id
    private Long id;

    @MapsId
    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "tai_khoan_id")
    private TaiKhoan taiKhoan;

    @Column(name = "ma", nullable = false, unique = true, length = 20)
    private String ma;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "chuyen_khoa_id", nullable = false)
    private ChuyenKhoa chuyenKhoa;

    @Column(name = "hoc_vi", length = 50)
    private String hocVi;

    @Column(name = "gioi_thieu", length = 1000)
    private String gioiThieu;

    public Long getId() { return id; }
    public TaiKhoan getTaiKhoan() { return taiKhoan; }
    public void setTaiKhoan(TaiKhoan taiKhoan) { this.taiKhoan = taiKhoan; }
    public String getMa() { return ma; }
    public void setMa(String ma) { this.ma = ma; }
    public ChuyenKhoa getChuyenKhoa() { return chuyenKhoa; }
    public void setChuyenKhoa(ChuyenKhoa chuyenKhoa) { this.chuyenKhoa = chuyenKhoa; }
    public String getHocVi() { return hocVi; }
    public void setHocVi(String hocVi) { this.hocVi = hocVi; }
    public String getGioiThieu() { return gioiThieu; }
    public void setGioiThieu(String gioiThieu) { this.gioiThieu = gioiThieu; }

    public String getHoTen() { return taiKhoan.getHoTen(); }
}
