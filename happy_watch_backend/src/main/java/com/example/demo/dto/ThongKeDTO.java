package com.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ThongKeDTO {
    private double tongDoanhThu;            // Tổng doanh thu từ hóa đơn đã hoàn thành
    private long tongSoLuongHoaDonHoanThanh;          // Số lượng hóa đơn trạng thái 'Completed'
    private long tongSoLuongHoaDonTraHang;           // Số lượng hóa đơn trạng thái 'Returned'
    private long tongSoLuongHoaDonHuy;           // Số lượng hóa đơn trạng thái 'Canceled'
    private long tongSoLuongSanPhamDaBan;        // Tổng số lượng sản phẩm đã bán
}
