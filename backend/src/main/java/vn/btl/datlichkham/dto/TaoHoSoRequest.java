package vn.btl.datlichkham.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

/** F10: le tan tao ho so cho khach den truc tiep (chua co tai khoan). */
public record TaoHoSoRequest(
        @NotBlank(message = "Vui lòng nhập họ tên.") @Size(max = 100, message = "Họ tên tối đa 100 ký tự.") String hoTen,
        @NotBlank(message = "Vui lòng nhập số điện thoại.")
        @Pattern(regexp = "^0\\d{9,10}$", message = "Số điện thoại phải gồm 10–11 chữ số, bắt đầu bằng 0.")
        String soDienThoai,
        @Email(message = "Email không hợp lệ.") @Size(max = 100, message = "Email tối đa 100 ký tự.") String email,
        @Pattern(regexp = "^$|^\\d{4}-\\d{2}-\\d{2}$", message = "Ngày sinh phải có dạng yyyy-MM-dd.") String ngaySinh,
        @Pattern(regexp = "^$|^(NAM|NU|KHAC)$", message = "Giới tính phải là NAM, NU hoặc KHAC.") String gioiTinh
) { }
