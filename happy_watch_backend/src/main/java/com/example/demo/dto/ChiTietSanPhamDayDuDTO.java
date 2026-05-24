package com.example.demo.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class ChiTietSanPhamDayDuDTO {
    private Long id;
    private String ma;
    private String tenSanPham;
    private BigDecimal gia;
    private BigDecimal giaSauGiam;
    private String kichThuoc;
    private String chongNuoc;
    private String xuatXu;
    private String baoHanh;
    private int soLuong;
    private int canNang;
    private String mauSac;
    private String loaiMay;
    private String chatLieuVo;
    private String chatLieuDay;
    private String loaiKinh;
    private String hinhDang;
    private String gioiTinh;
    private String moTaChiTiet;
    private String thuongHieu;
    private List<String> hinhAnhUrls;
}
