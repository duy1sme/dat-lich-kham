package vn.btl.datlichkham;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling // dung cho email nhac lich (F07)
public class DatLichKhamApplication {
    public static void main(String[] args) {
        SpringApplication.run(DatLichKhamApplication.class, args);
    }
}
