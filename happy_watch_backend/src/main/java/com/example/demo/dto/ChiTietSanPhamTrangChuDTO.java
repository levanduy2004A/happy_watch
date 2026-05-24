package com.example.demo.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;
@Data
public class ChiTietSanPhamTrangChuDTO {
        private Long id;
        private String ma;
        private BigDecimal gia;
        private BigDecimal giaSauGiam;
        private List<String> hinhAnhUrls;
}
