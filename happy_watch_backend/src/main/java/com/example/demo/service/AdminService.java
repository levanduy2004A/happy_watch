package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.NguoiDung;
import com.example.demo.repository.NguoiDungRepository;
import com.example.demo.repository.VaiTroRepository;

@Service
public class AdminService {
    @Autowired
    private NguoiDungRepository nguoiDungRepository;
    @Autowired
    private VaiTroRepository vaiTroRepository;

     public List<NguoiDung> getAllAdmin() {
        return nguoiDungRepository.findAll().stream().filter(kh -> kh.getVaiTro().getId() == 1).toList();
    }

    public Optional<NguoiDung> getAdminById(Long id) {
        return nguoiDungRepository.findById(id);
    }

    public NguoiDung addAdmin(NguoiDung nguoiDung) {
        NguoiDung newAdmin = new NguoiDung();
        newAdmin.setMa(nguoiDung.getMa());
        newAdmin.setTen(nguoiDung.getTen());
        newAdmin.setAvatar(nguoiDung.getAvatar());
        newAdmin.setUsername(nguoiDung.getUsername());
        newAdmin.setDienThoai(nguoiDung.getDienThoai());
        newAdmin.setPassword(nguoiDung.getPassword());
        newAdmin.setGioiTinh(nguoiDung.getGioiTinh());
        newAdmin.setTrangThai(nguoiDung.isTrangThai());
        newAdmin.setEmail(nguoiDung.getEmail());
        newAdmin.setVaiTro(vaiTroRepository.findById(1L).get());
        return nguoiDungRepository.save(newAdmin);
    }

    public Optional<NguoiDung> updateAdmin(Long id, NguoiDung nguoiDung) {
        return nguoiDungRepository.findById(id).map(existingAdmin -> {
            existingAdmin.setMa(nguoiDung.getMa());
            existingAdmin.setTen(nguoiDung.getTen());
            existingAdmin.setAvatar(nguoiDung.getAvatar());
            existingAdmin.setUsername(nguoiDung.getUsername());
            existingAdmin.setDienThoai(nguoiDung.getDienThoai());
            existingAdmin.setPassword(nguoiDung.getPassword());
            existingAdmin.setGioiTinh(nguoiDung.getGioiTinh());
            existingAdmin.setTrangThai(nguoiDung.isTrangThai());
            existingAdmin.setEmail(nguoiDung.getEmail());
            return nguoiDungRepository.save(existingAdmin);
        });
    }

    public Optional<NguoiDung> deleteAdmin(Long id) {
        return nguoiDungRepository.findById(id).map(admin -> {
            nguoiDungRepository.delete(admin);
            return admin;
        });
    }
}
