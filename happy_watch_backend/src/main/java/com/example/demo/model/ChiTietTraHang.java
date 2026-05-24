package com.example.demo.model;

import com.example.demo.TrangThai;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "chi_tiet_tra_hang")
public class ChiTietTraHang {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    @JoinColumn(name = "id_tra_hang")
    private TraHang traHang;
    @ManyToOne
    @JoinColumn(name = "id_chi_tiet_san_pham")
    private ChiTietSanPham chiTietSanPham;
    @Column(name = "so_luong_tra")
    private Integer soLuongTra;
    @Column(name = "ghi_chu")
    private String ghiChu;
    @Column(name = "gia_tri_hoan")
    private BigDecimal giaTriHoan;
}
