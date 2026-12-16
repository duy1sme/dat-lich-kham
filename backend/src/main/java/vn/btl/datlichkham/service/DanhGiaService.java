package vn.btl.datlichkham.service;

import java.time.Clock;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vn.btl.datlichkham.common.Loi;
import vn.btl.datlichkham.dto.DanhGiaRequest;
import vn.btl.datlichkham.dto.DanhGiaResponse;
import vn.btl.datlichkham.entity.DanhGia;
import vn.btl.datlichkham.entity.LichHen;
import vn.btl.datlichkham.entity.TrangThaiLich;
import vn.btl.datlichkham.repository.DanhGiaRepository;
import vn.btl.datlichkham.repository.LichHenRepository;

@Service
public class DanhGiaService {
 private final DanhGiaRepository danhGiaRepo; private final LichHenRepository lichRepo; private final Clock clock;
 public DanhGiaService(DanhGiaRepository d,LichHenRepository l,Clock clock){this.danhGiaRepo=d;this.lichRepo=l;this.clock=clock;}
 @Transactional
 public DanhGiaResponse tao(Long taiKhoanId,DanhGiaRequest req){
  LichHen l=lichRepo.findById(req.lichHenId()).orElseThrow(()->Loi.khongTimThay("Không tìm thấy lượt khám."));
  if(l.getBenhNhan().getTaiKhoanId()==null || !l.getBenhNhan().getTaiKhoanId().equals(taiKhoanId)) throw Loi.khongCoQuyen("Bạn không có quyền đánh giá lượt khám này.");
  if(l.getTrangThai()!=TrangThaiLich.HOAN_THANH) throw Loi.saiTrangThai("Chỉ được đánh giá lượt khám đã hoàn thành.");
  if(danhGiaRepo.findByLichHenId(l.getId()).isPresent()) throw Loi.xungDot("DA_DANH_GIA","Lượt khám này đã được đánh giá.");
  String comment=req.nhanXet()==null?null:req.nhanXet().trim();
  try { DanhGia d=danhGiaRepo.saveAndFlush(new DanhGia(l.getId(),req.soSao(),comment==null||comment.isEmpty()?null:comment,LocalDateTime.now(clock))); return response(d,l); }
  catch(DataIntegrityViolationException ex){throw Loi.xungDot("DA_DANH_GIA","Lượt khám này đã được đánh giá.");}
 }
 @Transactional(readOnly=true)
 public List<DanhGiaResponse> cuaBacSi(Long id){return danhGiaRepo.cuaBacSi(id).stream().map(d->{LichHen l=lichRepo.findById(d.getLichHenId()).orElse(null);return l==null?null:response(d,l);}).filter(x->x!=null).toList();}
 private DanhGiaResponse response(DanhGia d,LichHen l){var bs=l.getCaLam().getBacSi();return new DanhGiaResponse(d.getId(),l.getId(),bs.getId(),bs.getHoTen(),d.getSoSao(),d.getNhanXet(),d.getNgayTao());}
}
