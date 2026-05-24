package com.example.demo.dto;

import java.math.BigDecimal;

import com.example.demo.model.ChiTietGioHang;
import com.example.demo.model.ChiTietSanPham;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class GioHangChiTietDTO {
    private Long id;
    private Long idSanPhamChiTiet;
    private Long idGioHang;
    private Integer soLuong;
    private BigDecimal giaTungSanPham;
    private String tenSanPham;
    private String maSanPham;
    private String maGioHang;

    public GioHangChiTietDTO(ChiTietGioHang cartDetail) {
        this.id = cartDetail.getId();
        this.idGioHang = cartDetail.getGioHang().getId();
        this.idSanPhamChiTiet = cartDetail.getChiTietSanPham().getId();
        this.soLuong = cartDetail.getSoLuong();
        this.giaTungSanPham = cartDetail.getGiaTungSanPham();
        this.tenSanPham = cartDetail.getChiTietSanPham().getSanPham().getTen();
        this.maSanPham = cartDetail.getChiTietSanPham().getSanPham().getMa();
        this.maGioHang = cartDetail.getGioHang().getMa();
    }

    // private GioHangChiTietDTO convertToDTO(ChiTietGioHang cartDetail) {
    //     ChiTietSanPham chiTietSanPham = cartDetail.getChiTietSanPham();
    //     GioHangChiTietDTO dto = new GioHangChiTietDTO();
    //     dto.setId(cartDetail.getId());
    //     dto.setIdGioHang(cartDetail.getGioHang().getId());
    //     dto.setIdSanPhamChiTiet(cartDetail.getChiTietSanPham().getId());
    //     dto.setSoLuong(cartDetail.getSoLuong());
    //     dto.setGiaTungSanPham(cartDetail.getGiaTungSanPham());
    //     dto.setTenSanPham(chiTietSanPham.getSanPham().getTen());
    //     dto.setMaSanPham(chiTietSanPham.getSanPham().getMa());
    //     dto.setMaGioHang(cartDetail.getGioHang().getMa());
    //     dto.setSelected(false);
    //     return dto;
    // }
}
