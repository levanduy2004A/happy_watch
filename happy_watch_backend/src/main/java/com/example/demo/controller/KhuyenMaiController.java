package com.example.demo.controller;

import com.example.demo.dto.AllChiTietSanPhamTrangChuDTO;
import com.example.demo.dto.KhuyenMaiDTO1;
import com.example.demo.dto.KhuyenMaiSanPhamDTO;
import com.example.demo.model.KhuyenMai;
import com.example.demo.repository.KhuyenMaiRepository;
import com.example.demo.service.KhuyenMaiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/khuyenmai")
@CrossOrigin()
public class KhuyenMaiController {
    @Autowired
    private KhuyenMaiService khuyenMaiService;
    @Autowired
    private KhuyenMaiRepository khuyenMaiRepository;
    @PostMapping("/create")
    public ResponseEntity<?> createKhuyenMai(@RequestBody KhuyenMaiSanPhamDTO dto) {
        try {
            KhuyenMai khuyenMai = khuyenMaiService.createKhuyenMaiWithProducts(dto);
            return ResponseEntity.ok(khuyenMai);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateKhuyenMai(
            @PathVariable Long id,
            @RequestBody KhuyenMaiSanPhamDTO dto) {
        try {
            KhuyenMai updatedKhuyenMai = khuyenMaiService.updateKhuyenMai(id, dto);
            return ResponseEntity.ok(updatedKhuyenMai);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Cập nhật thất bại.");
        }
    }

    @GetMapping("/all")
    public ResponseEntity<List<KhuyenMaiDTO1>> getAllKhuyenMai() {
        List<KhuyenMai> danhSachKhuyenMai = khuyenMaiRepository.findAll();
        List<KhuyenMaiDTO1> danhSachDTO = danhSachKhuyenMai.stream().map(khuyenMai -> {
            // Lấy danh sách ID chi tiết sản phẩm liên kết với khuyến mãi này
            List<Long> idCTSanPhams = khuyenMaiRepository.findChiTietSanPhamIdsByKhuyenMaiId(khuyenMai.getId());

            // Lấy danh sách ID sản phẩm từ danh sách ID chi tiết sản phẩm
            List<Long> idSanPhams = khuyenMaiRepository.findSanPhamIdsByChiTietSanPhamIds(idCTSanPhams);

            // Chuyển đổi entity sang DTO
            return new KhuyenMaiDTO1(
                    khuyenMai.getId(),
                    khuyenMai.getMa(),
                    khuyenMai.getMoTa(),
                    khuyenMai.getLoaiKhuyenMai(),
                    khuyenMai.getPhanTramGiamGia(),
                    khuyenMai.getSoTienGiam(),
                    khuyenMai.getNgayBatDau(),
                    khuyenMai.getNgayKetThuc(),
                    khuyenMai.getDieuKien(),
                    khuyenMai.getTrangThai(),
                    idCTSanPhams, // Truyền danh sách ID chi tiết sản phẩm vào DTO
                    idSanPhams    // Truyền danh sách ID sản phẩm vào DTO
            );
        }).collect(Collectors.toList());
        Collections.reverse(danhSachDTO);
        return ResponseEntity.ok(danhSachDTO);
    }

    @PutMapping("/da-ket-thuc/{id}")
    public ResponseEntity<String> capNhatTrangThai(@PathVariable Long id) {
        try {
            khuyenMaiService.capNhatTrangThaiThanhDaKetThuc(id);
            return ResponseEntity.ok("Cập nhật trạng thái khuyến mãi thành công.");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Lỗi khi cập nhật trạng thái khuyến mãi: " + e.getMessage());
        }
    }

    @GetMapping("/detail/{id}")
    public ResponseEntity<KhuyenMaiDTO1> getKhuyenMaiById(@PathVariable Long id) {
        KhuyenMaiDTO1 dto = khuyenMaiService.getKhuyenMaiById(id);
        return ResponseEntity.ok(dto);
    }

    @GetMapping("/dang-giam-gia")
    public List<AllChiTietSanPhamTrangChuDTO> getAllCTSPDangCoGiamGia() {
        return khuyenMaiService.getAllCTSPDangCoGiamGia();
    }
}

