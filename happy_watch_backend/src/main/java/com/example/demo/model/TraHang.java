package com.example.demo.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "tra_hang")
public class TraHang {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "ma_tra_hang")
    private String maTraHang;
    @ManyToOne
    @JoinColumn(name = "id_hoa_don")
    private HoaDon hoaDon;
    @Column(name = "ngay_tra_hang")
    private LocalDateTime ngayTraHang;
    @ManyToOne
    @JoinColumn(name = "id_nguoi_dung")
    private NguoiDung khachHang;
    @ManyToOne
    @JoinColumn(name = "id_nhan_vien")
    private NguoiDung nhanVien;
    @Column(name = "ghi_chu")
    private String ghiChu;
    @Column(name = "tong_gia_tri_hoan")
    private BigDecimal tongGiaTriHoan;
    @Column(name = "trang_thai")
    private String trangThai;
    @JsonIgnore
    @OneToMany(mappedBy = "traHang", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ChiTietTraHang> chiTietTraHangList = new ArrayList<>();
}
