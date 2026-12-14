package vn.btl.datlichkham.dto;

import java.util.List;
import vn.btl.datlichkham.entity.TrangThaiBaoBan;

public record BaoBanResponse(Long id, CaLamResponse caLam, Long bacSiId, String bacSi, String lyDo,
                             String thoiDiemBao, TrangThaiBaoBan trangThai, String thoiDiemDuyet,
                             String ghiChuDuyet, List<LichHenResponse> lichAnhHuong) { }
