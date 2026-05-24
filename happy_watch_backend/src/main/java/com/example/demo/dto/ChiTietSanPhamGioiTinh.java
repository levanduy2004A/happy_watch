package com.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ChiTietSanPhamGioiTinh {
    private Long chiTietSanPhamId;
    private String maChiTietSanPham;
    private Long sanPhamId;
    private String maSanPham;
    private String tenSanPham;
    private BigDecimal gia;
    private BigDecimal giaSauGiam;
    private String tenMauSac;
    private String loaiMay;
    private String chatLieuVo;
    private String chatLieuDay;
    private String kichThuoc;
    private String chongNuoc;
    private String loaiKinh;
    private String xuatXu;
    private String baoHanh;
    private String hinhDang;
    private String gioiTinh;
    private Integer canNang;
    private Integer soLuong;
    private String hinhAnh1;
    private String hinhAnh2;
}
