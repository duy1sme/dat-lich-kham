package vn.btl.datlichkham.controller;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import vn.btl.datlichkham.dto.DanhGiaRequest;
import vn.btl.datlichkham.dto.DanhGiaResponse;
import vn.btl.datlichkham.security.NguoiDung;
import vn.btl.datlichkham.service.DanhGiaService;
@RestController
public class DanhGiaController {
 private final DanhGiaService service;
 public DanhGiaController(DanhGiaService s){this.service=s;}
 @PostMapping("/api/danh-gia") public ResponseEntity<DanhGiaResponse> tao(@AuthenticationPrincipal NguoiDung nd,@Valid @RequestBody DanhGiaRequest req){return ResponseEntity.status(HttpStatus.CREATED).body(service.tao(nd.getId(),req));}
 @GetMapping("/api/bac-si/{id}/danh-gia") public List<DanhGiaResponse> cuaBacSi(@PathVariable Long id){return service.cuaBacSi(id);}
}
