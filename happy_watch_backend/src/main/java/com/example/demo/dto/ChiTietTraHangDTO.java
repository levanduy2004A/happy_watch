package com.example.demo.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class ChiTietTraHangDTO {
    private Long idChiTietSanPham;
    private Integer soLuongTra;
    private BigDecimal giaTriHoan;
    private String ghiChu;
    private String hinhAnh;
    private ChiTietSanPhamDayDuDTO chiTietSanPhamDayDuDTO;
}

