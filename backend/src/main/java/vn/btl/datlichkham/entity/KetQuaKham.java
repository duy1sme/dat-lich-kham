package vn.btl.datlichkham.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

/** Ket qua kham (F12), 1-1 voi lich hen. */
@Entity
@Table(name = "ket_qua_kham")
public class KetQuaKham {

    @Id
    @Column(name = "lich_hen_id")
    private Long lichHenId;

    @Column(name = "chan_doan", nullable = false, columnDefinition = "TEXT")
    private String chanDoan;

    @Column(name = "ket_qua", columnDefinition = "TEXT")
    private String ketQua;

    @Column(name = "loi_dan", columnDefinition = "TEXT")
    private String loiDan;

    @Column(name = "bac_si_id", nullable = false)
    private Long bacSiId;

    @Column(name = "ngay_tao", insertable = false, updatable = false)
    private LocalDateTime ngayTao;

    protected KetQuaKham() { }

    public KetQuaKham(Long lichHenId, Long bacSiId, String chanDoan, String ketQua, String loiDan) {
        this.lichHenId = lichHenId;
        this.bacSiId = bacSiId;
        this.chanDoan = chanDoan;
        this.ketQua = ketQua;
        this.loiDan = loiDan;
    }

    public Long getLichHenId() { return lichHenId; }
    public String getChanDoan() { return chanDoan; }
    public String getKetQua() { return ketQua; }
    public String getLoiDan() { return loiDan; }
    public Long getBacSiId() { return bacSiId; }
    public LocalDateTime getNgayTao() { return ngayTao; }
}
