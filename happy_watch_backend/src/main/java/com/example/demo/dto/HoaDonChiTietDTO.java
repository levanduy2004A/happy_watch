package com.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
@AllArgsConstructor
@NoArgsConstructor
@Data
public class HoaDonChiTietDTO {
    private Long id;
    private Long idHoaDon;
    private Long idChiTietSanPham;
    private Integer soLuong;
    private Integer canNang;
    private BigDecimal giaTungSanPham;
    private String hinhAnhChiTiet;
    private String mauSac;
}
