package com.example.demo.dto;

import com.example.demo.model.KhuyenMai;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class AllSanPhamTrangChuDTO {
    private Long id;
    private String ma;
    private String ten;
    private BigDecimal gia;
    private BigDecimal giaSauGiam;
    private String hinhAnhDauTien;
    private String hinhAnhThuHai;
}
