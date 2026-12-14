package vn.btl.datlichkham.controller;

import jakarta.validation.Valid;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import vn.btl.datlichkham.dto.HoSoRequest;
import vn.btl.datlichkham.dto.HoSoResponse;
import vn.btl.datlichkham.security.NguoiDung;
import vn.btl.datlichkham.service.HoSoService;

/** F02: ho so benh nhan. Chi vai tro BENH_NHAN vao duoc (xem SecurityConfig). */
@RestController
@RequestMapping("/api/benh-nhan")
public class BenhNhanController {

    private final HoSoService hoSoService;

    public BenhNhanController(HoSoService hoSoService) {
        this.hoSoService = hoSoService;
    }

    @GetMapping("/ho-so")
    public HoSoResponse xemHoSo(@AuthenticationPrincipal NguoiDung nd) {
        return hoSoService.xem(nd.getId());
    }

    @PutMapping("/ho-so")
    public HoSoResponse capNhatHoSo(@AuthenticationPrincipal NguoiDung nd,
                                    @Valid @RequestBody HoSoRequest req) {
        return hoSoService.capNhat(nd.getId(), req);
    }
}
