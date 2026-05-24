package com.example.demo.service;

import com.example.demo.TrangThai;
import com.example.demo.appException.AppException;
import com.example.demo.dto.ChiTietHoaDonDTO;
import com.example.demo.dto.HoaDonResponseDTO;
import com.example.demo.model.*;
import com.example.demo.repository.*;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class ChiTietHoaDonService {

    @Autowired
    private ChiTietHoaDonRepository chiTietHoaDonRepository;
    @Autowired
    private KhuyenMaiHoaDonRepository khuyenMaiHoaDonRepository;
    @Autowired
    private HoaDonRepository hoaDonRepository;
    @Autowired
    private ChiTietSanPhamRepository chiTietSanPhamRepository;
    @Autowired
    private KhuyenMaiRepository khuyenMaiRepository;
    @Autowired
    private NguoiDungRepository nguoiDungRepository;
    @Autowired
    private SanPhamRepository sanPhamRepository;
    @Autowired
    private GioHangRepository gioHangRepository;
    @Autowired
    private SanPhamService sanPhamService;
    @Autowired
    HoaDonService hoaDonService;
    @Autowired
    ChiTietGioHangRepository chiTietGioHangRepository;
    @Autowired
    DiaChiRepository diaChiRepository;
    @Autowired
    private HinhAnhChiTietRepository hinhAnhChiTietRepository;

    public List<ChiTietHoaDonDTO> getAllChiTietHoaDonWithDetails() {
        List<ChiTietHoaDonDTO> chiTietHoaDonDTOS = chiTietHoaDonRepository.findAllChiTietHoaDon();
        List<ChiTietHoaDonDTO> result = new ArrayList<>();

        for (ChiTietHoaDonDTO chiTietHoaDonDTO : chiTietHoaDonDTOS) {
            ChiTietHoaDonDTO dto = new ChiTietHoaDonDTO();
            dto.setChiTietHoaDonId(chiTietHoaDonDTO.getChiTietHoaDonId());
            dto.setHoaDonId(chiTietHoaDonDTO.getHoaDonId());

            BigDecimal slsp = BigDecimal.valueOf(chiTietHoaDonDTO.getSoLuong());
            BigDecimal giasp = chiTietHoaDonDTO.getGiaSanPham();
            BigDecimal giaa = slsp.multiply(giasp);

            dto.setTongTienChiTietHoaDon(giaa);
            dto.setSanPhamId(chiTietHoaDonDTO.getSanPhamId());
            dto.setMaSanPham(chiTietHoaDonDTO.getMaSanPham());
            dto.setTenSanPham(chiTietHoaDonDTO.getTenSanPham());
            dto.setGiaSanPham(chiTietHoaDonDTO.getGiaSanPham());
            dto.setKhuyenMaiId(chiTietHoaDonDTO.getKhuyenMaiId());
            dto.setChiTietSanPhamId(chiTietHoaDonDTO.getChiTietSanPhamId());
            dto.setMaSanPhamChiTiet(chiTietHoaDonDTO.getMaSanPham());
            dto.setCanNang(chiTietHoaDonDTO.getCanNang());
            dto.setChatLieuDaySanPham(chiTietHoaDonDTO.getChatLieuDaySanPham());
            dto.setChatLieuVoSanPham(chiTietHoaDonDTO.getChatLieuVoSanPham());
            dto.setHinhDangSanPham(chiTietHoaDonDTO.getHinhDangSanPham());
            dto.setLoaiKinhSanPham(chiTietHoaDonDTO.getLoaiKinhSanPham());
            dto.setLoaiMaySanPham(chiTietHoaDonDTO.getLoaiMaySanPham());
            dto.setMauSacSanPham(chiTietHoaDonDTO.getMauSacSanPham());
            dto.setSoLuong(chiTietHoaDonDTO.getSoLuong());
            dto.setGiaTungSanPham(chiTietHoaDonDTO.getGiaTungSanPham());

            List<String> hinhAnhData = hinhAnhChiTietRepository.getHinhAnhsByIdChiTietSanPham(chiTietHoaDonDTO.getChiTietSanPhamId());
            dto.setHinhAnh(hinhAnhData.get(0));

            result.add(dto);
        }

        return result; // Trả về danh sách ChiTietHoaDonDTO không phân trang
    }


    public Optional<ChiTietHoaDonDTO> getChiTietHoaDonById(Long id) {
        Optional<ChiTietHoaDonDTO> chiTietHoaDonOptional = chiTietHoaDonRepository.findChiTietHoaDonDTOById(id);
        if (chiTietHoaDonOptional.isPresent()) {
            ChiTietHoaDonDTO dto = new ChiTietHoaDonDTO();
            dto.setChiTietHoaDonId(chiTietHoaDonOptional.get().getChiTietHoaDonId());
            dto.setHoaDonId(chiTietHoaDonOptional.get().getHoaDonId());
            BigDecimal slsp = BigDecimal.valueOf(chiTietHoaDonOptional.get().getSoLuong()) ;
            BigDecimal giasp = chiTietHoaDonOptional.get().getGiaSanPham();
            BigDecimal giaa = slsp.multiply(giasp);
            dto.setTongTienChiTietHoaDon(giaa);
            dto.setSanPhamId(chiTietHoaDonOptional.get().getSanPhamId());
            dto.setMaSanPham(chiTietHoaDonOptional.get().getMaSanPham());
            dto.setTenSanPham(chiTietHoaDonOptional.get().getTenSanPham());
            dto.setGiaSanPham(chiTietHoaDonOptional.get().getGiaSanPham());
            dto.setKhuyenMaiId(chiTietHoaDonOptional.get().getKhuyenMaiId());
            dto.setChiTietSanPhamId(chiTietHoaDonOptional.get().getChiTietSanPhamId());
            dto.setMaSanPhamChiTiet(chiTietHoaDonOptional.get().getMaSanPhamChiTiet());
            dto.setChatLieuDaySanPham(chiTietHoaDonOptional.get().getChatLieuDaySanPham());
            dto.setChatLieuVoSanPham(chiTietHoaDonOptional.get().getChatLieuVoSanPham());
            dto.setHinhDangSanPham(chiTietHoaDonOptional.get().getHinhDangSanPham());
            dto.setLoaiKinhSanPham(chiTietHoaDonOptional.get().getLoaiKinhSanPham());
            dto.setLoaiMaySanPham(chiTietHoaDonOptional.get().getLoaiMaySanPham());
            dto.setMauSacSanPham(chiTietHoaDonOptional.get().getMauSacSanPham());
            dto.setSoLuong(chiTietHoaDonOptional.get().getSoLuong());
            dto.setCanNang(chiTietHoaDonOptional.get().getCanNang());
            dto.setGiaTungSanPham(chiTietHoaDonOptional.get().getGiaTungSanPham());
            List<String> hinhAnhData = hinhAnhChiTietRepository.getHinhAnhsByIdChiTietSanPham(chiTietHoaDonOptional.get().getChiTietSanPhamId());
            dto.setHinhAnh(hinhAnhData.get(0));

            return Optional.of(dto);
        }
        return Optional.empty();
    }

    public Map<String, Object> getChiTietHoaDon(Long idHD) {
        // Gọi repository để lấy danh sách ChiTietHoaDonDTO cho ID hóa đơn
        List<ChiTietHoaDonDTO> chiTietHoaDonDTOList = chiTietHoaDonRepository.findAllChiTietHoaDonDTOByIdHoaDon(idHD);
        // Tạo danh sách để lưu các ChiTietHoaDonDTO đã tính toán
        List<ChiTietHoaDonDTO> result = new ArrayList<>();
        // Tạo biến để tính tổng tiền của toàn bộ chi tiết hóa đơn
        BigDecimal tongTienHoaDon = BigDecimal.ZERO;
        Optional<HoaDon> hoaDon = hoaDonRepository.findById(idHD);
        // Duyệt qua danh sách chi tiết hóa đơn
        for (ChiTietHoaDonDTO chiTietHoaDon : chiTietHoaDonDTOList) {
            ChiTietHoaDonDTO dto = new ChiTietHoaDonDTO();
            dto.setChiTietHoaDonId(chiTietHoaDon.getChiTietHoaDonId());
            dto.setHoaDonId(chiTietHoaDon.getHoaDonId());

            // Tính tổng tiền cho mỗi chi tiết hóa đơn
            BigDecimal slsp = BigDecimal.valueOf(chiTietHoaDon.getSoLuong());
            BigDecimal giasp = chiTietHoaDon.getGiaTungSanPham();
            BigDecimal tongTienChiTiet = slsp.multiply(giasp).setScale(0,BigDecimal.ROUND_HALF_UP);
            dto.setTongTienChiTietHoaDon(tongTienChiTiet);
            ChiTietSanPham chiTietSanPham = chiTietSanPhamRepository.findById(chiTietHoaDon.getChiTietSanPhamId())
                    .orElseThrow(() -> new AppException(404, "Không tìm thấy chi tiết sản phẩm với ID: " + chiTietHoaDon.getChiTietSanPhamId()));
            dto.setMaCTSP(chiTietSanPham.getMa()); // Gán mã CTSP
            dto.setGioiTinh(chiTietSanPham.getSanPham().getGioiTinh().getTen());
            dto.setSanPhamId(chiTietHoaDon.getSanPhamId());
            dto.setMaSanPham(chiTietHoaDon.getMaSanPham());
            dto.setTenSanPham(chiTietHoaDon.getTenSanPham());
            dto.setGiaSanPham(chiTietHoaDon.getGiaSanPham());
            KhuyenMai khuyenMai = chiTietSanPham.getKhuyenMai();
            // Kiểm tra nếu khuyến mãi có tồn tại
            if (khuyenMai != null) {
                dto.setKhuyenMaiId(khuyenMai.getId());
                 dto.setGiaSauGiam(sanPhamService.tinhGiaSauGiam(dto.getGiaSanPham(), khuyenMai));
            } else {
                // Nếu không có khuyến mãi, trả về giá trị trống hoặc xử lý theo yêu cầu
                dto.setKhuyenMaiId(null);
                dto.setGiaSauGiam(dto.getGiaSanPham()); // Giả sử giá sau giảm là giá gốc
            }

            dto.setChiTietSanPhamId(chiTietHoaDon.getChiTietSanPhamId());
            dto.setMaSanPhamChiTiet(chiTietHoaDon.getMaSanPhamChiTiet());
            dto.setChatLieuDaySanPham(chiTietHoaDon.getChatLieuDaySanPham());
            dto.setChatLieuVoSanPham(chiTietHoaDon.getChatLieuVoSanPham());
            dto.setHinhDangSanPham(chiTietHoaDon.getHinhDangSanPham());
            dto.setLoaiKinhSanPham(chiTietHoaDon.getLoaiKinhSanPham());
            dto.setLoaiMaySanPham(chiTietHoaDon.getLoaiMaySanPham());
            dto.setMauSacSanPham(chiTietHoaDon.getMauSacSanPham());
            dto.setSoLuong(chiTietHoaDon.getSoLuong());
            dto.setCanNang(chiTietHoaDon.getCanNang());

            dto.setGiaTungSanPham(chiTietHoaDon.getGiaTungSanPham());
            // Lấy hình ảnh từ repository và gán vào DTO
            List<String> hinhAnhData = hinhAnhChiTietRepository.getHinhAnhsByIdChiTietSanPham(chiTietHoaDon.getChiTietSanPhamId());
            dto.setHinhAnh(hinhAnhData.get(0));

            // Cộng tổng tiền chi tiết vào tổng tiền hóa đơn
            tongTienHoaDon = tongTienHoaDon.add(tongTienChiTiet);

            // Thêm DTO đã tính toán vào danh sách kết quả
            result.add(dto);
        }

        // Lấy danh sách khuyến mãi từ repository
        List<KhuyenMaiHoaDon> khuyenMaiList = khuyenMaiHoaDonRepository.findAll();
        KhuyenMaiHoaDon khuyenMaiTotNhat = null;
        BigDecimal giaGiamTotNhat = BigDecimal.ZERO;
        Integer tongCanNang = hoaDonService.tinhTongCanNang(idHD);

        if (hoaDon.isPresent()) {
            HoaDon currentHoaDon = hoaDon.get();

            // Kiểm tra nếu hóa đơn đã có khuyến mãi
            if (currentHoaDon.getKhuyenMaiHoaDon() != null) {
                KhuyenMaiHoaDon khuyenMaiHienCo = currentHoaDon.getKhuyenMaiHoaDon();

                // Tính toán số tiền giảm dựa trên phần trăm hoặc số tiền
                if (khuyenMaiHienCo.getPhanTramGiamGia() != null) {
                    giaGiamTotNhat = tongTienHoaDon
                            .multiply(BigDecimal.valueOf(khuyenMaiHienCo.getPhanTramGiamGia() / 100))
                            .setScale(0, BigDecimal.ROUND_HALF_UP);
                } else if (khuyenMaiHienCo.getSoTienGiam() != null) {
                    giaGiamTotNhat = khuyenMaiHienCo.getSoTienGiam();
                }

                // Gán khuyến mãi hiện có làm khuyến mãi tốt nhất
                khuyenMaiTotNhat = khuyenMaiHienCo;
            } else {
                // Nếu hóa đơn chưa có khuyến mãi, tìm khuyến mãi tốt nhất
                for (KhuyenMaiHoaDon km : khuyenMaiList) {
                    // Kiểm tra trạng thái khuyến mãi phải là "Đang diễn ra"
                    if (!"Đang diễn ra".equals(km.getTrangThai()) || km.getSoLuong() == 0) {
                        continue; // Bỏ qua khuyến mãi không hợp lệ
                    }
                    if (!km.getLoaiApDung().equalsIgnoreCase("TOAN_BO")) {
                        continue;
                    }

                    // Kiểm tra nếu khuyenMaiTuGia không null và tổng tiền đủ điều kiện
                    if (km.getKhuyenMaiTuGia() == null || tongTienHoaDon.compareTo(km.getKhuyenMaiTuGia()) >= 0) {
                        BigDecimal giaGiam = BigDecimal.ZERO;

                        // Tính toán số tiền giảm dựa trên phần trăm hoặc số tiền
                        if (km.getPhanTramGiamGia() != null) {
                            giaGiam = tongTienHoaDon
                                    .multiply(BigDecimal.valueOf(km.getPhanTramGiamGia() / 100))
                                    .setScale(0, BigDecimal.ROUND_HALF_UP);
                        } else if (km.getSoTienGiam() != null) {
                            giaGiam = km.getSoTienGiam();
                        }

                        // Cập nhật mã khuyến mãi tốt nhất nếu tìm thấy mức giảm tốt hơn
                        if (giaGiam.compareTo(giaGiamTotNhat) > 0) {
                            giaGiamTotNhat = giaGiam;
                            khuyenMaiTotNhat = km;
                        }
                    }
                }
            }
        } else {
            throw new IllegalArgumentException("Không tìm thấy hóa đơn với ID: " + idHD);
        }
        NguoiDung nguoiDung =hoaDon.get().getNguoiDung();
        String maHoaDon = hoaDon.get().getMa();
        LocalDateTime ngayTaoLocalDateTime = hoaDon.get().getNgayTao();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        String ngayTao = ngayTaoLocalDateTime.format(formatter);
        String trangThaiHoaDon = hoaDon.get().getTrangThai();
        String tinhThanhPho = hoaDon.get().getTinhThanhPho();
        String quanHuyen = hoaDon.get().getQuanHuyen();
        String xaPhuongThiTran = hoaDon.get().getXaPhuongThiTran();
        String diaChiCuThe = hoaDon.get().getDiaChiCuThe();
        String dienThoai = hoaDon.get().getDienThoai();
        String tenNguoiNhan = hoaDon.get().getTenNguoiNhan();
        // Tạo map để trả về danh sách chi tiết hóa đơn và tổng tiền sau khi áp dụng khuyến mãi
        Map<String, Object> response = new HashMap<>();
        response.put("maHoaDon",maHoaDon);
        response.put("ngayTao",ngayTao);
        response.put("chiTietHoaDons", result);
        response.put("tongTienHoaDon", tongTienHoaDon);
        response.put("tongCanNang", tongCanNang);
        response.put("nguoiDung", nguoiDung);
        response.put("tenNguoiNhan", tenNguoiNhan);
        response.put("trangThai", trangThaiHoaDon);
        response.put("tinhThanhPho", tinhThanhPho);
        response.put("quanHuyen", quanHuyen);//dday
        response.put("xaPhuongThiTran", xaPhuongThiTran);
        response.put("diaChiCuThe", diaChiCuThe);
        response.put("dienThoai", dienThoai);
        if (khuyenMaiTotNhat != null) {
            response.put("maKhuyenMaiTotNhat", khuyenMaiTotNhat.getMa());
            response.put("giaGiamTotNhat", giaGiamTotNhat);
            response.put("tongTienSauKhuyenMai", tongTienHoaDon.subtract(giaGiamTotNhat));
        } else {
            response.put("maKhuyenMaiTotNhat", "");
            response.put("giaGiamTotNhat", 0);
            response.put("tongTienSauKhuyenMai", tongTienHoaDon);
        }

        return response; // Trả về danh sách chi tiết hóa đơn và tổng tiền hóa đơn sau khuyến mãi
    }

    public Map<String, Object> getChiTietHoaDonMaHoaDon(String maHD) {
        // Gọi repository để lấy danh sách ChiTietHoaDonDTO cho ID hóa đơn
        List<ChiTietHoaDonDTO> chiTietHoaDonDTOList = chiTietHoaDonRepository.findAllChiTietHoaDonDTOByMaHoaDon(maHD);
        // Tạo danh sách để lưu các ChiTietHoaDonDTO đã tính toán
        List<ChiTietHoaDonDTO> result = new ArrayList<>();
        // Tạo biến để tính tổng tiền của toàn bộ chi tiết hóa đơn
        BigDecimal tongTienHoaDon = BigDecimal.ZERO;
        Optional<HoaDon> hoaDon = hoaDonRepository.findByMa(maHD);

        // Duyệt qua danh sách chi tiết hóa đơn
        for (ChiTietHoaDonDTO chiTietHoaDon : chiTietHoaDonDTOList) {
            ChiTietHoaDonDTO dto = new ChiTietHoaDonDTO();
            dto.setChiTietHoaDonId(chiTietHoaDon.getChiTietHoaDonId());
            dto.setHoaDonId(chiTietHoaDon.getHoaDonId());

            // Tính tổng tiền cho mỗi chi tiết hóa đơn
            BigDecimal slsp = BigDecimal.valueOf(chiTietHoaDon.getSoLuong());
            BigDecimal giasp = chiTietHoaDon.getGiaTungSanPham();
            BigDecimal tongTienChiTiet = slsp.multiply(giasp);
            dto.setTongTienChiTietHoaDon(tongTienChiTiet);
            dto.setSanPhamId(chiTietHoaDon.getSanPhamId());
            dto.setMaSanPham(chiTietHoaDon.getMaSanPham());
            dto.setTenSanPham(chiTietHoaDon.getTenSanPham());
            dto.setGiaSanPham(chiTietHoaDon.getGiaSanPham());
            if(chiTietHoaDon.getSanPhamId()!=null){
            SanPham sanPham = sanPhamRepository.findById(chiTietHoaDon.getSanPhamId())
                    .orElseThrow(() -> new AppException(404, "Không tìm thấy khuyến mãi với ID: " + chiTietHoaDon.getKhuyenMaiId()));
            dto.setGioiTinh(sanPham.getGioiTinh().getTen());
            }
            if (hoaDon.isPresent() && hoaDon.get().getKhuyenMaiHoaDon() != null) {
                KhuyenMaiHoaDon khuyenMaiHoaDon = hoaDon.get().getKhuyenMaiHoaDon();
                dto.setKhuyenMaiId(khuyenMaiHoaDon.getId());
                if (chiTietHoaDon.getKhuyenMaiId() != null) {
                    KhuyenMai khuyenMai = khuyenMaiRepository.findById(chiTietHoaDon.getKhuyenMaiId())
                            .orElseThrow(() -> new AppException(404, "Không tìm thấy khuyến mãi với ID: " + chiTietHoaDon.getKhuyenMaiId()));
                    dto.setGiaSauGiam(sanPhamService.tinhGiaSauGiam(dto.getGiaSanPham(), khuyenMai));
                } else {
                    dto.setGiaSauGiam(dto.getGiaSanPham()); // Giá sau giảm bằng giá gốc
                }
            } else {
                // Nếu không có khuyến mãi, trả về giá trị trống hoặc xử lý theo yêu cầu
                dto.setKhuyenMaiId(null);
                dto.setGiaSauGiam(dto.getGiaSanPham()); // Giả sử giá sau giảm là giá gốc
            }

            dto.setKhuyenMaiId(chiTietHoaDon.getKhuyenMaiId());
            dto.setChiTietSanPhamId(chiTietHoaDon.getChiTietSanPhamId());
            dto.setMaSanPhamChiTiet(chiTietHoaDon.getMaSanPhamChiTiet());
            dto.setChatLieuDaySanPham(chiTietHoaDon.getChatLieuDaySanPham());
            dto.setChatLieuVoSanPham(chiTietHoaDon.getChatLieuVoSanPham());
            dto.setHinhDangSanPham(chiTietHoaDon.getHinhDangSanPham());
            dto.setLoaiKinhSanPham(chiTietHoaDon.getLoaiKinhSanPham());
            dto.setLoaiMaySanPham(chiTietHoaDon.getLoaiMaySanPham());
            dto.setMauSacSanPham(chiTietHoaDon.getMauSacSanPham());
            dto.setSoLuong(chiTietHoaDon.getSoLuong());
            dto.setCanNang(chiTietHoaDon.getCanNang());
            dto.setGiaTungSanPham(chiTietHoaDon.getGiaTungSanPham());

            // Lấy hình ảnh từ repository và gán vào DTO
            List<String> hinhAnhData = hinhAnhChiTietRepository.getHinhAnhsByIdChiTietSanPham(chiTietHoaDon.getChiTietSanPhamId());
            dto.setHinhAnh(hinhAnhData.get(0));

            // Cộng tổng tiền chi tiết vào tổng tiền hóa đơn
            tongTienHoaDon = tongTienHoaDon.add(tongTienChiTiet);

            // Thêm DTO đã tính toán vào danh sách kết quả
            result.add(dto);
        }

        // Lấy danh sách khuyến mãi từ repository
        List<KhuyenMaiHoaDon> khuyenMaiList = khuyenMaiHoaDonRepository.findAll();

        // Tìm mã khuyến mãi tốt nhất
        KhuyenMaiHoaDon khuyenMaiTotNhat = null;
        BigDecimal giaGiamTotNhat = BigDecimal.ZERO;

        // Duyệt qua danh sách khuyến mãi
        for (KhuyenMaiHoaDon km : khuyenMaiList) {
            if (km.getKhuyenMaiTuGia() == null || tongTienHoaDon.compareTo(km.getKhuyenMaiTuGia()) >= 0) {
                BigDecimal giaGiam = BigDecimal.ZERO;

                // Tính toán số tiền giảm dựa trên phần trăm hoặc số tiền
                if (km.getPhanTramGiamGia() != null) {
                    giaGiam = tongTienHoaDon.multiply(BigDecimal.valueOf(km.getPhanTramGiamGia() / 100));
                } else if (km.getSoTienGiam() != null) {
                    giaGiam = km.getSoTienGiam();
                }

                // Cập nhật mã khuyến mãi tốt nhất nếu tìm thấy mức giảm tốt hơn
                if (giaGiam.compareTo(giaGiamTotNhat) > 0) {
                    giaGiamTotNhat = giaGiam;
                    khuyenMaiTotNhat = km;
                }
            }
        }

        Integer tongCanNang = hoaDonService.tinhTongCanNang(maHD);

        // Tạo map để trả về danh sách chi tiết hóa đơn và tổng tiền sau khi áp dụng khuyến mãi
        Map<String, Object> response = new HashMap<>();
        response.put("chiTietHoaDons", result);
        response.put("tongTienHoaDon", tongTienHoaDon);
        response.put("tongCanNang", tongCanNang);

        if (khuyenMaiTotNhat != null) {
            BigDecimal phiShip = hoaDon.isPresent() && hoaDon.get().getPhiShip() != null
                    ? hoaDon.get().getPhiShip()
                    : BigDecimal.ZERO;
            response.put("maKhuyenMaiTotNhat", khuyenMaiTotNhat.getMa());
            response.put("giaGiamTotNhat", giaGiamTotNhat);
            response.put("tongTienSauKhuyenMai", hoaDon.get().getGia());
        } else {
            response.put("tongTienSauKhuyenMai", hoaDon.get().getGia());
        }
        return response; // Trả về danh sách chi tiết hóa đơn và tổng tiền hóa đơn sau khuyến mãi
    }


//    public Optional<ChiTietHoaDonDTO> addChiTietHoaDon(ChiTietHoaDon chiTietHoaDon) {
//        ChiTietHoaDonDTO chiTietHoaDonDTO = new ChiTietHoaDonDTO();
//
//        // Kiểm tra chi tiết sản phẩm
//        if (chiTietHoaDon.getChiTietSanPham() == null) {
//            chiTietHoaDonDTO.setChiTietSanPhamId(null);
//        } else {
//            Optional<ChiTietSanPham> chiTietSanPhamOptional = chiTietSanPhamRepository.findById(chiTietHoaDon.getChiTietSanPham().getId());
//            if (!chiTietSanPhamOptional.isPresent()) {
//                throw new IllegalArgumentException("Chi tiết sản phẩm không tồn tại.");
//            }
//            ChiTietSanPham chiTietSanPham = chiTietSanPhamOptional.get();
//            chiTietHoaDonDTO.setChiTietSanPhamId(chiTietSanPham.getId());
//
//            int soLuongTonKho = chiTietSanPham.getSoLuong();
//
//            SanPham sanPham = chiTietSanPham.getSanPham();
//            if (sanPham != null) {
//                chiTietHoaDonDTO.setSanPhamId(sanPham.getId());
//                chiTietHoaDonDTO.setMaSanPham(sanPham.getMa());
//                chiTietHoaDonDTO.setTenSanPham(sanPham.getTen());
//                chiTietHoaDonDTO.setGiaSanPham(chiTietSanPham.getGia());
//                chiTietHoaDonDTO.setGiaTungSanPham(chiTietHoaDon.getGiaTungSanPham());
//
//                BigDecimal tongTienChiTietHoaDon = chiTietHoaDon.getGiaTungSanPham().multiply(new BigDecimal(chiTietHoaDon.getSoLuong()));
//                chiTietHoaDonDTO.setTongTienChiTietHoaDon(tongTienChiTietHoaDon);
//            }
//
//            // Kiểm tra tồn tại và xử lý số lượng chi tiết hóa đơn
//            Optional<ChiTietHoaDon> existingChiTietHoaDon = chiTietHoaDonRepository.findByHoaDonIdAndChiTietSanPhamId(
//                    chiTietHoaDon.getHoaDon() != null ? chiTietHoaDon.getHoaDon().getId() : null,
//                    chiTietHoaDon.getChiTietSanPham().getId());
//
//            ChiTietHoaDon chiTietHoaDonNew;
//            if (existingChiTietHoaDon.isPresent()) {
//                // Nếu có bản ghi trùng lặp, kiểm tra số lượng và xử lý
//                chiTietHoaDonNew = existingChiTietHoaDon.get();
//                int currentSoLuong = chiTietHoaDonNew.getSoLuong() != null ? chiTietHoaDonNew.getSoLuong() : 0;
//                int newSoLuong = chiTietHoaDon.getSoLuong() != null ? chiTietHoaDon.getSoLuong() : 0;
//
//                if ((currentSoLuong + newSoLuong) > soLuongTonKho) {
//                    throw new IllegalArgumentException("Số lượng sản phẩm vượt quá tồn kho.");
//                }
//
//                chiTietHoaDonNew.setSoLuong(currentSoLuong + newSoLuong);
//            } else {
//                chiTietHoaDonNew = new ChiTietHoaDon();
//                chiTietHoaDonNew.setHoaDon(chiTietHoaDon.getHoaDon());
//                chiTietHoaDonNew.setChiTietSanPham(chiTietHoaDon.getChiTietSanPham());
//
//                int initialSoLuong = chiTietHoaDon.getSoLuong() != null ? chiTietHoaDon.getSoLuong() : 0;
//                if (initialSoLuong > soLuongTonKho) {
//                    throw new IllegalArgumentException("Số lượng sản phẩm vượt quá tồn kho.");
//                }
//
//                chiTietHoaDonNew.setSoLuong(initialSoLuong);
//                chiTietHoaDonNew.setGiaTungSanPham(chiTietHoaDon.getGiaTungSanPham());
//            }
//
//            // Lưu chi tiết hóa đơn vào cơ sở dữ liệu
//            chiTietHoaDonNew = chiTietHoaDonRepository.save(chiTietHoaDonNew);
//
//            // Cập nhật số lượng, ID cho DTO và tổng giá trị hóa đơn
//            chiTietHoaDonDTO.setSoLuong(chiTietHoaDonNew.getSoLuong());
//            chiTietHoaDonDTO.setChiTietHoaDonId(chiTietHoaDonNew.getId());
//            chiTietHoaDonDTO.setHoaDonId(chiTietHoaDonNew.getHoaDon() != null ? chiTietHoaDonNew.getHoaDon().getId() : null);
//
//            // Tính tổng giá hóa đơn
//            BigDecimal tongGiaHoaDon = chiTietHoaDonRepository.findTongGiaByHoaDonId(chiTietHoaDon.getHoaDon().getId());
//
//            // Cập nhật tổng giá vào hóa đơn
//            HoaDon hoaDon = chiTietHoaDon.getHoaDon();
//            hoaDon.setGia(tongGiaHoaDon);
//            hoaDonRepository.save(hoaDon);
//
//            // Lấy thông tin khuyến mãi và phí ship để cập nhật vào DTO
//            HoaDonResponseDTO hoaDonResponseDTO = hoaDonService.getThongTinHoaDon(hoaDon.getMa());
//            chiTietHoaDonDTO.setHoaDonResponseDTO(hoaDonResponseDTO);
//        }
//
//        return Optional.of(chiTietHoaDonDTO);
//    }

    public Optional<ChiTietHoaDonDTO> addChiTietHoaDon(ChiTietHoaDon chiTietHoaDon) {
        ChiTietHoaDonDTO chiTietHoaDonDTO = new ChiTietHoaDonDTO();

        if (chiTietHoaDon.getChiTietSanPham() == null) {
            chiTietHoaDonDTO.setChiTietSanPhamId(null);
        } else {
            Optional<ChiTietSanPham> chiTietSanPhamOptional = chiTietSanPhamRepository.findById(chiTietHoaDon.getChiTietSanPham().getId());
            if (!chiTietSanPhamOptional.isPresent()) {
                throw new IllegalArgumentException("Chi tiết sản phẩm không tồn tại.");
            }
            ChiTietSanPham chiTietSanPham = chiTietSanPhamOptional.get();
            chiTietHoaDonDTO.setChiTietSanPhamId(chiTietSanPham.getId());

            Optional<ChiTietHoaDon> existingChiTietHoaDon = chiTietHoaDonRepository.findByHoaDonIdAndChiTietSanPhamId(
                    chiTietHoaDon.getHoaDon() != null ? chiTietHoaDon.getHoaDon().getId() : null,
                    chiTietHoaDon.getChiTietSanPham().getId());

            ChiTietHoaDon chiTietHoaDonNew;
            int newSoLuong = chiTietHoaDon.getSoLuong() != null ? chiTietHoaDon.getSoLuong() : 0;

            if (existingChiTietHoaDon.isPresent()) {
                chiTietHoaDonNew = existingChiTietHoaDon.get();
                int currentSoLuong = chiTietHoaDonNew.getSoLuong() != null ? chiTietHoaDonNew.getSoLuong() : 0;

                // Kiểm tra tồn kho
                if (newSoLuong > chiTietSanPham.getSoLuong()) {
                    throw new IllegalArgumentException("Số lượng sản phẩm vượt quá tồn kho.");
                }

                // Cập nhật số lượng
                chiTietHoaDonNew.setSoLuong(currentSoLuong + newSoLuong);
            } else {
                chiTietHoaDonNew = new ChiTietHoaDon();
                chiTietHoaDonNew.setHoaDon(chiTietHoaDon.getHoaDon());
                chiTietHoaDonNew.setChiTietSanPham(chiTietHoaDon.getChiTietSanPham());

                // Kiểm tra tồn kho
                if (newSoLuong > chiTietSanPham.getSoLuong()) {
                    throw new IllegalArgumentException("Số lượng sản phẩm vượt quá tồn kho.");
                }

                chiTietHoaDonNew.setSoLuong(newSoLuong);
                chiTietHoaDonNew.setGiaTungSanPham(chiTietHoaDon.getGiaTungSanPham());
            }

            // Lưu chi tiết hóa đơn
            chiTietHoaDonNew = chiTietHoaDonRepository.save(chiTietHoaDonNew);

            // Trừ số lượng tồn kho
            int soLuongMoi = chiTietSanPham.getSoLuong() - newSoLuong;
            chiTietSanPham.setSoLuong(soLuongMoi);
            chiTietSanPhamRepository.save(chiTietSanPham);

            chiTietHoaDonDTO.setSoLuong(chiTietHoaDonNew.getSoLuong());
            chiTietHoaDonDTO.setChiTietHoaDonId(chiTietHoaDonNew.getId());
            chiTietHoaDonDTO.setHoaDonId(chiTietHoaDonNew.getHoaDon().getId());

            // Tính lại tổng giá trị hóa đơn
            BigDecimal tongGiaHoaDon = chiTietHoaDonRepository.findTongGiaByHoaDonId(chiTietHoaDon.getHoaDon().getId());
            HoaDon hoaDon = hoaDonRepository.findById(chiTietHoaDon.getHoaDon().getId())
                    .orElseThrow(() -> new IllegalArgumentException("Hóa đơn không tồn tại."));
            hoaDon.setGia(tongGiaHoaDon);
            hoaDonRepository.save(hoaDon);

            HoaDonResponseDTO hoaDonResponseDTO = hoaDonService.getThongTinHoaDon(hoaDon.getMa());
            hoaDon.setGia(hoaDonResponseDTO.getTongTien());
            hoaDonRepository.save(hoaDon);

            chiTietHoaDonDTO.setHoaDonResponseDTO(hoaDonResponseDTO);
        }

        return Optional.of(chiTietHoaDonDTO);
    }


    public Optional<ChiTietHoaDonDTO> updateChiTietHoaDon(ChiTietHoaDon chiTietHoaDon) {
        // Tìm chi tiết hóa đơn theo ID
        Optional<ChiTietHoaDon> chiTietHoaDonOptional = chiTietHoaDonRepository.findChiTietHoaDonById(chiTietHoaDon.getId());

        if (chiTietHoaDonOptional.isPresent()) {
            ChiTietHoaDon existingChiTietHoaDon = chiTietHoaDonOptional.get();

            // Cập nhật thông tin hóa đơn nếu có
            if (chiTietHoaDon.getHoaDon() != null && chiTietHoaDon.getHoaDon().getId() != null) {
                Optional<HoaDon> hoaDonOptional = hoaDonRepository.findById(chiTietHoaDon.getHoaDon().getId());
                if (hoaDonOptional.isPresent()) {
                    existingChiTietHoaDon.setHoaDon(hoaDonOptional.get());
                } else {
                    throw new EntityNotFoundException("Hóa đơn không tồn tại với ID: " + chiTietHoaDon.getHoaDon().getId());
                }
            } else {
                existingChiTietHoaDon.setHoaDon(null);
            }

            // Cập nhật thông tin chi tiết sản phẩm nếu có
            if (chiTietHoaDon.getChiTietSanPham() != null && chiTietHoaDon.getChiTietSanPham().getId() != null) {
                Optional<ChiTietSanPham> chiTietSanPhamOptional = chiTietSanPhamRepository.findById(chiTietHoaDon.getChiTietSanPham().getId());
                if (chiTietSanPhamOptional.isPresent()) {
                    existingChiTietHoaDon.setChiTietSanPham(chiTietSanPhamOptional.get());
                } else {
                    throw new EntityNotFoundException("Chi tiết sản phẩm không tồn tại với ID: " + chiTietHoaDon.getChiTietSanPham().getId());
                }
            } else {
                existingChiTietHoaDon.setChiTietSanPham(null);
            }

            // Cập nhật các thuộc tính khác
            existingChiTietHoaDon.setSoLuong(chiTietHoaDon.getSoLuong());
            existingChiTietHoaDon.setGiaTungSanPham(chiTietHoaDon.getGiaTungSanPham());

            // Lưu lại hóa đơn đã cập nhật
            chiTietHoaDonRepository.save(existingChiTietHoaDon);

            // Tạo DTO cho chi tiết hóa đơn đã cập nhật
            ChiTietHoaDonDTO chiTietHoaDonDTO = new ChiTietHoaDonDTO();
            SanPham sanPham = existingChiTietHoaDon.getChiTietSanPham().getSanPham(); // Giả sử có thể lấy SanPham từ ChiTietSanPham

            // Tính tổng tiền chi tiết hóa đơn
            BigDecimal tongTienChiTietHoaDon = chiTietHoaDon.getGiaTungSanPham()
                    .multiply(new BigDecimal(existingChiTietHoaDon.getSoLuong()));

            // Thiết lập các thông tin cho DTO
            chiTietHoaDonDTO.setChiTietHoaDonId(existingChiTietHoaDon.getId());
            chiTietHoaDonDTO.setHoaDonId(existingChiTietHoaDon.getHoaDon().getId());
            chiTietHoaDonDTO.setTongTienChiTietHoaDon(tongTienChiTietHoaDon);
            chiTietHoaDonDTO.setSanPhamId(sanPham.getId());
            chiTietHoaDonDTO.setMaSanPham(sanPham.getMa());
            chiTietHoaDonDTO.setTenSanPham(sanPham.getTen());

            chiTietHoaDonDTO.setKhuyenMaiId(existingChiTietHoaDon.getChiTietSanPham().getKhuyenMai().getId());

            // Thiết lập mã sản phẩm chi tiết
            chiTietHoaDonDTO.setMaSanPhamChiTiet(existingChiTietHoaDon.getChiTietSanPham().getMa());
            chiTietHoaDonDTO.setGiaSanPham(existingChiTietHoaDon.getChiTietSanPham().getGia());
            // Thiết lập các thuộc tính khác từ chiTietSanPham
            chiTietHoaDonDTO.setChiTietSanPhamId(existingChiTietHoaDon.getChiTietSanPham().getId());
            chiTietHoaDonDTO.setChatLieuDaySanPham(existingChiTietHoaDon.getChiTietSanPham().getChatLieuDay().getTen());
            chiTietHoaDonDTO.setChatLieuVoSanPham(existingChiTietHoaDon.getChiTietSanPham().getChatLieuVo().getTen());
            chiTietHoaDonDTO.setHinhDangSanPham(existingChiTietHoaDon.getChiTietSanPham().getHinhDang().getTen());
            chiTietHoaDonDTO.setLoaiKinhSanPham(existingChiTietHoaDon.getChiTietSanPham().getLoaiKinh().getTen());
            chiTietHoaDonDTO.setLoaiMaySanPham(existingChiTietHoaDon.getChiTietSanPham().getLoaiMay().getTen());
            chiTietHoaDonDTO.setMauSacSanPham(existingChiTietHoaDon.getChiTietSanPham().getMauSac().getTen());
            chiTietHoaDonDTO.setGiaTungSanPham(existingChiTietHoaDon.getGiaTungSanPham());
            chiTietHoaDonDTO.setSoLuong(existingChiTietHoaDon.getSoLuong());

            // Lấy danh sách hình ảnh
            List<String> hinhAnhData = hinhAnhChiTietRepository.getHinhAnhsByIdChiTietSanPham(existingChiTietHoaDon.getChiTietSanPham().getId());
            chiTietHoaDonDTO.setHinhAnh(hinhAnhData.get(0));

            return Optional.of(chiTietHoaDonDTO);
        }

        return Optional.empty();
    }

    public Optional<ChiTietHoaDonDTO> congSoLuongSanPhamHoaDon(Long idCTHD) {
        Optional<ChiTietHoaDon> chiTietHoaDonOptional = chiTietHoaDonRepository.findChiTietHoaDonById(idCTHD);

        if (chiTietHoaDonOptional.isPresent()) {
            ChiTietHoaDon existingChiTietHoaDon = chiTietHoaDonOptional.get();
            int currentSoLuong = existingChiTietHoaDon.getSoLuong();
            int maxSoLuong = existingChiTietHoaDon.getChiTietSanPham().getSoLuong();

            if (currentSoLuong < maxSoLuong) {
                // Tăng số lượng lên 1
                existingChiTietHoaDon.setSoLuong(currentSoLuong + 1);

                // Kiểm tra giá sản phẩm gốc không phải null
                BigDecimal giaSanPhamGoc = existingChiTietHoaDon.getGiaTungSanPham();
                if (giaSanPhamGoc == null) {
                    throw new AppException(404, "Giá sản phẩm không hợp lệ");
                }

                // Tính tổng tiền chi tiết hóa đơn
                BigDecimal tongTienChiTietHoaDon = giaSanPhamGoc.multiply(new BigDecimal(existingChiTietHoaDon.getSoLuong()));

                // Cập nhật lại giá trị vào cơ sở dữ liệu
                chiTietHoaDonRepository.save(existingChiTietHoaDon);

                // Tính lại tổng tiền của hóa đơn từ tất cả các chi tiết hóa đơn
                HoaDon hoaDon = existingChiTietHoaDon.getHoaDon();
                List<ChiTietHoaDon> chiTietHoaDons = chiTietHoaDonRepository.findByHoaDonId(hoaDon.getId());
                BigDecimal tongTienHoaDon = BigDecimal.ZERO;

                for (ChiTietHoaDon chiTiet : chiTietHoaDons) {
                    BigDecimal giaGoc = chiTiet.getGiaTungSanPham();
                    if (giaGoc != null) {
                        BigDecimal chiTietTongTien = giaGoc.multiply(new BigDecimal(chiTiet.getSoLuong()));
                        tongTienHoaDon = tongTienHoaDon.add(chiTietTongTien);
                    }
                }

                // Thêm phí ship vào tổng tiền hóa đơn
                BigDecimal phiShip = Optional.ofNullable(hoaDon.getPhiShip()).orElse(BigDecimal.ZERO);
                tongTienHoaDon = tongTienHoaDon.add(phiShip);

                // Cập nhật tổng tiền của hóa đơn
                hoaDon.setGia(tongTienHoaDon);

                HoaDonResponseDTO hoaDonResponseDTO = hoaDonService.getThongTinHoaDon(hoaDon.getMa());
                hoaDon.setGia(hoaDonResponseDTO.getTongTien());

                hoaDonRepository.save(hoaDon);

                // Tạo DTO trả về
                ChiTietHoaDonDTO chiTietHoaDonDTO = new ChiTietHoaDonDTO();
                // Thiết lập các thông tin cho DTO
                chiTietHoaDonDTO.setChiTietHoaDonId(existingChiTietHoaDon.getId());
                chiTietHoaDonDTO.setHoaDonId(hoaDon.getId());
                chiTietHoaDonDTO.setGiaSanPham(giaSanPhamGoc);

                // Kiểm tra các thuộc tính khác từ ChiTietSanPham
                SanPham sanPham = existingChiTietHoaDon.getChiTietSanPham().getSanPham();
                chiTietHoaDonDTO.setSanPhamId(sanPham.getId());
                chiTietHoaDonDTO.setMaSanPham(sanPham.getMa());
                chiTietHoaDonDTO.setTenSanPham(sanPham.getTen());
                chiTietHoaDonDTO.setMaSanPhamChiTiet(existingChiTietHoaDon.getChiTietSanPham().getMa());
                chiTietHoaDonDTO.setSoLuong(existingChiTietHoaDon.getSoLuong());
                chiTietHoaDonDTO.setGiaTungSanPham(giaSanPhamGoc);
                chiTietHoaDonDTO.setKhuyenMaiId(
                        existingChiTietHoaDon.getChiTietSanPham().getKhuyenMai() != null ? existingChiTietHoaDon.getChiTietSanPham().getKhuyenMai().getId() : null
                );                chiTietHoaDonDTO.setChiTietSanPhamId(existingChiTietHoaDon.getChiTietSanPham().getId());

                // Cập nhật các thuộc tính khác, nếu có dữ liệu sẽ trả về, nếu không sẽ trả về giá trị mặc định hoặc null
                chiTietHoaDonDTO.setChatLieuDaySanPham(existingChiTietHoaDon.getChiTietSanPham().getChatLieuDay() != null ? existingChiTietHoaDon.getChiTietSanPham().getChatLieuDay().getTen() : null);
                chiTietHoaDonDTO.setChatLieuVoSanPham(existingChiTietHoaDon.getChiTietSanPham().getChatLieuVo() != null ? existingChiTietHoaDon.getChiTietSanPham().getChatLieuVo().getTen() : null);
                chiTietHoaDonDTO.setHinhDangSanPham(existingChiTietHoaDon.getChiTietSanPham().getHinhDang() != null ? existingChiTietHoaDon.getChiTietSanPham().getHinhDang().getTen() : null);
                chiTietHoaDonDTO.setLoaiKinhSanPham(existingChiTietHoaDon.getChiTietSanPham().getLoaiKinh() != null ? existingChiTietHoaDon.getChiTietSanPham().getLoaiKinh().getTen() : null);
                chiTietHoaDonDTO.setLoaiMaySanPham(existingChiTietHoaDon.getChiTietSanPham().getLoaiMay() != null ? existingChiTietHoaDon.getChiTietSanPham().getLoaiMay().getTen() : null);
                chiTietHoaDonDTO.setMauSacSanPham(existingChiTietHoaDon.getChiTietSanPham().getMauSac() != null ? existingChiTietHoaDon.getChiTietSanPham().getMauSac().getTen() : null);
                chiTietHoaDonDTO.setCanNang(existingChiTietHoaDon.getChiTietSanPham().getCanNang() != null ? existingChiTietHoaDon.getChiTietSanPham().getCanNang() : null);

                // Tính tổng tiền chi tiết hóa đơn sau khi tăng số lượng
                chiTietHoaDonDTO.setTongTienChiTietHoaDon(tongTienChiTietHoaDon); // Cập nhật tổng tiền chi tiết hóa đơn

                // Thiết lập hình ảnh (nếu có)
                List<String> hinhAnhData = hinhAnhChiTietRepository.getHinhAnhsByIdChiTietSanPham(existingChiTietHoaDon.getChiTietSanPham().getId());
                chiTietHoaDonDTO.setHinhAnh(hinhAnhData.isEmpty() ? null : hinhAnhData.get(0));
                return Optional.of(chiTietHoaDonDTO);
            } else {
                throw new AppException(404, "Vượt quá số lượng trong kho");
            }
        }
        return Optional.empty();
    }

    public Optional<ChiTietHoaDonDTO> truSoLuongSanPhamHoaDon(Long idCTHD) {
        // Tìm chi tiết hóa đơn theo ID
        Optional<ChiTietHoaDon> chiTietHoaDonOptional = chiTietHoaDonRepository.findChiTietHoaDonById(idCTHD);

        if (chiTietHoaDonOptional.isPresent()) {
            ChiTietHoaDon existingChiTietHoaDon = chiTietHoaDonOptional.get();
            int currentSoLuong = existingChiTietHoaDon.getSoLuong();

            if (currentSoLuong > 1) {
                // Giảm số lượng xuống 1
                existingChiTietHoaDon.setSoLuong(currentSoLuong - 1);

                // Cập nhật số lượng tồn kho
                ChiTietSanPham chiTietSanPham = existingChiTietHoaDon.getChiTietSanPham();
                int soLuongTonKho = chiTietSanPham.getSoLuong();
                chiTietSanPham.setSoLuong(soLuongTonKho + 1); // Khôi phục lại số lượng trong kho

                // Lưu lại thông tin chi tiết sản phẩm sau khi cập nhật
                chiTietSanPhamRepository.save(chiTietSanPham);

                // Cập nhật chi tiết hóa đơn
                chiTietHoaDonRepository.save(existingChiTietHoaDon);

                // Tính lại tổng tiền chi tiết hóa đơn dựa trên giá đã giảm
                BigDecimal giaSanPhamGoc = existingChiTietHoaDon.getGiaTungSanPham();
                BigDecimal tongTienChiTietHoaDon = giaSanPhamGoc.multiply(new BigDecimal(existingChiTietHoaDon.getSoLuong()));

                // Tính lại tổng tiền của hóa đơn từ tất cả các chi tiết hóa đơn
                HoaDon hoaDon = existingChiTietHoaDon.getHoaDon();
                List<ChiTietHoaDon> chiTietHoaDons = chiTietHoaDonRepository.findByHoaDonId(hoaDon.getId());
                BigDecimal tongTienHoaDon = BigDecimal.ZERO;

                for (ChiTietHoaDon chiTiet : chiTietHoaDons) {
                    BigDecimal giaGoc = chiTiet.getGiaTungSanPham();
                    BigDecimal chiTietTongTien = giaGoc.multiply(new BigDecimal(chiTiet.getSoLuong()));
                    tongTienHoaDon = tongTienHoaDon.add(chiTietTongTien);
                }
                KhuyenMaiHoaDon khuyenMaiHoaDon = hoaDon.getKhuyenMaiHoaDon();
                if (khuyenMaiHoaDon != null) {
                    BigDecimal giaGiam = BigDecimal.ZERO;
                    // Kiểm tra điều kiện khuyến mãi
                    if (tongTienHoaDon.compareTo(khuyenMaiHoaDon.getKhuyenMaiTuGia()) >= 0) {
                        if ("phan tram".equalsIgnoreCase(khuyenMaiHoaDon.getLoaiKhuyenMai())) {
                            BigDecimal phanTramGiamGia = BigDecimal.valueOf(khuyenMaiHoaDon.getPhanTramGiamGia());
                            giaGiam = tongTienHoaDon.multiply(phanTramGiamGia).divide(BigDecimal.valueOf(100));
                        } else if ("so tien".equalsIgnoreCase(khuyenMaiHoaDon.getLoaiKhuyenMai())) {
                            giaGiam = khuyenMaiHoaDon.getSoTienGiam();
                        }
                    }

                    // Đảm bảo giảm giá không vượt quá tổng tiền
                    giaGiam = giaGiam.min(tongTienHoaDon);
                    tongTienHoaDon = tongTienHoaDon.subtract(giaGiam);
                }
                // Thêm phí ship vào tổng tiền hóa đơn
                BigDecimal phiShip = Optional.ofNullable(hoaDon.getPhiShip()).orElse(BigDecimal.ZERO);
                tongTienHoaDon = tongTienHoaDon.add(phiShip);

                // Cập nhật tổng tiền của hóa đơn
                hoaDon.setGia(tongTienHoaDon);
                hoaDonRepository.save(hoaDon);

                // Tạo DTO trả về
                ChiTietHoaDonDTO chiTietHoaDonDTO = new ChiTietHoaDonDTO();
                chiTietHoaDonDTO.setChiTietHoaDonId(existingChiTietHoaDon.getId());
                chiTietHoaDonDTO.setHoaDonId(hoaDon.getId());
                chiTietHoaDonDTO.setGiaSanPham(giaSanPhamGoc);

                // Thiết lập các thuộc tính khác từ ChiTietSanPham
                SanPham sanPham = existingChiTietHoaDon.getChiTietSanPham().getSanPham();
                chiTietHoaDonDTO.setSanPhamId(sanPham.getId());
                chiTietHoaDonDTO.setMaSanPham(sanPham.getMa());
                chiTietHoaDonDTO.setTenSanPham(sanPham.getTen());
                chiTietHoaDonDTO.setMaSanPhamChiTiet(existingChiTietHoaDon.getChiTietSanPham().getMa());
                chiTietHoaDonDTO.setSoLuong(existingChiTietHoaDon.getSoLuong());
                chiTietHoaDonDTO.setGiaTungSanPham(giaSanPhamGoc);
                chiTietHoaDonDTO.setKhuyenMaiId(
                        existingChiTietHoaDon.getChiTietSanPham().getKhuyenMai() != null ? existingChiTietHoaDon.getChiTietSanPham().getKhuyenMai().getId() : null
                );
                chiTietHoaDonDTO.setChiTietSanPhamId(existingChiTietHoaDon.getChiTietSanPham().getId());

                // Cập nhật các thuộc tính khác nếu có
                chiTietHoaDonDTO.setChatLieuDaySanPham(existingChiTietHoaDon.getChiTietSanPham().getChatLieuDay() != null ? existingChiTietHoaDon.getChiTietSanPham().getChatLieuDay().getTen() : null);
                chiTietHoaDonDTO.setChatLieuVoSanPham(existingChiTietHoaDon.getChiTietSanPham().getChatLieuVo() != null ? existingChiTietHoaDon.getChiTietSanPham().getChatLieuVo().getTen() : null);
                chiTietHoaDonDTO.setHinhDangSanPham(existingChiTietHoaDon.getChiTietSanPham().getHinhDang() != null ? existingChiTietHoaDon.getChiTietSanPham().getHinhDang().getTen() : null);
                chiTietHoaDonDTO.setLoaiKinhSanPham(existingChiTietHoaDon.getChiTietSanPham().getLoaiKinh() != null ? existingChiTietHoaDon.getChiTietSanPham().getLoaiKinh().getTen() : null);
                chiTietHoaDonDTO.setLoaiMaySanPham(existingChiTietHoaDon.getChiTietSanPham().getLoaiMay() != null ? existingChiTietHoaDon.getChiTietSanPham().getLoaiMay().getTen() : null);
                chiTietHoaDonDTO.setMauSacSanPham(existingChiTietHoaDon.getChiTietSanPham().getMauSac() != null ? existingChiTietHoaDon.getChiTietSanPham().getMauSac().getTen() : null);
                chiTietHoaDonDTO.setCanNang(existingChiTietHoaDon.getChiTietSanPham().getCanNang() != null ? existingChiTietHoaDon.getChiTietSanPham().getCanNang() : null);

                // Cập nhật tổng tiền chi tiết hóa đơn
                chiTietHoaDonDTO.setTongTienChiTietHoaDon(tongTienChiTietHoaDon);

                // Thiết lập hình ảnh (nếu có)
                List<String> hinhAnhData = hinhAnhChiTietRepository.getHinhAnhsByIdChiTietSanPham(existingChiTietHoaDon.getChiTietSanPham().getId());
                chiTietHoaDonDTO.setHinhAnh(hinhAnhData.isEmpty() ? null : hinhAnhData.get(0));

                return Optional.of(chiTietHoaDonDTO);
            } else {
                throw new AppException(404, "Số lượng sản phẩm không đủ để giảm");
            }
        }
        return Optional.empty();
    }

    public Optional<ChiTietHoaDonDTO> congSoLuongSanPhamHoaDonMoi(Long idCTHD) {
        Optional<ChiTietHoaDon> chiTietHoaDonOptional = chiTietHoaDonRepository.findChiTietHoaDonById(idCTHD);

        if (chiTietHoaDonOptional.isPresent()) {
            ChiTietHoaDon existingChiTietHoaDon = chiTietHoaDonOptional.get();
            int currentSoLuong = existingChiTietHoaDon.getSoLuong();

            if (existingChiTietHoaDon.getChiTietSanPham().getSoLuong() > 0) {
                // Tăng số lượng trong chi tiết hóa đơn
                existingChiTietHoaDon.setSoLuong(currentSoLuong + 1);

                // Trừ số lượng trong kho
                ChiTietSanPham chiTietSanPham = existingChiTietHoaDon.getChiTietSanPham();
                int soLuongTonKho = chiTietSanPham.getSoLuong();
                chiTietSanPham.setSoLuong(soLuongTonKho - 1);
                chiTietSanPhamRepository.save(chiTietSanPham);

                // Kiểm tra giá sản phẩm gốc
                BigDecimal giaSanPhamGoc = existingChiTietHoaDon.getGiaTungSanPham();
                if (giaSanPhamGoc == null) {
                    throw new AppException(404, "Giá sản phẩm không hợp lệ");
                }

                // Tính tổng tiền chi tiết hóa đơn
                BigDecimal tongTienChiTietHoaDon = giaSanPhamGoc.multiply(new BigDecimal(existingChiTietHoaDon.getSoLuong()));

                // Cập nhật chi tiết hóa đơn
                chiTietHoaDonRepository.save(existingChiTietHoaDon);

                // Tính lại tổng tiền hóa đơn
                HoaDon hoaDon = existingChiTietHoaDon.getHoaDon();

                List<ChiTietHoaDon> chiTietHoaDons = chiTietHoaDonRepository.findByHoaDonId(hoaDon.getId());
                BigDecimal tongTienHoaDon = BigDecimal.ZERO;

                for (ChiTietHoaDon chiTiet : chiTietHoaDons) {
                    BigDecimal giaGoc = chiTiet.getGiaTungSanPham();
                    if (giaGoc != null) {
                        BigDecimal chiTietTongTien = giaGoc.multiply(new BigDecimal(chiTiet.getSoLuong()));
                        tongTienHoaDon = tongTienHoaDon.add(chiTietTongTien);
                    }
                }

                KhuyenMaiHoaDon khuyenMaiHoaDon = hoaDon.getKhuyenMaiHoaDon();
                if (khuyenMaiHoaDon != null ) {
                    BigDecimal giaGiam = BigDecimal.ZERO;
                    // Kiểm tra điều kiện khuyến mãi
                    if (tongTienHoaDon.compareTo(khuyenMaiHoaDon.getKhuyenMaiTuGia()) >= 0) {
                        if ("phan tram".equalsIgnoreCase(khuyenMaiHoaDon.getLoaiKhuyenMai())) {
                            BigDecimal phanTramGiamGia = BigDecimal.valueOf(khuyenMaiHoaDon.getPhanTramGiamGia());
                            giaGiam = tongTienHoaDon.multiply(phanTramGiamGia).divide(BigDecimal.valueOf(100));
                        } else if ("so tien".equalsIgnoreCase(khuyenMaiHoaDon.getLoaiKhuyenMai())) {
                            giaGiam = khuyenMaiHoaDon.getSoTienGiam();
                        }
                    }

                    // Đảm bảo giảm giá không vượt quá tổng tiền
                    giaGiam = giaGiam.min(tongTienHoaDon);
                    tongTienHoaDon = tongTienHoaDon.subtract(giaGiam);
                }

                // Thêm phí ship vào tổng tiền hóa đơn
                BigDecimal phiShip = Optional.ofNullable(hoaDon.getPhiShip()).orElse(BigDecimal.ZERO);
                tongTienHoaDon = tongTienHoaDon.add(phiShip);

                hoaDon.setGia(tongTienHoaDon);
                hoaDonRepository.save(hoaDon);

                // Tạo DTO trả về
                ChiTietHoaDonDTO chiTietHoaDonDTO = new ChiTietHoaDonDTO();
                chiTietHoaDonDTO.setChiTietHoaDonId(existingChiTietHoaDon.getId());
                chiTietHoaDonDTO.setHoaDonId(hoaDon.getId());
                chiTietHoaDonDTO.setGiaSanPham(giaSanPhamGoc);
                chiTietHoaDonDTO.setSanPhamId(chiTietSanPham.getSanPham().getId());
                chiTietHoaDonDTO.setMaSanPham(chiTietSanPham.getSanPham().getMa());
                chiTietHoaDonDTO.setTenSanPham(chiTietSanPham.getSanPham().getTen());
                chiTietHoaDonDTO.setMaSanPhamChiTiet(chiTietSanPham.getMa());
                chiTietHoaDonDTO.setSoLuong(existingChiTietHoaDon.getSoLuong());
                chiTietHoaDonDTO.setGiaTungSanPham(giaSanPhamGoc);
                chiTietHoaDonDTO.setTongTienChiTietHoaDon(tongTienChiTietHoaDon);

                // Thêm các thuộc tính khác nếu cần
                chiTietHoaDonDTO.setChiTietSanPhamId(chiTietSanPham.getId());
                List<String> hinhAnhData = hinhAnhChiTietRepository.getHinhAnhsByIdChiTietSanPham(chiTietSanPham.getId());
                chiTietHoaDonDTO.setHinhAnh(hinhAnhData.isEmpty() ? null : hinhAnhData.get(0));

                return Optional.of(chiTietHoaDonDTO);
            } else {
                throw new AppException(400, "Vượt quá số lượng trong kho");
            }
        }
        return Optional.empty();
    }


    public Optional<ChiTietHoaDon> deleteChiTietHoaDon(Long idChiTietHoaDon) {
        // Tìm chi tiết hóa đơn theo ID
        Optional<ChiTietHoaDon> chiTietHoaDonOptional = chiTietHoaDonRepository.findChiTietHoaDonById(idChiTietHoaDon);

        if (chiTietHoaDonOptional.isPresent()) {
            ChiTietHoaDon existingChiTietHoaDon = chiTietHoaDonOptional.get();
            ChiTietSanPham chiTietSanPham = existingChiTietHoaDon.getChiTietSanPham();

            // Kiểm tra nếu chi tiết sản phẩm không null để tránh lỗi
            if (chiTietSanPham != null) {
                // Cập nhật số lượng tồn kho (tăng lên số lượng chi tiết hóa đơn bị xóa)
                int soLuongMoi = chiTietSanPham.getSoLuong() + existingChiTietHoaDon.getSoLuong();
                chiTietSanPham.setSoLuong(soLuongMoi);

                // Lưu cập nhật vào cơ sở dữ liệu
                chiTietSanPhamRepository.save(chiTietSanPham);
            }

            // Xóa chi tiết hóa đơn
            chiTietHoaDonRepository.delete(existingChiTietHoaDon);

            return Optional.of(existingChiTietHoaDon);
        }

        return Optional.empty();
    }


    public Optional<HoaDon> saveChiTietHoaDonFromGioHang(String cartCode, Set<ChiTietHoaDon> chiTietHoaDonList) {
        HoaDon newBill = new HoaDon();
        GioHang cart = gioHangRepository.findByMa(cartCode);
        if (cart == null) {
            return Optional.empty();
        }

        NguoiDung user = cart.getNguoiDung();
        if (user == null) {
            return Optional.empty();
        }

        DiaChi address = diaChiRepository.findByIdNguoiDung(user.getId()).stream().findFirst().orElse(null);
        if (address == null) {
            return Optional.empty();
        }

        List<ChiTietHoaDon> billDetails = chiTietHoaDonList.stream().collect(Collectors.toList());
        billDetails.stream().forEach(billDetail -> {
            billDetail.setHoaDon(newBill);
        });
        Integer tongCanNang = billDetails.stream().mapToInt(billDetail -> billDetail.getCanNang()).sum();
        String maHoaDon = "HD" + UUID.randomUUID().toString().substring(0, 3);
        newBill.setMa(maHoaDon);
        newBill.setNguoiDung(user);
        newBill.setTenNguoiNhan(address.getTenNguoiNhan());
        newBill.setGia(cart.getTongGia());
        newBill.setTinhThanhPho(address.getTinhThanhPho());
        newBill.setQuanHuyen(address.getQuanHuyen());
        newBill.setXaPhuongThiTran(address.getXaPhuongThiTran());
        newBill.setDiaChiCuThe(address.getDiaChiCuThe());
        newBill.setDienThoai(address.getDienThoai());
        newBill.setNgayTao(LocalDateTime.now());
        newBill.setTrangThai(TrangThai.DANG_CHO.getDescription());
        newBill.setTongCanNang(tongCanNang);
        newBill.setChiTietHoaDonList(billDetails);
        hoaDonRepository.save(newBill);
        return Optional.of(newBill);
    }

    public Optional<ChiTietHoaDonDTO> themSoLuongSanPhamHoaDon(Long idCTHD, Integer sl) {
        // Tìm chi tiết hóa đơn theo ID
        Optional<ChiTietHoaDon> chiTietHoaDonOptional = chiTietHoaDonRepository.findChiTietHoaDonById(idCTHD);

        if (chiTietHoaDonOptional.isPresent()) {
            ChiTietHoaDon existingChiTietHoaDon = chiTietHoaDonOptional.get();
            int maxSoLuong = existingChiTietHoaDon.getChiTietSanPham().getSoLuong(); // Lấy số lượng từ ChiTietSanPham

            // Kiểm tra xem số lượng có vượt quá số lượng tồn kho không
            if (sl <= maxSoLuong) {
                // Cập nhật số lượng, cộng thêm 1
                existingChiTietHoaDon.setSoLuong(sl);

                // Lưu lại hóa đơn đã cập nhật
                chiTietHoaDonRepository.save(existingChiTietHoaDon);

                // Tạo DTO cho chi tiết hóa đơn đã cập nhật
                ChiTietHoaDonDTO chiTietHoaDonDTO = new ChiTietHoaDonDTO();
                SanPham sanPham = existingChiTietHoaDon.getChiTietSanPham().getSanPham(); // Giả sử có thể lấy SanPham từ ChiTietSanPham

                // Tính tổng tiền chi tiết hóa đơn
                BigDecimal tongTienChiTietHoaDon = existingChiTietHoaDon.getGiaTungSanPham()
                        .multiply(new BigDecimal(existingChiTietHoaDon.getSoLuong()));

                // Thiết lập các thông tin cho DTO
                chiTietHoaDonDTO.setChiTietHoaDonId(existingChiTietHoaDon.getId());
                chiTietHoaDonDTO.setHoaDonId(existingChiTietHoaDon.getHoaDon().getId());
                chiTietHoaDonDTO.setTongTienChiTietHoaDon(tongTienChiTietHoaDon);
                chiTietHoaDonDTO.setSanPhamId(sanPham.getId());
                chiTietHoaDonDTO.setMaSanPham(sanPham.getMa());
                chiTietHoaDonDTO.setTenSanPham(sanPham.getTen());

                chiTietHoaDonDTO.setKhuyenMaiId(existingChiTietHoaDon.getChiTietSanPham().getKhuyenMai() != null ? existingChiTietHoaDon.getChiTietSanPham().getKhuyenMai().getId() : null);

                // Thiết lập mã sản phẩm chi tiết
                chiTietHoaDonDTO.setMaSanPhamChiTiet(existingChiTietHoaDon.getChiTietSanPham().getMa());
                chiTietHoaDonDTO.setGiaSanPham(existingChiTietHoaDon.getChiTietSanPham().getGia());
                // Thiết lập các thuộc tính khác từ chiTietSanPham
                chiTietHoaDonDTO.setChiTietSanPhamId(existingChiTietHoaDon.getChiTietSanPham().getId());
                chiTietHoaDonDTO.setChatLieuDaySanPham(existingChiTietHoaDon.getChiTietSanPham().getChatLieuDay() != null ? existingChiTietHoaDon.getChiTietSanPham().getChatLieuDay().getTen() : null);
                chiTietHoaDonDTO.setChatLieuVoSanPham(existingChiTietHoaDon.getChiTietSanPham().getChatLieuVo() != null ? existingChiTietHoaDon.getChiTietSanPham().getChatLieuVo().getTen() : null);
                chiTietHoaDonDTO.setHinhDangSanPham(existingChiTietHoaDon.getChiTietSanPham().getHinhDang() != null ? existingChiTietHoaDon.getChiTietSanPham().getHinhDang().getTen() : null);
                chiTietHoaDonDTO.setLoaiKinhSanPham(existingChiTietHoaDon.getChiTietSanPham().getLoaiKinh() != null ? existingChiTietHoaDon.getChiTietSanPham().getLoaiKinh().getTen() : null);
                chiTietHoaDonDTO.setLoaiMaySanPham(existingChiTietHoaDon.getChiTietSanPham().getLoaiMay() != null ? existingChiTietHoaDon.getChiTietSanPham().getLoaiMay().getTen() : null);
                chiTietHoaDonDTO.setMauSacSanPham(existingChiTietHoaDon.getChiTietSanPham().getMauSac() != null ? existingChiTietHoaDon.getChiTietSanPham().getMauSac().getTen() : null);
                chiTietHoaDonDTO.setGiaTungSanPham(existingChiTietHoaDon.getGiaTungSanPham());
                chiTietHoaDonDTO.setSoLuong(existingChiTietHoaDon.getSoLuong());

                // Lấy danh sách hình ảnh
                List<String> hinhAnhData = hinhAnhChiTietRepository.getHinhAnhsByIdChiTietSanPham(existingChiTietHoaDon.getChiTietSanPham().getId());
                chiTietHoaDonDTO.setHinhAnh(hinhAnhData.get(0));
                return Optional.of(chiTietHoaDonDTO);
            } else {
                throw new AppException(404, "Vượt quá số lượng trong kho");
            }
        }
        return Optional.empty();
    }

    public Optional<ChiTietHoaDon> addChiTietHoaDonMuaNgay(ChiTietHoaDon chiTietHoaDon) {
        // Kiểm tra xem đã có ChiTietHoaDon với sản phẩm và hóa đơn này chưa
        Optional<ChiTietHoaDon> existingChiTietHoaDon = chiTietHoaDonRepository.findByHoaDonIdAndChiTietSanPhamId(
                chiTietHoaDon.getHoaDon().getId(),
                chiTietHoaDon.getChiTietSanPham().getId()
        );

        if (existingChiTietHoaDon.isPresent()) {
            // Nếu đã tồn tại, tăng số lượng lên
            ChiTietHoaDon chiTietHoaDonNew = existingChiTietHoaDon.get();
            chiTietHoaDonNew.setSoLuong(chiTietHoaDonNew.getSoLuong() + chiTietHoaDon.getSoLuong());
            chiTietHoaDonNew.setGiaTungSanPham(chiTietHoaDon.getGiaTungSanPham());
            return Optional.of(chiTietHoaDonRepository.save(chiTietHoaDonNew));
        } else {
            // Nếu chưa tồn tại, thêm mới chi tiết hóa đơn
            return Optional.of(chiTietHoaDonRepository.save(chiTietHoaDon));
        }
    }
}
