package com.example.demo.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.Column;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
@Data
public class KhuyenMaiSanPhamDTO {
    private String ma;
    private String moTa;
    private String loaiKhuyenMai;
    private Double phanTramGiamGia;
    private BigDecimal soTienGiam;
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss", timezone = "Asia/Ho_Chi_Minh")
    private LocalDateTime ngayBatDau;
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss", timezone = "Asia/Ho_Chi_Minh")
    private LocalDateTime ngayKetThuc;
    private String dieuKien;
    private String trangThai;
    private List<Long> idChiTietSanPham;
}
