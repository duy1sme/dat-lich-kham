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
import jakarta.persistence.Version;
import java.time.LocalDateTime;

/**
 * Lich hen (F04-F13). Hai cot tu tinh giu_cho_khung va giu_gio_bn trong MySQL
 * khong anh xa vao Java: MySQL tu tinh va tu chan trung (BR01, BR02, NFR04).
 */
@Entity
@Table(name = "lich_hen")
public class LichHen {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "ma_lich", nullable = false, unique = true, length = 20)
    private String maLich;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "benh_nhan_id", nullable = false)
    private BenhNhan benhNhan;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "khung_gio_id", nullable = false)
    private KhungGio khungGio;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "ca_lam_id", nullable = false)
    private CaLam caLam;

    @Column(name = "thoi_gian_kham", nullable = false)
    private LocalDateTime thoiGianKham;

    @Enumerated(EnumType.STRING)
    @Column(name = "loai", nullable = false)
    private LoaiLich loai = LoaiLich.DAT_TRUOC;

    @Column(name = "tai_kham_tu_id")
    private Long taiKhamTuId;

    @Column(name = "ly_do_kham", length = 255)
    private String lyDoKham;

    @Enumerated(EnumType.STRING)
    @Column(name = "trang_thai", nullable = false)
    private TrangThaiLich trangThai = TrangThaiLich.CHO_XAC_NHAN;

    @Column(name = "so_thu_tu")
    private Integer soThuTu;

    @Column(name = "nguoi_tao_id", nullable = false)
    private Long nguoiTaoId;

    @Column(name = "ly_do_huy", length = 255)
    private String lyDoHuy;

    @Column(name = "huy_boi")
    private Long huyBoi;

    @Column(name = "thoi_diem_huy")
    private LocalDateTime thoiDiemHuy;

    /** Tang moi lan luu; chan 2 nguoi sua cung luc va kiem tra F08-2. */
    @Version
    @Column(name = "phien_ban", nullable = false)
    private int phienBan;

    @Column(name = "ngay_tao", insertable = false, updatable = false)
    private LocalDateTime ngayTao;

    public Long getId() { return id; }
    public String getMaLich() { return maLich; }
    public void setMaLich(String maLich) { this.maLich = maLich; }
    public BenhNhan getBenhNhan() { return benhNhan; }
    public void setBenhNhan(BenhNhan benhNhan) { this.benhNhan = benhNhan; }
    public KhungGio getKhungGio() { return khungGio; }
    public CaLam getCaLam() { return caLam; }
    public LocalDateTime getThoiGianKham() { return thoiGianKham; }
    public LoaiLich getLoai() { return loai; }
    public void setLoai(LoaiLich loai) { this.loai = loai; }
    public Long getTaiKhamTuId() { return taiKhamTuId; }
    public void setTaiKhamTuId(Long taiKhamTuId) { this.taiKhamTuId = taiKhamTuId; }
    public String getLyDoKham() { return lyDoKham; }
    public void setLyDoKham(String lyDoKham) { this.lyDoKham = lyDoKham; }
    public TrangThaiLich getTrangThai() { return trangThai; }
    public void setTrangThai(TrangThaiLich trangThai) { this.trangThai = trangThai; }
    public Integer getSoThuTu() { return soThuTu; }
    public void setSoThuTu(Integer soThuTu) { this.soThuTu = soThuTu; }
    public Long getNguoiTaoId() { return nguoiTaoId; }
    public void setNguoiTaoId(Long nguoiTaoId) { this.nguoiTaoId = nguoiTaoId; }
    public String getLyDoHuy() { return lyDoHuy; }
    public Long getHuyBoi() { return huyBoi; }
    public LocalDateTime getThoiDiemHuy() { return thoiDiemHuy; }
    public int getPhienBan() { return phienBan; }
    public LocalDateTime getNgayTao() { return ngayTao; }

    /** Gan khung gio (dat moi hoac doi lich): cap nhat ca 3 cot khung, ca, thoi gian. */
    public void ganKhung(KhungGio k) {
        this.khungGio = k;
        this.caLam = k.getCaLam();
        this.thoiGianKham = k.thoiGian();
    }

    public void huy(String lyDo, Long nguoiHuy, LocalDateTime luc) {
        this.trangThai = TrangThaiLich.DA_HUY;
        this.lyDoHuy = lyDo;
        this.huyBoi = nguoiHuy;
        this.thoiDiemHuy = luc;
    }
}
