package com.example.demo.dto;

import com.example.demo.model.HinhAnhChiTiet;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Data

public class IdCtspTongSoLuongGiaDTO {
        private Long idCtsp;
        private String ten;
        private String maCTSP;
        private String gioiTinh;
        private Long tongSoLuong;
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
        public IdCtspTongSoLuongGiaDTO(Long idCtsp,String ten, String maCTSP,String gioiTinh, Long tongSoLuong, BigDecimal giaSanPham,
                                       String kichThuoc, String chongNuoc, String baoHanh,
                                       String mauSac, String loaiMay, String chatLieuVo, String chatLieuDay,
                                       String loaiKinh, String hinhDang) {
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
        }

}