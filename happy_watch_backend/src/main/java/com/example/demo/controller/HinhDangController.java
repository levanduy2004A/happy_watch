package com.example.demo.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.model.HinhDang;
import com.example.demo.service.HinhDangService;

@RestController
@RequestMapping("/api/hinh-dang")
public class HinhDangController {

    private final HinhDangService hinhDangService;

    @Autowired
    public HinhDangController(HinhDangService hinhDangService) {
        this.hinhDangService = hinhDangService;
    }

    @GetMapping
    public ResponseEntity<List<HinhDang>> getAllHinhDang() {
        List<HinhDang> hinhDangs = hinhDangService.getAllHinhDang();
        return ResponseEntity.ok(hinhDangs);
    }

    @GetMapping("/{id}")
    public ResponseEntity<HinhDang> getHinhDangById(@PathVariable Long id) {
        Optional<HinhDang> hinhDang = hinhDangService.getHinhDangById(id);
        return hinhDang.map(ResponseEntity::ok)
                       .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<HinhDang> addHinhDang(@RequestBody HinhDang hinhDang) {
        HinhDang createdHinhDang = hinhDangService.addHinhDang(hinhDang);
        return new ResponseEntity<>(createdHinhDang, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<HinhDang> updateHinhDang(@PathVariable Long id, @RequestBody HinhDang hinhDang) {
        hinhDang.setId(id);
        Optional<HinhDang> updatedHinhDang = hinhDangService.updateHinhDang(hinhDang);
        return updatedHinhDang.map(ResponseEntity::ok)
                              .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<HinhDang> deleteHinhDang(@PathVariable Long id) {
        Optional<HinhDang> deletedHinhDang = hinhDangService.deleteHinhDang(id);
        return deletedHinhDang.map(ResponseEntity::ok)
                              .orElseGet(() -> ResponseEntity.notFound().build());
    }
}