package com.example.demo.dto;

import com.example.demo.model.ChiTietHoaDon;
import com.example.demo.model.HoaDon;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class HoaDonChiTietRequest {
    private HoaDon hoaDon; // Hóa đơn
    private List<ChiTietHoaDon> chiTietHoaDon; // Chi tiết hóa đơn
}
