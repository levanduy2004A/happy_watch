package com.example.demo.dto;


import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class TraHangDTO {
    private String maTraHang;
    private String maHoaDon;
    private LocalDateTime ngayTraHang;
    private String ghiChu;
    private BigDecimal tongGiaTriHoan;
    private String trangThai;
    private String tenNguoiNhan;
    private String khachHang;
    private String dienThoai;
    private String tinhThanhPho;
    private String quanHuyen;
    private String xaPhuongThiTran;
    private String diaChiCuThe;
    private List<ChiTietTraHangDTO> chiTietTraHangList;
}
