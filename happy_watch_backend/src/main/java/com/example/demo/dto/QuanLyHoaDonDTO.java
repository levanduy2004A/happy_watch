package com.example.demo.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data

public class QuanLyHoaDonDTO {
    private Long id;
    private String ma;
    private String tenNguoiNhan;
    private LocalDateTime ngayTao;
    private BigDecimal gia;
    private String trangThai;

    @JsonIgnore
    public QuanLyHoaDonDTO(Long id, String ma, String tenNguoiNhan,LocalDateTime ngayTao, BigDecimal gia, String trangThai) {
        this.id = id;
        this.ma = ma;
        this.tenNguoiNhan = tenNguoiNhan;
        this.ngayTao = ngayTao;
        this.gia = gia;
        this.trangThai = trangThai;
    }
}
