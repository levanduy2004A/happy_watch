package com.example.demo.repository;

import com.example.demo.model.HoaDon;
import com.example.demo.model.TraHang;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

@Repository
public interface TraHangRepository extends JpaRepository<TraHang,Long> {
    Optional<TraHang> findByHoaDon(HoaDon hoaDon);
    boolean existsByHoaDon(HoaDon hoaDon);
}
