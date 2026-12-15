package vn.btl.datlichkham.entity;

import java.util.List;

/** BR10: CHO_XAC_NHAN -> DA_XAC_NHAN -> DA_CHECK_IN -> HOAN_THANH; huy -> DA_HUY; cuoi ngay -> VANG_MAT. */
public enum TrangThaiLich {
    CHO_XAC_NHAN, DA_XAC_NHAN, DA_CHECK_IN, HOAN_THANH, DA_HUY, VANG_MAT;

    /** Lich con giu cho, con doi/huy duoc. */
    public static final List<TrangThaiLich> CHUA_DEN = List.of(CHO_XAC_NHAN, DA_XAC_NHAN);

    public boolean chuaDen() {
        return this == CHO_XAC_NHAN || this == DA_XAC_NHAN;
    }
}
