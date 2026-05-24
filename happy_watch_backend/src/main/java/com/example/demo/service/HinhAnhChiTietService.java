package com.example.demo.service;

import com.example.demo.dto.HinhAnhChiTietReturnDTO;
import com.example.demo.model.HinhAnhChiTiet;
import com.example.demo.repository.ChatLieuVoRepository;
import com.example.demo.repository.HinhAnhChiTietRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class HinhAnhChiTietService {

    @Autowired
    private HinhAnhChiTietRepository hinhAnhChiTietRepository;

    public List<HinhAnhChiTietReturnDTO> getAllHinhAnhChiTietWithDetails() {
        List<HinhAnhChiTiet> result = hinhAnhChiTietRepository.findAll();
        List<HinhAnhChiTietReturnDTO> returnDTOList = new ArrayList<>();

        if (!result.isEmpty()) {
            for (HinhAnhChiTiet hinhAnhChiTiet : result) {
                HinhAnhChiTietReturnDTO returnDTO = new HinhAnhChiTietReturnDTO();
                returnDTO.setId(hinhAnhChiTiet.getId());
                returnDTO.setUrlImage(hinhAnhChiTiet.getUrlImage());
                returnDTOList.add(returnDTO);
            }
        }

        return returnDTOList;
    }


    public Optional<HinhAnhChiTietReturnDTO> getHinhAnhChiTietById(Long id) {
        Optional<HinhAnhChiTiet> hinhAnhChiTietOptional = hinhAnhChiTietRepository.findById(id);
        if (hinhAnhChiTietOptional.isPresent()) {
            HinhAnhChiTiet hinhAnhChiTiet = hinhAnhChiTietOptional.get();
            HinhAnhChiTietReturnDTO dto = new HinhAnhChiTietReturnDTO();
            dto.setId(hinhAnhChiTiet.getId());
            dto.setUrlImage(hinhAnhChiTiet.getUrlImage());
            return Optional.of(dto);
        }
        return Optional.empty();
    }

    public Optional<HinhAnhChiTiet> addHinhAnhChiTiet(HinhAnhChiTiet hinhAnhChiTiet) {
        HinhAnhChiTiet dto = new HinhAnhChiTiet();
        dto.setUrlImage(hinhAnhChiTiet.getUrlImage());
        dto.setChiTietSanPham(hinhAnhChiTiet.getChiTietSanPham());
        HinhAnhChiTiet hinhAnhChiTietReturn = hinhAnhChiTietRepository.save(dto);
        return Optional.of(hinhAnhChiTietReturn);
    }

    public Optional<HinhAnhChiTiet> updateHinhAnhChiTiet(HinhAnhChiTiet hinhAnhChiTiet) {
        Optional<HinhAnhChiTiet> hinhAnhChiTietOptional = hinhAnhChiTietRepository.findById(hinhAnhChiTiet.getId());

        if (hinhAnhChiTietOptional.isPresent()) {
            HinhAnhChiTiet existingHinhAnhChiTiet = hinhAnhChiTietOptional.get();
            existingHinhAnhChiTiet.setUrlImage(hinhAnhChiTiet.getUrlImage()); // Cập nhật thuộc tính
            existingHinhAnhChiTiet.setChiTietSanPham(hinhAnhChiTiet.getChiTietSanPham()); // Cập nhật thuộc tính

            // Lưu đối tượng đã cập nhật vào cơ sở dữ liệu
            hinhAnhChiTietRepository.save(existingHinhAnhChiTiet);

            return Optional.of(existingHinhAnhChiTiet);
        }

        return Optional.empty();
    }
}
