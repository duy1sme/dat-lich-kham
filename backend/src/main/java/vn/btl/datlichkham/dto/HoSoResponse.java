package vn.btl.datlichkham.dto;

/** GET/PUT /api/benh-nhan/ho-so (F02). Truong rong tra "" de frontend khong hien chu "null". */
public record HoSoResponse(
        String hoTen,
        String email,
        String soDienThoai,
        String ngaySinh,
        String gioiTinh,
        String diaChi,
        String soBhyt,
        String tienSuBenh
) { }
