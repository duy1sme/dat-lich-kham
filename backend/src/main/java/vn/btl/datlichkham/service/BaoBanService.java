package vn.btl.datlichkham.service;

import java.time.Clock;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vn.btl.datlichkham.common.Loi;
import vn.btl.datlichkham.common.RangBuoc;
import vn.btl.datlichkham.dto.BaoBanRequest;
import vn.btl.datlichkham.dto.BaoBanResponse;
import vn.btl.datlichkham.dto.CaLamResponse;
import vn.btl.datlichkham.dto.DinhDang;
import vn.btl.datlichkham.dto.DuyetRequest;
import vn.btl.datlichkham.dto.DuyetResponse;
import vn.btl.datlichkham.entity.BaoBan;
import vn.btl.datlichkham.entity.CaLam;
import vn.btl.datlichkham.entity.LichHen;
import vn.btl.datlichkham.entity.NhanhXuLy;
import vn.btl.datlichkham.entity.TrangThaiBaoBan;
import vn.btl.datlichkham.entity.TrangThaiCa;
import vn.btl.datlichkham.entity.TrangThaiLich;
import vn.btl.datlichkham.entity.TrangThaiXuLy;
import vn.btl.datlichkham.entity.XuLyBaoBan;
import vn.btl.datlichkham.event.LichHenBiHuyEvent;
import vn.btl.datlichkham.repository.BaoBanRepository;
import vn.btl.datlichkham.repository.CaLamRepository;
import vn.btl.datlichkham.repository.LichHenRepository;
import vn.btl.datlichkham.repository.XuLyBaoBanRepository;

/**
 * F17 bao ban va duyet, F18 xu ly lich bi anh huong.
 *
 * Moc 24 gio (BR06, BR07): phutBaoTruoc = gio kham - thoi diem bac si GUI bao ban.
 *   >= 1440 phut -> huy lich + su kien moi dat lai (TV5 gui email)
 *   <  1440 phut -> dua vao danh sach le tan goi dien
 * Vd F18-5: bao luc 09:00 hom truoc -> lich 09:00 hom sau (1440) huy; lich 08:30 hom sau (1410) goi.
 */
@Service
public class BaoBanService {

    /** 24 gio */
    static final long PHUT_MOC_HUY = 24 * 60;

    private final BaoBanRepository baoBanRepository;
    private final CaLamRepository caLamRepository;
    private final LichHenRepository lichHenRepository;
    private final XuLyBaoBanRepository xuLyBaoBanRepository;
    private final LichHenMapper mapper;
    private final ApplicationEventPublisher events;
    private final Clock clock;

    public BaoBanService(BaoBanRepository baoBanRepository, CaLamRepository caLamRepository,
                         LichHenRepository lichHenRepository, XuLyBaoBanRepository xuLyBaoBanRepository,
                         LichHenMapper mapper, ApplicationEventPublisher events, Clock clock) {
        this.baoBanRepository = baoBanRepository;
        this.caLamRepository = caLamRepository;
        this.lichHenRepository = lichHenRepository;
        this.xuLyBaoBanRepository = xuLyBaoBanRepository;
        this.mapper = mapper;
        this.events = events;
        this.clock = clock;
    }

    // ------------------------------------------------------------------ F17 bac si gui

    @Transactional
    public BaoBanResponse guiBaoBan(Long bacSiId, BaoBanRequest r) {
        CaLam ca = caLamRepository.findById(r.caLamId()).orElseThrow(() -> Loi.khongTimThay("Không tìm thấy ca."));
        if (ca.getBacSi() == null || !ca.getBacSi().getId().equals(bacSiId)) {
            throw Loi.khongCoQuyen("Bạn chỉ báo bận được ca của chính mình.");
        }
        if (ca.getTrangThai() != TrangThaiCa.DA_PHAN_CONG) {
            throw Loi.saiTrangThai("Ca này không ở trạng thái đã phân công (có thể đã ngừng nhận).");
        }
        LocalDateTime now = LocalDateTime.now(clock);
        if (!ca.batDauLuc().isAfter(now)) {
            throw Loi.saiTrangThai("Ca đã bắt đầu hoặc đã qua, không báo bận được nữa.");
        }
        BaoBan b = new BaoBan();
        b.setCaLam(ca);
        b.setBacSiId(bacSiId);
        b.setLyDo(r.lyDo().trim());
        b.setThoiDiemBao(now);
        try {
            return tuEntity(baoBanRepository.saveAndFlush(b), false);
        } catch (DataIntegrityViolationException e) {
            throw RangBuoc.doiThanhLoi(e); // da co yeu cau dang cho duyet cho ca nay
        }
    }

