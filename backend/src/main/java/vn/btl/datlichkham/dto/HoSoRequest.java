package vn.btl.datlichkham.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

/**
 * PUT /api/benh-nhan/ho-so (F02). Khong cho sua email.
 * ngaySinh gui dang "yyyy-MM-dd" hoac de trong "".
 */
public record HoSoRequest(
        @NotBlank(message = "Họ tên không được để trống.")
        @Size(max = 100, message = "Họ tên tối đa 100 ký tự.")
        String hoTen,

        @Pattern(regexp = "^$|^0\\d{9,10}$", message = "Số điện thoại phải gồm 10–11 chữ số, bắt đầu bằng 0.")
        String soDienThoai,

        @Pattern(regexp = "^$|^\\d{4}-\\d{2}-\\d{2}$", message = "Ngày sinh phải có dạng yyyy-MM-dd.")
        String ngaySinh,

        @Pattern(regexp = "^$|^(NAM|NU|KHAC)$", message = "Giới tính phải là NAM, NU hoặc KHAC.")
        String gioiTinh,

        @Size(max = 255, message = "Địa chỉ tối đa 255 ký tự.")
        String diaChi,

        @Size(max = 20, message = "Số BHYT tối đa 20 ký tự.")
        String soBhyt,

        @Size(max = 2000, message = "Tiền sử bệnh tối đa 2000 ký tự.")
        String tienSuBenh
) { }
