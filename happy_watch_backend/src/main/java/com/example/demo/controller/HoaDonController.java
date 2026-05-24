package com.example.demo.controller;

import com.example.demo.TrangThai;
import com.example.demo.appException.AppException;
import com.example.demo.dto.*;
import com.example.demo.model.HoaDon;
import com.example.demo.model.KhuyenMaiHoaDon;
import com.example.demo.model.NguoiDung;
import com.example.demo.model.ThanhToan;
import com.example.demo.repository.*;
import com.example.demo.service.ChiTietHoaDonService;
import com.example.demo.service.HoaDonService;
import com.example.demo.service.SanPhamService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.*;

import static com.example.demo.jwt.JwtTokenProvider.getCurrentTokenInfo;

@RestController
@RequestMapping("/api/hoadon")
@CrossOrigin(origins = "http://localhost:3000",
        allowedHeaders = "*",
        methods = {RequestMethod.GET, RequestMethod.POST, RequestMethod.PUT,
                RequestMethod.DELETE, RequestMethod.OPTIONS},
        allowCredentials = "true")
public class HoaDonController {

    @Autowired
    private HoaDonService hoaDonService;
    @Autowired
    private ChiTietHoaDonService chiTietHoaDonService;
    @Autowired
    private SanPhamService sanPhamService;
    @Autowired
    private KhuyenMaiHoaDonRepository khuyenMaiHoaDonRepository;

    @PutMapping("/update-status/{id}")
    public ResponseEntity<?> updateHoaDonStatusToPaid(
            @PathVariable Long id,
            @RequestParam BigDecimal tienKhachDua,
            @RequestParam String phuongThuc,
            @RequestParam(required = false) String maGiaoDich,
            @RequestParam BigDecimal gia,
            @RequestParam(required = false) String maKhuyenMaiHoaDon) {
        try {
            HoaDon updatedHoaDon = hoaDonService.updateHoaDonStatusToPaid(id, tienKhachDua, phuongThuc, gia, maGiaoDich,maKhuyenMaiHoaDon );
            return ResponseEntity.ok(updatedHoaDon);
        } catch (AppException ex) {
            return ResponseEntity.status(ex.getCode()).body(ex.getMessage());
        }
    }
    @PutMapping("/update-status-moi/{id}")
    public ResponseEntity<?> updateHoaDonStatusToPaidMoi(
            @PathVariable Long id,
            @RequestParam BigDecimal tienKhachDua,
            @RequestParam String phuongThuc,
            @RequestParam(required = false) String maGiaoDich,
            @RequestParam BigDecimal gia,
            @RequestParam(required = false) String maKhuyenMaiHoaDon,
            @RequestParam String tenNguoiNhan,
            @RequestParam String tinhThanhPho,
            @RequestParam String quanHuyen,
            @RequestParam String xaPhuongThiTran,
            @RequestParam String diaChiCuThe,
            @RequestParam String dienThoai,
            @RequestParam BigDecimal phiShip) {
        try {
            HoaDon updatedHoaDon = hoaDonService.updateHoaDonStatusToPaidMoi(
                    id, tienKhachDua, phuongThuc, gia, maGiaoDich, maKhuyenMaiHoaDon,
                    tenNguoiNhan, tinhThanhPho, quanHuyen, xaPhuongThiTran, diaChiCuThe, dienThoai,phiShip);
            return ResponseEntity.ok(updatedHoaDon);
        } catch (AppException ex) {
            return ResponseEntity.status(ex.getCode()).body(ex.getMessage());
        }
    }
    @GetMapping("/all")
    public ResponseEntity<List<HoaDonDTO>> getAllHoaDonWithDetails() {
        List<HoaDonDTO> hoaDonList = hoaDonService.getAllHoaDonWithDetails();
        return ResponseEntity.ok(hoaDonList);
    }

    @GetMapping("/all-sp")
    public ResponseEntity<Map<String, Object>> getAllChiTietHoaDon(@RequestParam("idHD") Long idHD) {
        Map<String,Object> test = getCurrentTokenInfo();
        System.out.println(test);
        // Gọi phương thức trong service để lấy danh sách chi tiết hóa đơn và tổng tiền
        Map<String, Object> chiTietHoaDonData = chiTietHoaDonService.getChiTietHoaDon(idHD);

        if (((List<ChiTietHoaDonDTO>) chiTietHoaDonData.get("chiTietHoaDons")).isEmpty()) {
            return ResponseEntity.notFound().build(); // Nếu danh sách trống, trả về 404 Not Found
        }
        return ResponseEntity.ok(chiTietHoaDonData); // Trả về dữ liệu gồm chi tiết hóa đơn và tổng tiền
    }

