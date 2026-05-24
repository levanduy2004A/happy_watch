package com.example.demo.repository;

import com.example.demo.model.KhuyenMaiHoaDon;
import com.example.demo.model.KhuyenMaiNguoiDung;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface KhuyenMaiNguoiDungRepository extends JpaRepository<KhuyenMaiNguoiDung,Long> {
    void deleteByKhuyenMaiHoaDon(KhuyenMaiHoaDon khuyenMaiHoaDon);
    List<KhuyenMaiNguoiDung> findByNguoiDungId(Long userId);
    @Query("SELECT kmd.nguoiDung.id FROM KhuyenMaiNguoiDung kmd WHERE kmd.khuyenMaiHoaDon.id = :khuyenMaiId")
    List<Long> findUserIdsByKhuyenMaiId(@Param("khuyenMaiId") Long khuyenMaiId);
}
