package com.example.demo.repository;

import com.example.demo.model.ChiTietTraHang;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;

@Repository
public interface ChiTietTraHangRepository extends JpaRepository<ChiTietTraHang,Long> {
    @Query("SELECT SUM(cth.giaTriHoan) FROM ChiTietTraHang cth WHERE cth.traHang.id = :idTraHang")
    BigDecimal getTongGiaTriHoanByTraHangId(@Param("idTraHang") Long idTraHang);
}
