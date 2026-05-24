package com.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class HoaDonResponseDTO {
    private BigDecimal gia;
    private String maHoaDon;
    private String tenKhuyenMai;
    private BigDecimal phiShip;
    private BigDecimal giamGia;
    private BigDecimal tongTien;

}
