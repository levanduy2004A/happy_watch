package com.example.demo.dto;

import lombok.Data;

import java.math.BigDecimal;
@Data
public class IdCtspTongSoLuongGiaDTO1 {
    private Long idCtsp;
    private String ten;
    private String maCTSP;
    private String gioiTinh;
    private int tongSoLuong;
    private BigDecimal giaSanPham;
    private String kichThuoc;
    private String chongNuoc;
    private String baoHanh;
    private String mauSac;
    private String loaiMay;
    private String chatLieuVo;
    private String chatLieuDay;
    private String loaiKinh;
    private String hinhDang;
    private String urlImages;

    // Constructor để JPQL có thể sử dụng
    public IdCtspTongSoLuongGiaDTO1(Long idCtsp,String ten, String maCTSP,String gioiTinh, int tongSoLuong, BigDecimal giaSanPham,
                                   String kichThuoc, String chongNuoc, String baoHanh,
                                   String mauSac, String loaiMay, String chatLieuVo, String chatLieuDay,
                                   String loaiKinh, String hinhDang, String urlImages) {
        this.idCtsp = idCtsp;
        this.ten = ten;
        this.maCTSP = maCTSP;
        this.gioiTinh = gioiTinh;
        this.tongSoLuong = tongSoLuong;
        this.giaSanPham = giaSanPham;
        this.kichThuoc = kichThuoc;
        this.chongNuoc = chongNuoc;
        this.baoHanh = baoHanh;
        this.mauSac = mauSac;
        this.loaiMay = loaiMay;
        this.chatLieuVo = chatLieuVo;
        this.chatLieuDay = chatLieuDay;
        this.loaiKinh = loaiKinh;
        this.hinhDang = hinhDang;
        this.urlImages = urlImages;
    }
}
