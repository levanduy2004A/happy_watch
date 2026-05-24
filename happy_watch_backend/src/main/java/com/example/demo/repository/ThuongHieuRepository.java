package com.example.demo.repository;

import com.example.demo.dto.ThuongHieuSoLuongDTO;
import com.example.demo.model.ThuongHieu;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ThuongHieuRepository extends JpaRepository<ThuongHieu, Long> {
    @Query("SELECT th FROM ThuongHieu th")
    List<ThuongHieu> findAll();

    Optional<ThuongHieu> findByMa(String ma);
    @Query("SELECT new com.example.demo.dto.ThuongHieuSoLuongDTO(th.ten, COUNT(sp.id)) " +
            "FROM SanPham sp " +
            "JOIN sp.thuongHieu th " +
            "GROUP BY th.ten")
    List<ThuongHieuSoLuongDTO> findSoLuongSanPhamTheoThuongHieu();
    boolean existsByTen(String ten);
    boolean existsByTenAndIdNot(String ten, Long id);
}
