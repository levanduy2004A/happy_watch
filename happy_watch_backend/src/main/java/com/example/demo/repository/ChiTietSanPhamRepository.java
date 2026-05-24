package com.example.demo.repository;

import com.example.demo.dto.SanPhamChiTietDTO;
import com.example.demo.model.ChiTietSanPham;
import com.example.demo.model.KhuyenMai;
import com.example.demo.model.SanPham;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ChiTietSanPhamRepository extends JpaRepository<ChiTietSanPham, Long> {
    List<ChiTietSanPham> findBySanPham_Id(Long sanPhamId);
    Optional<ChiTietSanPham> findByMa(String ma);
    List<ChiTietSanPham> findByKhuyenMaiId(Long id);
    @Query("""
    SELECT ctsp FROM ChiTietSanPham ctsp
    JOIN SanPham sp ON ctsp.sanPham.id = sp.id
    WHERE sp.gioiTinh.id = :gioiTinhId
    ORDER BY ctsp.gia DESC
""")
    Page<ChiTietSanPham> findChiTietSanPhamByGioiTinhOrderByGiaDesc(@Param("gioiTinhId") int gioiTinhId, Pageable pageable);
    @Query("SELECT c FROM ChiTietSanPham c WHERE c.khuyenMai IS NOT NULL")
    List<ChiTietSanPham> findChiTietSanPhamWithKhuyenMai();

    @Query(value = """
    SELECT ctsp.id 
    FROM chi_tiet_san_pham ctsp
    JOIN khuyen_mai km ON ctsp.id_khuyen_mai = km.id
    WHERE km.trang_thai = N'Đang diễn ra'
""", nativeQuery = true)
    List<Long> findCTSPIdsWithActiveKhuyenMai();
}
