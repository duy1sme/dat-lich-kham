package vn.btl.datlichkham.controller;

import jakarta.validation.Valid;
import java.time.LocalDate;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import vn.btl.datlichkham.dto.BacSiResponse;
import vn.btl.datlichkham.dto.BacSiSuaRequest;
import vn.btl.datlichkham.dto.BacSiTaoRequest;
import vn.btl.datlichkham.dto.BaoBanResponse;
import vn.btl.datlichkham.dto.CaLamResponse;
import vn.btl.datlichkham.dto.CaXemTruocResponse;
import vn.btl.datlichkham.dto.ChuyenKhoaRequest;
import vn.btl.datlichkham.dto.ChuyenKhoaResponse;
import vn.btl.datlichkham.dto.DuyetRequest;
import vn.btl.datlichkham.dto.DuyetResponse;
import vn.btl.datlichkham.dto.KhungGioResponse;
import vn.btl.datlichkham.dto.KichHoatRequest;
import vn.btl.datlichkham.dto.PhanCongRequest;
import vn.btl.datlichkham.dto.PhongRequest;
import vn.btl.datlichkham.dto.PhongResponse;
import vn.btl.datlichkham.dto.TaiKhoanResponse;
import vn.btl.datlichkham.dto.TaiKhoanSuaRequest;
import vn.btl.datlichkham.dto.TaiKhoanTaoRequest;
import vn.btl.datlichkham.dto.TaoCaRequest;
import vn.btl.datlichkham.entity.TrangThaiBaoBan;
import vn.btl.datlichkham.entity.TrangThaiCa;
import vn.btl.datlichkham.entity.VaiTro;
import vn.btl.datlichkham.security.NguoiDung;
import vn.btl.datlichkham.service.BaoBanService;
import vn.btl.datlichkham.service.CaLamService;
import vn.btl.datlichkham.service.DanhMucService;

/** Quan tri: F14 danh muc, F15 tao ca, F16 phan cong, F17 duyet bao ban. Chi vai tro QUAN_TRI. */
@RestController
@RequestMapping("/api/quan-tri")
public class QuanTriController {

    private final DanhMucService danhMuc;
    private final CaLamService caLam;
    private final BaoBanService baoBan;

    public QuanTriController(DanhMucService danhMuc, CaLamService caLam, BaoBanService baoBan) {
        this.danhMuc = danhMuc;
        this.caLam = caLam;
        this.baoBan = baoBan;
    }

    // ---------------- F14 chuyen khoa
    @GetMapping("/chuyen-khoa")
    public List<ChuyenKhoaResponse> dsChuyenKhoa() { return danhMuc.dsChuyenKhoa(); }

    @PostMapping("/chuyen-khoa")
    public ResponseEntity<ChuyenKhoaResponse> themChuyenKhoa(@Valid @RequestBody ChuyenKhoaRequest r) {
        return ResponseEntity.status(HttpStatus.CREATED).body(danhMuc.themChuyenKhoa(r));
    }

    @PutMapping("/chuyen-khoa/{id}")
    public ChuyenKhoaResponse suaChuyenKhoa(@PathVariable Long id, @Valid @RequestBody ChuyenKhoaRequest r) {
        return danhMuc.suaChuyenKhoa(id, r);
    }

    // ---------------- F14 phong
    @GetMapping("/phong")
    public List<PhongResponse> dsPhong() { return danhMuc.dsPhong(); }

    @PostMapping("/phong")
    public ResponseEntity<PhongResponse> themPhong(@Valid @RequestBody PhongRequest r) {
        return ResponseEntity.status(HttpStatus.CREATED).body(danhMuc.themPhong(r));
    }

    @PutMapping("/phong/{id}")
    public PhongResponse suaPhong(@PathVariable Long id, @Valid @RequestBody PhongRequest r) {
        return danhMuc.suaPhong(id, r);
    }

