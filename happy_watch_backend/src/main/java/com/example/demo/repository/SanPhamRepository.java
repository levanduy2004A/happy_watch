package com.example.demo.repository;

import com.example.demo.dto.AllSanPhamTrangChuDTO;
import com.example.demo.dto.ChiTietSanPhamDayDuDTO;
import com.example.demo.model.SanPham;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;


@Repository
public interface SanPhamRepository extends JpaRepository<SanPham, Long> {
    Page<SanPham> findAll(Pageable pageable);
    List<SanPham> findByMaIn(List<String> maSanPhams);
    SanPham findByMa(String ma);
    @Query("""
    select sp from SanPham sp where sp.ma = :ma
""")
    Optional<SanPham> findSanPhamByma(String ma);

    @Query(value = "SELECT sp.id, sp.ma, sp.ten, ctsp.gia, " +
            "CASE " +
            "   WHEN khuyenMai.loaiKhuyenMai = 'phan tram' THEN ctsp.gia * (1 - khuyenMai.phanTramGiamGia / 100) " +
            "   WHEN khuyenMai.loaiKhuyenMai = 'so tien' THEN ctsp.gia - khuyenMai.soTienGiam " +
            "   ELSE ctsp.gia " +
            "END AS giaSauGiam, " +
            "(SELECT GROUP_CONCAT(ha.urlImage) FROM hinh_anh ha WHERE ha.id_san_pham = sp.id) AS hinhAnhUrls " +
            "FROM san_pham sp " +
            "JOIN chi_tiet_san_pham ctsp ON ctsp.id_san_pham = sp.id " +
            "LEFT JOIN khuyen_mai khuyenMai ON khuyenMai.id = sp.id_khuyen_mai " +
            "WHERE ctsp.id = (SELECT MIN(id) FROM chi_tiet_san_pham WHERE id_san_pham = sp.id)", nativeQuery = true)
    List<Object[]> findAllSanPhamWithDiscount();

    @Query("""
    select sum(ctsp.soLuong) from ChiTietSanPham ctsp
    join SanPham sp on ctsp.sanPham.id = sp.id
    WHERE sp.id = :id
""")
    Integer soLuongSanPhamCTSP(Long id);

    boolean existsByMa(String ma);
    boolean existsByTen(String ten);
}
