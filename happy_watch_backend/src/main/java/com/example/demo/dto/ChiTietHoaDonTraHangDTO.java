package com.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ChiTietHoaDonTraHangDTO {
    private Long idChiTietHoaDon; // ID chi tiết hóa đơn, có thể dùng để lấy chi tiết từ database
    private Integer soLuongTra;
}