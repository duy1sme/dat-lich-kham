package vn.btl.datlichkham.config;

import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;
import org.springframework.security.web.context.SecurityContextRepository;

/**
 * Dang nhap bang session (F01) va chan sai vai tro.
 * - Dang nhap xong, trinh duyet tu giu cookie JSESSIONID.
 * - Chua dang nhap goi API can dang nhap  -> 401 { maLoi: CHUA_DANG_NHAP }
 * - Dang nhap roi nhung sai vai tro       -> 403 { maLoi: KHONG_CO_QUYEN }
 */
@Configuration
public class SecurityConfig {

    @Bean
    SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            // Frontend va backend chung mot dia chi (localhost:8080) nen tat CSRF cho don gian.
            .csrf(AbstractHttpConfigurer::disable)
            .authorizeHttpRequests(auth -> auth
                // Ai cung goi duoc
                .requestMatchers("/api/health").permitAll()
                .requestMatchers(HttpMethod.POST, "/api/auth/dang-ky", "/api/auth/dang-nhap",
                                 "/api/auth/quen-mat-khau", "/api/auth/dat-lai-mat-khau").permitAll()
                .requestMatchers(HttpMethod.GET, "/api/auth/toi").permitAll() // tu tra 401 neu chua dang nhap

                // Bac si (dat TRUOC cac duong dan cong khai /api/bac-si/{id})
                .requestMatchers("/api/bac-si/ca-lam/**", "/api/bac-si/lich-kham/**",
                                 "/api/bac-si/lich-hen/**", "/api/bac-si/bao-ban/**").hasRole("BAC_SI")

                // Tra cuu cong khai (F03, F19)
                .requestMatchers(HttpMethod.GET, "/api/chuyen-khoa", "/api/bac-si",
                                 "/api/bac-si/*", "/api/bac-si/*/khung-gio", "/api/bac-si/*/danh-gia").permitAll()

                // Theo vai tro
                .requestMatchers("/api/benh-nhan/**", "/api/lich-hen/**").hasRole("BENH_NHAN")
                .requestMatchers("/api/danh-gia/**").hasRole("BENH_NHAN")
                .requestMatchers("/api/le-tan/**").hasRole("LE_TAN")
                .requestMatchers("/api/quan-tri/**").hasRole("QUAN_TRI")

                // Cac API con lai: chi can dang nhap
                .requestMatchers("/api/**").authenticated()

                // Trang HTML/CSS/JS cua frontend
                .anyRequest().permitAll())
            .exceptionHandling(ex -> ex
                .authenticationEntryPoint((req, res, e) -> viLoi(res, 401,
                        "CHUA_DANG_NHAP", "Bạn chưa đăng nhập hoặc phiên đã hết hạn."))
                .accessDeniedHandler((req, res, e) -> viLoi(res, 403,
                        "KHONG_CO_QUYEN", "Bạn không có quyền thực hiện thao tác này.")))
            .logout(logout -> logout
                .logoutUrl("/api/auth/dang-xuat")
                .logoutSuccessHandler((req, res, auth) -> res.setStatus(204)));
        return http.build();
    }

    /** Ghi loi JSON cung dang voi GlobalExceptionHandler. */
    private static void viLoi(HttpServletResponse res, int status, String maLoi, String thongBao)
            throws IOException {
        res.setStatus(status);
        res.setCharacterEncoding("UTF-8");
        res.setContentType("application/json");
        res.getWriter().write("{\"maLoi\":\"" + maLoi + "\",\"thongBao\":\"" + thongBao + "\"}");
    }

    /** Bam mat khau 1 chieu (NFR01). */
    @Bean
    PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }

    /** Noi luu thong tin dang nhap vao session sau khi dang nhap thanh cong. */
    @Bean
    SecurityContextRepository securityContextRepository() {
        return new HttpSessionSecurityContextRepository();
    }
}
