package vn.btl.datlichkham.controller;

import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import vn.btl.datlichkham.dto.DatLichRequest;
import vn.btl.datlichkham.dto.DoiLichRequest;
import vn.btl.datlichkham.dto.HuyLichRequest;
import vn.btl.datlichkham.dto.LichHenResponse;
import vn.btl.datlichkham.entity.TrangThaiLich;
import vn.btl.datlichkham.security.NguoiDung;
import vn.btl.datlichkham.service.LichCuaBenhNhanService;

/** F04-F06: benh nhan dat, doi, huy, xem lich cua minh. Chi vai tro BENH_NHAN (SecurityConfig). */
@RestController
@RequestMapping("/api/lich-hen")
public class LichHenController {

    private final LichCuaBenhNhanService service;

    public LichHenController(LichCuaBenhNhanService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<LichHenResponse> dat(@AuthenticationPrincipal NguoiDung nd,
                                               @Valid @RequestBody DatLichRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.dat(nd.getId(), req));
    }

    @PutMapping("/{id}/doi")
    public LichHenResponse doi(@AuthenticationPrincipal NguoiDung nd, @PathVariable Long id,
                               @Valid @RequestBody DoiLichRequest req) {
        return service.doi(nd.getId(), id, req.khungGioMoiId());
    }

    @PostMapping("/{id}/huy")
    public LichHenResponse huy(@AuthenticationPrincipal NguoiDung nd, @PathVariable Long id,
                               @Valid @RequestBody(required = false) HuyLichRequest req) {
        return service.huy(nd.getId(), id, req == null ? null : req.lyDo());
    }

    @GetMapping("/cua-toi")
    public List<LichHenResponse> cuaToi(@AuthenticationPrincipal NguoiDung nd,
                                        @RequestParam(required = false) TrangThaiLich trangThai) {
        return service.cuaToi(nd.getId(), trangThai);
    }

    @GetMapping("/{id}")
    public LichHenResponse xem(@AuthenticationPrincipal NguoiDung nd, @PathVariable Long id) {
        return service.xem(nd.getId(), id);
    }
}
