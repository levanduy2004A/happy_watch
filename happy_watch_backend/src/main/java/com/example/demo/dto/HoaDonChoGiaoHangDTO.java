package com.example.demo.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
@Data
public class HoaDonChoGiaoHangDTO {
    private String maHoaDon;
    private LocalDateTime ngayDatHang;
    private BigDecimal phiShip;
    private BigDecimal tongTienHoaDon;
    private String trangThai;

    public HoaDonChoGiaoHangDTO(String maHoaDon, LocalDateTime ngayDatHang, BigDecimal phiShip, BigDecimal tongTienHoaDon,String trangThai) {
        this.maHoaDon = maHoaDon;
        this.ngayDatHang = ngayDatHang;
        this.phiShip = phiShip;
        this.tongTienHoaDon = tongTienHoaDon;
        this.trangThai = trangThai;
    }

    // Getters và Setters
}