    @GetMapping("/all-sp-ma")
    public ResponseEntity<?> getAllChiTietHoaDon(@RequestParam("maHD") String maHD) {
        // Gọi phương thức trong service để lấy danh sách chi tiết hóa đơn và tổng tiền
        Map<String, Object> chiTietHoaDonData = chiTietHoaDonService.getChiTietHoaDonMaHoaDon(maHD);
        // Lấy danh sách chi tiết hóa đơn từ Map
        List<ChiTietHoaDonDTO> chiTietHoaDons = (List<ChiTietHoaDonDTO>) chiTietHoaDonData.get("chiTietHoaDons");
        // Kiểm tra nếu danh sách trống và trả về danh sách trống
        if (chiTietHoaDons == null || chiTietHoaDons.isEmpty()) {
            return ResponseEntity.ok(Collections.emptyList()); // Trả về danh sách trống []
        }
        // Trả về dữ liệu nếu có chi tiết hóa đơn
        return ResponseEntity.ok(chiTietHoaDonData);
    }

    @GetMapping("/chi-tiet")
    public ResponseEntity<HoaDonDTO> getHoaDonByMaChiTiet(@RequestParam String maHoaDon) {
        Optional<HoaDonDTO> hoaDonDTOOptional = hoaDonService.getHoaDonByMaChiTiet(maHoaDon);
        return hoaDonDTOOptional
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping("/add")
    public ResponseEntity<HoaDon> addHoaDon(@RequestBody HoaDon hoaDon) {
        Optional<HoaDon> hoaDonOptional = hoaDonService.addHoaDonTaiQuay(hoaDon);
        return hoaDonOptional
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PutMapping("/update")
    public ResponseEntity<HoaDon> updateHoaDon(@RequestBody HoaDon hoaDon) {
        Optional<HoaDon> hoaDonOptional = hoaDonService.updateHoaDon(hoaDon);
        return hoaDonOptional
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/delete")
    public ResponseEntity<HoaDon> deleteHoaDonByMaChiTiet(@RequestParam String maHoaDon) {
        Optional<HoaDon> hoaDonOptional = hoaDonService.deleteHoaDon(maHoaDon);
        return hoaDonOptional
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }


    //hiển thị hóa đơn chưa thanh toán
    @GetMapping("/cho-thanh-toan/{idNguoiDung}")
    public ResponseEntity<List<HoaDon>> getHoaDonChoThanhToan(@PathVariable Long idNguoiDung) {
        List<HoaDon> hoaDonList = hoaDonService.getHoaDonsChoThanhToanByNguoiDungId(idNguoiDung);
        return ResponseEntity.ok(hoaDonList);
    }

    //hiển thị hóa đơn chưa thanh toán
    @GetMapping("/cho-thanh-toan")//Nháppppppppppp
    public ResponseEntity<List<HoaDon>> getAllHoaDonChoThanhToan() {
        List<HoaDon> hoaDonList = hoaDonService.getAllHoaDonsChoThanhToan();
        return ResponseEntity.ok(hoaDonList);
    }
    //hiển thị hóa đơn đã thanh toán

    @GetMapping("/paid")
    public ResponseEntity<List<HoaDon>> getAllHoaDonPaid() {
        List<HoaDon> hoaDonList = hoaDonService.getAllHoaDonsPaid();
        return ResponseEntity.ok(hoaDonList);
    }


    // cập nhật trạng thái hóa đơn thành "Cancelled"
    @PutMapping("/cancel/{id}")
    public ResponseEntity<String> cancelHoaDon(@PathVariable Long id, @RequestParam(required = false) String ghiChu) {
        boolean isUpdated = hoaDonService.cancelHoaDon(id, ghiChu);
        if (isUpdated) {
            return ResponseEntity.ok("Hóa đơn đã được hủy thành công.");
        } else {
            return ResponseEntity.badRequest().body("Không tìm thấy hóa đơn hoặc không thể cập nhật.");
        }
    }

    // hiển thị hóa đơn đã hủy
    @GetMapping("/cancelled")
    public ResponseEntity<List<HoaDon>> getAllHoaDonCancelled() {
        List<HoaDon> hoaDonList = hoaDonService.getAllHoaDonsCancelled();
        return ResponseEntity.ok(hoaDonList);
    }

    // cập nhật trạng thái hóa đơn thành đã xác nhận
    @PutMapping("/confirm-with-address/{idHoaDon}")
    public ResponseEntity<String> confirmHoaDonWithAddress(
            @PathVariable Long idHoaDon,
            @RequestParam(required = false) String tenNguoiNhan,
            @RequestParam(required = false) String tinhThanhPho,
            @RequestParam(required = false) String quanHuyen,
            @RequestParam(required = false) String xaPhuongThiTran,
            @RequestParam(required = false) String diaChiCuThe,
            @RequestParam(required = false) String dienThoai,
            @RequestParam BigDecimal tongTienHoaDon,
            @RequestParam BigDecimal phiShip,
            @RequestParam(required = false) String maKhuyenMaiHoaDon) {  // maKhuyenMaiHoaDon là không bắt buộc

        try {
            boolean isUpdated = hoaDonService.confirmHoaDonWithAddress(
                    idHoaDon, tenNguoiNhan, tinhThanhPho, quanHuyen,
                    xaPhuongThiTran, diaChiCuThe, dienThoai,
                    tongTienHoaDon, phiShip, maKhuyenMaiHoaDon);  // Truyền vào maKhuyenMaiHoaDon
            if (isUpdated) {
                return ResponseEntity.ok("Hóa đơn đã được xác nhận và địa chỉ đã được cập nhật.");
            } else {
                return ResponseEntity.badRequest().body("Không tìm thấy hóa đơn hoặc không thể cập nhật địa chỉ.");
            }
        } catch (AppException ex) {
            return ResponseEntity.status(ex.getCode()).body(ex.getMessage());
        }
    }

    @PutMapping("/completed-with-address/{idHoaDon}")
    public ResponseEntity<String> completedHoaDonWithAddress(
            @PathVariable Long idHoaDon,
            @RequestParam(required = false) String tenNguoiNhan,
            @RequestParam(required = false) String tinhThanhPho,
            @RequestParam(required = false) String quanHuyen,
            @RequestParam(required = false) String xaPhuongThiTran,
            @RequestParam(required = false) String diaChiCuThe,
            @RequestParam(required = false) String dienThoai,
            @RequestParam BigDecimal tongTienHoaDon,
            @RequestParam BigDecimal phiShip,
            @RequestParam(required = false) String maKhuyenMaiHoaDon) {  // maKhuyenMaiHoaDon là không bắt buộc

        try {
            // Kiểm tra nếu có mã khuyến mãi
            if (maKhuyenMaiHoaDon != null && !maKhuyenMaiHoaDon.isEmpty()) {
                // Kiểm tra mã khuyến mãi có hợp lệ không
                KhuyenMaiHoaDon khuyenMaiHoaDon = khuyenMaiHoaDonRepository.findByMa(maKhuyenMaiHoaDon)
                        .orElseThrow(() -> new AppException(404, "Khuyến mãi không tồn tại với mã: " + maKhuyenMaiHoaDon));
            }

            boolean isUpdated = hoaDonService.completedHoaDonWithAddress(
                    idHoaDon, tenNguoiNhan, tinhThanhPho, quanHuyen,
                    xaPhuongThiTran, diaChiCuThe, dienThoai,
                    tongTienHoaDon, phiShip, maKhuyenMaiHoaDon);  // Truyền vào maKhuyenMaiHoaDon

            if (isUpdated) {
                return ResponseEntity.ok("Hóa đơn đã được xác nhận và địa chỉ đã được cập nhật.");
            } else {
                return ResponseEntity.badRequest().body("Không tìm thấy hóa đơn hoặc không thể cập nhật địa chỉ.");
            }
        } catch (AppException ex) {
            return ResponseEntity.status(ex.getCode()).body(ex.getMessage());
        }
    }
    //thêm loại hóa đơn
    @PutMapping("/update-loai-hoa-don/{id}")
    public ResponseEntity<?> updateLoaiHoaDon(
            @PathVariable Long id,
            @RequestParam String loaiHoaDon) {
        try {
            HoaDon updatedHoaDon = hoaDonService.updateLoaiHoaDon(id, loaiHoaDon);
            return ResponseEntity.ok(updatedHoaDon);
        } catch (AppException ex) {
            return ResponseEntity.status(ex.getCode()).body(ex.getMessage());
        }
    }

    @GetMapping("/mua-ngay")
    public ResponseEntity<SanPhamChiTietDTO> muaNgay(@RequestParam String maChiTiet) {
        Optional<SanPhamChiTietDTO> sanPhamChiTietDTOOptional = sanPhamService.getSanPhamByMaChiTiet(maChiTiet);
        return sanPhamChiTietDTOOptional
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());

    }


    @Transactional
    @PostMapping("/xac-nhan-mua-ngay")
    public ResponseEntity<HoaDonResponseDTO> updateHoaDon(@RequestBody HoaDonChiTietRequest request) {
        try {
            HoaDonResponseDTO hoaDonResponse = hoaDonService.capNhatHoaDon(request);
            return ResponseEntity.ok(hoaDonResponse);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    @PostMapping("/xac-nhan-thanh-toan")
    public ResponseEntity<?> xacNhanThanhToan(
            @RequestParam String maHoaDon,
            @RequestBody ThanhToan thanhToan) {
        try {
            ThanhToan updatedHoaDon = hoaDonService.xacNhanThanhToan(maHoaDon, thanhToan);
            return ResponseEntity.ok(updatedHoaDon);
        } catch (AppException ex) {
            return ResponseEntity.status(ex.getCode()).body(ex.getMessage());
        }
    }
    @PostMapping("/thanh-toan-mua-ngay")
    public ResponseEntity<?> xacNhanThanhToan2(
            @RequestParam String maHoaDon,
            @RequestBody ThanhToan thanhToan) {
        try {
            ThanhToan updatedHoaDon = hoaDonService.xacNhanThanhToan2(maHoaDon, thanhToan);
            return ResponseEntity.ok(updatedHoaDon);
        } catch (AppException ex) {
            return ResponseEntity.status(ex.getCode()).body(ex.getMessage());
        }
    }
    @GetMapping("/lich-su-thanh-toan")
    public ResponseEntity<?> lichSuHoaDon(
            @RequestParam String maHoaDon) {
        try {
            ThanhToan listThanhToan = hoaDonService.lichSuThanhToan(maHoaDon);
            return ResponseEntity.ok(listThanhToan);
        } catch (AppException ex) {
            return ResponseEntity.status(ex.getCode()).body(ex.getMessage());
        }
    }

    @GetMapping("/hoa-don-nhan-vien")
    public ResponseEntity<?> hoaDonNhanVien(
            @RequestParam String maNhanVien) {
        try {
            List<HoaDon> listHoaDon = hoaDonService.hoaDonNhanVien(maNhanVien);
            return ResponseEntity.ok(listHoaDon);
        } catch (AppException ex) {
            return ResponseEntity.status(ex.getCode()).body(ex.getMessage());
        }
    }
    @PutMapping("/phi-ship/{maHoaDon}")
    public ResponseEntity<HoaDonDTO> updatePhiShip(@PathVariable String maHoaDon, @RequestBody Map<String, BigDecimal> request) {
        BigDecimal phiShip = request.get("phiShip");
        HoaDon updatedHoaDon = hoaDonService.updatePhiShip(maHoaDon, phiShip);
        HoaDonDTO hoaDonDTO = new HoaDonDTO(updatedHoaDon);  // Chuyển đổi HoaDon thành DTO
        return ResponseEntity.ok(hoaDonDTO);
    }

    @GetMapping("/hoa-don-nguoi-dung")
    public ResponseEntity<?> hoaDonNhanVien(
            @RequestParam Integer idHD) {
        try {
            NguoiDung nguoiDung = hoaDonService.getNguoiDungOnHoaDon(idHD);
            return ResponseEntity.ok(nguoiDung);
        } catch (AppException ex) {
            return ResponseEntity.status(ex.getCode()).body(ex.getMessage());
        }
    }

    @GetMapping("/thong-tin")
    public ResponseEntity<HoaDonResponseDTO> getThongTinHoaDon(@RequestParam String maHoaDon) {
        HoaDonResponseDTO hoaDonResponse = hoaDonService.getThongTinHoaDon1(maHoaDon);
        return ResponseEntity.ok(hoaDonResponse);
    }

    @PutMapping("/huy-hoa-don-ma/{maHoaDon}")
    public ResponseEntity<String> huyHoaDon(@PathVariable String maHoaDon) {
        try {
            hoaDonService.capNhatTrangThaiHoaDon(maHoaDon, TrangThai.DA_HUY);
            return ResponseEntity.ok("Hóa đơn đã được hủy thành công.");
        } catch (NoSuchElementException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Hóa đơn không tồn tại.");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Có lỗi xảy ra. Vui lòng thử lại.");
        }
    }

    @GetMapping("/email/{id}")
    public ResponseEntity<String> getEmailByHoaDonId(@PathVariable Long id) {
        try {
            String email = hoaDonService.getEmailByHoaDonId(id);
            if (email != null) {
                return ResponseEntity.ok(email);
            } else {
                return ResponseEntity.ok("null"); // Nếu không có email, trả về null
            }
        } catch (NoSuchElementException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Không tìm thấy hóa đơn với Id: " + id);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Có lỗi xảy ra. Vui lòng thử lại.");
        }
    }
    @PutMapping("/add-email")
    public ResponseEntity<String> addEmailToHoaDon(@RequestParam String email, @RequestParam String maHoaDon) {
        try {
            hoaDonService.addEmailToHoaDon(email, maHoaDon);
            return ResponseEntity.ok("Email đã được thêm vào hóa đơn thành công.");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Đã xảy ra lỗi: " + e.getMessage());
        }
    }
}
