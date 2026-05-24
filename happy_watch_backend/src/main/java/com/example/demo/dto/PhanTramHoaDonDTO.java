package com.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PhanTramHoaDonDTO {
    private String trangThai;
    private String trangThaiTiengViet;
    private long soLuong;
    private int phanTram;
}
