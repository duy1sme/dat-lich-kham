package vn.btl.datlichkham.controller;

import java.time.LocalDate;
import java.util.List;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import vn.btl.datlichkham.dto.BacSiResponse;
import vn.btl.datlichkham.dto.ChuyenKhoaResponse;
import vn.btl.datlichkham.dto.KhungGioResponse;
import vn.btl.datlichkham.service.TraCuuService;

/** F03: tra cuu cong khai (ai cung goi duoc). */
@RestController
public class TraCuuController {

    private final TraCuuService traCuuService;

    public TraCuuController(TraCuuService traCuuService) {
        this.traCuuService = traCuuService;
    }

    @GetMapping("/api/chuyen-khoa")
    public List<ChuyenKhoaResponse> chuyenKhoa() {
        return traCuuService.chuyenKhoa();
    }

    @GetMapping("/api/bac-si")
    public List<BacSiResponse> bacSi(@RequestParam(required = false) Long chuyenKhoaId,
                                     @RequestParam(required = false) String ten) {
        return traCuuService.bacSi(chuyenKhoaId, ten);
    }

    @GetMapping("/api/bac-si/{id}")
    public BacSiResponse motBacSi(@PathVariable Long id) {
        return traCuuService.motBacSi(id);
    }

    @GetMapping("/api/bac-si/{id}/khung-gio")
    public List<KhungGioResponse> khungGio(@PathVariable Long id, @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate ngay) {
        return traCuuService.khungGio(id, ngay);
    }
}
