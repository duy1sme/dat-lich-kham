package vn.btl.datlichkham.dto;

import java.util.List;

/** F15: ban xem truoc 1 ca se tao. */
public record CaXemTruocResponse(String ngay, String gioBatDau, String gioKetThuc, int soKhung, List<String> cacKhung) { }