    // ---------------- F14 bac si
    @GetMapping("/bac-si")
    public List<BacSiResponse> dsBacSi() { return danhMuc.dsBacSi(); }

    @PostMapping("/bac-si")
    public ResponseEntity<BacSiResponse> themBacSi(@Valid @RequestBody BacSiTaoRequest r) {
        return ResponseEntity.status(HttpStatus.CREATED).body(danhMuc.themBacSi(r));
    }

    @PutMapping("/bac-si/{id}")
    public BacSiResponse suaBacSi(@PathVariable Long id, @Valid @RequestBody BacSiSuaRequest r) {
        return danhMuc.suaBacSi(id, r);
    }

    // ---------------- F14 tai khoan
    @GetMapping("/tai-khoan")
    public List<TaiKhoanResponse> dsTaiKhoan(@RequestParam(required = false) VaiTro vaiTro) {
        return danhMuc.dsTaiKhoan(vaiTro);
    }

    @PostMapping("/tai-khoan")
    public ResponseEntity<TaiKhoanResponse> themTaiKhoan(@Valid @RequestBody TaiKhoanTaoRequest r) {
        return ResponseEntity.status(HttpStatus.CREATED).body(danhMuc.themTaiKhoan(r));
    }

    @PutMapping("/tai-khoan/{id}")
    public TaiKhoanResponse suaTaiKhoan(@PathVariable Long id, @Valid @RequestBody TaiKhoanSuaRequest r) {
        return danhMuc.suaTaiKhoan(id, r);
    }

    @PutMapping("/tai-khoan/{id}/kich-hoat")
    public TaiKhoanResponse kichHoat(@AuthenticationPrincipal NguoiDung nd, @PathVariable Long id,
                                     @Valid @RequestBody KichHoatRequest r) {
        return danhMuc.kichHoat(id, r.kichHoat(), nd.getId());
    }

    // ---------------- F15, F16 ca lam
    @PostMapping("/ca-lam/xem-truoc")
    public List<CaXemTruocResponse> xemTruoc(@Valid @RequestBody TaoCaRequest r) {
        return caLam.xemTruoc(r);
    }

    @PostMapping("/ca-lam")
    public ResponseEntity<List<CaLamResponse>> taoCa(@AuthenticationPrincipal NguoiDung nd,
                                                     @Valid @RequestBody TaoCaRequest r) {
        return ResponseEntity.status(HttpStatus.CREATED).body(caLam.taoCa(r, nd.getId()));
    }

    @GetMapping("/ca-lam")
    public List<CaLamResponse> dsCa(@RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate tuNgay,
                                    @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate denNgay,
                                    @RequestParam(required = false) TrangThaiCa trangThai) {
        return caLam.danhSach(tuNgay, denNgay, trangThai);
    }

    @GetMapping("/ca-lam/{id}/khung-gio")
    public List<KhungGioResponse> khungCuaCa(@PathVariable Long id) {
        return caLam.khungCuaCa(id);
    }

    @PutMapping("/ca-lam/{id}/phan-cong")
    public CaLamResponse phanCong(@PathVariable Long id, @Valid @RequestBody PhanCongRequest r) {
        return caLam.phanCong(id, r);
    }

    @DeleteMapping("/ca-lam/{id}")
    public ResponseEntity<Void> xoaCa(@PathVariable Long id) {
        caLam.xoa(id);
        return ResponseEntity.noContent().build();
    }

    // ---------------- F17 duyet bao ban
    @GetMapping("/bao-ban")
    public List<BaoBanResponse> dsBaoBan(@RequestParam(required = false) TrangThaiBaoBan trangThai) {
        return baoBan.danhSach(trangThai);
    }

    @PostMapping("/bao-ban/{id}/duyet")
    public DuyetResponse duyet(@AuthenticationPrincipal NguoiDung nd, @PathVariable Long id,
                               @Valid @RequestBody DuyetRequest r) {
        return baoBan.duyet(id, r, nd.getId());
    }
}
