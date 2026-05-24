package com.example.demo.dto;

import com.example.demo.model.ChiTietSanPham;
import com.example.demo.model.GioiTinh;
import com.example.demo.model.KhuyenMai;
import com.example.demo.model.ThuongHieu;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SanPhamReturnDTO {
    private Long id;
    private String ma;
    private String ten;
    private LocalDate createdAt;
    private LocalDate updatedAt;
    private String thuongHieu;
    private String moTa;
    private KhuyenMai khuyenMai;
    private String gioiTinh;
    private Integer soLuong;
    private String hinhAnh;
    private String trangThai;
}
