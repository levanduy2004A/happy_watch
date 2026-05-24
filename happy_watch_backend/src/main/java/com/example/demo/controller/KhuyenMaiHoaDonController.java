package com.example.demo.controller;

import com.example.demo.dto.KhuyenMaiHoaDonDTO;
import com.example.demo.dto.KhuyenMaiHoaDonDTO1;
import com.example.demo.dto.KhuyenMaiHoaDonRequest;
import com.example.demo.dto.KhuyenMaiResponse;
import com.example.demo.model.KhuyenMai;
import com.example.demo.model.KhuyenMaiHoaDon;
import com.example.demo.model.KhuyenMaiNguoiDung;
import com.example.demo.repository.KhuyenMaiHoaDonRepository;
import com.example.demo.repository.KhuyenMaiNguoiDungRepository;
import com.example.demo.service.KhuyenMaiHoaDonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static com.example.demo.jwt.JwtTokenProvider.getCurrentTokenInfo;

@RestController
@RequestMapping("/api/khuyenmaihoadon")
public class KhuyenMaiHoaDonController {
    @Autowired
    private KhuyenMaiHoaDonService khuyenMaiHoaDonService;
    @Autowired
    private KhuyenMaiHoaDonRepository khuyenMaiHoaDonRepository;
    @Autowired
    private KhuyenMaiNguoiDungRepository khuyenMaiNguoiDungRepository;
    @PostMapping("/add")
    public ResponseEntity<KhuyenMaiHoaDon> addKhuyenMai(@RequestBody KhuyenMaiHoaDon khuyenMaiHoaDon) {
        KhuyenMaiHoaDon newKhuyenMai = khuyenMaiHoaDonService.addKhuyenMai(khuyenMaiHoaDon);
        return new ResponseEntity<>(newKhuyenMai, HttpStatus.OK);
    }

//    @GetMapping("/khuyen-mai-tot-nhat")
//    public ResponseEntity<KhuyenMaiHoaDon> khuyenMaiTot(@RequestParam BigDecimal tongTienHoaDon) {
//        KhuyenMaiHoaDon newKhuyenMai = khuyenMaiHoaDonService.khuyenMaiTotNhat(tongTienHoaDon);
//        return new ResponseEntity<>(newKhuyenMai, HttpStatus.OK);
//    }
@GetMapping("/khuyen-mai-tot-nhat")
public ResponseEntity<KhuyenMaiHoaDon> khuyenMaiTot(
        @RequestParam BigDecimal tongTienHoaDon,
        @RequestParam(required = false) Long userId) {
    KhuyenMaiHoaDon newKhuyenMai = khuyenMaiHoaDonService.khuyenMaiTotNhat(tongTienHoaDon, userId);
    return new ResponseEntity<>(newKhuyenMai, HttpStatus.OK);
}
    @PostMapping("/add-kmhd")
    public ResponseEntity<KhuyenMaiHoaDon> addKhuyenMai(
                    @RequestBody KhuyenMaiHoaDonDTO1 dto) {

        // Gọi service xử lý logic
        KhuyenMaiHoaDon createdKhuyenMaiHoaDon = khuyenMaiHoaDonService.addKhuyenMaiHoaDon(dto);

        return ResponseEntity.status(HttpStatus.CREATED).body(createdKhuyenMaiHoaDon);
    }
    @PutMapping("/update-kmhd")
    public ResponseEntity<KhuyenMaiHoaDon> updateKhuyenMai(@RequestBody KhuyenMaiHoaDonDTO1 dto) {
        // Lấy danh sách userIds từ request (có thể là danh sách người dùng để áp dụng khuyến mãi cá nhân)
        List<Long> userIds = dto.getUserIds();
        // Cập nhật khuyến mãi qua service
        KhuyenMaiHoaDon updatedKhuyenMaiHoaDon = khuyenMaiHoaDonService.updateKhuyenMaiHoaDon(dto, userIds);

        if (updatedKhuyenMaiHoaDon == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }

        return ResponseEntity.ok(updatedKhuyenMaiHoaDon);
    }

