package vn.btl.datlichkham.service;

import java.time.Clock;
import java.time.LocalDate;
import java.util.List;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vn.btl.datlichkham.common.Loi;
import vn.btl.datlichkham.common.RangBuoc;
import vn.btl.datlichkham.dto.BenhNhanTomTat;
import vn.btl.datlichkham.dto.CanGoiResponse;
import vn.btl.datlichkham.dto.DatHoRequest;
import vn.btl.datlichkham.dto.KetQuaGoiRequest;
import vn.btl.datlichkham.dto.LichHenResponse;
import vn.btl.datlichkham.dto.TaoHoSoRequest;
import vn.btl.datlichkham.entity.BenhNhan;
import vn.btl.datlichkham.entity.KhungGio;
import vn.btl.datlichkham.entity.LichHen;
import vn.btl.datlichkham.entity.LoaiLich;
import vn.btl.datlichkham.entity.NhanhXuLy;
import vn.btl.datlichkham.entity.TrangThaiLich;
import vn.btl.datlichkham.entity.TrangThaiXuLy;
import vn.btl.datlichkham.entity.XuLyBaoBan;
import vn.btl.datlichkham.event.LichHenDaXacNhanEvent;
import vn.btl.datlichkham.repository.BenhNhanRepository;
import vn.btl.datlichkham.repository.LichHenRepository;
import vn.btl.datlichkham.repository.XuLyBaoBanRepository;

/** Nghiep vu cua le tan: dat/doi/huy ho (F04, F05), xac nhan (F08), check-in (F09), khach khong hen (F10), goi dien (F18). */
@Service
public class LeTanService {

    private final BenhNhanRepository benhNhanRepository;
    private final LichHenRepository lichHenRepository;
    private final XuLyBaoBanRepository xuLyBaoBanRepository;
    private final LichHenService lichHenService;
    private final LichHenMapper mapper;
    private final ApplicationEventPublisher events;
    private final Clock clock;

    public LeTanService(BenhNhanRepository benhNhanRepository, LichHenRepository lichHenRepository,
                        XuLyBaoBanRepository xuLyBaoBanRepository, LichHenService lichHenService,
                        LichHenMapper mapper, ApplicationEventPublisher events, Clock clock) {
        this.benhNhanRepository = benhNhanRepository;
        this.lichHenRepository = lichHenRepository;
        this.xuLyBaoBanRepository = xuLyBaoBanRepository;
        this.lichHenService = lichHenService;
        this.mapper = mapper;
        this.events = events;
        this.clock = clock;
    }

    // ------------------------------------------------------------------ ho so

    @Transactional(readOnly = true)
    public List<BenhNhanTomTat> timHoSo(String tuKhoa) {
        if (tuKhoa == null || tuKhoa.isBlank()) return List.of();
        return benhNhanRepository.timKiem("%" + tuKhoa.trim().toLowerCase() + "%").stream()
                .limit(50).map(BenhNhanTomTat::tu).toList();
    }

    /** F10: ho so cho khach den truc tiep, chua co tai khoan. */
    @Transactional
    public BenhNhanTomTat taoHoSo(TaoHoSoRequest r) {
        BenhNhan bn = new BenhNhan();
        bn.setHoTen(r.hoTen().trim());
        bn.setSoDienThoai(r.soDienThoai().trim());
        bn.setEmail(AuthService.rongThanhNull(r.email()) == null ? null : r.email().trim().toLowerCase());
        bn.setNgaySinh(HoSoService.docNgaySinh(r.ngaySinh(), clock));
        bn.setGioiTinh(HoSoService.docGioiTinh(r.gioiTinh()));
        return BenhNhanTomTat.tu(benhNhanRepository.save(bn));
    }

    // ------------------------------------------------------------------ danh sach

    @Transactional(readOnly = true)
    public List<LichHenResponse> danhSach(LocalDate ngay, TrangThaiLich trangThai, Long caLamId, String tuKhoa) {
        LocalDate d = ngay != null ? ngay : LocalDate.now(clock);
        String loc = (tuKhoa == null || tuKhoa.isBlank()) ? null : "%" + tuKhoa.trim().toLowerCase() + "%";
        return lichHenRepository.locChoLeTan(d.atStartOfDay(), d.plusDays(1).atStartOfDay(), trangThai, caLamId, loc)
                .stream().map(mapper::tu).toList();
    }

