package vn.btl.datlichkham.dto;

import vn.btl.datlichkham.entity.LoaiLich;
import vn.btl.datlichkham.entity.TrangThaiLich;

/** Lich hen tra ve cho moi vai tro (xem docs/api.md, muc LichHen). */
public record LichHenResponse(
        Long id, String maLich, TrangThaiLich trangThai, LoaiLich loai,
        String ngay, String gioBatDau, String gioKetThuc,
        Long bacSiId, String bacSi, String chuyenKhoa, String phong, Long caLamId,
        Long benhNhanId, String hoTenBenhNhan, String soDienThoai,
        String lyDoKham, Integer soThuTu, int phienBan, Long taiKhamTuId, String lyDoHuy,
        boolean coKetQua, boolean daDanhGia, KetQuaResponse ketQua
) { }
