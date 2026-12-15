package vn.btl.datlichkham.service;

import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vn.btl.datlichkham.common.Loi;
import vn.btl.datlichkham.dto.DatLichRequest;
import vn.btl.datlichkham.dto.LichHenResponse;
import vn.btl.datlichkham.entity.BenhNhan;
import vn.btl.datlichkham.entity.LichHen;
import vn.btl.datlichkham.entity.LoaiLich;
import vn.btl.datlichkham.entity.TrangThaiLich;

/**
 * F04-F06 phia benh nhan. Moi thao tac deu kiem tra lich co phai cua nguoi dang dang nhap
 * (F06-3, NFR01): id ho so lay tu tai khoan dang dang nhap, khong lay tu du lieu gui len.
 */
@Service
public class LichCuaBenhNhanService {

    private final HoSoService hoSoService;
    private final LichHenService lichHenService;
    private final LichHenMapper mapper;

    public LichCuaBenhNhanService(HoSoService hoSoService, LichHenService lichHenService, LichHenMapper mapper) {
        this.hoSoService = hoSoService;
        this.lichHenService = lichHenService;
        this.mapper = mapper;
    }

    @Transactional
    public LichHenResponse dat(Long taiKhoanId, DatLichRequest req) {
        BenhNhan bn = hoSoService.hoSoCuaToi(taiKhoanId);
        LichHen l = lichHenService.taoLich(bn, req.khungGioId(), req.lyDoKham(), LoaiLich.DAT_TRUOC,
                TrangThaiLich.CHO_XAC_NHAN, taiKhoanId, null);
        return mapper.tu(l);
    }

    @Transactional
    public LichHenResponse doi(Long taiKhoanId, Long lichId, Long khungGioMoiId) {
        LichHen l = lichCuaToi(taiKhoanId, lichId);
        return mapper.tu(lichHenService.doiLich(l, khungGioMoiId, true));
    }

    @Transactional
    public LichHenResponse huy(Long taiKhoanId, Long lichId, String lyDo) {
        LichHen l = lichCuaToi(taiKhoanId, lichId);
        return mapper.tu(lichHenService.huyLich(l, lyDo, taiKhoanId, true));
    }

    @Transactional(readOnly = true)
    public List<LichHenResponse> cuaToi(Long taiKhoanId, TrangThaiLich trangThai) {
        BenhNhan bn = hoSoService.hoSoCuaToi(taiKhoanId);
        return lichHenService.cuaBenhNhan(bn.getId(), trangThai);
    }

    @Transactional(readOnly = true)
    public LichHenResponse xem(Long taiKhoanId, Long lichId) {
        return mapper.tu(lichCuaToi(taiKhoanId, lichId));
    }

    private LichHen lichCuaToi(Long taiKhoanId, Long lichId) {
        BenhNhan bn = hoSoService.hoSoCuaToi(taiKhoanId);
        LichHen l = lichHenService.layLich(lichId);
        if (!l.getBenhNhan().getId().equals(bn.getId())) {
            throw Loi.khongCoQuyen("Bạn không có quyền xem hoặc sửa lịch của người khác.");
        }
        return l;
    }
}
