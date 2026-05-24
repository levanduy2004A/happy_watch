package com.example.demo.controller;

import java.util.List;
import java.util.Optional;

import com.example.demo.dto.LoaiMaySoLuongDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import com.example.demo.model.LoaiMay;
import com.example.demo.service.LoaiMayService;


@RestController
@RequestMapping("/api/loai-may")
public class LoaiMayController {

    private final LoaiMayService loaiMayService;

    @Autowired
    public LoaiMayController(LoaiMayService loaiMayService) {
        this.loaiMayService = loaiMayService;
    }

    @GetMapping
    public ResponseEntity<List<LoaiMay>> getAllLoaiMay() {
        List<LoaiMay> loaiMays = loaiMayService.getAllLoaiMay();
        return ResponseEntity.ok(loaiMays);
    }

    @GetMapping("/{id}")
    public ResponseEntity<LoaiMay> getLoaiMayById(@PathVariable Long id) {
        Optional<LoaiMay> loaiMay = loaiMayService.getLoaiMayById(id);
        return loaiMay.map(ResponseEntity::ok)
                      .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "LoaiMay not found"));
    }

    @PostMapping
    public ResponseEntity<LoaiMay> addLoaiMay(@RequestBody LoaiMay loaiMay) {
        LoaiMay createdLoaiMay = loaiMayService.addLoaiMay(loaiMay);
        return new ResponseEntity<>(createdLoaiMay, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<LoaiMay> updateLoaiMay(@PathVariable Long id, @RequestBody LoaiMay loaiMay) {
        loaiMay.setId(id);
        Optional<LoaiMay> updatedLoaiMay = loaiMayService.updateLoaiMay(loaiMay);
        return updatedLoaiMay.map(ResponseEntity::ok)
                             .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "LoaiMay not found"));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<LoaiMay> deleteLoaiMay(@PathVariable Long id) {
        Optional<LoaiMay> deletedLoaiMay = loaiMayService.deleteLoaiMay(id);
        return deletedLoaiMay.map(ResponseEntity::ok)
                             .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "LoaiMay not found"));
    }

    @GetMapping("/loai-may-so-luong")
    public ResponseEntity<List<LoaiMaySoLuongDTO>> getLoaiMayWithCount() {
        List<LoaiMaySoLuongDTO> result = loaiMayService.getLoaiMayWithChiTietSanPhamCount();
        return ResponseEntity.ok(result);
    }
}