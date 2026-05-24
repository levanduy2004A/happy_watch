package com.example.demo.repository;

import com.example.demo.model.HoaDon;
import com.example.demo.model.LichSuTrangThai;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LichSuTrangThaiRepository extends JpaRepository<LichSuTrangThai,Long> {
    List<LichSuTrangThai> findByHoaDonId(Long hoaDonId);
    @Query("SELECT l FROM LichSuTrangThai l WHERE l.hoaDon.id = :hoaDonId ORDER BY l.ngayChinhSua DESC")
    List<LichSuTrangThai> findByHoaDonIdOrdered(@Param("hoaDonId") Long hoaDonId);

    List<LichSuTrangThai> findByHoaDon_MaOrderByNgayChinhSuaAsc(String maHoaDon);
    boolean existsByHoaDonAndTrangThaiDaLuu(HoaDon hoaDon, String trangThaiDaLuu);
}
