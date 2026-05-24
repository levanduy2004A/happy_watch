package com.example.demo.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class KhuyenMaiDTO1 {
    private Long id;
    private String ma;
    private String moTa;
    private String loaiKhuyenMai;
    private Double phanTramGiamGia;
    private BigDecimal soTienGiam;
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss.SSS", timezone = "Asia/Ho_Chi_Minh")
    private LocalDateTime ngayBatDau;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss.SSS", timezone = "Asia/Ho_Chi_Minh")
    private LocalDateTime ngayKetThuc;
    private String dieuKien;
    @Column(name = "trang_thai")
    private String trangThai;
    private List<Long> idCTSanPhams;
    private List<Long> idSanPhams;
}
