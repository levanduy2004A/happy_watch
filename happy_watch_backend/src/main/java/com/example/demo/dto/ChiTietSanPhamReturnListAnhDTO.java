package com.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ChiTietSanPhamReturnListAnhDTO {
    private Long id;
    private String ma;
    private String sanPham;
    private String thuongHieu;
    private String mauSac;
    private String loaiMay;
    private String chatLieuVo;
    private String chatLieuDay;
    private String chongNuoc;
    private String kichThuoc;
    private String loaiKinh;
    private String xuatXu;
    private String baoHanh;
    private String hinhDang;
    private int soLuong;
    private BigDecimal gia;
    private BigDecimal giaSauGiam;
    private Integer canNang;
    private String moTa;
    private List<String> hinhAnhChiTiet;
}
