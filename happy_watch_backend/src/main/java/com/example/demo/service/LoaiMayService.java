package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import com.example.demo.dto.LoaiMaySoLuongDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.model.LoaiMay;
import com.example.demo.repository.LoaiMayRepository;

@Service
public class LoaiMayService {

    private final LoaiMayRepository loaiMayRepository;

    @Autowired
    public LoaiMayService(LoaiMayRepository loaiMayRepository) {
        this.loaiMayRepository = loaiMayRepository;
    }

    public List<LoaiMay> getAllLoaiMay() {
        return loaiMayRepository.findAll();
    }

    public Optional<LoaiMay> getLoaiMayById(Long id) {
        return loaiMayRepository.findById(id);
    }

    @Transactional
    public LoaiMay addLoaiMay(LoaiMay loaiMay) {
        // Kiểm tra trùng tên
        Optional<LoaiMay> existingLoaiMay = loaiMayRepository.findByTen(loaiMay.getTen());
        if (existingLoaiMay.isPresent()) {
            throw new IllegalArgumentException("Tên loại máy đã tồn tại, không thể thêm mới!");
        }

        // Nếu không trùng tên, lưu mới loại máy
        return loaiMayRepository.save(loaiMay);
    }

    @Transactional
    public Optional<LoaiMay> updateLoaiMay(LoaiMay loaiMay) {
        return loaiMayRepository.findById(loaiMay.getId())
                .map(existingLoaiMay -> {
                    // Kiểm tra trùng tên với các loại máy khác
                    Optional<LoaiMay> existingByName = loaiMayRepository.findByTen(loaiMay.getTen());
                    if (existingByName.isPresent() && !existingByName.get().getId().equals(existingLoaiMay.getId())) {
                        // Nếu tên đã tồn tại và không phải của chính đối tượng này
                        throw new IllegalArgumentException("Tên loại máy đã tồn tại, không thể cập nhật!");
                    }

                    // Cập nhật tên và lưu lại
                    existingLoaiMay.setMa(loaiMay.getMa());
                    existingLoaiMay.setTen(loaiMay.getTen());
                    return loaiMayRepository.save(existingLoaiMay);
                });
    }
    @Transactional
    public Optional<LoaiMay> deleteLoaiMay(Long id) {
        return loaiMayRepository.findById(id)
                .map(existingLoaiMay -> {
                    loaiMayRepository.delete(existingLoaiMay);
                    return existingLoaiMay;
                });
    }

    public List<LoaiMaySoLuongDTO> getLoaiMayWithChiTietSanPhamCount() {
        return loaiMayRepository.findLoaiMayWithChiTietSanPhamCount();
    }
}