    /** Danh sach kham cua 1 ca: da check-in, xep theo gio hen roi so thu tu (BR08). */
    @Transactional(readOnly = true)
    public List<LichHenResponse> hangCho(Long caLamId, LocalDate ngay, Long bacSiId) {
        if (caLamId != null) {
            return lichHenRepository.findByCaLamIdAndTrangThaiOrderByThoiGianKhamAscSoThuTuAsc(
                    caLamId, TrangThaiLich.DA_CHECK_IN).stream().map(mapper::tu).toList();
        }
        LocalDate d = ngay != null ? ngay : LocalDate.now(clock);
        return lichHenRepository.locChoLeTan(d.atStartOfDay(), d.plusDays(1).atStartOfDay(),
                        TrangThaiLich.DA_CHECK_IN, null, null).stream()
                .filter(l -> bacSiId == null || (l.getCaLam().getBacSi() != null
                        && l.getCaLam().getBacSi().getId().equals(bacSiId)))
                .map(mapper::tu).toList();
    }

    // ------------------------------------------------------------------ F04, F05 dat/doi/huy ho

    @Transactional
    public LichHenResponse datHo(DatHoRequest r, Long leTanId) {
        BenhNhan bn = layHoSo(r.benhNhanId());
        return mapper.tu(lichHenService.taoLich(bn, r.khungGioId(), r.lyDoKham(), LoaiLich.DAT_TRUOC,
                TrangThaiLich.CHO_XAC_NHAN, leTanId, null));
    }

    @Transactional
    public LichHenResponse doiHo(Long lichId, Long khungGioMoiId) {
        return mapper.tu(lichHenService.doiLich(lichHenService.layLich(lichId), khungGioMoiId, false));
    }

    @Transactional
    public LichHenResponse huyHo(Long lichId, String lyDo, Long leTanId) {
        return mapper.tu(lichHenService.huyLich(lichHenService.layLich(lichId), lyDo, leTanId, false));
    }

    // ------------------------------------------------------------------ F08

    /**
     * CHO_XAC_NHAN -> DA_XAC_NHAN dung 1 lan (F08-1, F08-4), roi phat su kien de TV5 gui thu (F07).
     * phienBan khac ban dang luu -> lich vua bi doi, yeu cau tai lai (F08-2).
     */
    @Transactional
    public LichHenResponse xacNhan(Long lichId, Integer phienBan) {
        LichHen l = lichHenService.layLich(lichId);
        if (phienBan != null && l.getPhienBan() != phienBan) {
            throw Loi.xungDot("LICH_DA_THAY_DOI",
                    "Lịch vừa được thay đổi (có thể bệnh nhân đã đổi giờ). Vui lòng tải lại và đối chiếu giờ mới.");
        }
        if (l.getTrangThai() != TrangThaiLich.CHO_XAC_NHAN) {
            throw Loi.saiTrangThai("Chỉ xác nhận được lịch đang chờ xác nhận (lịch này: " + l.getTrangThai() + ").");
        }
        l.setTrangThai(TrangThaiLich.DA_XAC_NHAN);
        LichHen daLuu = lichHenRepository.saveAndFlush(l);
        events.publishEvent(new LichHenDaXacNhanEvent(daLuu.getId(), daLuu.getPhienBan()));
        return mapper.tu(daLuu);
    }

    // ------------------------------------------------------------------ F09

    /**
     * DA_XAC_NHAN -> DA_CHECK_IN, cap so thu tu = so lon nhat trong ca + 1.
     * Chi check-in trong ngay kham. Check-in lan 2 bi chan vi trang thai da doi (F09-3).
     */
    @Transactional
    public LichHenResponse checkIn(Long lichId) {
        LichHen l = lichHenService.layLich(lichId);
        if (l.getTrangThai() == TrangThaiLich.CHO_XAC_NHAN) {
            throw Loi.saiTrangThai("Lịch chưa được xác nhận. Vui lòng xác nhận trước khi check-in.");
        }
        if (l.getTrangThai() != TrangThaiLich.DA_XAC_NHAN) {
            throw Loi.saiTrangThai("Không check-in được lịch ở trạng thái " + l.getTrangThai() + ".");
        }
        if (!l.getThoiGianKham().toLocalDate().equals(LocalDate.now(clock))) {
            throw Loi.saiTrangThai("Chỉ check-in được trong ngày khám (" + l.getThoiGianKham().toLocalDate() + ").");
        }
        l.setSoThuTu(lichHenRepository.soThuTuLonNhat(l.getCaLam().getId()) + 1);
        l.setTrangThai(TrangThaiLich.DA_CHECK_IN);
        try {
            return mapper.tu(lichHenRepository.saveAndFlush(l));
        } catch (DataIntegrityViolationException e) {
            throw RangBuoc.doiThanhLoi(e); // 2 le tan check-in cung luc trung so
        }
    }

