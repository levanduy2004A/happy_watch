package com.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;

import java.math.BigDecimal;
import java.util.List;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ChiTietSanPhamAddDTO {
    private String ma;
    private BigDecimal gia;
    private BigDecimal giaSauGiam;
    private Long idSanPham;
    private Long idMauSac;
    private Long idLoaiMay;
    private Long idChatLieuVo;
    private Long idChatLieuDay;
    private String kichThuoc;
    private String chongNuoc;
    private Long idLoaiKinh;
    private String xuatXu;
    private String baoHanh;
    private Long idHinhDang;
    private Integer soLuong;
    private Integer canNang;
    private String moTa;
    private String trangThai;
    private List<String> hinhAnhUrls;
}
