package com.example.demo.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import com.example.demo.model.HoaDon;
import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class HoaDonDTO {
    private Long hoaDonId;
    private String hoaDonMa;
    private String tenNguoiNhan;
    private BigDecimal gia;
    private BigDecimal phiShip;
    private String tinhThanhPho;
    private String quanHuyen;
    private String xaPhuongThiTran;
    private String diaChiCuThe;
    private String dienThoai;
    private LocalDateTime ngayTao;
    private String trangThai;
    private Long nguoiDungId;
    private String nguoiDungMa;
    private String nguoiDungTen;
    private String nguoiDungUsername;
    private Integer tongCanNang;
    private Long vaiTroId;
    private String vaiTroTen;
    private Long thanhToanId;
    private String maThanhToan;
    private String phuongThucThanhToan;
    private BigDecimal soTien;
    private Long nguoiTaoId;
    private String nguoiTaoMa;
    private String nguoiTaoTen;
    private String nguoiTaoUsername;
    private String loaiHoaDon;
    public HoaDonDTO(HoaDon hoaDon) {
        this.hoaDonId = hoaDon.getId();
        this.hoaDonMa = hoaDon.getMa();
        this.tenNguoiNhan = hoaDon.getTenNguoiNhan();
        this.gia = hoaDon.getGia();
        this.phiShip = hoaDon.getPhiShip();
        this.tinhThanhPho = hoaDon.getTinhThanhPho();
        this.quanHuyen = hoaDon.getQuanHuyen();
        this.xaPhuongThiTran = hoaDon.getXaPhuongThiTran();
        this.diaChiCuThe = hoaDon.getDiaChiCuThe();
        this.dienThoai = hoaDon.getDienThoai();
        this.ngayTao = hoaDon.getNgayTao();
        this.trangThai = hoaDon.getTrangThai();
        this.nguoiDungId = hoaDon.getNguoiDung() != null ? hoaDon.getNguoiDung().getId() : null;
        this.nguoiDungMa = hoaDon.getNguoiDung() != null ? hoaDon.getNguoiDung().getMa() : null;
        this.nguoiDungTen = hoaDon.getNguoiDung() != null ? hoaDon.getNguoiDung().getTen() : null;
        this.nguoiDungUsername = hoaDon.getNguoiDung() != null ? hoaDon.getNguoiDung().getUsername() : null;
        this.tongCanNang = hoaDon.getTongCanNang();
        this.vaiTroId = hoaDon.getNguoiDung() != null && hoaDon.getNguoiDung().getVaiTro() != null ? hoaDon.getNguoiDung().getVaiTro().getId() : null;
        this.vaiTroTen = hoaDon.getNguoiDung() != null && hoaDon.getNguoiDung().getVaiTro() != null ? hoaDon.getNguoiDung().getVaiTro().getTenVaiTro() : null;
        this.thanhToanId = hoaDon.getThanhToan() != null ? hoaDon.getThanhToan().getId() : null;
        this.maThanhToan = hoaDon.getThanhToan() != null ? hoaDon.getThanhToan().getMa() : null;
        this.phuongThucThanhToan = hoaDon.getThanhToan() != null ? hoaDon.getThanhToan().getPhuongThuc() : null;
        this.soTien = hoaDon.getThanhToan() != null ? hoaDon.getThanhToan().getSoTien() : null;
        this.nguoiTaoId = hoaDon.getNhanVien() != null ? hoaDon.getNhanVien().getId() : null;
        this.nguoiTaoMa = hoaDon.getNhanVien() != null ? hoaDon.getNhanVien().getMa() : null;
        this.nguoiTaoTen = hoaDon.getNhanVien() != null ? hoaDon.getNhanVien().getTen() : null;
        this.nguoiTaoUsername = hoaDon.getNhanVien() != null ? hoaDon.getNhanVien().getUsername() : null;
        this.loaiHoaDon = hoaDon.getLoaiHoaDon();
    }

}

