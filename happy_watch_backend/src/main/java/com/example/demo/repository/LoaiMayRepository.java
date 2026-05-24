package com.example.demo.repository;

import com.example.demo.dto.LoaiMaySoLuongDTO;
import com.example.demo.model.LoaiMay;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface LoaiMayRepository extends JpaRepository<LoaiMay, Long> {
    Optional<LoaiMay> findByMa(String ma);
    @Query("SELECT new com.example.demo.dto.LoaiMaySoLuongDTO(lm.ten, COUNT(ctsp.id)) " +
            "FROM LoaiMay lm " +
            "LEFT JOIN ChiTietSanPham ctsp ON ctsp.loaiMay.id = lm.id " +
            "GROUP BY lm.ten")
    List<LoaiMaySoLuongDTO> findLoaiMayWithChiTietSanPhamCount();
    Optional<LoaiMay> findByTen(String ten);
}