    @GetMapping("/khuyenmai/toanbo")
    public ResponseEntity<List<KhuyenMaiHoaDonDTO1>> getKhuyenMaiToanBo() {
        List<KhuyenMaiHoaDon> khuyenMaiHoaDons = khuyenMaiHoaDonRepository.findByLoaiApDung("TOAN_BO");
        if (khuyenMaiHoaDons.isEmpty()) {
            return ResponseEntity.noContent().build();  // Trả về mã 204 nếu không có khuyến mãi nào
        }

        // Lọc và chuyển đổi các thực thể KhuyenMaiHoaDon thành DTO
        List<KhuyenMaiHoaDonDTO1> dtoList = khuyenMaiHoaDons.stream()
                .filter(khuyenMaiHoaDon -> khuyenMaiHoaDon.getSoLuong() > 0)
                .filter(khuyenMaiHoaDon -> "Đang diễn ra".equalsIgnoreCase(khuyenMaiHoaDon.getTrangThai()))
                .map(khuyenMaiHoaDon -> new KhuyenMaiHoaDonDTO1(
                        khuyenMaiHoaDon.getId(),
                        khuyenMaiHoaDon.getMa(),
                        khuyenMaiHoaDon.getTen(),
                        khuyenMaiHoaDon.getLoaiKhuyenMai(),
                        khuyenMaiHoaDon.getPhanTramGiamGia(),
                        khuyenMaiHoaDon.getSoTienGiam(),
                        khuyenMaiHoaDon.getNgayBatDau(), // Giữ nguyên kiểu LocalDateTime
                        khuyenMaiHoaDon.getNgayKetThuc(), // Giữ nguyên kiểu LocalDateTime
                        khuyenMaiHoaDon.getSoLuong(),
                        khuyenMaiHoaDon.getDieuKien(),
                        khuyenMaiHoaDon.getKhuyenMaiTuGia(),
                        khuyenMaiHoaDon.getTrangThai(),
                        khuyenMaiHoaDon.getLoaiApDung(),
                        null // Không cần userIds cho khuyến mãi toàn bộ
                ))
                .collect(Collectors.toList());

        // Kiểm tra nếu danh sách sau khi lọc rỗng
        if (dtoList.isEmpty()) {
            return ResponseEntity.noContent().build();  // Trả về mã 204 nếu không có khuyến mãi nào hợp lệ
        }
        return ResponseEntity.ok(dtoList);
    }

    @GetMapping("/khuyenmai/canhan")
    public ResponseEntity<List<KhuyenMaiHoaDonDTO1>> getKhuyenMaiCanhan() {
        // Lấy các khuyến mãi liên quan đến người dùng
        Map<String, Object> token = getCurrentTokenInfo();
        if(token != null)
        {
            Long idNhanVien = ((Integer) token.get("id")).longValue();
            System.out.println(idNhanVien);
            List<KhuyenMaiNguoiDung> khuyenMaiNguoiDungs = khuyenMaiNguoiDungRepository.findByNguoiDungId(idNhanVien);
            if (khuyenMaiNguoiDungs.isEmpty()) {
                return ResponseEntity.noContent().build();  // Trả về mã 204 nếu không có khuyến mãi cho người dùng
            }
            // Chuyển đổi thành danh sách DTO cho người dùng
            List<KhuyenMaiHoaDonDTO1> dtoList = khuyenMaiNguoiDungs.stream()
                    .map(khuyenMaiNguoiDung -> khuyenMaiNguoiDung.getKhuyenMaiHoaDon())
                    .filter(khuyenMaiHoaDon -> khuyenMaiHoaDon.getSoLuong() > 0) // Lọc khuyến mãi có số lượng lớn hơn 0
                    .filter(khuyenMaiHoaDon -> "Đang diễn ra".equalsIgnoreCase(khuyenMaiHoaDon.getTrangThai())) // Lọc khuyến mãi có trạng thái là "Đang diễn ra"
                    .map(khuyenMaiHoaDon -> new KhuyenMaiHoaDonDTO1(
                            khuyenMaiHoaDon.getId(),
                            khuyenMaiHoaDon.getMa(),
                            khuyenMaiHoaDon.getTen(),
                            khuyenMaiHoaDon.getLoaiKhuyenMai(),
                            khuyenMaiHoaDon.getPhanTramGiamGia(),
                            khuyenMaiHoaDon.getSoTienGiam(),
                            khuyenMaiHoaDon.getNgayBatDau(),
                            khuyenMaiHoaDon.getNgayKetThuc(),
                            khuyenMaiHoaDon.getSoLuong(),
                            khuyenMaiHoaDon.getDieuKien(),
                            khuyenMaiHoaDon.getKhuyenMaiTuGia(),
                            khuyenMaiHoaDon.getTrangThai(),
                            khuyenMaiHoaDon.getLoaiApDung(),
                            Arrays.asList(idNhanVien) // Truyền userId vào userIds
                    ))
                    .collect(Collectors.toList());

            return ResponseEntity.ok(dtoList);
        }
        List<KhuyenMaiHoaDonDTO1> khuyenMaiHoaDonDTO1s = new ArrayList<>();
        return ResponseEntity.ok(new ArrayList<>(khuyenMaiHoaDonDTO1s));
    }
    @GetMapping("/khuyenmai")
    public ResponseEntity<KhuyenMaiResponse> getKhuyenMai() {
        KhuyenMaiResponse response = khuyenMaiHoaDonService.getKhuyenMai();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/tat-ca")
    public ResponseEntity<List<KhuyenMaiHoaDonDTO>> getTatCaKhuyenMaiHoaDon() {
        List<KhuyenMaiHoaDonDTO> khuyenMaiList = khuyenMaiHoaDonService.getTatCaKhuyenMaiHoaDon();
        return ResponseEntity.ok(khuyenMaiList);
    }

    @PutMapping("/da-ket-thuc/{id}")
    public ResponseEntity<String> capNhatTrangThai(@PathVariable Integer id) {
        try {
            khuyenMaiHoaDonService.capNhatTrangThaiThanhDaKetThuc(id);
            return ResponseEntity.ok("Cập nhật trạng thái thành công.");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Lỗi khi cập nhật trạng thái: " + e.getMessage());
        }
    }
}
