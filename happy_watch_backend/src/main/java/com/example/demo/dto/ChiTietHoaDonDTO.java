package com.example.demo.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Data
@NoArgsConstructor
public class ChiTietHoaDonDTO {
    private Long chiTietHoaDonId;
    private Long hoaDonId;
    private String maCTSP;
    private BigDecimal tongTienChiTietHoaDon;
    private Long sanPhamId;
    private String maSanPham;
    private String tenSanPham;
    private BigDecimal giaSanPham;
    private BigDecimal giaSauGiam;
    private Long khuyenMaiId;
    private Long chiTietSanPhamId;
    private String maSanPhamChiTiet;
    private String chatLieuDaySanPham;
    private String chatLieuVoSanPham;
    private String hinhDangSanPham;
    private String loaiKinhSanPham;
    private String loaiMaySanPham;
    private String mauSacSanPham;
    private Integer soLuong;
    private Integer canNang;
    private BigDecimal giaTungSanPham;
    private String hinhAnh;
    private String gioiTinh;
    private HoaDonResponseDTO hoaDonResponseDTO;
    public ChiTietHoaDonDTO(
            Long chiTietHoaDonId,
            Long hoaDonId,
            BigDecimal tongTienChiTietHoaDon,
            Long sanPhamId,
            String maSanPham,
            String tenSanPham,
            Long khuyenMaiId,
            Long chiTietSanPhamId,
            String maSanPhamChiTiet,
            BigDecimal giaSanPham,
            BigDecimal giaSauGiam,
            String chatLieuDaySanPham,
            String chatLieuVoSanPham,
            String hinhDangSanPham,
            String loaiKinhSanPham,
            String loaiMaySanPham,
            String mauSacSanPham,
            Integer soLuong,
            Integer canNang,
            BigDecimal giaTungSanPham) {
        this.chiTietHoaDonId = chiTietHoaDonId;
        this.hoaDonId = hoaDonId;
        this.tongTienChiTietHoaDon = tongTienChiTietHoaDon;
        this.sanPhamId = sanPhamId;
        this.maSanPham = maSanPham;
        this.tenSanPham = tenSanPham;
        this.giaSanPham = giaSanPham;
        this.giaSauGiam = giaSauGiam;
        this.khuyenMaiId = khuyenMaiId;
        this.chiTietSanPhamId = chiTietSanPhamId;
        this.maSanPhamChiTiet = maSanPhamChiTiet;
        this.chatLieuDaySanPham = chatLieuDaySanPham;
        this.chatLieuVoSanPham = chatLieuVoSanPham;
        this.hinhDangSanPham = hinhDangSanPham;
        this.loaiKinhSanPham = loaiKinhSanPham;
        this.loaiMaySanPham = loaiMaySanPham;
        this.mauSacSanPham = mauSacSanPham;
        this.soLuong = soLuong;
        this.canNang = canNang;
        this.giaTungSanPham = giaTungSanPham;
    }
    public void setHoaDonResponseDTO(HoaDonResponseDTO hoaDonResponseDTO) {
        this.hoaDonResponseDTO = hoaDonResponseDTO;
    }

    public HoaDonResponseDTO getHoaDonResponseDTO() {
        return hoaDonResponseDTO;
    }
}
