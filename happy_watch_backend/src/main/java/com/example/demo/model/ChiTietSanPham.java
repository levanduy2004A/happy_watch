package com.example.demo.model;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "chi_tiet_san_pham")
public class ChiTietSanPham {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String ma;

    @ManyToOne
    @JoinColumn(name = "id_san_pham")
    private SanPham sanPham;

    @ManyToOne
    @JoinColumn(name = "id_mau_sac")//Thinh
    private MauSac mauSac;

    @ManyToOne
    @JoinColumn(name = "id_loai_may")//Trung
    private LoaiMay loaiMay;

    @ManyToOne
    @JoinColumn(name = "id_chat_lieu_vo")//Thinh
    private ChatLieuVo chatLieuVo;

    @ManyToOne
    @JoinColumn(name = "id_chat_lieu_day")//Thinh
    private ChatLieuDay chatLieuDay;

    @Column(name = "kich_thuoc")
    private String kichThuoc;

    @Column(name = "chong_nuoc")
    private String chongNuoc;

    @ManyToOne
    @JoinColumn(name = "id_loai_kinh")//Trung
    private LoaiKinh loaiKinh;

    @Column(name = "xuat_xu")
    private String xuatXu;
    @Column(name = "bao_hanh")
    private String baoHanh;
    @ManyToOne
    @JoinColumn(name = "id_hinh_dang")//Trung
    private HinhDang hinhDang;
    @Column(name = "so_luong")
    private int soLuong;
    @Column(name = "gia")
    private BigDecimal gia;
    @Column(name = "Gia_sau_giam")
    private BigDecimal giaSauGiam;
    @Column(name = "can_nang")
    private Integer canNang;
    @Column(name = "mo_ta")
    private String moTa;
    @Column(name = "trang_thai")
    private String trangThai;
    @ManyToOne
    @JoinColumn(name = "id_khuyen_mai")
    private KhuyenMai khuyenMai;
}
