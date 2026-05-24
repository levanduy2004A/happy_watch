package com.example.demo.dto;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class ResponseGioHangChiTietDTO {
    private Integer canNang;
    private Long id;
    private String image;
    private String name;
    private BigDecimal price;
    private int quantity;
}
