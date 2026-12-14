package vn.btl.datlichkham.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDate;

/** Bang benh_nhan (F02). Khoa chinh chinh la id cua tai_khoan (quan he 1-1). */
@Entity
@Table(name = "benh_nhan")
public class BenhNhan {

    @Id
    @Column(name = "tai_khoan_id")
    private Long taiKhoanId;

    @Column(name = "ngay_sinh")
    private LocalDate ngaySinh;

    @Enumerated(EnumType.STRING)
    @Column(name = "gioi_tinh")
    private GioiTinh gioiTinh;

    @Column(name = "dia_chi", length = 255)
    private String diaChi;

    @Column(name = "so_bhyt", length = 20)
    private String soBhyt;

    @Column(name = "tien_su_benh", columnDefinition = "TEXT")
    private String tienSuBenh;

    protected BenhNhan() { }

    public BenhNhan(Long taiKhoanId) { this.taiKhoanId = taiKhoanId; }

    public Long getTaiKhoanId() { return taiKhoanId; }
    public LocalDate getNgaySinh() { return ngaySinh; }
    public void setNgaySinh(LocalDate ngaySinh) { this.ngaySinh = ngaySinh; }
    public GioiTinh getGioiTinh() { return gioiTinh; }
    public void setGioiTinh(GioiTinh gioiTinh) { this.gioiTinh = gioiTinh; }
    public String getDiaChi() { return diaChi; }
    public void setDiaChi(String diaChi) { this.diaChi = diaChi; }
    public String getSoBhyt() { return soBhyt; }
    public void setSoBhyt(String soBhyt) { this.soBhyt = soBhyt; }
    public String getTienSuBenh() { return tienSuBenh; }
    public void setTienSuBenh(String tienSuBenh) { this.tienSuBenh = tienSuBenh; }
}
