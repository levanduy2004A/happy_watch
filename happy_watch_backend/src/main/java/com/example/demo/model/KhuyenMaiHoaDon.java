package com.example.demo.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "khuyen_mai_hoa_don")
public class KhuyenMaiHoaDon {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String ma;

    @Column
    private String ten;

    @Column(name = "Loai_khuyen_mai")
    private String loaiKhuyenMai;

    @Column(name = "Phan_tram_giam_gia")
    private Float phanTramGiamGia;

    @Column(name = "So_tien_giam")
    private BigDecimal soTienGiam;

    @Column(name = "Ngay_bat_dau")
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", timezone = "UTC")
    private LocalDateTime ngayBatDau;

    @Column(name = "Ngay_ket_thuc")
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", timezone = "UTC")
    private LocalDateTime ngayKetThuc;

    @Column(name = "So_luong")
    private Integer soLuong;

    @Column(name = "Dieu_kien")
    private String dieuKien;
    @Column(name = "Khuyen_mai_tu_gia")
    private BigDecimal khuyenMaiTuGia;

    @Column(name = "trang_thai")
    private String trangThai;
    @Column(name = "loai_ap_dung")
    private String loaiApDung;
    // Getters and Setters
}

