package vn.btl.datlichkham.controller;

import jakarta.validation.Valid;
import java.time.LocalDate;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import vn.btl.datlichkham.dto.BaoBanRequest;
import vn.btl.datlichkham.dto.BaoBanResponse;
import vn.btl.datlichkham.dto.CaLamResponse;
import vn.btl.datlichkham.dto.KetQuaRequest;
import vn.btl.datlichkham.dto.LichHenResponse;
import vn.btl.datlichkham.dto.TaiKhamRequest;
import vn.btl.datlichkham.security.NguoiDung;
import vn.btl.datlichkham.service.BacSiService;
import vn.btl.datlichkham.service.BaoBanService;

/** Bac si: F11 lich cua toi, F12 ket qua, F13 tai kham, F17 bao ban. Chi vai tro BAC_SI. */
@RestController
@RequestMapping("/api/bac-si")
public class BacSiController {

    private final BacSiService bacSiService;
    private final BaoBanService baoBanService;

    public BacSiController(BacSiService bacSiService, BaoBanService baoBanService) {
        this.bacSiService = bacSiService;
        this.baoBanService = baoBanService;
    }

    @GetMapping("/ca-lam")
    public List<CaLamResponse> caCuaToi(@AuthenticationPrincipal NguoiDung nd,
                                        @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate ngay) {
        return bacSiService.caCuaToi(nd.getId(), ngay);
    }

    /** ?caLamId=12 (benh nhan trong 1 ca) hoac ?ngay=2026-12-21 (ca ngay). */
    @GetMapping("/lich-kham")
    public List<LichHenResponse> lichKham(@AuthenticationPrincipal NguoiDung nd,
                                          @RequestParam(required = false) Long caLamId,
                                          @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate ngay) {
        return caLamId != null ? bacSiService.lichTrongCa(nd.getId(), caLamId)
                : bacSiService.lichTrongNgay(nd.getId(), ngay);
    }

    /** UC12 buoc 2: mo luot kham (kiem tra, khong doi trang thai). */
    @PostMapping("/lich-hen/{id}/bat-dau")
    public LichHenResponse moLuot(@AuthenticationPrincipal NguoiDung nd, @PathVariable Long id) {
        return bacSiService.moLuot(nd.getId(), id);
    }

    @PostMapping("/lich-hen/{id}/ket-qua")
    public LichHenResponse ghiKetQua(@AuthenticationPrincipal NguoiDung nd, @PathVariable Long id,
                                     @Valid @RequestBody KetQuaRequest req) {
        return bacSiService.ghiKetQua(nd.getId(), id, req);
    }

    @PostMapping("/lich-hen/{id}/tai-kham")
    public ResponseEntity<LichHenResponse> henTaiKham(@AuthenticationPrincipal NguoiDung nd, @PathVariable Long id,
                                                      @Valid @RequestBody TaiKhamRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(bacSiService.henTaiKham(nd.getId(), id, req));
    }

    @PostMapping("/bao-ban")
    public ResponseEntity<BaoBanResponse> baoBan(@AuthenticationPrincipal NguoiDung nd,
                                                 @Valid @RequestBody BaoBanRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(baoBanService.guiBaoBan(nd.getId(), req));
    }

    @GetMapping("/bao-ban")
    public List<BaoBanResponse> baoBanCuaToi(@AuthenticationPrincipal NguoiDung nd) {
        return baoBanService.cuaBacSi(nd.getId());
    }
}