    @Transactional(readOnly = true)
    public List<BaoBanResponse> cuaBacSi(Long bacSiId) {
        return baoBanRepository.findByBacSiIdOrderByThoiDiemBaoDesc(bacSiId).stream()
                .map(b -> tuEntity(b, false)).toList();
    }

    // ------------------------------------------------------------------ F17 quan tri duyet

    /** Danh sach kem cac lich se bi anh huong de quan tri ra soat truoc khi duyet. */
    @Transactional(readOnly = true)
    public List<BaoBanResponse> danhSach(TrangThaiBaoBan trangThai) {
        return baoBanRepository.locTheoTrangThai(trangThai).stream().map(b -> tuEntity(b, true)).toList();
    }

    /**
     * Duyet hoac tu choi dung 1 lan. Khoa dong bao_ban (PESSIMISTIC_WRITE) de 2 quan tri bam cung luc
     * thi nguoi sau thay DA_XU_LY, khong kich hoat F18 lan 2 (F17-4).
     */
    @Transactional
    public DuyetResponse duyet(Long baoBanId, DuyetRequest r, Long quanTriId) {
        BaoBan b = baoBanRepository.khoaDeDuyet(baoBanId)
                .orElseThrow(() -> Loi.khongTimThay("Không tìm thấy yêu cầu báo bận."));
        if (b.getTrangThai() != TrangThaiBaoBan.CHO_DUYET) {
            throw Loi.xungDot("DA_XU_LY", "Yêu cầu này đã được xử lý trước đó (" + b.getTrangThai() + ").");
        }
        LocalDateTime now = LocalDateTime.now(clock);
        b.quyetDinh(r.dongY(), quanTriId, now, AuthService.rongThanhNull(r.ghiChu()));
        if (!r.dongY()) {
            return new DuyetResponse(b.getTrangThai(), 0, 0); // F17-2: giu nguyen ca va lich
        }
        return xuLyLichBiAnhHuong(b, quanTriId, now);
    }

    /**
     * F18: ngung nhan them o ca, roi xet tung lich con hieu luc dung 1 lan.
     * Lich ngoai ca bi bao ban khong bi dong toi (F18-4).
     */
    private DuyetResponse xuLyLichBiAnhHuong(BaoBan b, Long quanTriId, LocalDateTime now) {
        CaLam ca = b.getCaLam();
        ca.setTrangThai(TrangThaiCa.NGUNG_NHAN);

        int soHuy = 0;
        int soGoi = 0;
        List<LichHen> ds = lichHenRepository.findByCaLamIdAndTrangThaiInOrderByThoiGianKhamAsc(
                ca.getId(), TrangThaiLich.CHUA_DEN);
        for (LichHen l : ds) {
            long phut = Duration.between(b.getThoiDiemBao(), l.getThoiGianKham()).toMinutes();
            if (phut >= PHUT_MOC_HUY) {
                l.huy("Bác sĩ bận đột xuất (báo trước từ 24 giờ)", quanTriId, now);
                xuLyBaoBanRepository.save(new XuLyBaoBan(b.getId(), l, (int) phut,
                        NhanhXuLy.HUY_EMAIL, TrangThaiXuLy.DA_HUY_CHO_EMAIL));
                events.publishEvent(new LichHenBiHuyEvent(l.getId(), l.getLyDoHuy(), true));
                soHuy++;
            } else {
                xuLyBaoBanRepository.save(new XuLyBaoBan(b.getId(), l, (int) phut,
                        NhanhXuLy.GOI_DIEN, TrangThaiXuLy.CAN_GOI));
                soGoi++;
            }
        }
        return new DuyetResponse(b.getTrangThai(), soHuy, soGoi);
    }

    private BaoBanResponse tuEntity(BaoBan b, boolean kemLich) {
        CaLam ca = b.getCaLam();
        return new BaoBanResponse(b.getId(),
                CaLamResponse.tu(ca, lichHenRepository.countByCaLamIdAndTrangThaiIn(ca.getId(), TrangThaiLich.CHUA_DEN)),
                b.getBacSiId(), ca.getBacSi() == null ? "" : ca.getBacSi().getHoTen(),
                b.getLyDo(), DinhDang.ngayGio(b.getThoiDiemBao()), b.getTrangThai(),
                DinhDang.ngayGio(b.getThoiDiemDuyet()), DinhDang.rong(b.getGhiChuDuyet()),
                kemLich && b.getTrangThai() == TrangThaiBaoBan.CHO_DUYET
                        ? lichHenRepository.findByCaLamIdAndTrangThaiInOrderByThoiGianKhamAsc(ca.getId(), TrangThaiLich.CHUA_DEN)
                              .stream().map(mapper::tu).toList()
                        : List.of());
    }
}
