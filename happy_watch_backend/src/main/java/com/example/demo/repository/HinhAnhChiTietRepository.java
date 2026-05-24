package com.example.demo.repository;

import com.example.demo.model.HinhAnhChiTiet;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface HinhAnhChiTietRepository extends JpaRepository<HinhAnhChiTiet,Long> {
    List<HinhAnhChiTiet> findByChiTietSanPham_Id(Long idChiTietSanPham);

    @Query("""
    select hact.urlImage from HinhAnhChiTiet hact join ChiTietSanPham ctsp on hact.chiTietSanPham.id = ctsp.id
    where ctsp.id = :id
""")
    List<String> getHinhAnhsByIdChiTietSanPham (@Param("id")Long id);

    @Query("SELECT hact FROM HinhAnhChiTiet hact")
    List<HinhAnhChiTiet> findAll();

    @Transactional
    @Modifying
    @Query("DELETE FROM HinhAnhChiTiet h WHERE h.chiTietSanPham.id = :idChiTietSanPham")
    void deleteByIdChiTietSanPham(@Param("idChiTietSanPham") Long idChiTietSanPham);

    @Query("""
        SELECT ha.urlImage 
        FROM HinhAnhChiTiet ha
        WHERE ha.chiTietSanPham.id = :idCTSP
        ORDER BY ha.id ASC
    """)
    List<String> findFirstTwoImagesByCTSPId(@Param("idCTSP") Long idCTSP);
}
