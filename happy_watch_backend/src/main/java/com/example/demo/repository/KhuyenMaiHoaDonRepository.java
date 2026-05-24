package com.example.demo.repository;

import com.example.demo.model.KhuyenMaiHoaDon;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface KhuyenMaiHoaDonRepository extends JpaRepository<KhuyenMaiHoaDon,Long> {
    Optional<KhuyenMaiHoaDon> findByMa(String ma);
    List<KhuyenMaiHoaDon> findByLoaiApDung(String loaiApDung);
    @Modifying
    @Transactional
    @Query("UPDATE KhuyenMaiHoaDon k SET k.trangThai = :trangThai, k.ngayKetThuc = :ngayKetThuc WHERE k.id = :id")
    void capNhatTrangThaiVaNgayKetThuc(@Param("id") Integer id,
                                       @Param("trangThai") String trangThai,
                                       @Param("ngayKetThuc") LocalDateTime ngayKetThuc);
    boolean existsByMa(String ma);
}
