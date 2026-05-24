package com.example.demo.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "lich_su_trang_thai")
public class LichSuTrangThai {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column
    private String ma;

    @Column(name = "trang_thai_da_luu")
    private String trangThaiDaLuu;

    @Column(name = "ngay_chinh_sua")
    private LocalDateTime ngayChinhSua;

    @Column(name = "ghi_chu")
    private String ghiChu;
    @ManyToOne
    @JoinColumn(name = "id_hoa_don")
    private HoaDon hoaDon;
    @ManyToOne
    @JoinColumn(name = "id_nhan_vien")
    private NguoiDung nguoiDung;
}
