package com.example.demo.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;
@Data
@NoArgsConstructor
public class HoaDonDetailDTO {
    private Long id;
    private String maHoaDon;
    private BigDecimal gia;
    private String trangThai;
    private String trangThaiTruocDo;
    private String trangThaiTiepTheo;
    private String tenKhachHang; // Bảng người dùng(id_nguoi_dung)
    private String tenNguoiNhan; // Bảng hóa đơn
    private String dienThoai; // Bảng hóa đơn
    private String loaiHoaDon; // Bảng hóa đơn
    private NguoiDungDTO nguoiDung;
    private NguoiDungDTO nhanVien;
    private KhuyenMaiHoaDonDTO khuyenMaiHoaDon;
    private List<HoaDonChiTietDTO> chiTietHoaDonList;
    private List<LichSuTrangThaiDTO> lichSuTrangThaiList;

    @JsonIgnore
    public HoaDonDetailDTO(Long id, String maHoaDon, BigDecimal gia, String trangThai,
                           String trangThaiTiepTheo, String trangThaiTruocDo,
                           String tenKhachHang, String tenNguoiNhan, String dienThoai, String loaiHoaDon,
                           NguoiDungDTO nguoiDung, NguoiDungDTO nhanVien,
                           KhuyenMaiHoaDonDTO khuyenMaiHoaDon, List<HoaDonChiTietDTO> chiTietHoaDonList,
                           List<LichSuTrangThaiDTO> lichSuTrangThaiList) {
        this.id = id;
        this.maHoaDon = maHoaDon;
        this.gia = gia;
        this.trangThai = trangThai;
        this.trangThaiTiepTheo = trangThaiTiepTheo;
        this.trangThaiTruocDo = trangThaiTruocDo;
        this.tenKhachHang = tenKhachHang;
        this.tenNguoiNhan = tenNguoiNhan;
        this.dienThoai = dienThoai;
        this.loaiHoaDon = loaiHoaDon;
        this.nguoiDung = nguoiDung;
        this.nhanVien = nhanVien;
        this.khuyenMaiHoaDon = khuyenMaiHoaDon;
        this.chiTietHoaDonList = chiTietHoaDonList;
        this.lichSuTrangThaiList = lichSuTrangThaiList;
    }
}

