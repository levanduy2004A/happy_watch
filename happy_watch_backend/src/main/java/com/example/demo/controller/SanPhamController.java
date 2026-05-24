package com.example.demo.controller;

import java.util.List;
import java.util.Optional;

import com.example.demo.dto.SanPhamReturnDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.dto.SanPhamChiTietDTO;
import com.example.demo.model.SanPham;
import com.example.demo.repository.SanPhamRepository;
import com.example.demo.service.SanPhamService;

@RestController
@CrossOrigin
@RequestMapping("/api/sanpham")
public class SanPhamController {

    @Autowired
    private SanPhamService sanPhamService;

    @Autowired
    private SanPhamRepository sanPhamRepository;

    @GetMapping("/all/p")
    public ResponseEntity<Page<SanPhamChiTietDTO>> getAllSanPhamWithDetails(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<SanPhamChiTietDTO> sanPhamChiTietDTOList = sanPhamService.getAllSanPhamWithDetails(pageable);
        return ResponseEntity.ok(sanPhamChiTietDTOList);
    }

    @GetMapping("/all")
    public ResponseEntity<List<SanPhamChiTietDTO>> getAllSanPham() {
        List<SanPhamChiTietDTO> sanPhamChiTietDTOList = sanPhamService.getAllSanPham();
        return ResponseEntity.ok(sanPhamChiTietDTOList);
    }

    @GetMapping("/tat-ca")
    public ResponseEntity<List<SanPhamReturnDTO>> getAllSanPhamKemSoLuong() {
        List<SanPhamReturnDTO> SanPhamReturnDTOList = sanPhamService.getAllSanPhamKemSoLuong();
        return ResponseEntity.ok(SanPhamReturnDTOList);
    }

    @GetMapping("/detail")
    public ResponseEntity<SanPhamReturnDTO> getSanPhamKemSoLuong(@RequestParam Long id) {
        // Gọi service để lấy DTO
        SanPhamReturnDTO sanPhamReturnDTO = sanPhamService.getSanPhamKemSoLuong(id);

        // Trả về phản hồi HTTP 200 với nội dung là DTO
        return ResponseEntity.ok(sanPhamReturnDTO);
    }

    @GetMapping("/chi-tiet")
    public ResponseEntity<SanPhamChiTietDTO> getSanPhamByMaChiTiet(@RequestParam String maChiTiet) {
        Optional<SanPhamChiTietDTO> sanPhamChiTietDTOOptional = sanPhamService.getSanPhamByMaChiTiet(maChiTiet);
        return sanPhamChiTietDTOOptional
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
    @PostMapping("/create")
    public ResponseEntity<SanPham> createSanPham(@RequestBody SanPham sanPham) {
        SanPham createdSanPham = sanPhamService.createSanPham(sanPham);
        return new ResponseEntity<>(createdSanPham, HttpStatus.OK);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<SanPham> updateSanPham(@PathVariable Long id, @RequestBody SanPham sanPham) {
        Optional<SanPham> updatedSanPham = sanPhamService.updateSanPham(id, sanPham);
        if (updatedSanPham.isPresent()) {
            return new ResponseEntity<>(updatedSanPham.get(), HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PutMapping("/update-trang-thai/{id}")
    public ResponseEntity<String> updateTrangThai(@PathVariable Long id) {
        boolean updated = sanPhamService.updateTrangThai(id);
        if (updated) {
            return ResponseEntity.ok("Cập nhật trạng thái sản phẩm thành công.");
        } else {
            return ResponseEntity.badRequest().body("Không tìm thấy sản phẩm hoặc trạng thái không hợp lệ.");
        }
    }
}
