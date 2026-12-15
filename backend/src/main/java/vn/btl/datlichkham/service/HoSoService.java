package vn.btl.datlichkham.service;

import java.time.Clock;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vn.btl.datlichkham.common.ApiException;
import vn.btl.datlichkham.common.Loi;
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
 * nen benh nhan khong the xem hay sua ho so cua nguoi khac (F02-4, NFR01).
 */
@Service
public class HoSoService {

    private final TaiKhoanRepository taiKhoanRepository;
    private final BenhNhanRepository benhNhanRepository;
    private final Clock clock;

    public HoSoService(TaiKhoanRepository taiKhoanRepository, BenhNhanRepository benhNhanRepository, Clock clock) {
        this.taiKhoanRepository = taiKhoanRepository;
        this.benhNhanRepository = benhNhanRepository;
        this.clock = clock;
    }

    @Transactional(readOnly = true)
    public HoSoResponse xem(Long taiKhoanId) {
        TaiKhoan tk = layTaiKhoan(taiKhoanId);
        return tuEntity(tk, benhNhanRepository.findByTaiKhoanId(taiKhoanId).orElse(null));
    }

    @Transactional
    public HoSoResponse capNhat(Long taiKhoanId, HoSoRequest req) {
        LocalDate ngaySinh = docNgaySinh(req.ngaySinh(), clock);
        String sdt = AuthService.rongThanhNull(req.soDienThoai());

        TaiKhoan tk = layTaiKhoan(taiKhoanId);
        if (sdt != null && taiKhoanRepository.existsBySoDienThoaiAndIdNot(sdt, taiKhoanId)) {
            throw Loi.xungDot("SDT_DA_TON_TAI", "Số điện thoại này đã được dùng cho tài khoản khác.");
        }
        tk.setHoTen(req.hoTen().trim());
        tk.setSoDienThoai(sdt);

        // Tai khoan cu chua co ho so thi tao moi
        BenhNhan bn = benhNhanRepository.findByTaiKhoanId(taiKhoanId).orElseGet(() -> {
            BenhNhan moi = new BenhNhan();
            moi.setTaiKhoanId(taiKhoanId);
            return moi;
        });
        bn.setHoTen(tk.getHoTen());
        bn.setSoDienThoai(sdt);
        bn.setEmail(tk.getEmail());
        bn.setNgaySinh(ngaySinh);
        bn.setGioiTinh(docGioiTinh(req.gioiTinh()));
        bn.setDiaChi(AuthService.rongThanhNull(req.diaChi()));
        bn.setSoBhyt(AuthService.rongThanhNull(req.soBhyt()));
        bn.setTienSuBenh(AuthService.rongThanhNull(req.tienSuBenh()));

        taiKhoanRepository.save(tk);
        benhNhanRepository.save(bn);
        return tuEntity(tk, bn);
    }

    /** Lay ho so cua benh nhan dang dang nhap (dung chung cho dat lich F04). */
    @Transactional(readOnly = true)
    public BenhNhan hoSoCuaToi(Long taiKhoanId) {
        return benhNhanRepository.findByTaiKhoanId(taiKhoanId)
                .orElseThrow(() -> Loi.khongTimThay("Tài khoản chưa có hồ sơ bệnh nhân. Vui lòng cập nhật hồ sơ."));
    }

    private TaiKhoan layTaiKhoan(Long id) {
        return taiKhoanRepository.findById(id)
                .orElseThrow(() -> Loi.khongTimThay("Không tìm thấy tài khoản."));
    }

    static GioiTinh docGioiTinh(String s) {
        return (s == null || s.isBlank()) ? null : GioiTinh.valueOf(s);
    }

    /** "" -> null; ngay khong ton tai (2026-02-30) hoac o tuong lai -> loi 400. */
    static LocalDate docNgaySinh(String s, Clock clock) {
        if (s == null || s.isBlank()) return null;
        LocalDate d;
        try {
            d = LocalDate.parse(s);
        } catch (DateTimeParseException e) {
            throw loiNgaySinh("Ngày sinh không tồn tại.");
        }
        if (d.isAfter(LocalDate.now(clock))) throw loiNgaySinh("Ngày sinh không được ở tương lai.");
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
                bn == null || bn.getNgaySinh() == null ? "" : bn.getNgaySinh().toString(),
                bn == null || bn.getGioiTinh() == null ? "" : bn.getGioiTinh().name(),
                bn == null ? "" : rong(bn.getDiaChi()),
                bn == null ? "" : rong(bn.getSoBhyt()),
                bn == null ? "" : rong(bn.getTienSuBenh()));
    }

    private static String rong(String s) { return s == null ? "" : s; }
}
