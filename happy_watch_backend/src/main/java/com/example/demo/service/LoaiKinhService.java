package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.model.LoaiKinh;
import com.example.demo.repository.LoaiKinhRepository;

@Service
public class LoaiKinhService {

    private final LoaiKinhRepository loaiKinhRepository;

    @Autowired
    public LoaiKinhService(LoaiKinhRepository loaiKinhRepository) {
        this.loaiKinhRepository = loaiKinhRepository;
    }

    public List<LoaiKinh> getAllLoaiKinh() {
        return loaiKinhRepository.findAll();
    }

    public Optional<LoaiKinh> getLoaiKinhById(Long id) {
        return loaiKinhRepository.findById(id);
    }

    @Transactional
    public LoaiKinh addLoaiKinh(LoaiKinh loaiKinh) {
        // Kiểm tra trùng tên
        Optional<LoaiKinh> existingLoaiKinh = loaiKinhRepository.findByTen(loaiKinh.getTen());
        if (existingLoaiKinh.isPresent()) {
            throw new IllegalArgumentException("Tên loại kính đã tồn tại, không thể thêm mới!");
        }

        // Nếu không trùng tên, lưu mới loại kính
        return loaiKinhRepository.save(loaiKinh);
    }


    @Transactional
    public Optional<LoaiKinh> updateLoaiKinh(LoaiKinh loaiKinh) {
        return loaiKinhRepository.findById(loaiKinh.getId())
                .map(existingLoaiKinh -> {
                    // Kiểm tra trùng tên với các loại kính khác
                    Optional<LoaiKinh> existingByName = loaiKinhRepository.findByTen(loaiKinh.getTen());
                    if (existingByName.isPresent() && !existingByName.get().getId().equals(existingLoaiKinh.getId())) {
                        // Nếu tên đã tồn tại và không phải của chính đối tượng này
                        throw new IllegalArgumentException("Tên loại kính đã tồn tại, không thể cập nhật!");
                    }

                    // Cập nhật tên và lưu lại
                    existingLoaiKinh.setTen(loaiKinh.getTen());
                    return loaiKinhRepository.save(existingLoaiKinh);
                });
    }


    @Transactional
    public Optional<LoaiKinh> deleteLoaiKinh(Long id) {
        return loaiKinhRepository.findById(id)
                .map(existingLoaiKinh -> {
                    loaiKinhRepository.delete(existingLoaiKinh);
                    return existingLoaiKinh;
                });
    }
}