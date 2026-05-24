package com.example.demo.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.NguoiDung;
import com.example.demo.repository.NguoiDungRepository;

@Service
public class NhanVienService {
    @Autowired
    private NguoiDungRepository nguoiDungRepository;

    public Optional<NguoiDung> updateNhanVienSetTrangThai(Long id) {
        return nguoiDungRepository.findById(id).map(existingNhanVien -> {
            existingNhanVien.setTrangThai(existingNhanVien.isTrangThai() ^ true);
            return nguoiDungRepository.save(existingNhanVien);
        });
    }
}
