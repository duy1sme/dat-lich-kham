package vn.btl.datlichkham.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.ZoneId;
import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.MailException;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.event.TransactionalEventListener;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.annotation.Propagation;
import vn.btl.datlichkham.entity.*;
import vn.btl.datlichkham.event.LichHenBiHuyEvent;
import vn.btl.datlichkham.event.LichHenDaXacNhanEvent;
import vn.btl.datlichkham.repository.EmailDaGuiRepository;
import vn.btl.datlichkham.repository.LichHenRepository;

/** F07: email sau khi transaction commit; nhac lich luc 09:00 ngay truoc ngay kham. */
@Service
public class ThongBaoEmailService {
 private static final DateTimeFormatter NGAY=DateTimeFormatter.ofPattern("dd/MM/yyyy");
 private static final DateTimeFormatter GIO=DateTimeFormatter.ofPattern("HH:mm");
 private final JavaMailSender sender; private final LichHenRepository lichRepo; private final EmailDaGuiRepository logRepo;
 @Value("${spring.mail.username:}") private String from;
 public ThongBaoEmailService(JavaMailSender sender,LichHenRepository l,EmailDaGuiRepository e){this.sender=sender;this.lichRepo=l;this.logRepo=e;}
 @TransactionalEventListener(phase=TransactionPhase.AFTER_COMMIT)
 @Transactional(propagation=Propagation.REQUIRES_NEW)
 public void daXacNhan(LichHenDaXacNhanEvent e){guiTheoLich(e.lichHenId(),LoaiEmail.XAC_NHAN,e.phienBan(),"Xác nhận lịch khám","Lịch khám của bạn đã được lễ tân xác nhận.");}
 @TransactionalEventListener(phase=TransactionPhase.AFTER_COMMIT)
 @Transactional(propagation=Propagation.REQUIRES_NEW)
 public void daHuy(LichHenBiHuyEvent e){
  LichHen l=lichRepo.findById(e.lichHenId()).orElse(null); if(l==null)return;
  String title=e.moiDatLai()?"Lịch khám thay đổi - vui lòng đặt lại":"Thông báo hủy lịch khám";
  String body=e.moiDatLai()?"Bác sĩ phát sinh lịch bận. Lịch khám của bạn đã được hủy; vui lòng đăng nhập để chọn lịch khác.":"Lịch khám của bạn đã được hủy. Lý do: "+e.lyDo();
  guiTheoLich(e.lichHenId(),e.moiDatLai()?LoaiEmail.MOI_DAT_LAI:LoaiEmail.HUY_LICH,l.getPhienBan(),title,body);
 }
 @Scheduled(cron="0 0 9 * * *",zone="Asia/Ho_Chi_Minh")
 @Transactional
 public void nhacLichNgayMai(){LocalDate d=LocalDate.now(ZoneId.of("Asia/Ho_Chi_Minh")).plusDays(1);List<LichHen> ds=lichRepo.findByThoiGianKhamGreaterThanEqualAndThoiGianKhamLessThanAndTrangThaiIn(d.atStartOfDay(),d.plusDays(1).atStartOfDay(),List.of(TrangThaiLich.DA_XAC_NHAN));for(LichHen l:ds)guiTheoLich(l.getId(),LoaiEmail.NHAC_LICH,l.getPhienBan(),"Nhắc lịch khám ngày mai","Bạn có lịch khám vào ngày "+l.getThoiGianKham().format(NGAY)+" lúc "+l.getThoiGianKham().format(GIO)+". Vui lòng đến đúng giờ.");}
 private void guiTheoLich(Long id,LoaiEmail loai,int version,String subject,String body){
  LichHen l=lichRepo.findById(id).orElse(null); if(l==null)return; String to=l.getBenhNhan().getEmail();
  if(to==null||to.isBlank()||from==null||from.isBlank())return;
  if(logRepo.existsByLichHenIdAndLoaiAndPhienBanLich(id,loai,version))return;
  try{SimpleMailMessage m=new SimpleMailMessage();m.setFrom(from);m.setTo(to);m.setSubject("[Phòng khám An Bình] "+subject);m.setText("Xin chào "+l.getBenhNhan().getHoTen()+",\n\n"+body+"\n\nMã lịch: "+l.getMaLich()+"\nThời gian: "+l.getThoiGianKham().format(DateTimeFormatter.ofPattern("HH:mm dd/MM/yyyy"))+"\n\nTrân trọng,\nPhòng khám An Bình");sender.send(m);logRepo.save(new EmailDaGui(id,loai,version,to,true,null));}
  catch(MailException ex){System.err.println("Khong gui duoc email F07 cho lich "+id+": "+ex.getMessage());}
 }
}
