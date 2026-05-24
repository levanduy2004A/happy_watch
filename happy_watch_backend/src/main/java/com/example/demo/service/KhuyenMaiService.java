package com.example.demo.service;

import com.example.demo.appException.AppException;
import com.example.demo.dto.AllChiTietSanPhamTrangChuDTO;
import com.example.demo.dto.KhuyenMaiDTO1;
import com.example.demo.dto.KhuyenMaiSanPhamDTO;
import com.example.demo.model.ChiTietSanPham;
import com.example.demo.model.KhuyenMai;
import com.example.demo.model.SanPham;
import com.example.demo.repository.ChiTietSanPhamRepository;
import com.example.demo.repository.HinhAnhChiTietRepository;
import com.example.demo.repository.KhuyenMaiRepository;
import com.example.demo.repository.SanPhamRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class KhuyenMaiService {

    @Autowired
    private KhuyenMaiRepository khuyenMaiRepository;

    @Autowired
    private SanPhamRepository sanPhamRepository;
    @Autowired
    private SanPhamService sanPhamService;
    @Autowired
    private ChiTietSanPhamRepository chiTietSanPhamRepository;
    @Autowired
    private HinhAnhChiTietRepository hinhAnhChiTietRepository;

    @Transactional
    public KhuyenMai createKhuyenMaiWithProducts(KhuyenMaiSanPhamDTO dto) {
        // Kiểm tra ngày bắt đầu và kết thúc
        if (dto.getNgayBatDau().isAfter(dto.getNgayKetThuc())) {
            throw new IllegalArgumentException("Ngày bắt đầu không được sau ngày kết thúc.");
        }
        if (khuyenMaiRepository.existsByMa(dto.getMa())) {
            throw new IllegalArgumentException("Mã khuyến mãi đã tồn tại. Vui lòng chọn mã khác.");
        }
        // Kiểm tra điều kiện giảm giá phần trăm hoặc số tiền
        if (dto.getLoaiKhuyenMai().equalsIgnoreCase("phan tram")) {
            if (dto.getPhanTramGiamGia() <= 0 || dto.getPhanTramGiamGia() >= 100) {
                throw new IllegalArgumentException("Phần trăm giảm giá phải lớn hơn 0 và nhỏ hơn 100.");
            }
        } else if (dto.getLoaiKhuyenMai().equalsIgnoreCase("so tien")) {
            if (dto.getSoTienGiam().compareTo(BigDecimal.ZERO) <= 0) {
                throw new IllegalArgumentException("Số tiền giảm giá phải lớn hơn 0.");
            }
        } else {
            throw new IllegalArgumentException("Loại khuyến mãi không hợp lệ.");
        }

        // Tạo và lưu khuyến mãi
        KhuyenMai khuyenMai = new KhuyenMai();
        khuyenMai.setMa(dto.getMa());
        khuyenMai.setMoTa(dto.getMoTa());
        khuyenMai.setLoaiKhuyenMai(dto.getLoaiKhuyenMai());
        // Gán giá trị giảm giá theo loại khuyến mãi
        if (dto.getLoaiKhuyenMai().equalsIgnoreCase("phan tram")) {
            khuyenMai.setPhanTramGiamGia(dto.getPhanTramGiamGia());
        } else if (dto.getLoaiKhuyenMai().equalsIgnoreCase("so tien")) {
            khuyenMai.setSoTienGiam(dto.getSoTienGiam());
        }

        khuyenMai.setNgayBatDau(dto.getNgayBatDau());
        khuyenMai.setNgayKetThuc(dto.getNgayKetThuc());
        khuyenMai.setDieuKien(dto.getDieuKien());

        // Xác định trạng thái khuyến mãi
        LocalDateTime now = LocalDateTime.now(ZoneId.of("Asia/Ho_Chi_Minh"));
        if (dto.getNgayBatDau().isAfter(now)) {
            khuyenMai.setTrangThai("Chưa bắt đầu"); // Trạng thái trước ngày bắt đầu
        } else if (dto.getNgayKetThuc().isBefore(now)) {
            khuyenMai.setTrangThai("Đã kết thúc"); // Trạng thái sau ngày kết thúc
        } else {
            khuyenMai.setTrangThai("Đang diễn ra"); // Trạng thái trong khoảng thời gian
        }

        // Lưu khuyến mãi
        KhuyenMai savedKhuyenMai = khuyenMaiRepository.save(khuyenMai);

        // Áp dụng khuyến mãi cho chi tiết sản phẩm
        dto.getIdChiTietSanPham().forEach(id -> {
            Optional<ChiTietSanPham> chiTietSanPhamOptional = chiTietSanPhamRepository.findById(id);
            if (chiTietSanPhamOptional.isPresent()) {
                ChiTietSanPham chiTietSanPham = chiTietSanPhamOptional.get();

                // Kiểm tra nếu loại khuyến mãi là "so tien" thì soTienGiam phải nhỏ hơn giá của chi tiết sản phẩm
                if (dto.getLoaiKhuyenMai().equalsIgnoreCase("so tien")) {
                    if (dto.getSoTienGiam().compareTo(chiTietSanPham.getGia()) >= 0) {
                        throw new IllegalArgumentException(
                                "Số tiền giảm giá không được lớn hơn hoặc bằng giá của chi tiết sản phẩm có ID " + id
                        );
                    }
                }

                // Gán thực thể KhuyenMai vào chi tiết sản phẩm
                chiTietSanPham.setKhuyenMai(savedKhuyenMai);
                chiTietSanPhamRepository.save(chiTietSanPham);
            } else {
                throw new IllegalArgumentException("Chi tiết sản phẩm với ID " + id + " không tồn tại.");
            }
        });

        return savedKhuyenMai;
    }

    @Transactional
    public KhuyenMai updateKhuyenMai(Long id, KhuyenMaiSanPhamDTO dto) {
        // Tìm khuyến mãi theo ID
        KhuyenMai khuyenMai = khuyenMaiRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Khuyến mãi với ID " + id + " không tồn tại."));

        // Kiểm tra trùng mã nếu mã mới khác mã hiện tại
        if (!khuyenMai.getMa().equals(dto.getMa()) && khuyenMaiRepository.existsByMa(dto.getMa())) {
            throw new IllegalArgumentException("Mã khuyến mãi đã tồn tại. Vui lòng chọn mã khác.");
        }

        // Lấy danh sách chi tiết sản phẩm hiện đang liên kết với khuyến mãi này
        List<ChiTietSanPham> danhSachChiTietSanPham = chiTietSanPhamRepository.findByKhuyenMaiId(id);

        // Gỡ bỏ khuyến mãi khỏi các chi tiết sản phẩm này
        danhSachChiTietSanPham.forEach(chiTietSanPham -> {
            chiTietSanPham.setKhuyenMai(null); // Xóa liên kết khuyến mãi
            chiTietSanPhamRepository.save(chiTietSanPham); // Cập nhật lại chi tiết sản phẩm
        });

        // Kiểm tra ngày bắt đầu và ngày kết thúc
        if (dto.getNgayBatDau().isAfter(dto.getNgayKetThuc())) {
            throw new IllegalArgumentException("Ngày bắt đầu không được sau ngày kết thúc.");
        }

        // Kiểm tra phần trăm giảm giá nếu loại khuyến mãi là 'phan tram'
        if (dto.getLoaiKhuyenMai().equalsIgnoreCase("phan tram")) {
            if (dto.getPhanTramGiamGia() >= 100 || dto.getPhanTramGiamGia() <= 0) {
                throw new IllegalArgumentException("Phần trăm giảm giá phải lớn hơn 0 và nhỏ hơn 100");
            }
            // Đặt giá trị giảm giá phần trăm vào khuyến mãi
            khuyenMai.setPhanTramGiamGia(dto.getPhanTramGiamGia());
        }

        // Kiểm tra số tiền giảm nếu loại khuyến mãi là 'so tien'
        if (dto.getLoaiKhuyenMai().equalsIgnoreCase("so tien")) {
            if (dto.getSoTienGiam().compareTo(BigDecimal.ZERO) <= 0) {
                throw new IllegalArgumentException("Số tiền giảm giá phải lớn hơn 0");
            }
            khuyenMai.setSoTienGiam(dto.getSoTienGiam());
        }

        // Cập nhật thông tin khuyến mãi khác
        khuyenMai.setMa(dto.getMa());
        khuyenMai.setMoTa(dto.getMoTa());
        khuyenMai.setLoaiKhuyenMai(dto.getLoaiKhuyenMai());
        khuyenMai.setNgayBatDau(dto.getNgayBatDau());
        khuyenMai.setNgayKetThuc(dto.getNgayKetThuc());
        khuyenMai.setDieuKien(dto.getDieuKien());

        // Cập nhật trạng thái dựa trên ngày bắt đầu và ngày kết thúc
        LocalDateTime now = LocalDateTime.now(ZoneId.of("Asia/Ho_Chi_Minh"));
        if (dto.getNgayBatDau() != null && dto.getNgayKetThuc() != null) {
            if (now.isBefore(dto.getNgayBatDau())) {
                khuyenMai.setTrangThai("Chưa bắt đầu"); // Trạng thái trước ngày bắt đầu
            } else if (now.isAfter(dto.getNgayKetThuc())) {
                khuyenMai.setTrangThai("Đã kết thúc"); // Trạng thái sau ngày kết thúc
            } else {
                khuyenMai.setTrangThai("Đang diễn ra"); // Trạng thái trong khoảng thời gian
            }
        } else {
            khuyenMai.setTrangThai("Không xác định"); // Nếu thiếu ngày bắt đầu hoặc kết thúc
        }

        // Lưu thông tin khuyến mãi đã cập nhật
        KhuyenMai savedKhuyenMai = khuyenMaiRepository.save(khuyenMai);

        // Gán khuyến mãi cho danh sách chi tiết sản phẩm mới
        dto.getIdChiTietSanPham().forEach(idChiTietSanPham -> {
            Optional<ChiTietSanPham> chiTietSanPhamOptional = chiTietSanPhamRepository.findById(idChiTietSanPham);
            if (chiTietSanPhamOptional.isPresent()) {
                ChiTietSanPham chiTietSanPham = chiTietSanPhamOptional.get();

                // Nếu loại khuyến mãi là 'so tien', kiểm tra số tiền giảm không lớn hơn giá sản phẩm
                if (dto.getLoaiKhuyenMai().equalsIgnoreCase("so tien")) {
                    if (dto.getSoTienGiam().compareTo(chiTietSanPham.getGia()) >= 0) {
                        throw new IllegalArgumentException(
                                "Số tiền giảm giá không được lớn hơn hoặc bằng giá của chi tiết sản phẩm có ID " + idChiTietSanPham
                        );
                    }
                }

                chiTietSanPham.setKhuyenMai(savedKhuyenMai); // Gán khuyến mãi mới
                chiTietSanPhamRepository.save(chiTietSanPham); // Lưu chi tiết sản phẩm
            } else {
                throw new IllegalArgumentException("Chi tiết sản phẩm với ID " + idChiTietSanPham + " không tồn tại.");
            }
        });

        return savedKhuyenMai;
    }



    public void capNhatTrangThaiThanhDaKetThuc(Long id) {
        // Thời gian hiện tại
        LocalDateTime ngayHienTai = LocalDateTime.now();
        // Trạng thái mới
        String trangThaiMoi = "Đã kết thúc";

        // Cập nhật trạng thái và ngày kết thúc
        khuyenMaiRepository.capNhatTrangThaiVaNgayKetThuc(id, trangThaiMoi, ngayHienTai);
    }

    public KhuyenMaiDTO1 getKhuyenMaiById(Long id) {
        // Lấy thông tin khuyến mãi

        KhuyenMai khuyenMai = khuyenMaiRepository.findKhuyenMaiById(id)
                .orElseThrow(() -> new AppException(404,"Khuyến mãi không tồn tại với id: " + id));

        // Lấy danh sách ID sản phẩm
        List<Long> idCTSanPhams = khuyenMaiRepository.findChiTietSanPhamIdsByKhuyenMaiId(id);

        // Chuyển đổi sang DTO
        KhuyenMaiDTO1 dto = new KhuyenMaiDTO1();
        dto.setId(khuyenMai.getId());
        dto.setMa(khuyenMai.getMa());
        dto.setMoTa(khuyenMai.getMoTa());
        dto.setLoaiKhuyenMai(khuyenMai.getLoaiKhuyenMai());
        dto.setPhanTramGiamGia(khuyenMai.getPhanTramGiamGia());
        dto.setSoTienGiam(khuyenMai.getSoTienGiam());
        dto.setNgayBatDau(khuyenMai.getNgayBatDau());
        dto.setNgayKetThuc(khuyenMai.getNgayKetThuc());
        dto.setDieuKien(khuyenMai.getDieuKien());
        dto.setTrangThai(khuyenMai.getTrangThai());
        dto.setIdCTSanPhams(idCTSanPhams);
        return dto;
    }

    public List<AllChiTietSanPhamTrangChuDTO> getAllCTSPDangCoGiamGia() {

        List<Long> ctspIds = chiTietSanPhamRepository.findCTSPIdsWithActiveKhuyenMai();
        // Lấy thông tin chi tiết từng CTSP
        return ctspIds.stream().map(idCTSP -> {
            ChiTietSanPham ctsp = chiTietSanPhamRepository.findById(idCTSP)
                    .orElseThrow(() -> new IllegalArgumentException("CTSP không tồn tại: " + idCTSP));
            List<String> images = hinhAnhChiTietRepository.findFirstTwoImagesByCTSPId(idCTSP);
            String hinhAnhDauTien = images.size() > 0 ? images.get(0) : null;
            String hinhAnhThuHai = images.size() > 1 ? images.get(1) : null;

            // Tạo DTO
            return new AllChiTietSanPhamTrangChuDTO(
                    ctsp.getId(),
                    ctsp.getMa(),
                    ctsp.getSanPham().getTen(),
                    ctsp.getGia(),
                    sanPhamService.tinhGiaSauGiam(ctsp.getGia(), ctsp.getKhuyenMai()),
                    ctsp.getKichThuoc(),
                    ctsp.getChongNuoc(),
                    ctsp.getLoaiKinh().getTen(),
                    ctsp.getHinhDang().getTen(),
                    ctsp.getXuatXu(),
                    ctsp.getBaoHanh(),
                    ctsp.getSoLuong(),
                    ctsp.getCanNang(),
                    hinhAnhDauTien,
                    hinhAnhThuHai,
                    ctsp.getChatLieuVo().getTen(),  // Thêm chatLieuVo từ CTSP
                    ctsp.getChatLieuDay().getTen(), // Thêm chatLieuDay từ CTSP
                    ctsp.getSanPham().getThuongHieu().getTen(), // Lấy tên thương hiệu từ SP
                    ctsp.getLoaiMay().getTen(),
                    ctsp.getSanPham().getGioiTinh().getTen()
            );
        }).collect(Collectors.toList());
    }

}
