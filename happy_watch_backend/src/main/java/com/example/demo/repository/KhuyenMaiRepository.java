package com.example.demo.repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.demo.model.KhuyenMai;

@Repository
public interface KhuyenMaiRepository extends JpaRepository<KhuyenMai, Long> {
    Optional<KhuyenMai> findByMa(String ma);

    @Modifying
    @Transactional
    @Query("UPDATE KhuyenMai k SET k.trangThai = :trangThai, k.ngayKetThuc = :ngayKetThuc WHERE k.id = :id")
    void capNhatTrangThaiVaNgayKetThuc(@Param("id") Long id,
                                       @Param("trangThai") String trangThai,
                                       @Param("ngayKetThuc") LocalDateTime ngayKetThuc);


    @Query("SELECT k FROM KhuyenMai k WHERE k.id = :id")
    Optional<KhuyenMai> findKhuyenMaiById(@Param("id") Long id);

    @Query("SELECT c.id FROM ChiTietSanPham c WHERE c.khuyenMai.id = :khuyenMaiId")
    List<Long> findChiTietSanPhamIdsByKhuyenMaiId(@Param("khuyenMaiId") Long khuyenMaiId);
    @Query("SELECT DISTINCT ctsp.sanPham.id FROM ChiTietSanPham ctsp WHERE ctsp.id IN :idCTSanPhams")
    List<Long> findSanPhamIdsByChiTietSanPhamIds(@Param("idCTSanPhams") List<Long> idCTSanPhams);
    boolean existsByMa(String ma);
}

