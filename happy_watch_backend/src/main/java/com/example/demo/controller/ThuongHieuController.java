package com.example.demo.controller;

import com.example.demo.dto.ThuongHieuSoLuongDTO;
import com.example.demo.model.ThuongHieu;
import com.example.demo.service.ThuongHieuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/thuong-hieu")
public class ThuongHieuController {

    @Autowired
    private ThuongHieuService thuongHieuService;

    @GetMapping("/all")
    public ResponseEntity<List<ThuongHieu>> getAllThuongHieuWithDetails() {
        List<ThuongHieu> thuongHieuList = thuongHieuService.getAllThuongHieuWithDetails();
        return ResponseEntity.ok(thuongHieuList);
    }

    @GetMapping("/chi-tiet")
    public ResponseEntity<ThuongHieu> getThuongHieuById(@RequestParam Long id) {
        Optional<ThuongHieu> thuongHieuOptional = thuongHieuService.getThuongHieuById(id);
        return thuongHieuOptional
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping("/add")
    public ResponseEntity<ThuongHieu> addThuongHieu(@RequestBody ThuongHieu thuongHieu) {
        Optional<ThuongHieu> thuongHieuOptional = thuongHieuService.addThuongHieu(thuongHieu);
        return thuongHieuOptional
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PutMapping("/update")
    public ResponseEntity<ThuongHieu> updateThuongHieu(@RequestBody ThuongHieu thuongHieu) {
        Optional<ThuongHieu> thuongHieuOptional = thuongHieuService.updateThuongHieu(thuongHieu);
        return thuongHieuOptional
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
    @GetMapping("/so-luong")
    public ResponseEntity<List<ThuongHieuSoLuongDTO>> getSoLuongSanPhamTheoThuongHieu() {
        List<ThuongHieuSoLuongDTO> result = thuongHieuService.getSoLuongSanPhamTheoThuongHieu();
        return ResponseEntity.ok(result);
    }
}
