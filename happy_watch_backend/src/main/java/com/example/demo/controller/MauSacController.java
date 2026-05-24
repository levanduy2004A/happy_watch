package com.example.demo.controller;

import com.example.demo.model.MauSac;
import com.example.demo.service.MauSacService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/mau-sac")
public class MauSacController {

    @Autowired
    private MauSacService mauSacService;

    @GetMapping("/all")
    public ResponseEntity<List<MauSac>> getAllMauSacWithDetails() {
        List<MauSac> mauSacList = mauSacService.getAllMauSacWithDetails();
        return ResponseEntity.ok(mauSacList);
    }

    @GetMapping("/chi-tiet")
    public ResponseEntity<MauSac> getMauSacById(@RequestParam Long id) {
        Optional<MauSac> mauSacOptional = mauSacService.getMauSacById(id);
        return mauSacOptional
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping("/add")
    public ResponseEntity<MauSac> addMauSac(@RequestBody MauSac mauSac) {
        Optional<MauSac> mauSacOptional = mauSacService.addMauSac(mauSac);
        return mauSacOptional
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PutMapping("/update")
    public ResponseEntity<MauSac> updateMauSac(@RequestBody MauSac mauSac) {
        Optional<MauSac> mauSacOptional = mauSacService.updateMauSac(mauSac);
        return mauSacOptional
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}
