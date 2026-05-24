package com.example.demo.service;

import com.example.demo.model.MauSac;
import com.example.demo.repository.MauSacRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MauSacService {
    @Autowired
    private MauSacRepository mauSacRepository;

    public List<MauSac> getAllMauSacWithDetails() {
        List<MauSac> result = mauSacRepository.findAll();
        return result;
    }

    public Optional<MauSac> getMauSacById(Long id) {
        Optional<MauSac> mauSacOptional = mauSacRepository.findById(id);
        if (mauSacOptional.isPresent()) {
            MauSac mauSac = mauSacOptional.get();
            MauSac dto = new MauSac();
            dto.setId(mauSac.getId());
            dto.setMa(mauSac.getMa());
            dto.setTen(mauSac.getTen());
            return Optional.of(dto);
        }
        return Optional.empty();
    }

    public Optional<MauSac> addMauSac(MauSac mauSac) {
        // Kiểm tra trùng tên
        Optional<MauSac> existingMauSac = mauSacRepository.findByTen(mauSac.getTen());
        if (existingMauSac.isPresent()) {
            // Nếu trùng tên, ném ngoại lệ với thông báo thích hợp
            throw new IllegalArgumentException("Tên màu sắc đã tồn tại, không thể thêm mới!");
        }

        // Nếu không trùng tên, lưu mới màu sắc
        MauSac dto = new MauSac();
        dto.setMa(mauSac.getMa());
        dto.setTen(mauSac.getTen());
        MauSac mauSacReturn = mauSacRepository.save(dto);
        return Optional.of(mauSacReturn);
    }



    public Optional<MauSac> updateMauSac(MauSac mauSac) {
        Optional<MauSac> mauSacOptional = mauSacRepository.findById(mauSac.getId());

        if (mauSacOptional.isPresent()) {
            MauSac existingMauSac = mauSacOptional.get();

            // Kiểm tra trùng tên với các màu sắc khác
            Optional<MauSac> existingByName = mauSacRepository.findByTen(mauSac.getTen());
            if (existingByName.isPresent() && !existingByName.get().getId().equals(existingMauSac.getId())) {
                throw new IllegalArgumentException("Tên màu sắc đã tồn tại, không thể thêm mới!");
            }

            existingMauSac.setTen(mauSac.getTen()); // Cập nhật thuộc tính

            // Lưu đối tượng đã cập nhật vào cơ sở dữ liệu
            mauSacRepository.save(existingMauSac);

            return Optional.of(existingMauSac);
        }

        return Optional.empty();
    }
}
