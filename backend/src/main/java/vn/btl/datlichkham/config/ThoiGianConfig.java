package vn.btl.datlichkham.config;

import java.time.Clock;
import java.time.ZoneId;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Dong ho gio Viet Nam dung chung cho moi phep tinh thoi han
 * (BR03 30 ngay, BR04 2 gio, BR06/BR07 24 gio).
 * Khi kiem thu bien, TV5 thay bean nay bang Clock.fixed(...) de co dinh gio.
 */
@Configuration
public class ThoiGianConfig {

    public static final ZoneId GIO_VIET_NAM = ZoneId.of("Asia/Ho_Chi_Minh");

    @Bean
    Clock clock() {
        return Clock.system(GIO_VIET_NAM);
    }
}
