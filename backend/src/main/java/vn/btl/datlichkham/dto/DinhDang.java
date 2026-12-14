package vn.btl.datlichkham.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

/** Doi ngay gio thanh chuoi gui cho frontend: ngay yyyy-MM-dd, gio HH:mm. */
public final class DinhDang {

    private static final DateTimeFormatter GIO = DateTimeFormatter.ofPattern("HH:mm");
    private static final DateTimeFormatter NGAY_GIO = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss");

    private DinhDang() { }

    public static String ngay(LocalDate d) { return d == null ? null : d.toString(); }
    public static String gio(LocalTime t) { return t == null ? null : t.format(GIO); }
    public static String ngayGio(LocalDateTime t) { return t == null ? null : t.format(NGAY_GIO); }
    public static String rong(String s) { return s == null ? "" : s; }
}
