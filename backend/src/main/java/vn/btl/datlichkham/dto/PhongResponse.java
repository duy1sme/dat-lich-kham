package vn.btl.datlichkham.dto;

import vn.btl.datlichkham.entity.Phong;

public record PhongResponse(Long id, String ma, String ten, String ghiChu, boolean hoatDong) {
    public static PhongResponse tu(Phong p) {
        return new PhongResponse(p.getId(), p.getMa(), p.getTen(), DinhDang.rong(p.getGhiChu()), p.isHoatDong());
    }
}
