package com.example.demo.controller;


import com.example.demo.model.GioiTinh;
import com.example.demo.service.GioiTinhService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/gioi-tinh")
public class GioiTinhController {

    @Autowired
    private GioiTinhService gioiTinhService;

    @GetMapping("/all")
    public ResponseEntity<List<GioiTinh>> getAllGioiTinhWithDetails() {
        List<GioiTinh> gioiTinhList = gioiTinhService.getAllGioiTinhWithDetails();
        return ResponseEntity.ok(gioiTinhList);
    }

    @GetMapping("/chi-tiet")
    public ResponseEntity<GioiTinh> getGioiTinhById(@RequestParam Long id) {
        Optional<GioiTinh> gioiTinhOptional = gioiTinhService.getGioiTinhById(id);
        return gioiTinhOptional
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping("/add")
    public ResponseEntity<GioiTinh> addGioiTinh(@RequestBody GioiTinh gioiTinh) {
        Optional<GioiTinh> gioiTinhOptional = gioiTinhService.addGioiTinh(gioiTinh);
        return gioiTinhOptional
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PutMapping("/update")
    public ResponseEntity<GioiTinh> updateGioiTinh(@RequestBody GioiTinh gioiTinh) {
        Optional<GioiTinh> gioiTinhOptional = gioiTinhService.updateGioiTinh(gioiTinh);
        return gioiTinhOptional
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}
