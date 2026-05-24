package com.example.demo.repository;
import com.example.demo.model.GioiTinh;
import com.example.demo.model.HinhDang;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface HinhDangRepository extends JpaRepository<HinhDang, Long> {
    @Query("SELECT hd FROM HinhDang hd")
    List<HinhDang> findAll();

    Optional<HinhDang> findByMa(String ma);
    Optional<HinhDang> findByTen(String ten);
}