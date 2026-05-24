package com.example.demo.controller;

import com.example.demo.appException.AppException;
import com.example.demo.dto.*;
import com.example.demo.model.ChiTietSanPham;
import com.example.demo.model.SanPham;
import com.example.demo.repository.ChiTietSanPhamRepository;
import com.example.demo.service.ChiTietSanPhamService;
import com.example.demo.service.SanPhamService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/chi-tiet-san-pham")
public class ChiTietSanPhamController {
    @Autowired
    private ChiTietSanPhamService chiTietSanPhamService;
    @Autowired
    private ChiTietSanPhamRepository chiTietSanPhamRepository;
    @Autowired
    private SanPhamService sanPhamService;

    @PostMapping("/add-ctsp")
    public ResponseEntity<ChiTietSanPhamReturnDTO> addChiTietSanPham(@RequestBody ChiTietSanPham chiTietSanPham) {
        ChiTietSanPhamReturnDTO createdChiTietSanPham = chiTietSanPhamService.addChiTietSanPham(chiTietSanPham);
        return new ResponseEntity<>(createdChiTietSanPham, HttpStatus.OK);
    }
    @PutMapping("/{ma}")
    public ResponseEntity<ChiTietSanPhamReturnDTO> updateChiTietSanPham(
            @PathVariable String ma,
            @RequestBody ChiTietSanPham chiTietSanPham) {
        ChiTietSanPhamReturnDTO updatedChiTietSanPham = chiTietSanPhamService.updateChiTietSanPham(ma, chiTietSanPham);
        return new ResponseEntity<>(updatedChiTietSanPham, HttpStatus.OK);
    }

    @GetMapping("/dong-ho-nam")
    public ResponseEntity<List<AllChiTietSanPhamTrangChuDTO>> getSanPhamNam() {
        List<AllChiTietSanPhamTrangChuDTO> sanPhamChiTietDTOList = sanPhamService.getDongHoGioiTinh(1);
        return ResponseEntity.ok(sanPhamChiTietDTOList);
    }

    @GetMapping("/dong-ho-nu")
    public ResponseEntity<List<AllChiTietSanPhamTrangChuDTO>> getSanPhamNu() {
        List<AllChiTietSanPhamTrangChuDTO> sanPhamChiTietDTOList = sanPhamService.getDongHoGioiTinh(2);
        return ResponseEntity.ok(sanPhamChiTietDTOList);
    }

    @PostMapping("/add")
    public ResponseEntity<ChiTietSanPham> addChiTietSanPham1(@RequestBody ChiTietSanPhamAddDTO chiTietSanPhamDTO) {
        ChiTietSanPham savedChiTietSanPham = chiTietSanPhamService.addChiTietSanPham(chiTietSanPhamDTO);
        return ResponseEntity.ok(savedChiTietSanPham);
    }

    @GetMapping("/all")
    public ResponseEntity<List<ChiTietSanPhamReturnDTO>> getAllChiTietSanPham() {
        List<ChiTietSanPhamReturnDTO> chiTietSanPhamReturnDTOList = chiTietSanPhamService.getAllChiTietSanPham();
        return ResponseEntity.ok(chiTietSanPhamReturnDTOList);
    }

    @GetMapping("/chi-tiet")
    public ResponseEntity<ChiTietSanPhamReturnDTO> getChiTietSanPhamById(@RequestParam Long id) {
        ChiTietSanPhamReturnDTO chiTietSanPhamReturnDTO = chiTietSanPhamService.getChiTietSanPhamById(id);
        return ResponseEntity.ok(chiTietSanPhamReturnDTO);
    }

    @GetMapping("/chi-tiet-list-anh")
    public ResponseEntity<ChiTietSanPhamReturnListAnhDTO> getChiTietSanPhamListAnhById(@RequestParam Long id) {
        ChiTietSanPhamReturnListAnhDTO chiTietSanPhamReturnListAnhDTO = chiTietSanPhamService.getChiTietSanPhamListAnhById(id);
        return ResponseEntity.ok(chiTietSanPhamReturnListAnhDTO);
    }

    @GetMapping("/chi-tiet-sp-id")
    public ResponseEntity<List<ChiTietSanPhamReturnDTO>> getChiTietSanPhamByIdSanPham(@RequestParam Long idSanPham) {
        List<ChiTietSanPhamReturnDTO> chiTietSanPhamReturnDTOList = chiTietSanPhamService.getChiTietSanPhamByIdSanPham(idSanPham);
        return ResponseEntity.ok(chiTietSanPhamReturnDTOList);
    }
    @PutMapping("update/{id}")
    public ResponseEntity<ChiTietSanPham> updateChiTietSanPham(
            @PathVariable Long id,
            @RequestBody ChiTietSanPhamAddDTO dto) {
        ChiTietSanPham updatedChiTietSanPham = chiTietSanPhamService.updateChiTietSanPham(id, dto);
        return ResponseEntity.ok(updatedChiTietSanPham);
    }

    @PutMapping("/update-trang-thai/{id}")
    public ResponseEntity<String> updateTrangThai(@PathVariable Long id) {
        boolean updated = chiTietSanPhamService.updateTrangThai(id);
        if (updated) {
            return ResponseEntity.ok("Cập nhật trạng thái chi tiết sản phẩm thành công.");
        } else {
            return ResponseEntity.badRequest().body("Không tìm thấy chi tiết sản phẩm hoặc trạng thái không hợp lệ.");
        }
    }
    @GetMapping("/mota/{idctsp}")
    public ResponseEntity<Map<String, String>> getMoTa(@PathVariable Long idctsp) {
        // Lấy chi tiết sản phẩm từ cơ sở dữ liệu theo idctsp
        ChiTietSanPham chiTietSanPham = chiTietSanPhamRepository.findById(idctsp)
                .orElseThrow(() -> new AppException(404,"Chi tiết sản phẩm không tìm thấy với ID: " + idctsp));

        // Lấy mô tả của chi tiết sản phẩm
        String moTaChiTietSP = chiTietSanPham.getMoTa();

        // Lấy sản phẩm chứa chi tiết sản phẩm
        SanPham sanPham = chiTietSanPham.getSanPham();

        // Lấy mô tả của sản phẩm
        String moTaSanPham = sanPham.getMoTa();

        // Tạo kết quả trả về dưới dạng Map
        Map<String, String> response = new HashMap<>();
        response.put("moTaChiTietSP", moTaChiTietSP);
        response.put("moTaSanPham", moTaSanPham);

        return ResponseEntity.ok(response);
    }
}
