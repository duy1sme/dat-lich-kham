package vn.btl.datlichkham.service;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vn.btl.datlichkham.common.ApiException;
import vn.btl.datlichkham.dto.HoSoRequest;
import vn.btl.datlichkham.dto.HoSoResponse;
import vn.btl.datlichkham.entity.BenhNhan;
import vn.btl.datlichkham.entity.GioiTinh;
import vn.btl.datlichkham.entity.TaiKhoan;
import vn.btl.datlichkham.repository.BenhNhanRepository;
import vn.btl.datlichkham.repository.TaiKhoanRepository;

/**
 * Ho so benh nhan (F02).
 * Luon lay id tu nguoi dang dang nhap, KHONG lay tu du lieu gui len,
 * nen benh nhan khong the xem hay sua ho so cua nguoi khac (NFR01).
 */
@Service
public class HoSoService {

    private final TaiKhoanRepository taiKhoanRepository;
    private final BenhNhanRepository benhNhanRepository;

    public HoSoService(TaiKhoanRepository taiKhoanRepository, BenhNhanRepository benhNhanRepository) {
        this.taiKhoanRepository = taiKhoanRepository;
        this.benhNhanRepository = benhNhanRepository;
    }

    @Transactional(readOnly = true)
    public HoSoResponse xem(Long taiKhoanId) {
        TaiKhoan tk = layTaiKhoan(taiKhoanId);
        BenhNhan bn = benhNhanRepository.findById(taiKhoanId).orElse(new BenhNhan(taiKhoanId));
        return tuEntity(tk, bn);
    }

    @Transactional
    public HoSoResponse capNhat(Long taiKhoanId, HoSoRequest req) {
        LocalDate ngaySinh = docNgaySinh(req.ngaySinh());

        TaiKhoan tk = layTaiKhoan(taiKhoanId);
        tk.setHoTen(req.hoTen().trim());
        tk.setSoDienThoai(AuthService.rongThanhNull(req.soDienThoai()));

        // Tai khoan cu chua co dong benh_nhan thi tao moi
        BenhNhan bn = benhNhanRepository.findById(taiKhoanId).orElse(new BenhNhan(taiKhoanId));
        bn.setNgaySinh(ngaySinh);
        bn.setGioiTinh(req.gioiTinh() == null || req.gioiTinh().isBlank() ? null : GioiTinh.valueOf(req.gioiTinh()));
        bn.setDiaChi(AuthService.rongThanhNull(req.diaChi()));
        bn.setSoBhyt(AuthService.rongThanhNull(req.soBhyt()));
        bn.setTienSuBenh(AuthService.rongThanhNull(req.tienSuBenh()));

        taiKhoanRepository.save(tk);
        benhNhanRepository.save(bn);
        return tuEntity(tk, bn);
    }

    private TaiKhoan layTaiKhoan(Long id) {
        return taiKhoanRepository.findById(id)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "KHONG_TIM_THAY",
                        "Không tìm thấy tài khoản."));
    }

    /** "" -> null; ngay khong ton tai (2026-02-30) hoac o tuong lai -> loi 400. */
    private static LocalDate docNgaySinh(String s) {
        if (s == null || s.isBlank()) return null;
        LocalDate d;
        try {
            d = LocalDate.parse(s);
        } catch (DateTimeParseException e) {
            throw loiNgaySinh("Ngày sinh không tồn tại.");
        }
        if (d.isAfter(LocalDate.now())) throw loiNgaySinh("Ngày sinh không được ở tương lai.");
        if (d.isBefore(LocalDate.of(1900, 1, 1))) throw loiNgaySinh("Ngày sinh không hợp lệ.");
        return d;
    }

    private static ApiException loiNgaySinh(String msg) {
        return new ApiException(HttpStatus.BAD_REQUEST, "DU_LIEU_KHONG_HOP_LE",
                "Vui lòng kiểm tra lại thông tin đã nhập.", Map.of("ngaySinh", msg));
    }

    private static HoSoResponse tuEntity(TaiKhoan tk, BenhNhan bn) {
        return new HoSoResponse(
                tk.getHoTen(),
                tk.getEmail(),
                rong(tk.getSoDienThoai()),
                bn.getNgaySinh() == null ? "" : bn.getNgaySinh().toString(),
                bn.getGioiTinh() == null ? "" : bn.getGioiTinh().name(),
                rong(bn.getDiaChi()),
                rong(bn.getSoBhyt()),
                rong(bn.getTienSuBenh()));
    }

    private static String rong(String s) { return s == null ? "" : s; }
}
