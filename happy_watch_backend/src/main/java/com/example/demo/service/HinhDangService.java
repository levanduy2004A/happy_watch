package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.model.HinhDang;
import com.example.demo.repository.HinhDangRepository;

@Service
public class HinhDangService {

    private final HinhDangRepository hinhDangRepository;

    @Autowired
    public HinhDangService(HinhDangRepository hinhDangRepository) {
        this.hinhDangRepository = hinhDangRepository;
    }

    public List<HinhDang> getAllHinhDang() {
        return hinhDangRepository.findAll();
    }

    public Optional<HinhDang> getHinhDangById(Long id) {
        return hinhDangRepository.findById(id);
    }

    @Transactional
    public HinhDang addHinhDang(HinhDang hinhDang) {
        // Kiểm tra trùng tên
        Optional<HinhDang> existingHinhDang = hinhDangRepository.findByTen(hinhDang.getTen());
        if (existingHinhDang.isPresent()) {
            throw new IllegalArgumentException("Tên hình dạng đã tồn tại, không thể thêm mới!");
        }

        // Nếu không trùng tên, lưu mới hình dạng
        return hinhDangRepository.save(hinhDang);
    }

    @Transactional
    public Optional<HinhDang> updateHinhDang(HinhDang hinhDang) {
        return hinhDangRepository.findById(hinhDang.getId())
                .map(existingHinhDang -> {
                    // Kiểm tra trùng tên với các hình dạng khác
                    Optional<HinhDang> existingByName = hinhDangRepository.findByTen(hinhDang.getTen());
                    if (existingByName.isPresent() && !existingByName.get().getId().equals(existingHinhDang.getId())) {
                        // Nếu tên đã tồn tại và không phải của chính đối tượng này
                        throw new IllegalArgumentException("Tên hình dạng đã tồn tại, không thể cập nhật!");
                    }

                    // Cập nhật tên và lưu lại
                    existingHinhDang.setTen(hinhDang.getTen());
                    return hinhDangRepository.save(existingHinhDang);
                });
    }

    @Transactional
    public Optional<HinhDang> deleteHinhDang(Long id) {
        return hinhDangRepository.findById(id)
                .map(existingHinhDang -> {
                    hinhDangRepository.delete(existingHinhDang);
                    return existingHinhDang;
                });
    }
}