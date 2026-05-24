package com.example.demo.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.NguoiDung;
import com.example.demo.service.NhanVienService;

@RestController
@RequestMapping("/api/nhan-vien")
@CrossOrigin
public class NhanVienController {
    @Autowired
    private NhanVienService nhanVienService;
    
    @PutMapping("/{id}")
    public ResponseEntity<NguoiDung> setTrangThaiNhanVien(@PathVariable Long id) {
        Optional<NguoiDung> updatedAdmin = nhanVienService.updateNhanVienSetTrangThai(id);
        return updatedAdmin.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
   
}
