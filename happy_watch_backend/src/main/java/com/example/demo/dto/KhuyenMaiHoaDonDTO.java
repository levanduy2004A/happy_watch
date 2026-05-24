package com.example.demo.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class KhuyenMaiHoaDonDTO {
    private Long id;
    private String ma;
    private String ten;
    private String loaiKhuyenMai;
    private Float phanTramGiamGia;
    private BigDecimal soTienGiam;
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss.SSS", timezone = "Asia/Ho_Chi_Minh")
    private LocalDateTime ngayBatDau;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss.SSS", timezone = "Asia/Ho_Chi_Minh")
    private LocalDateTime ngayKetThuc;
    private Integer soLuong;
    private String dieuKien;
    private BigDecimal khuyenMaiTuGia;
    private String trangThai;
    private String loaiApDung;
    private List<Long> userIds;
}
