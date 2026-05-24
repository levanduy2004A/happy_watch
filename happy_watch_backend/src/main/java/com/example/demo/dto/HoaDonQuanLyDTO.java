package com.example.demo.dto;

import jdk.jfr.Name;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class HoaDonQuanLyDTO {
    private Long id;
    private String maHoaDon;
    private int tongSoSanPham;
    private BigDecimal tongTien;
    private String tenKhachHang;
    private LocalDateTime ngayTao;
    private String loaiHoaDon;
    private String trangThai;
    private BigDecimal phiShip;
}
