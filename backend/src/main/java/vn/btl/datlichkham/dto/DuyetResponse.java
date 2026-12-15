package vn.btl.datlichkham.dto;

import vn.btl.datlichkham.entity.TrangThaiBaoBan;

public record DuyetResponse(TrangThaiBaoBan trangThai, int soLichHuy, int soLichCanGoi) { }
