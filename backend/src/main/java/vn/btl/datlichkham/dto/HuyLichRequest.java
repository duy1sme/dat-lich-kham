package vn.btl.datlichkham.dto;

import jakarta.validation.constraints.Size;

public record HuyLichRequest(@Size(max = 255, message = "Lý do tối đa 255 ký tự.") String lyDo) { }
