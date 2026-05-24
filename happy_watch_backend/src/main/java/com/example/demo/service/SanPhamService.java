package com.example.demo.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import com.example.demo.appException.AppException;
import com.example.demo.dto.*;
import com.example.demo.model.*;
import com.example.demo.repository.*;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class SanPhamService {

    @Autowired
    private SanPhamRepository sanPhamRepository;
    @Autowired
    private ChiTietSanPhamRepository chiTietSanPhamRepository;
    @Autowired
    private HinhAnhRepository hinhAnhRepository;
    @Autowired
    private HinhAnhChiTietRepository hinhAnhChiTietRepository;


    public SanPham createSanPham(SanPham sanPham) {
        // Kiểm tra mã sản phẩm có bị trùng hay không
        boolean isDuplicateCode = sanPhamRepository.existsByMa(sanPham.getMa());
        if (isDuplicateCode) {
            throw new IllegalArgumentException("Mã sản phẩm '" + sanPham.getMa() + "' đã tồn tại.");
        }
        boolean isDuplicateName = sanPhamRepository.existsByTen(sanPham.getTen());
        if (isDuplicateName) {
            throw new IllegalArgumentException("Tên sản phẩm '" + sanPham.getTen() + "' đã tồn tại.");
        }
        // Gán ngày tạo và ngày cập nhật
        sanPham.setCreatedAt(LocalDate.now());
        sanPham.setUpdatedAt(LocalDate.now());

        // Lưu sản phẩm vào cơ sở dữ liệu
        return sanPhamRepository.save(sanPham);
    }

    public BigDecimal tinhGiaSauGiam(BigDecimal giaGoc, KhuyenMai khuyenMai) {
        BigDecimal giaSauGiam = giaGoc;
        if (khuyenMai != null && "Đang diễn ra".equalsIgnoreCase(khuyenMai.getTrangThai())) {
            if ("phan tram".equalsIgnoreCase(khuyenMai.getLoaiKhuyenMai())) {
                BigDecimal phanTramGiamGia = BigDecimal.valueOf(khuyenMai.getPhanTramGiamGia());
                BigDecimal giamGia = giaGoc.multiply(phanTramGiamGia).divide(BigDecimal.valueOf(100));
                giaSauGiam = giaGoc.subtract(giamGia);
            } else if ("so tien".equalsIgnoreCase(khuyenMai.getLoaiKhuyenMai())) {
                BigDecimal soTienGiam = khuyenMai.getSoTienGiam();
                giaSauGiam = giaGoc.subtract(soTienGiam);
            }
        }

        return giaSauGiam.max(BigDecimal.ZERO);
    }

    public SanPham updateSanPhamByMa(String ma, SanPham sanPhamDetails) {
        SanPham existingSanPham = sanPhamRepository.findByMa(ma);
        if (existingSanPham != null) {
            existingSanPham.setTen(sanPhamDetails.getTen());
            existingSanPham.setMoTa(sanPhamDetails.getMoTa());
            existingSanPham.setUpdatedAt(LocalDate.now());
            return sanPhamRepository.save(existingSanPham);
        }
        return null;
    }

    public List<SanPhamChiTietDTO> getAllSanPham() {
        List<SanPham> sanPhams = sanPhamRepository.findAll();
        List<SanPhamChiTietDTO> result = new ArrayList<>();

        for (SanPham sanPham : sanPhams) {
            List<ChiTietSanPham> chiTietSanPhams = chiTietSanPhamRepository.findBySanPham_Id(sanPham.getId());
            if (sanPham.getTrangThai().equalsIgnoreCase("Đang kinh doanh")) {
            for (ChiTietSanPham chiTiet : chiTietSanPhams) {
                // Chỉ thêm vào danh sách nếu số lượng lớn hơn 0
                if (chiTiet.getSoLuong() > 0 && chiTiet.getTrangThai().equalsIgnoreCase("Còn hàng")) {
                    SanPhamChiTietDTO dto = createSanPhamChiTietDTO(sanPham, chiTiet);
                    result.add(dto);
                }
            }
            }
        }

        return result;
    }

    public List<SanPhamReturnDTO> getAllSanPhamKemSoLuong() {
        List<SanPham> sanPhams = sanPhamRepository.findAll();

        // Kiểm tra nếu danh sách rỗng
        if (sanPhams.isEmpty()) {
            return Collections.emptyList(); // Trả về danh sách rỗng
        }

        List<SanPhamReturnDTO> result = new ArrayList<>();

        for (SanPham sanPham : sanPhams) {
            SanPhamReturnDTO dto = new SanPhamReturnDTO();

            // Gán thông tin vào DTO
            dto.setId(sanPham.getId());
            dto.setMa(sanPham.getMa());
            dto.setTen(sanPham.getTen());
            dto.setCreatedAt(sanPham.getCreatedAt());
            dto.setUpdatedAt(sanPham.getUpdatedAt());
            dto.setThuongHieu(sanPham.getThuongHieu().getTen());
            dto.setMoTa(sanPham.getMoTa());
            dto.setGioiTinh(sanPham.getGioiTinh().getTen());
            dto.setTrangThai(sanPham.getTrangThai());
            // Lấy số lượng và kiểm tra null
            Integer sl = sanPhamRepository.soLuongSanPhamCTSP(sanPham.getId());
            dto.setSoLuong(sl != null ? sl : 0); // Gán 0 nếu số lượng là null

            // Lấy danh sách hình ảnh
            List<String> hinhAnh = hinhAnhRepository.getHinhAnhsByIdSanPham(sanPham.getId());

            // Kiểm tra danh sách hình ảnh trước khi truy cập
            if (hinhAnh != null && !hinhAnh.isEmpty()) {
                dto.setHinhAnh(hinhAnh.get(0));
            } else {
                dto.setHinhAnh(""); // Hoặc một giá trị mặc định nếu cần
            }

            // Thêm vào danh sách kết quả
            result.add(dto);
        }
        Collections.reverse(result);
        return result; // Trả về danh sách DTO
    }

    public SanPhamReturnDTO getSanPhamKemSoLuong(Long id) {
        // Tìm đối tượng SanPham theo ID
        Optional<SanPham> sanPhamOpt = sanPhamRepository.findById(id);

        // Kiểm tra nếu không tồn tại
        if (sanPhamOpt.isEmpty()) {
            throw new RuntimeException("Sản phẩm không tồn tại với ID: " + id);
        }

        SanPham sanPham = sanPhamOpt.get();
        SanPhamReturnDTO dto = new SanPhamReturnDTO();

        // Gán thông tin vào DTO
        dto.setId(sanPham.getId());
        dto.setMa(sanPham.getMa());
        dto.setTen(sanPham.getTen());
        dto.setCreatedAt(sanPham.getCreatedAt());
        dto.setUpdatedAt(sanPham.getUpdatedAt());
        dto.setThuongHieu(sanPham.getThuongHieu().getTen());
        dto.setMoTa(sanPham.getMoTa());
        dto.setGioiTinh(sanPham.getGioiTinh().getTen());

        // Lấy số lượng và kiểm tra null
        Integer sl = sanPhamRepository.soLuongSanPhamCTSP(sanPham.getId());
        dto.setSoLuong(sl != null ? sl : 0); // Gán 0 nếu số lượng là null

        // Lấy danh sách hình ảnh
        List<String> hinhAnh = hinhAnhRepository.getHinhAnhsByIdSanPham(sanPham.getId());

        // Kiểm tra danh sách hình ảnh trước khi truy cập
        if (hinhAnh != null && !hinhAnh.isEmpty()) {
            dto.setHinhAnh(hinhAnh.get(0));
        } else {
            dto.setHinhAnh(""); // Hoặc một giá trị mặc định nếu cần
        }

        return dto; // Trả về DTO
    }



    public List<AllChiTietSanPhamTrangChuDTO> getDongHoGioiTinh(Integer gioiTinh) {
        List<AllChiTietSanPhamTrangChuDTO> result = new ArrayList<>();
        Pageable pageable = PageRequest.of(0, 4);

        // Lấy danh sách chi tiết sản phẩm theo giới tính
        Page<ChiTietSanPham> chiTietSanPhams = chiTietSanPhamRepository.findChiTietSanPhamByGioiTinhOrderByGiaDesc(gioiTinh, pageable);

        // Duyệt qua từng chi tiết sản phẩm và lọc theo số lượng > 0
        for (ChiTietSanPham chiTietSanPham : chiTietSanPhams) {
            if (chiTietSanPham.getSoLuong() > 0) { // Kiểm tra số lượng
                SanPham sanPham = chiTietSanPham.getSanPham(); // Lấy sản phẩm
                AllChiTietSanPhamTrangChuDTO dto = createChiTietSanPhamGioiTinhDTO(sanPham, chiTietSanPham); // Tạo DTO
                result.add(dto);
            }
        }

        return result;
    }

    public Page<SanPhamChiTietDTO> getAllSanPhamWithDetails(Pageable pageable) {
        Page<SanPham> sanPhams = sanPhamRepository.findAll(pageable);
        List<SanPhamChiTietDTO> result = new ArrayList<>();

        for (SanPham sanPham : sanPhams.getContent()) {
            List<ChiTietSanPham> chiTietSanPhams = chiTietSanPhamRepository.findBySanPham_Id(sanPham.getId());
            for (ChiTietSanPham chiTiet : chiTietSanPhams) {
                SanPhamChiTietDTO dto = createSanPhamChiTietDTO(sanPham, chiTiet);
                result.add(dto);
            }
        }
        return new PageImpl<>(result, pageable, sanPhams.getTotalElements());
    }
    public Optional<SanPhamChiTietDTO> getSanPhamByMaChiTiet(String maChiTiet) {
        Optional<ChiTietSanPham> chiTietSanPhamOptional = chiTietSanPhamRepository.findByMa(maChiTiet);
        if (chiTietSanPhamOptional.isPresent()) {
            ChiTietSanPham chiTietSanPham = chiTietSanPhamOptional.get();
            SanPham sanPham = chiTietSanPham.getSanPham();
            List<String> hinhAnhs = hinhAnhRepository.getHinhAnhsByIdSanPham(sanPham.getId());

            SanPhamChiTietDTO dto = new SanPhamChiTietDTO();
            populateSanPhamChiTietDTO(dto, sanPham, chiTietSanPham, hinhAnhs);
            return Optional.of(dto);
        }
        return Optional.empty();
    }


    private SanPhamChiTietDTO createSanPhamChiTietDTO(SanPham sanPham, ChiTietSanPham chiTietSanPham) {
        SanPhamChiTietDTO dto = new SanPhamChiTietDTO();
        List<String> hinhAnhs = hinhAnhChiTietRepository.getHinhAnhsByIdChiTietSanPham(chiTietSanPham.getId());
        dto.setSanPhamId(sanPham.getId());
        dto.setMaSanPham(sanPham.getMa());
        dto.setHinhAnh(hinhAnhs);
        dto.setTenSanPham(sanPham.getTen());
        dto.setGia(chiTietSanPham.getGia());
        KhuyenMai khuyenMai = chiTietSanPham.getKhuyenMai();
        if (khuyenMai != null && "Đang diễn ra".equalsIgnoreCase(khuyenMai.getTrangThai())) {
            BigDecimal giaSauGiam = tinhGiaSauGiam(dto.getGia(), khuyenMai);
            System.out.println("Gia sau giam: " + giaSauGiam); // Kiểm tra giá sau giảm
            dto.setGiaSauGiam(giaSauGiam);
        } else {
            dto.setGiaSauGiam(dto.getGia());
        }
        dto.setTenMauSac(chiTietSanPham.getMauSac().getTen());
        dto.setLoaiMay(chiTietSanPham.getLoaiMay().getTen());
        dto.setChatLieuVo(chiTietSanPham.getChatLieuVo().getTen());
        dto.setChatLieuDay(chiTietSanPham.getChatLieuDay().getTen());
        dto.setKichThuoc(chiTietSanPham.getKichThuoc());
        dto.setChongNuoc(chiTietSanPham.getChongNuoc());
        dto.setLoaiKinh(chiTietSanPham.getLoaiKinh().getTen());
        dto.setHinhDang(chiTietSanPham.getHinhDang().getTen());
        dto.setGioiTinh(sanPham.getGioiTinh().getTen());
        dto.setXuatXu(chiTietSanPham.getXuatXu());
        dto.setBaoHanh(chiTietSanPham.getBaoHanh());
        dto.setCanNang(chiTietSanPham.getCanNang());
        dto.setSoLuong(chiTietSanPham.getSoLuong());
        dto.setChiTietSanPhamId(chiTietSanPham.getId());
        return dto;
    }

    private AllChiTietSanPhamTrangChuDTO createChiTietSanPhamGioiTinhDTO(SanPham sanPham, ChiTietSanPham chiTietSanPham) {
        AllChiTietSanPhamTrangChuDTO dto = new AllChiTietSanPhamTrangChuDTO();

        // Lấy danh sách hình ảnh
        List<String> hinhAnhs = hinhAnhChiTietRepository.getHinhAnhsByIdChiTietSanPham(chiTietSanPham.getId());

        dto.setId(chiTietSanPham.getId());
        dto.setMa(chiTietSanPham.getMa());
        dto.setTen(sanPham.getTen());
        dto.setGia(chiTietSanPham.getGia());

        // Tính giá sau giảm nếu có
        KhuyenMai khuyenMai = chiTietSanPham.getKhuyenMai();
        if (khuyenMai != null && "Đang diễn ra".equalsIgnoreCase(khuyenMai.getTrangThai())) {
            BigDecimal giaSauGiam = tinhGiaSauGiam(dto.getGia(), khuyenMai);
            dto.setGiaSauGiam(giaSauGiam);
        } else {
            dto.setGiaSauGiam(dto.getGia());
        }

        // Cài đặt các thuộc tính khác
        dto.setChongNuoc(chiTietSanPham.getChongNuoc());
        dto.setKichThuoc(chiTietSanPham.getKichThuoc());
        dto.setLoaiKinh(chiTietSanPham.getLoaiKinh().getTen());
        dto.setHinhDang(chiTietSanPham.getHinhDang().getTen());
        dto.setXuatXu(chiTietSanPham.getXuatXu());
        dto.setBaoHanh(chiTietSanPham.getBaoHanh());
        dto.setCanNang(chiTietSanPham.getCanNang());
        dto.setSoLuong(chiTietSanPham.getSoLuong());
        dto.setChatLieuVo(chiTietSanPham.getChatLieuVo().getTen());
        dto.setChatLieuDay(chiTietSanPham.getChatLieuDay().getTen());
        dto.setThuongHieu(sanPham.getThuongHieu().getTen());
        dto.setLoaiMay(chiTietSanPham.getLoaiMay().getTen());
        dto.setGioiTinh(sanPham.getGioiTinh().getTen());
        // Xử lý hình ảnh với điều kiện kiểm tra kích thước danh sách
        if (!hinhAnhs.isEmpty()) {
            dto.setHinhAnhDauTien(hinhAnhs.size() > 0 ? hinhAnhs.get(0) : null);
            dto.setHinhAnhThuHai(hinhAnhs.size() > 1 ? hinhAnhs.get(1) : null);
        }

        return dto;
    }

    private void populateSanPhamChiTietDTO(SanPhamChiTietDTO dto, SanPham sanPham, ChiTietSanPham chiTietSanPham, List<String> hinhAnhs) {
        dto.setSanPhamId(sanPham.getId());
        dto.setMaSanPham(sanPham.getMa());
        dto.setHinhAnh(hinhAnhs);
        dto.setTenSanPham(sanPham.getTen());
        KhuyenMai khuyenMai = chiTietSanPham.getKhuyenMai();
        dto.setGia(chiTietSanPham.getGia());
        if (khuyenMai != null && "Đang diễn ra".equalsIgnoreCase(khuyenMai.getTrangThai())) {
            BigDecimal giaSauGiam = tinhGiaSauGiam(dto.getGia(), khuyenMai);
            dto.setGiaSauGiam(giaSauGiam);
        } else {
            dto.setGiaSauGiam(dto.getGia());
        }
        dto.setTenMauSac(chiTietSanPham.getMauSac().getTen());
        dto.setLoaiMay(chiTietSanPham.getLoaiMay().getTen());
        dto.setChatLieuVo(chiTietSanPham.getChatLieuVo().getTen());
        dto.setChatLieuDay(chiTietSanPham.getChatLieuDay().getTen());
        dto.setKichThuoc(chiTietSanPham.getKichThuoc());
        dto.setChongNuoc(chiTietSanPham.getChongNuoc());
        dto.setLoaiKinh(chiTietSanPham.getLoaiKinh().getTen());
        dto.setHinhDang(chiTietSanPham.getHinhDang().getTen());
        dto.setGioiTinh(sanPham.getGioiTinh().getTen());
        dto.setSoLuong(chiTietSanPham.getSoLuong());
        dto.setXuatXu(chiTietSanPham.getXuatXu());
        dto.setBaoHanh(chiTietSanPham.getBaoHanh());
    }

    public Optional<SanPham> updateSanPham(Long id, SanPham sanPham) {
        Optional<SanPham> sanPhamOptional = sanPhamRepository.findById(id);

        if (sanPhamOptional.isPresent()) {
            SanPham existingSanPham = sanPhamOptional.get();

            // Kiểm tra nếu mã sản phẩm được cập nhật và mã mới bị trùng với mã sản phẩm khác
            if (!existingSanPham.getMa().equals(sanPham.getMa())) {
                boolean isDuplicateCode = sanPhamRepository.existsByMa(sanPham.getMa());
                if (isDuplicateCode) {
                    throw new IllegalArgumentException("Mã sản phẩm '" + sanPham.getMa() + "' đã tồn tại.");
                }
                existingSanPham.setMa(sanPham.getMa()); // Cập nhật mã sản phẩm
            }

            // Cập nhật các thuộc tính khác
            existingSanPham.setTen(sanPham.getTen());
            existingSanPham.setThuongHieu(sanPham.getThuongHieu());
            existingSanPham.setMoTa(sanPham.getMoTa());
            existingSanPham.setGioiTinh(sanPham.getGioiTinh());

            // Lưu đối tượng đã cập nhật vào cơ sở dữ liệu
            sanPhamRepository.save(existingSanPham);

            return Optional.of(existingSanPham);
        }

        return Optional.empty();
    }

    @Transactional
    public boolean updateTrangThai(Long id) {
        // Tìm sản phẩm theo id
        SanPham sanPham = sanPhamRepository.findById(id)
                .orElseThrow(() -> new AppException(404, "Sản phẩm không tồn tại"));

        // Kiểm tra trạng thái hiện tại và đổi trạng thái nếu cần
        if (sanPham.getTrangThai().equalsIgnoreCase("Đang kinh doanh")) {
            sanPham.setTrangThai("Ngừng kinh doanh");
        } else {
            sanPham.setTrangThai("Đang kinh doanh");
        }

        // Lưu cập nhật vào cơ sở dữ liệu
        sanPhamRepository.save(sanPham);

        // Trả về true nếu cập nhật thành công
        return true;
    }
}
