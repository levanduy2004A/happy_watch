package com.example.demo.dto;

import com.example.demo.model.NguoiDung;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DiaChiDauTienDTO {
    private Long id;
    private String ma;
    private String tenNguoiNhan;
    private String tinhThanhPho;
    private String quanHuyen;
    private String xaPhuongThiTran;
    private String diaChiCuThe;
    private String dienThoai;
    private NguoiDung nguoiDung;
}
