package vn.btl.datlichkham.service;

import java.time.Clock;
import java.time.LocalDate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import vn.btl.datlichkham.entity.TrangThaiLich;
import vn.btl.datlichkham.repository.LichHenRepository;

/**
 * BR10, F09-5: 23:59 moi ngay, lich CHO_XAC_NHAN / DA_XAC_NHAN chua check-in den het hom nay -> VANG_MAT.
 * Lich DA_HUY, DA_CHECK_IN, HOAN_THANH giu nguyen. Lay ca cac ngay truoc (neu may tat hom do).
 */
@Component
public class VangMatTask {

    private static final Logger log = LoggerFactory.getLogger(VangMatTask.class);

    private final LichHenRepository lichHenRepository;
    private final Clock clock;

    public VangMatTask(LichHenRepository lichHenRepository, Clock clock) {
        this.lichHenRepository = lichHenRepository;
        this.clock = clock;
    }

    @Scheduled(cron = "0 59 23 * * *", zone = "Asia/Ho_Chi_Minh")
    @Transactional
    public void chotCuoiNgay() {
        int n = lichHenRepository.chuyenVangMat(LocalDate.now(clock).plusDays(1).atStartOfDay(),
                TrangThaiLich.VANG_MAT, TrangThaiLich.CHUA_DEN);
        log.info("Chot cuoi ngay: {} lich chuyen VANG_MAT", n);
    }
}
