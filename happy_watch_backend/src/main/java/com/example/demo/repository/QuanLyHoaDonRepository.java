package com.example.demo.repository;

import com.example.demo.model.HoaDon;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuanLyHoaDonRepository extends JpaRepository<HoaDon,Long> {
    @Query("SELECT h FROM HoaDon h WHERE h.hienThi = 1")
    List<HoaDon> findAllWithHienThiEqualsOne();

}
