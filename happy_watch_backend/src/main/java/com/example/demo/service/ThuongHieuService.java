package com.example.demo.service;

import com.example.demo.dto.ThuongHieuSoLuongDTO;
import com.example.demo.model.ThuongHieu;
import com.example.demo.repository.ThuongHieuRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ThuongHieuService {
    @Autowired
    private ThuongHieuRepository thuongHieuRepository;

    public List<ThuongHieu> getAllThuongHieuWithDetails() {
        List<ThuongHieu> result = thuongHieuRepository.findAll();
        return result;
    }

    public Optional<ThuongHieu> getThuongHieuById(Long id) {
        Optional<ThuongHieu> thuongHieuOptional = thuongHieuRepository.findById(id);
        if (thuongHieuOptional.isPresent()) {
            ThuongHieu thuongHieu = thuongHieuOptional.get();
            ThuongHieu dto = new ThuongHieu();
            dto.setId(thuongHieu.getId());
            dto.setMa(thuongHieu.getMa());
            dto.setTen(thuongHieu.getTen());
            dto.setLogo(thuongHieu.getLogo());
            return Optional.of(dto);
        }
        return Optional.empty();
    }

    public Optional<ThuongHieu> addThuongHieu(ThuongHieu thuongHieu) {
        // Kiểm tra trùng tên
        boolean isTenThuongHieuExist = thuongHieuRepository.existsByTen(thuongHieu.getTen());
        if (isTenThuongHieuExist) {
            return Optional.empty(); // Hoặc ném ngoại lệ tùy yêu cầu
        }

        ThuongHieu dto = new ThuongHieu();
        dto.setMa(thuongHieu.getMa());
        dto.setTen(thuongHieu.getTen());
        dto.setLogo(thuongHieu.getLogo());

        ThuongHieu thuongHieuReturn = thuongHieuRepository.save(dto);
        return Optional.of(thuongHieuReturn);
    }

    public Optional<ThuongHieu> updateThuongHieu(ThuongHieu thuongHieu) {
        Optional<ThuongHieu> thuongHieuOptional = thuongHieuRepository.findById(thuongHieu.getId());

        if (thuongHieuOptional.isPresent()) {
            ThuongHieu existingThuongHieu = thuongHieuOptional.get();

            // Kiểm tra trùng tên (loại trừ chính thương hiệu đang được cập nhật)
            boolean isTenThuongHieuExist = thuongHieuRepository.existsByTenAndIdNot(thuongHieu.getTen(), thuongHieu.getId());
            if (isTenThuongHieuExist) {
                throw new IllegalArgumentException("Tên thương hiệu đã tồn tại, không thể cập nhật!");
            }

            // Cập nhật thuộc tính
            existingThuongHieu.setTen(thuongHieu.getTen());
            existingThuongHieu.setLogo(thuongHieu.getLogo());

            // Lưu đối tượng đã cập nhật vào cơ sở dữ liệu
            thuongHieuRepository.save(existingThuongHieu);

            return Optional.of(existingThuongHieu);
        }

        return Optional.empty();
    }

    public List<ThuongHieuSoLuongDTO> getSoLuongSanPhamTheoThuongHieu() {
        return thuongHieuRepository.findSoLuongSanPhamTheoThuongHieu();
    }
}
