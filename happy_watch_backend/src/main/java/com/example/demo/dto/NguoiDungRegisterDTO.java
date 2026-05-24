package com.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class NguoiDungRegisterDTO {
    private String ten;
    private String username;
    private String password;
    private String gioiTinh;
}
