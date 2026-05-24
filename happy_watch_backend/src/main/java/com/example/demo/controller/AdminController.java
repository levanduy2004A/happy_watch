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
import com.example.demo.service.AdminService;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin
public class AdminController {
    @Autowired
    private AdminService adminService;

    @GetMapping
    public ResponseEntity<List<NguoiDung>> findAllAdmin() {
        List<NguoiDung> AdminList = adminService.getAllAdmin();
        return ResponseEntity.ok(AdminList);
    }

    @GetMapping("/{id}")
    public ResponseEntity<NguoiDung> findAdMinById(@PathVariable Long id) {
        Optional<NguoiDung> Admin = adminService.getAdminById(id);
        return Admin.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Object> createAdmin(@RequestBody NguoiDung nguoiDung) {
        NguoiDung createdAdmin = adminService.addAdmin(nguoiDung);
        return ResponseEntity.ok(createdAdmin);
    }

    @PutMapping("/{id}")
    public ResponseEntity<NguoiDung> updateAdmin(@PathVariable Long id, @RequestBody NguoiDung nguoiDungDTO) {
        Optional<NguoiDung> updatedAdmin = adminService.updateAdmin(id, nguoiDungDTO);
        return updatedAdmin.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Object> deleteAdmin(@PathVariable Long id) {
        Optional<NguoiDung> deletedAdmin = adminService.deleteAdmin(id);
        return deletedAdmin.map(Admin -> ResponseEntity.noContent().build())
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}
