package vn.btl.datlichkham.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * F12: bac si ghi ket qua: chanDoan (bat buoc), ketQua, loiDan.
 * Van nhan 3 truong cua api.md ban 1 (trieuChung, chiDinh, ghiChu) de frontend cu khong mat du lieu:
 * trieuChung ghep vao ketQua, chiDinh + ghiChu ghep vao loiDan.
 */
public record KetQuaRequest(
        @NotBlank(message = "Vui lòng nhập chẩn đoán.") @Size(max = 5000, message = "Chẩn đoán quá dài.") String chanDoan,
        @Size(max = 5000, message = "Kết quả quá dài.") String ketQua,
        @Size(max = 5000, message = "Lời dặn quá dài.") String loiDan,
        @Size(max = 2000, message = "Triệu chứng quá dài.") String trieuChung,
        @Size(max = 2000, message = "Chỉ định quá dài.") String chiDinh,
        @Size(max = 2000, message = "Ghi chú quá dài.") String ghiChu
) {
    public String ketQuaDayDu() {
        return noi(ketQua, trieuChung == null || trieuChung.isBlank() ? null : "Triệu chứng: " + trieuChung.trim());
    }

    public String loiDanDayDu() {
        return noi(noi(loiDan, chiDinh == null || chiDinh.isBlank() ? null : "Chỉ định: " + chiDinh.trim()),
                ghiChu == null || ghiChu.isBlank() ? null : "Ghi chú: " + ghiChu.trim());
    }

    private static String noi(String a, String b) {
        boolean coA = a != null && !a.isBlank();
        boolean coB = b != null && !b.isBlank();
        if (coA && coB) return a.trim() + "\n" + b;
        if (coA) return a.trim();
        return coB ? b : null;
    }
}
