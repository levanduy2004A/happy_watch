package com.example.demo.service;

import com.example.demo.model.GioiTinh;
import com.example.demo.repository.GioiTinhRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class GioiTinhService {
    @Autowired
    private GioiTinhRepository gioiTinhRepository;

    public List<GioiTinh> getAllGioiTinhWithDetails() {
        List<GioiTinh> result = gioiTinhRepository.findAll();
        return result;
    }

    public Optional<GioiTinh> getGioiTinhById(Long id) {
        Optional<GioiTinh> gioiTinhOptional = gioiTinhRepository.findById(id);
        if (gioiTinhOptional.isPresent()) {
            GioiTinh gioiTinh = gioiTinhOptional.get();
            GioiTinh dto = new GioiTinh();
            dto.setId(gioiTinh.getId());
            dto.setMa(gioiTinh.getMa());
            dto.setTen(gioiTinh.getTen());
            return Optional.of(dto);
        }
        return Optional.empty();
    }

    public Optional<GioiTinh> addGioiTinh(GioiTinh gioiTinh) {
        GioiTinh dto = new GioiTinh();
        dto.setMa(gioiTinh.getMa());
        dto.setTen(gioiTinh.getTen());
        GioiTinh gioiTinhReturn = gioiTinhRepository.save(dto);
        return Optional.of(gioiTinhReturn);
    }

    public Optional<GioiTinh> updateGioiTinh(GioiTinh gioiTinh) {
        Optional<GioiTinh> gioiTinhOptional = gioiTinhRepository.findById(gioiTinh.getId());

        if (gioiTinhOptional.isPresent()) {
            GioiTinh existingGioiTinh = gioiTinhOptional.get();
            existingGioiTinh.setTen(gioiTinh.getTen()); // Cập nhật thuộc tính

            // Lưu đối tượng đã cập nhật vào cơ sở dữ liệu
            gioiTinhRepository.save(existingGioiTinh);

            return Optional.of(existingGioiTinh);
        }

        return Optional.empty();
    }
}
