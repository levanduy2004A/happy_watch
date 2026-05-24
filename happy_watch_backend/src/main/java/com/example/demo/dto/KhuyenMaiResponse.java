package com.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class KhuyenMaiResponse {
    private List<KhuyenMaiHoaDonDTO2> khuyenMaiToanBo;
    private List<KhuyenMaiHoaDonDTO2> khuyenMaiCanhan;
}
