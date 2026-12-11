package vn.btl.datlichkham.controller;

import java.util.Map;
import javax.sql.DataSource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/** Kiem tra backend va MySQL da chay chua. */
@RestController
public class HealthController {
    private final DataSource dataSource;

    public HealthController(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @GetMapping("/api/health")
    public Map<String, String> health() {
        String db;
        try (var connection = dataSource.getConnection()) {
            db = connection.isValid(2) ? "OK" : "LOI";
        } catch (Exception e) {
            db = "LOI";
        }
        return Map.of("app", "OK", "database", db);
    }
}
