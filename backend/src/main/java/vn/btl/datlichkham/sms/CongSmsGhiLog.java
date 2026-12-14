package vn.btl.datlichkham.sms;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

/** Cong SMS gia: in tin nhan ra cua so log cua IntelliJ de demo. */
@Component
public class CongSmsGhiLog implements CongSms {

    private static final Logger log = LoggerFactory.getLogger(CongSmsGhiLog.class);

    @Override
    public void gui(String soDienThoai, String noiDung) {
        log.warn("[SMS DEMO] Gui toi {}: {}", soDienThoai, noiDung);
    }
}
