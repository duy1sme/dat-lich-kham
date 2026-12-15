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
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import vn.btl.datlichkham.dto.BenhNhanTomTat;
import vn.btl.datlichkham.dto.CanGoiResponse;
import vn.btl.datlichkham.dto.DatHoRequest;
import vn.btl.datlichkham.dto.DoiLichRequest;
import vn.btl.datlichkham.dto.HuyLichRequest;
import vn.btl.datlichkham.dto.KetQuaGoiRequest;
import vn.btl.datlichkham.dto.LichHenResponse;
import vn.btl.datlichkham.dto.TaoHoSoRequest;
import vn.btl.datlichkham.dto.XacNhanRequest;
import vn.btl.datlichkham.entity.TrangThaiLich;
import vn.btl.datlichkham.entity.TrangThaiXuLy;
import vn.btl.datlichkham.security.NguoiDung;
import vn.btl.datlichkham.service.LeTanService;

/** Le tan: F04/F05 dat-doi-huy ho, F08 xac nhan, F09 check-in, F10 khach khong hen, F18 goi dien. */
@RestController
@RequestMapping("/api/le-tan")
public class LeTanController {

    private final LeTanService service;

    public LeTanController(LeTanService service) {
        this.service = service;
    }

    @GetMapping("/benh-nhan")
    public List<BenhNhanTomTat> timHoSo(@RequestParam(required = false) String tuKhoa) {
        return service.timHoSo(tuKhoa);
    }

    @PostMapping("/benh-nhan")
    public ResponseEntity<BenhNhanTomTat> taoHoSo(@Valid @RequestBody TaoHoSoRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.taoHoSo(req));
    }

    @GetMapping("/lich-hen")
    public List<LichHenResponse> danhSach(@RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate ngay,
                                          @RequestParam(required = false) TrangThaiLich trangThai,
                                          @RequestParam(required = false) Long caLamId,
                                          @RequestParam(required = false) String tuKhoa) {
        return service.danhSach(ngay, trangThai, caLamId, tuKhoa);
    }

    @PostMapping("/lich-hen")
    public ResponseEntity<LichHenResponse> datHo(@AuthenticationPrincipal NguoiDung nd,
                                                 @Valid @RequestBody DatHoRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.datHo(req, nd.getId()));
    }

    @PutMapping("/lich-hen/{id}/doi")
    public LichHenResponse doiHo(@PathVariable Long id, @Valid @RequestBody DoiLichRequest req) {
        return service.doiHo(id, req.khungGioMoiId());
    }

    @PostMapping("/lich-hen/{id}/huy")
    public LichHenResponse huyHo(@AuthenticationPrincipal NguoiDung nd, @PathVariable Long id,
                                 @Valid @RequestBody(required = false) HuyLichRequest req) {
        return service.huyHo(id, req == null ? null : req.lyDo(), nd.getId());
    }

    @PostMapping("/lich-hen/{id}/xac-nhan")
    public LichHenResponse xacNhan(@PathVariable Long id, @RequestBody(required = false) XacNhanRequest req) {
        return service.xacNhan(id, req == null ? null : req.phienBan());
    }

    @PostMapping("/lich-hen/{id}/check-in")
    public LichHenResponse checkIn(@PathVariable Long id) {
        return service.checkIn(id);
    }

    @PostMapping("/khach-khong-hen")
    public ResponseEntity<LichHenResponse> khachKhongHen(@AuthenticationPrincipal NguoiDung nd,
                                                         @Valid @RequestBody DatHoRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.khachKhongHen(req, nd.getId()));
    }

    @GetMapping("/hang-cho")
    public List<LichHenResponse> hangCho(@RequestParam(required = false) Long caLamId,
                                         @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate ngay,
                                         @RequestParam(required = false) Long bacSiId) {
        return service.hangCho(caLamId, ngay, bacSiId);
    }

    @GetMapping("/can-goi")
    public List<CanGoiResponse> canGoi(@RequestParam(required = false) TrangThaiXuLy trangThai) {
        return service.canGoi(trangThai);
    }

    @PostMapping("/can-goi/{id}")
    public CanGoiResponse ghiKetQuaGoi(@AuthenticationPrincipal NguoiDung nd, @PathVariable Long id,
                                       @Valid @RequestBody KetQuaGoiRequest req) {
        return service.ghiKetQuaGoi(id, req, nd.getId());
    }
}
