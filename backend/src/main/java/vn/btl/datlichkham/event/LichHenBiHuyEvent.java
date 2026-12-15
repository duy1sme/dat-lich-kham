package vn.btl.datlichkham.event;

/**
 * Phat ra khi lich bi huy (F05, F18). moiDatLai = true khi huy do bac si bao ban tu 24 gio
 * (BR06): thu can moi benh nhan dat lai.
 */
public record LichHenBiHuyEvent(Long lichHenId, String lyDo, boolean moiDatLai) { }
