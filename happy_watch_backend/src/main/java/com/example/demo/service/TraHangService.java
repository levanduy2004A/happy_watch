package com.example.demo.service;

import com.example.demo.TrangThai;
import com.example.demo.appException.AppException;
import com.example.demo.dto.*;
import com.example.demo.model.*;
import com.example.demo.repository.*;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import static com.example.demo.jwt.JwtTokenProvider.getCurrentTokenInfo;

@Service
@RequiredArgsConstructor
public class TraHangService {
    @Autowired
    private TraHangRepository traHangRepository;
    @Autowired
    private ChiTietTraHangRepository chiTietTraHangRepository;
    @Autowired
    private HoaDonRepository hoaDonRepository;
    @Autowired
    private SanPhamService sanPhamService;
    @Autowired
    private HinhAnhChiTietRepository hinhAnhChiTietRepository;
    @Autowired
    private NguoiDungRepository nguoiDungRepository;
    @Autowired
    private ChiTietSanPhamRepository chiTietSanPhamRepository;
    @Autowired
    private HoaDonService hoaDonService;
    @Autowired
    private ChiTietHoaDonRepository chiTietHoaDonRepository;


    @Transactional
    public TraHang addTraHang(TraHangDTO traHangDTO, String ghiChu) {
        Map<String, Object> token = getCurrentTokenInfo();
        Long idKhachHang = ((Integer) token.get("id")).longValue();

        // Lấy thông tin khách hàng từ token
        NguoiDung nhanVien = nguoiDungRepository.findById(idKhachHang)
                .orElseThrow(() -> new IllegalArgumentException("Người dùng không tồn tại với ID: " + idKhachHang));

        // Kiểm tra hóa đơn
        HoaDon hoaDon = hoaDonRepository.findByMa(traHangDTO.getMaHoaDon())
                .orElseThrow(() -> new IllegalArgumentException("Hóa đơn không tồn tại với mã: " + traHangDTO.getMaHoaDon()));

        // Kiểm tra nếu đã tồn tại trả hàng cho hóa đơn này
        if (traHangRepository.existsByHoaDon(hoaDon)) {
            throw new IllegalArgumentException("Hóa đơn này đã tồn tại trả hàng. Không thể trả hàng lần nữa!");
        }
        if (!hoaDon.getTrangThai().equalsIgnoreCase(TrangThai.HOAN_THANH.getDescription())) {
            throw new IllegalArgumentException("Chưa đủ điều kiện trả hàng, hóa đơn chưa được hoàn thành");
        }
        // Tạo đối tượng TraHang
        TraHang traHang = new TraHang();
        String maTraHang = "TRA-" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));
        traHang.setMaTraHang(maTraHang);
        traHang.setNgayTraHang(LocalDateTime.now());
        traHang.setHoaDon(hoaDon);
        traHang.setNhanVien(nhanVien);
        traHang.setGhiChu(ghiChu != null && !ghiChu.trim().isEmpty() ? ghiChu : "Cập nhật tự động");
        traHang.setTrangThai(TrangThai.DA_HOAN.getDescription());
        traHangRepository.save(traHang);

        // Lưu chi tiết trả hàng và cập nhật số lượng
        List<ChiTietTraHang> chiTietTraHangList = traHangDTO.getChiTietTraHangList()
                .stream()
                .map(chiTietDTO -> {
                    // Lấy thông tin chi tiết sản phẩm
                    ChiTietSanPham chiTietSanPham = chiTietSanPhamRepository.findById(chiTietDTO.getIdChiTietSanPham())
                            .orElseThrow(() -> new IllegalArgumentException("Chi tiết sản phẩm không tồn tại với ID: " + chiTietDTO.getIdChiTietSanPham()));

                    // Lấy chi tiết hóa đơn
                    ChiTietHoaDon chiTietHoaDon = chiTietHoaDonRepository.findByHoaDonAndChiTietSanPham(hoaDon, chiTietSanPham)
                            .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy Chi tiết hóa đơn với sản phẩm ID: " + chiTietDTO.getIdChiTietSanPham()));

                    // Kiểm tra và cập nhật số lượng trả
                    int soLuongMoi = chiTietHoaDon.getSoLuong() - chiTietDTO.getSoLuongTra();
                    if (soLuongMoi < 0) {
                        throw new IllegalArgumentException("Số lượng trả vượt quá số lượng trong hóa đơn!");
                    }

                    // Nếu số lượng trả = số lượng mua, xóa ChiTietHoaDon
                    if (soLuongMoi == 0) {
                        chiTietHoaDonRepository.delete(chiTietHoaDon);
                    } else {
                        chiTietHoaDon.setSoLuong(soLuongMoi);
                        chiTietHoaDonRepository.save(chiTietHoaDon);
                    }

                    // Cộng lại số lượng cho ChiTietSanPham
                    chiTietSanPham.setSoLuong(chiTietSanPham.getSoLuong() + chiTietDTO.getSoLuongTra());
                    chiTietSanPhamRepository.save(chiTietSanPham);

                    // Tính giá trị hoàn trả
                    BigDecimal giaTungSanPham = chiTietHoaDon.getGiaTungSanPham();
                    int soLuongTra = chiTietDTO.getSoLuongTra();
                    BigDecimal giaTriHoan = giaTungSanPham.multiply(BigDecimal.valueOf(soLuongTra));

                    // Tạo chi tiết trả hàng
                    ChiTietTraHang chiTiet = new ChiTietTraHang();
                    chiTiet.setTraHang(traHang);
                    chiTiet.setChiTietSanPham(chiTietSanPham);
                    chiTiet.setSoLuongTra(soLuongTra);
                    chiTiet.setGhiChu(chiTietDTO.getGhiChu());
                    chiTiet.setGiaTriHoan(giaTriHoan);
                    return chiTiet;
                })
                .collect(Collectors.toList());

        chiTietTraHangRepository.saveAll(chiTietTraHangList);
        boolean hoaDonKhongConSanPham = chiTietHoaDonRepository.countByHoaDon(hoaDon) == 0;
        BigDecimal giaHoaDonCu = hoaDon.getGia();
        BigDecimal giaMoi = hoaDonKhongConSanPham ? BigDecimal.ZERO : hoaDonService.tinhGiaHoaDon(hoaDon.getId());// chưa ship chưa km
        BigDecimal phiShip = hoaDonKhongConSanPham ? BigDecimal.ZERO : Optional.ofNullable(hoaDon.getPhiShip()).orElse(BigDecimal.ZERO);
        BigDecimal giamGia = hoaDonKhongConSanPham ? BigDecimal.ZERO : calculateDiscount1(hoaDon.getKhuyenMaiHoaDon(), giaMoi);//chưa ship đã km

        // Tính giá trị hoàn trả theo điều kiện khuyến mãi
        BigDecimal giaTriHoanTra;
        if (kiemTraDieuKienKhuyenMai(hoaDon)) {
            // Giá trị sau khi áp dụng khuyến mãi
            giaTriHoanTra = (giaHoaDonCu.subtract(giaMoi.subtract(giamGia))).subtract(phiShip); //giá hđ - chưa ship chưa km-
        } else {
            // Giá trị không áp dụng khuyến mãi
            giaTriHoanTra = (giaHoaDonCu.subtract(giaMoi)).subtract(phiShip);
        }

        traHang.setTongGiaTriHoan(giaTriHoanTra);
        traHangRepository.save(traHang);

        // Cập nhật tổng giá trị hóa đơn
        BigDecimal tongTienMoi =hoaDonKhongConSanPham ?giaMoi.subtract(giamGia): giaMoi.subtract(giamGia).add(hoaDon.getPhiShip());
        hoaDon.setGia(tongTienMoi);
        hoaDon.setPhiShip(phiShip);
        hoaDon.setTrangThai(TrangThai.DA_HOAN.getDescription());
        hoaDonRepository.save(hoaDon);

        // Thêm lịch sử trạng thái
        hoaDonService.themLichSuTrangThai(hoaDon, nhanVien, TrangThai.DA_HOAN.getDescription(), ghiChu);

        return traHang;
    }
    public boolean kiemTraDieuKienKhuyenMai(HoaDon hoaDon) {
        if (hoaDon == null || hoaDon.getKhuyenMaiHoaDon() == null) {
            return false; // Không có khuyến mãi hoặc hóa đơn không hợp lệ
        }

        KhuyenMaiHoaDon khuyenMai = hoaDon.getKhuyenMaiHoaDon();
        BigDecimal giaTriHoaDon = hoaDon.getGia(); // Giả sử có phương thức getGia() để lấy giá trị hóa đơn

        // Kiểm tra nếu giá trị hóa đơn >= khuyenMaiTuGia
        if (khuyenMai.getKhuyenMaiTuGia() != null && giaTriHoaDon != null) {
            return giaTriHoaDon.compareTo(khuyenMai.getKhuyenMaiTuGia()) >= 0;
        }

        return false; // Giá trị hóa đơn không đủ điều kiện áp dụng khuyến mãi
    }
    private BigDecimal calculateDiscount1(KhuyenMaiHoaDon khuyenMaiHoaDon, BigDecimal giaTriHoaDon) {
        if (khuyenMaiHoaDon == null || giaTriHoaDon == null || giaTriHoaDon.compareTo(BigDecimal.ZERO) <= 0) {
            return BigDecimal.ZERO;
        }

        BigDecimal giaTriDuDieuKien = getEligibleAmountForDiscount(giaTriHoaDon, khuyenMaiHoaDon);
        if (giaTriDuDieuKien.compareTo(BigDecimal.ZERO) <= 0) {
            return BigDecimal.ZERO;
        }

        // Kiểm tra loại khuyến mãi
        String loaiKhuyenMai = khuyenMaiHoaDon.getLoaiKhuyenMai();
        if ("phan tram".equalsIgnoreCase(loaiKhuyenMai)) {
            // Giảm giá theo phần trăm
            BigDecimal phanTramGiamGia = BigDecimal.valueOf(khuyenMaiHoaDon.getPhanTramGiamGia());
            if (phanTramGiamGia == null || phanTramGiamGia.compareTo(BigDecimal.ZERO) <= 0) {
                return BigDecimal.ZERO;
            }
            // Tính tỷ lệ giảm giá mà không dùng RoundingMode
            BigDecimal tyLeGiam = phanTramGiamGia.divide(BigDecimal.valueOf(100)); // Không cần làm tròn
            BigDecimal tienGiamGia = giaTriDuDieuKien.multiply(tyLeGiam);
            return tienGiamGia.setScale(0, BigDecimal.ROUND_FLOOR); // Làm tròn xuống sử dụng BigDecimal.ROUND_FLOOR

        } else if ("so tien".equalsIgnoreCase(loaiKhuyenMai)) {
            // Giảm giá theo số tiền
            BigDecimal soTienGiam = khuyenMaiHoaDon.getSoTienGiam();
            if (soTienGiam == null || soTienGiam.compareTo(BigDecimal.ZERO) <= 0) {
                return BigDecimal.ZERO;
            }
            // Không giảm quá phần giá trị đủ điều kiện
            return soTienGiam.min(giaTriDuDieuKien);
        }

        // Nếu không khớp loại khuyến mãi, trả về 0
        return BigDecimal.ZERO;
    }
    private BigDecimal getEligibleAmountForDiscount(BigDecimal giaTriHoaDon, KhuyenMaiHoaDon khuyenMaiHoaDon) {
        if (khuyenMaiHoaDon == null || giaTriHoaDon == null || giaTriHoaDon.compareTo(BigDecimal.ZERO) <= 0) {
            return BigDecimal.ZERO;
        }

        // Lấy ngưỡng giá trị đủ điều kiện từ khuyến mãi
        BigDecimal nguongDieuKien = khuyenMaiHoaDon.getKhuyenMaiTuGia();
        if (nguongDieuKien == null || nguongDieuKien.compareTo(BigDecimal.ZERO) <= 0) {
            return giaTriHoaDon;
        }

        // Chỉ phần giá trị vượt qua ngưỡng được áp dụng
        return giaTriHoaDon.compareTo(nguongDieuKien) >= 0 ? giaTriHoaDon : BigDecimal.ZERO;
    }

    public TraHangDTO getTraHangByMaHoaDon(String maHoaDon) {
        // Tìm hóa đơn theo mã
        HoaDon hoaDon = hoaDonRepository.findByMa(maHoaDon)
                .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy hóa đơn với mã: " + maHoaDon));

        // Lấy phiếu trả hàng liên quan đến hóa đơn
        TraHang traHang = traHangRepository.findByHoaDon(hoaDon)
                .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy phiếu trả hàng cho hóa đơn: " + maHoaDon));

        // Map phiếu trả hàng sang DTO
        TraHangDTO traHangDTO = new TraHangDTO();
        traHangDTO.setMaTraHang(traHang.getMaTraHang());
        traHangDTO.setNgayTraHang(traHang.getNgayTraHang());
        traHangDTO.setTongGiaTriHoan(traHang.getTongGiaTriHoan());
        traHangDTO.setGhiChu(traHang.getGhiChu());
        traHangDTO.setKhachHang(hoaDon.getNguoiDung().getTen());
        traHangDTO.setTenNguoiNhan(hoaDon.getTenNguoiNhan());
        traHangDTO.setTinhThanhPho(hoaDon.getTinhThanhPho());
        traHangDTO.setQuanHuyen(hoaDon.getQuanHuyen());
        traHangDTO.setXaPhuongThiTran(hoaDon.getXaPhuongThiTran());
        traHangDTO.setDiaChiCuThe(hoaDon.getDiaChiCuThe());
        traHangDTO.setDienThoai(hoaDon.getDienThoai());
        traHangDTO.setTrangThai(traHang.getTrangThai());

        // Map danh sách chi tiết trả hàng sang DTO
        List<ChiTietTraHangDTO> chiTietTraHangDTOList = traHang.getChiTietTraHangList().stream()
                .map(chiTiet -> {
                    ChiTietTraHangDTO chiTietDTO = new ChiTietTraHangDTO();

                    // Lấy thông tin chi tiết sản phẩm
                    ChiTietSanPham chiTietSanPham = chiTiet.getChiTietSanPham();
                    if (chiTietSanPham == null) {
                        throw new IllegalArgumentException("Không tìm thấy thông tin chi tiết sản phẩm cho ID: " + chiTiet.getId());
                    }

                    // Tạo ChiTietSanPhamDayDuDTO
                    ChiTietSanPhamDayDuDTO chiTietSanPhamDTO = new ChiTietSanPhamDayDuDTO();
                    chiTietSanPhamDTO.setId(chiTietSanPham.getId());
                    chiTietSanPhamDTO.setMa(chiTietSanPham.getMa());
                    chiTietSanPhamDTO.setTenSanPham(chiTietSanPham.getSanPham().getTen());
                    SanPham sanPham = chiTietSanPham.getSanPham();
                    chiTietSanPhamDTO.setGia(chiTietSanPham.getGia());
                    KhuyenMai khuyenMai = chiTietSanPham.getKhuyenMai();
                    if (khuyenMai != null) {
                        BigDecimal giaSauGiam = sanPhamService.tinhGiaSauGiam(chiTietSanPhamDTO.getGia(), khuyenMai);
                        System.out.println("Gia sau giam: " + giaSauGiam); // Kiểm tra giá sau giảm
                        chiTietSanPhamDTO.setGiaSauGiam(giaSauGiam);
                    } else {
                        chiTietSanPhamDTO.setGiaSauGiam(chiTietSanPhamDTO.getGia());
                    }
                    chiTietSanPhamDTO.setKichThuoc(chiTietSanPham.getKichThuoc());
                    chiTietSanPhamDTO.setChongNuoc(chiTietSanPham.getChongNuoc());
                    chiTietSanPhamDTO.setXuatXu(chiTietSanPham.getXuatXu());
                    chiTietSanPhamDTO.setBaoHanh(chiTietSanPham.getBaoHanh());
                    chiTietSanPhamDTO.setSoLuong(chiTietSanPham.getSoLuong());
                    chiTietSanPhamDTO.setCanNang(chiTietSanPham.getCanNang());
                    chiTietSanPhamDTO.setMauSac(chiTietSanPham.getMauSac().getTen());
                    chiTietSanPhamDTO.setLoaiMay(chiTietSanPham.getLoaiMay().getTen());
                    chiTietSanPhamDTO.setChatLieuVo(chiTietSanPham.getChatLieuVo().getTen());
                    chiTietSanPhamDTO.setChatLieuDay(chiTietSanPham.getChatLieuDay().getTen());
                    chiTietSanPhamDTO.setLoaiKinh(chiTietSanPham.getLoaiKinh().getTen());
                    chiTietSanPhamDTO.setHinhDang(chiTietSanPham.getHinhDang().getTen());
                    chiTietSanPhamDTO.setGioiTinh(chiTietSanPham.getSanPham().getGioiTinh().getTen());
                    chiTietSanPhamDTO.setMoTaChiTiet(chiTietSanPham.getMoTa());
                    chiTietSanPhamDTO.setThuongHieu(chiTietSanPham.getSanPham().getThuongHieu().getTen());

                    // Lấy hình ảnh đầu tiên của chi tiết sản phẩm
                    List<String> hinhAnhs = hinhAnhChiTietRepository.getHinhAnhsByIdChiTietSanPham(chiTietSanPham.getId());
                    String hinhAnhDauTien = hinhAnhs.isEmpty() ? null : hinhAnhs.get(0);
                    chiTietSanPhamDTO.setHinhAnhUrls(Collections.singletonList(hinhAnhDauTien));

                    // Gán vào DTO chi tiết trả hàng
                    chiTietDTO.setIdChiTietSanPham(chiTietSanPham.getId());
                    chiTietDTO.setSoLuongTra(chiTiet.getSoLuongTra());
                    chiTietDTO.setGiaTriHoan(chiTiet.getGiaTriHoan());
                    chiTietDTO.setGhiChu(chiTiet.getGhiChu());
                    chiTietDTO.setHinhAnh(hinhAnhDauTien);

                    // Gán ChiTietSanPhamDayDuDTO vào ChiTietTraHangDTO
                    chiTietDTO.setChiTietSanPhamDayDuDTO(chiTietSanPhamDTO);

                    return chiTietDTO;
                })
                .collect(Collectors.toList());
        traHangDTO.setChiTietTraHangList(chiTietTraHangDTOList);

        return traHangDTO;
    }
    public KetQuaHoanTraDTO tinhGiaTriHoan(List<ChiTietHoaDonTraHangDTO> chiTietHoaDonTraHangDTOList, String maHD) {
        BigDecimal giaTriHoanTra = BigDecimal.ZERO;
        String khuyenMaiThongTin = "Không có";

        // Tìm hóa đơn từ mã hóa đơn
        HoaDon hoaDon = hoaDonRepository.findByMa(maHD)
                .orElseThrow(() -> new IllegalArgumentException("Hóa đơn không tồn tại với mã: " + maHD));
        System.out.println("Thông tin hóa đơn: " + hoaDon);

        List<ChiTietHoaDon> chiTietHoaDonList = chiTietHoaDonRepository.findByHoaDon(hoaDon);
        BigDecimal tongGiaSauKhiTraHang = BigDecimal.ZERO;

        for (ChiTietHoaDon chiTietHoaDon : chiTietHoaDonList) {
            Long idChiTietHoaDon = chiTietHoaDon.getId();
            Integer soLuongGoc = chiTietHoaDon.getSoLuong();
            System.out.println("ID chi tiết hóa đơn: " + idChiTietHoaDon + ", Số lượng gốc: " + soLuongGoc);

            Optional<ChiTietHoaDonTraHangDTO> chiTietTraOpt = chiTietHoaDonTraHangDTOList.stream()
                    .filter(cthDTO -> cthDTO.getIdChiTietHoaDon().equals(idChiTietHoaDon))
                    .findFirst();

            int soLuongTra = chiTietTraOpt.map(ChiTietHoaDonTraHangDTO::getSoLuongTra).orElse(0);
            int soLuongConLai = soLuongGoc - soLuongTra;

            System.out.println("Số lượng trả: " + soLuongTra + ", Số lượng còn lại: " + soLuongConLai);

            if (soLuongConLai > 0) {
                BigDecimal giaTungSanPham = chiTietHoaDon.getGiaTungSanPham();
                BigDecimal giaTriConLai = giaTungSanPham.multiply(BigDecimal.valueOf(soLuongConLai));
                tongGiaSauKhiTraHang = tongGiaSauKhiTraHang.add(giaTriConLai);

                System.out.println("Giá từng sản phẩm: " + giaTungSanPham + ", Giá trị còn lại: " + giaTriConLai);
            }
        }

        System.out.println("Tổng giá sau khi trả hàng: " + tongGiaSauKhiTraHang);

        BigDecimal phiShip = Optional.ofNullable(hoaDon.getPhiShip()).orElse(BigDecimal.ZERO);
        BigDecimal tongGiaTruocKhuyenMai = tongGiaSauKhiTraHang;
        BigDecimal giaTriConLaiSauKhuyenMai = tongGiaTruocKhuyenMai; // Mặc định bằng tổng giá trước khuyến mãi
        System.out.println("Tổng giá trước khuyến mãi : " + tongGiaTruocKhuyenMai);

        KhuyenMaiHoaDon khuyenMaiHoaDon = hoaDon.getKhuyenMaiHoaDon();

        if (khuyenMaiHoaDon != null && tongGiaTruocKhuyenMai.compareTo(khuyenMaiHoaDon.getKhuyenMaiTuGia()) >= 0) {
            String loaiKhuyenMai = khuyenMaiHoaDon.getLoaiKhuyenMai();

            System.out.println("Loại khuyến mãi: " + loaiKhuyenMai);

            if ("phan tram".equalsIgnoreCase(loaiKhuyenMai)) {
                BigDecimal phanTramGiamGia = BigDecimal.valueOf(khuyenMaiHoaDon.getPhanTramGiamGia());
                BigDecimal tyLeGiam = phanTramGiamGia.divide(BigDecimal.valueOf(100));
                BigDecimal tienGiamGia = giaTriConLaiSauKhuyenMai.multiply(tyLeGiam);
                giaTriConLaiSauKhuyenMai = giaTriConLaiSauKhuyenMai.subtract(tienGiamGia).add(phiShip);
                khuyenMaiThongTin = "Giảm " + phanTramGiamGia.stripTrailingZeros().toPlainString() + "%: " + tienGiamGia.stripTrailingZeros().toPlainString()+ "/ cho đơn từ: "+khuyenMaiHoaDon.getKhuyenMaiTuGia().stripTrailingZeros().toPlainString();
                System.out.println("Giá trị còn lại sau khuyến mãi phần trăm: " + giaTriConLaiSauKhuyenMai);

                System.out.println("Giảm theo phần trăm: " + phanTramGiamGia + "%, Tiền giảm: " + tienGiamGia);
            } else if ("so tien".equalsIgnoreCase(loaiKhuyenMai)) {
                BigDecimal soTienGiam = khuyenMaiHoaDon.getSoTienGiam();
                giaTriConLaiSauKhuyenMai = giaTriConLaiSauKhuyenMai.subtract(soTienGiam.min(giaTriConLaiSauKhuyenMai)).add(phiShip);
                khuyenMaiThongTin = "Giảm: " + soTienGiam.stripTrailingZeros().toPlainString()+ "/ cho đơn từ: "+khuyenMaiHoaDon.getKhuyenMaiTuGia().stripTrailingZeros().toPlainString();
                System.out.println("Giảm theo số tiền: " + soTienGiam);
                System.out.println("Giá trị còn lại sau khuyến mãi số tiền: " + giaTriConLaiSauKhuyenMai);
            }
            giaTriHoanTra = hoaDon.getGia().subtract(giaTriConLaiSauKhuyenMai);
            System.out.println("Giá hóa đơn: " + hoaDon.getGia());
            System.out.println("Giá trị còn lại sau khuyến mãi: " + giaTriConLaiSauKhuyenMai);
            System.out.println("Giá trị hoàn trả sau khuyến mãi: " + giaTriHoanTra);
        } else if (khuyenMaiHoaDon != null) {
            khuyenMaiThongTin = "Không đủ điều kiện";
            giaTriHoanTra = hoaDon.getGia().subtract(tongGiaTruocKhuyenMai).subtract(phiShip);
            System.out.println("Khuyến mãi không đủ điều kiện. Giá trị hoàn trả: " + giaTriHoanTra);
        } else {
            khuyenMaiThongTin = "Không có";
            giaTriHoanTra = hoaDon.getGia().subtract(tongGiaTruocKhuyenMai).subtract(phiShip);

            System.out.println("Không có khuyến mãi. Giá trị hoàn trả: " + giaTriHoanTra);
        }

        String giaTriHoanTraMoi;
        if (giaTriHoanTra.compareTo(BigDecimal.ZERO) < 0) {
            giaTriHoanTraMoi = "Tiền hoàn trả vượt quá số tiền đã mua";
        } else {
            giaTriHoanTraMoi = giaTriHoanTra.stripTrailingZeros().toPlainString() + "";
        }
        if (tongGiaSauKhiTraHang.compareTo(BigDecimal.ZERO) == 0) {
            giaTriHoanTraMoi = hoaDon.getGia().stripTrailingZeros().toPlainString() + "";
        }

        return new KetQuaHoanTraDTO(tongGiaSauKhiTraHang, giaTriHoanTraMoi, khuyenMaiThongTin, phiShip, giaTriConLaiSauKhuyenMai);
    }

}
