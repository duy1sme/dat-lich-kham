package vn.btl.datlichkham.dto;

import vn.btl.datlichkham.entity.TrangThaiXuLy;

/** F18: 1 lich can le tan goi dien (bao ban duoi 24 gio). */
public record CanGoiResponse(Long id, Long baoBanId, int phutBaoTruoc, TrangThaiXuLy trangThai, String ghiChu,
                             LichHenResponse lichHen) { }
