package vn.btl.datlichkham.dto;

import vn.btl.datlichkham.entity.ChuyenKhoa;

public record ChuyenKhoaResponse(Long id, String ma, String ten, String moTa, String trieuChung, boolean hoatDong) {
    public static ChuyenKhoaResponse tu(ChuyenKhoa c) {
        return new ChuyenKhoaResponse(c.getId(), c.getMa(), c.getTen(), DinhDang.rong(c.getMoTa()),
                DinhDang.rong(c.getTrieuChung()), c.isHoatDong());
    }
}
