package com.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class KhuyenMaiHoaDonRequest {
    private KhuyenMaiHoaDonDTO1 dto;
    private List<Long> userIds;
}
