package vn.btl.datlichkham.dto;

import jakarta.validation.constraints.NotNull;

public record KichHoatRequest(@NotNull(message = "Thiếu trường kichHoat.") Boolean kichHoat) { }
