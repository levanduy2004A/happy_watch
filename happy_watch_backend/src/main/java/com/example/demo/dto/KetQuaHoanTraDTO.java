package com.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class KetQuaHoanTraDTO {
    private BigDecimal tongGiaSauTraHang;
    private String giaTriHoanTraMoi;
    private String khuyenMai;
    private BigDecimal phiShip;
    private BigDecimal giaTriConLaiSauKhuyenMai;
}
