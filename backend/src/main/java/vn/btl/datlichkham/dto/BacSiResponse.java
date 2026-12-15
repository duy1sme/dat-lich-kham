package vn.btl.datlichkham.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import vn.btl.datlichkham.entity.BacSi;

/** Thong tin bac si. Ban cong khai (F03) khong kem email, so dien thoai, kichHoat. */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record BacSiResponse(Long id, String ma, String hoTen, String hocVi, Long chuyenKhoaId, String chuyenKhoa,
                            String gioiThieu, String email, String soDienThoai, Boolean kichHoat) {

    public static BacSiResponse congKhai(BacSi b) {
        return new BacSiResponse(b.getId(), b.getMa(), b.getHoTen(), DinhDang.rong(b.getHocVi()),
                b.getChuyenKhoa().getId(), b.getChuyenKhoa().getTen(), DinhDang.rong(b.getGioiThieu()),
                null, null, null);
    }

    public static BacSiResponse dayDu(BacSi b) {
        return new BacSiResponse(b.getId(), b.getMa(), b.getHoTen(), DinhDang.rong(b.getHocVi()),
                b.getChuyenKhoa().getId(), b.getChuyenKhoa().getTen(), DinhDang.rong(b.getGioiThieu()),
                b.getTaiKhoan().getEmail(), DinhDang.rong(b.getTaiKhoan().getSoDienThoai()),
                b.getTaiKhoan().isKichHoat());
    }
}
