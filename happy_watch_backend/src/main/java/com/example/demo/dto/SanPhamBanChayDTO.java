package com.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data

public class SanPhamBanChayDTO {
    private Long id;
    private String tenSanPham;
    private String mauSac;
    private BigDecimal gia;
    private String loaiKinh;
    private String hinhDang;
    private String kichThuoc;
    private String chatLieuVo;
    private Long tongSoLuong;
    private String xuatXu;
    private String baoHanh;
    private String trangThai;
    private String hinhAnh;
    private String loaiMay;
    private String chatLieuDay;

    public SanPhamBanChayDTO(Long id, String tenSanPham, String mauSac, BigDecimal gia, String loaiKinh, String hinhDang,
                             String kichThuoc, String chatLieuVo, Long tongSoLuong, String xuatXu, String baoHanh,
                             String trangThai, String hinhAnh, String loaiMay, String chatLieuDay) {
        this.id = id;
        this.tenSanPham = tenSanPham;
        this.mauSac = mauSac;
        this.gia = gia;
        this.loaiKinh = loaiKinh;
        this.hinhDang = hinhDang;
        this.kichThuoc = kichThuoc;
        this.chatLieuVo = chatLieuVo;
        this.tongSoLuong = tongSoLuong;
        this.xuatXu = xuatXu;
        this.baoHanh = baoHanh;
        this.trangThai = trangThai;
        this.hinhAnh = hinhAnh;
        this.loaiMay = loaiMay;
        this.chatLieuDay = chatLieuDay;
    }
}
