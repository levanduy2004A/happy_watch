package com.example.demo.controller;

import com.example.demo.dto.HinhAnhChiTietReturnDTO;
import com.example.demo.model.HinhAnhChiTiet;
import com.example.demo.service.HinhAnhChiTietService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/hinh-anh-chi-tiet")
public class HinhAnhChiTietController {

    @Autowired
    private HinhAnhChiTietService hinhAnhChiTietService;

    @GetMapping("/all")
    public ResponseEntity<List<HinhAnhChiTietReturnDTO>> getAllHinhAnhChiTietWithDetails() {
        List<HinhAnhChiTietReturnDTO> hinhAnhChiTietList = hinhAnhChiTietService.getAllHinhAnhChiTietWithDetails();
        return ResponseEntity.ok(hinhAnhChiTietList);
    }

    @GetMapping("/chi-tiet")
    public ResponseEntity<HinhAnhChiTietReturnDTO> getHinhAnhChiTietById(@RequestParam Long id) {
        Optional<HinhAnhChiTietReturnDTO> hinhAnhChiTietOptional = hinhAnhChiTietService.getHinhAnhChiTietById(id);
        return hinhAnhChiTietOptional
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping("/add")
    public ResponseEntity<HinhAnhChiTiet> addHinhAnhChiTiet(@RequestBody HinhAnhChiTiet hinhAnhChiTiet) {
        Optional<HinhAnhChiTiet> hinhAnhChiTietOptional = hinhAnhChiTietService.addHinhAnhChiTiet(hinhAnhChiTiet);
        return hinhAnhChiTietOptional
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PutMapping("/update")
    public ResponseEntity<HinhAnhChiTiet> updateChatLieuVo(@RequestBody HinhAnhChiTiet hinhAnhChiTiet) {
        Optional<HinhAnhChiTiet> hinhAnhChiTietOptional = hinhAnhChiTietService.updateHinhAnhChiTiet(hinhAnhChiTiet);
        return hinhAnhChiTietOptional
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}