    // ------------------------------------------------------------------ F10

    /**
     * Khach khong hen: chi lay khung CON TRONG cua HOM NAY, nen khong chiem suat nguoi da hen (BR08, F10-1).
     * Lich tao o DA_XAC_NHAN, le tan check-in tiep de cap so [DX].
     */
    @Transactional
    public LichHenResponse khachKhongHen(DatHoRequest r, Long leTanId) {
        BenhNhan bn = layHoSo(r.benhNhanId());
        KhungGio k = lichHenService.layKhung(r.khungGioId());
        if (!k.getCaLam().getNgay().equals(LocalDate.now(clock))) {
            throw Loi.duLieuSai("Khách không hẹn chỉ được xếp vào khung giờ của hôm nay.");
        }
        return mapper.tu(lichHenService.taoLich(bn, r.khungGioId(), r.lyDoKham(), LoaiLich.KHONG_HEN,
                TrangThaiLich.DA_XAC_NHAN, leTanId, null));
    }

    // ------------------------------------------------------------------ F18 goi dien

    @Transactional(readOnly = true)
    public List<CanGoiResponse> canGoi(TrangThaiXuLy trangThai) {
        List<TrangThaiXuLy> loc = trangThai != null ? List.of(trangThai)
                : List.of(TrangThaiXuLy.CAN_GOI, TrangThaiXuLy.CHUA_LIEN_LAC_DUOC);
        return xuLyBaoBanRepository.findByNhanhAndTrangThaiInOrderByIdAsc(NhanhXuLy.GOI_DIEN, loc).stream()
                .map(this::tuXuLy).toList();
    }

    /**
     * Ghi ket qua goi. CHUA_LIEN_LAC_DUOC: giu viec can goi, khong ghi da hen lai (F18-3).
     * huyLich = true: huy luon lich (benh nhan dong y huy / hen ngay khac).
     */
    @Transactional
    public CanGoiResponse ghiKetQuaGoi(Long xuLyId, KetQuaGoiRequest r, Long leTanId) {
        XuLyBaoBan x = xuLyBaoBanRepository.findById(xuLyId)
                .orElseThrow(() -> Loi.khongTimThay("Không tìm thấy việc cần gọi."));
        if (x.getNhanh() != NhanhXuLy.GOI_DIEN) {
            throw Loi.saiTrangThai("Lịch này thuộc nhánh hủy và gửi email, không cần gọi.");
        }
        if (r.ketQua() != TrangThaiXuLy.DA_LIEN_HE && r.ketQua() != TrangThaiXuLy.CHUA_LIEN_LAC_DUOC) {
            throw Loi.duLieuSai("Kết quả gọi chỉ là DA_LIEN_HE hoặc CHUA_LIEN_LAC_DUOC.");
        }
        x.setTrangThai(r.ketQua());
        x.setGhiChu(AuthService.rongThanhNull(r.ghiChu()));
        x.setNguoiXuLyId(leTanId);
        if (Boolean.TRUE.equals(r.huyLich()) && x.getLichHen().getTrangThai().chuaDen()) {
            lichHenService.huyLich(x.getLichHen(), "Bác sĩ bận đột xuất, lễ tân đã liên hệ", leTanId, false);
        }
        return tuXuLy(xuLyBaoBanRepository.save(x));
    }

    private CanGoiResponse tuXuLy(XuLyBaoBan x) {
        return new CanGoiResponse(x.getId(), x.getBaoBanId(), x.getPhutBaoTruoc(), x.getTrangThai(),
                x.getGhiChu() == null ? "" : x.getGhiChu(), mapper.tu(x.getLichHen()));
    }

    private BenhNhan layHoSo(Long id) {
        return benhNhanRepository.findById(id).orElseThrow(() -> Loi.khongTimThay("Không tìm thấy hồ sơ bệnh nhân."));
    }
}
