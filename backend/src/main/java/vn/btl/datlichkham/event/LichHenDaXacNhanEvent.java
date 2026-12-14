package vn.btl.datlichkham.event;

/**
 * Phat ra khi le tan xac nhan lich (F08). TV5 nghe su kien nay de gui thu xac nhan (F07):
 *
 *   @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
 *   public void gui(LichHenDaXacNhanEvent e) { ... }
 */
public record LichHenDaXacNhanEvent(Long lichHenId, int phienBan) { }
