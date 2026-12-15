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

/** Ket qua xet 1 lich bi anh huong boi bao ban (F18). Moi lich chi 1 dong cho moi bao ban. */
@Entity
@Table(name = "xu_ly_bao_ban")
public class XuLyBaoBan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "bao_ban_id", nullable = false)
    private Long baoBanId;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "lich_hen_id", nullable = false)
    private LichHen lichHen;

    @Column(name = "phut_bao_truoc", nullable = false)
    private int phutBaoTruoc;

    @Enumerated(EnumType.STRING)
    @Column(name = "nhanh", nullable = false)
    private NhanhXuLy nhanh;

    @Enumerated(EnumType.STRING)
    @Column(name = "trang_thai", nullable = false)
    private TrangThaiXuLy trangThai;

    @Column(name = "ghi_chu", length = 255)
    private String ghiChu;

    @Column(name = "nguoi_xu_ly_id")
    private Long nguoiXuLyId;

    protected XuLyBaoBan() { }

    public XuLyBaoBan(Long baoBanId, LichHen lichHen, int phutBaoTruoc, NhanhXuLy nhanh, TrangThaiXuLy trangThai) {
        this.baoBanId = baoBanId;
        this.lichHen = lichHen;
        this.phutBaoTruoc = phutBaoTruoc;
        this.nhanh = nhanh;
        this.trangThai = trangThai;
    }

    public Long getId() { return id; }
    public Long getBaoBanId() { return baoBanId; }
    public LichHen getLichHen() { return lichHen; }
    public int getPhutBaoTruoc() { return phutBaoTruoc; }
    public NhanhXuLy getNhanh() { return nhanh; }
    public TrangThaiXuLy getTrangThai() { return trangThai; }
    public void setTrangThai(TrangThaiXuLy trangThai) { this.trangThai = trangThai; }
    public String getGhiChu() { return ghiChu; }
    public void setGhiChu(String ghiChu) { this.ghiChu = ghiChu; }
    public Long getNguoiXuLyId() { return nguoiXuLyId; }
    public void setNguoiXuLyId(Long nguoiXuLyId) { this.nguoiXuLyId = nguoiXuLyId; }
}
