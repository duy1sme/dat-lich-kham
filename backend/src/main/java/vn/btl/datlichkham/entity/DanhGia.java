package vn.btl.datlichkham.entity;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity @Table(name="danh_gia")
public class DanhGia {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(name="lich_hen_id",nullable=false,unique=true) private Long lichHenId;
 @Column(name="so_sao",nullable=false) private int soSao;
 @Column(name="nhan_xet",length=500) private String nhanXet;
 @Column(name="ngay_tao",nullable=false,updatable=false) private LocalDateTime ngayTao;
 protected DanhGia() {}
 public DanhGia(Long lichHenId,int soSao,String nhanXet,LocalDateTime ngayTao){this.lichHenId=lichHenId;this.soSao=soSao;this.nhanXet=nhanXet;this.ngayTao=ngayTao;}
 public Long getId(){return id;} public Long getLichHenId(){return lichHenId;} public int getSoSao(){return soSao;} public String getNhanXet(){return nhanXet;} public LocalDateTime getNgayTao(){return ngayTao;}
}
