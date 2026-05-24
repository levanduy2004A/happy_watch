package com.example.demo.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.model.LoaiKinh;
import com.example.demo.service.LoaiKinhService;

@RestController
@RequestMapping("/api/loai-kinh")
public class LoaiKinhController {

    private final LoaiKinhService loaiKinhService;

    @Autowired
    public LoaiKinhController(LoaiKinhService loaiKinhService) {
        this.loaiKinhService = loaiKinhService;
    }

    @GetMapping
    public ResponseEntity<List<LoaiKinh>> getAllLoaiKinh() {
        List<LoaiKinh> loaiKinhs = loaiKinhService.getAllLoaiKinh();
        return ResponseEntity.ok(loaiKinhs);
    }

    @GetMapping("/{id}")
    public ResponseEntity<LoaiKinh> getLoaiKinhById(@PathVariable Long id) {
        Optional<LoaiKinh> loaiKinh = loaiKinhService.getLoaiKinhById(id);
        return loaiKinh.map(ResponseEntity::ok)
                       .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<LoaiKinh> addLoaiKinh(@RequestBody LoaiKinh loaiKinh) {
        LoaiKinh createdLoaiKinh = loaiKinhService.addLoaiKinh(loaiKinh);
        return new ResponseEntity<>(createdLoaiKinh, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<LoaiKinh> updateLoaiKinh(@PathVariable Long id, @RequestBody LoaiKinh loaiKinh) {
        loaiKinh.setId(id);
        Optional<LoaiKinh> updatedLoaiKinh = loaiKinhService.updateLoaiKinh(loaiKinh);
        return updatedLoaiKinh.map(ResponseEntity::ok)
                              .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<LoaiKinh> deleteLoaiKinh(@PathVariable Long id) {
        Optional<LoaiKinh> deletedLoaiKinh = loaiKinhService.deleteLoaiKinh(id);
        return deletedLoaiKinh.map(ResponseEntity::ok)
                              .orElseGet(() -> ResponseEntity.notFound().build());
    }
}