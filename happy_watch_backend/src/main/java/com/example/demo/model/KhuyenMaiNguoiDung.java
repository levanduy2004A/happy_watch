package com.example.demo.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "khuyen_mai_nguoi_dung")
public class KhuyenMaiNguoiDung {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @JoinColumn(name = "Id_khuyen_mai")
    @ManyToOne
    private KhuyenMaiHoaDon khuyenMaiHoaDon;

    @JoinColumn(name = "Id_nguoi_dung")
    @ManyToOne
    private NguoiDung nguoiDung;
}
