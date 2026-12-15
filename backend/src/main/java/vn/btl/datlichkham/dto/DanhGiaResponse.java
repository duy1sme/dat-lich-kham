package vn.btl.datlichkham.dto;
import java.time.LocalDateTime;
public record DanhGiaResponse(Long id,Long lichHenId,Long bacSiId,String tenBacSi,int soSao,String nhanXet,LocalDateTime ngayTao) {}
