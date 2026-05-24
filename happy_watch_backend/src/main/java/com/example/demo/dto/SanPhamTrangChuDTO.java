package com.example.demo.dto;

import lombok.Data;

import java.util.List;

@Data
public class SanPhamTrangChuDTO {
        private Long id;
        private String ma;
        private String ten;
        private String moTa;
        private List<String> hinhAnhUrls;
        private List<Object> chiTietSanPhamList;

}
