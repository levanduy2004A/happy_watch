package com.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LoaiMaySoLuongDTO {
   private String tenLoaiMay;
   private Long soLuong;
}
