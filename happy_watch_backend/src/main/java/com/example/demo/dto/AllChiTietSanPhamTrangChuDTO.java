package com.example.demo.dto;

import com.example.demo.model.HinhDang;
import com.example.demo.model.LoaiKinh;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AllChiTietSanPhamTrangChuDTO {
    private Long id;
    private String ma;
    private String ten; // Tên sản phẩm
    private BigDecimal gia;
    private BigDecimal giaSauGiam;
    private String kichThuoc;
    private String chongNuoc;
    private String loaiKinh;
    private String hinhDang;
    private String xuatXu;
    private String baoHanh;
    private int soLuong;
    private Integer canNang;
    private String hinhAnhDauTien;
    private String hinhAnhThuHai;
    private String chatLieuVo;
    private String chatLieuDay;
    private String thuongHieu;
    private String loaiMay;
    private String gioiTinh;
}
