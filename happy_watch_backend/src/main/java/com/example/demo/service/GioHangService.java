package com.example.demo.service;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import com.example.demo.appException.AppException;
import com.example.demo.dto.AllChiTietSanPhamTrangChuDTO;
import com.example.demo.model.ChiTietSanPham;
import com.example.demo.repository.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.demo.dto.GioHangChiTietDTO;
import com.example.demo.dto.ResponseGioHangChiTietDTO;
import com.example.demo.model.ChiTietGioHang;
import com.example.demo.model.ChiTietHoaDon;
import com.example.demo.model.GioHang;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class GioHangService {
    private final GioHangRepository gioHangRepository;
    private final ChiTietGioHangRepository chiTietGioHangRepository;
    private final HinhAnhRepository hinhAnhRepository;
    private final SanPhamService sanPhamService;
    private final HinhAnhChiTietRepository hinhAnhChiTietRepository;
    private final ChiTietSanPhamRepository chiTietSanPhamRepository;
    public Set<GioHangChiTietDTO> getAllCartDetails() {
        List<GioHang> gioHangs = gioHangRepository.findAll();
        Set<GioHangChiTietDTO> result = new HashSet<>();
        for (GioHang gioHang : gioHangs) {
            Set<ChiTietGioHang> chiTietGioHangs = chiTietGioHangRepository.findByGioHangId(gioHang.getId());
            for (ChiTietGioHang chiTiet : chiTietGioHangs) {
                GioHangChiTietDTO dto = new GioHangChiTietDTO();
                dto.setId(chiTiet.getId());
                dto.setIdSanPhamChiTiet(chiTiet.getChiTietSanPham().getId());
                dto.setIdGioHang(gioHang.getId());
                dto.setSoLuong(chiTiet.getSoLuong());
                dto.setGiaTungSanPham(chiTiet.getGiaTungSanPham());
                dto.setTenSanPham(chiTiet.getChiTietSanPham().getSanPham().getTen());
                dto.setMaSanPham(chiTiet.getChiTietSanPham().getSanPham().getMa());
                dto.setMaGioHang(gioHang.getMa());
                result.add(dto);
            }
        }
        return result;
    }

    public Optional<GioHangChiTietDTO> getCartDetailById(Long id) {
        Optional<ChiTietGioHang> chiTietGioHang = chiTietGioHangRepository.findById(id);
        if (chiTietGioHang.isEmpty()) {
            return Optional.empty();
        }
        GioHangChiTietDTO dto = new GioHangChiTietDTO();
        dto.setId(chiTietGioHang.get().getId());
        dto.setIdSanPhamChiTiet(chiTietGioHang.get().getChiTietSanPham().getId());
        dto.setIdGioHang(chiTietGioHang.get().getGioHang().getId());
        dto.setSoLuong(chiTietGioHang.get().getSoLuong());
        dto.setGiaTungSanPham(chiTietGioHang.get().getGiaTungSanPham());
        dto.setTenSanPham(chiTietGioHang.get().getChiTietSanPham().getSanPham().getTen());
        dto.setMaSanPham(chiTietGioHang.get().getChiTietSanPham().getSanPham().getMa());
        dto.setMaGioHang(chiTietGioHang.get().getGioHang().getMa());
        return Optional.of(dto);
    }

    public Set<ChiTietHoaDon> convertToChiTietHoaDon(Set<ChiTietGioHang> cartDetails) {
        Set<ChiTietHoaDon> chiTietHoaDons = new HashSet<>();
        for (ChiTietGioHang chiTietGioHang : cartDetails) {
            ChiTietHoaDon chiTietHoaDon = new ChiTietHoaDon();
            chiTietHoaDon.setChiTietSanPham(chiTietGioHang.getChiTietSanPham());
            chiTietHoaDon.setSoLuong(chiTietGioHang.getSoLuong());
            chiTietHoaDon.setCanNang(chiTietGioHang.getChiTietSanPham().getCanNang());
            chiTietHoaDon.setGiaTungSanPham(chiTietGioHang.getGiaTungSanPham());
            chiTietHoaDons.add(chiTietHoaDon);
        }
        return chiTietHoaDons;
    }

    public ResponseGioHangChiTietDTO convertToResponseGioHangChiTietDTO(ChiTietGioHang cartDetail) {
        String image = hinhAnhRepository.getHinhAnhsByIdSanPham(cartDetail.getChiTietSanPham().getSanPham().getId()).get(0);
        ResponseGioHangChiTietDTO dto = new ResponseGioHangChiTietDTO();
        dto.setId(cartDetail.getId());
        dto.setCanNang(cartDetail.getChiTietSanPham().getCanNang());
        dto.setImage(image);
        dto.setName(cartDetail.getChiTietSanPham().getSanPham().getTen());
        dto.setPrice(cartDetail.getGiaTungSanPham());
        dto.setQuantity(cartDetail.getSoLuong());
        return dto;
    }


    public AllChiTietSanPhamTrangChuDTO getChiTietSanPhamById(Long idctsp) {
        ChiTietSanPham chiTietSanPham = chiTietSanPhamRepository.findById(idctsp)
                .orElseThrow(() -> new AppException(404,"Chi tiết sản phẩm không tồn tại với id: "+idctsp));

                        // Lấy danh sách hình ảnh
                        List<String> hinhAnhs = hinhAnhChiTietRepository.findFirstTwoImagesByCTSPId(idctsp);

        // Tạo DTO
        AllChiTietSanPhamTrangChuDTO dto = new AllChiTietSanPhamTrangChuDTO();
        dto.setId(chiTietSanPham.getId());
        dto.setMa(chiTietSanPham.getMa());
        dto.setTen(chiTietSanPham.getSanPham().getTen());
        dto.setGia(chiTietSanPham.getGia());
        if(chiTietSanPham.getKhuyenMai() !=null ){
            dto.setGiaSauGiam(sanPhamService.tinhGiaSauGiam(chiTietSanPham.getGia(),chiTietSanPham.getKhuyenMai()));
        }else{
            dto.setGiaSauGiam(chiTietSanPham.getGia());
        }
        dto.setKichThuoc(chiTietSanPham.getKichThuoc());
        dto.setChongNuoc(chiTietSanPham.getChongNuoc());
        dto.setLoaiKinh(chiTietSanPham.getLoaiKinh().getTen());
        dto.setHinhDang(chiTietSanPham.getHinhDang().getTen());
        dto.setXuatXu(chiTietSanPham.getXuatXu());
        dto.setBaoHanh(chiTietSanPham.getBaoHanh());
        dto.setSoLuong(chiTietSanPham.getSoLuong());
        dto.setCanNang(chiTietSanPham.getCanNang());
        dto.setChatLieuVo(chiTietSanPham.getChatLieuVo().getTen());
        dto.setChatLieuDay(chiTietSanPham.getChatLieuDay().getTen());
        dto.setThuongHieu(chiTietSanPham.getSanPham().getThuongHieu().getTen());
        dto.setLoaiMay(chiTietSanPham.getLoaiMay().getTen());
        dto.setGioiTinh(chiTietSanPham.getSanPham().getGioiTinh().getTen());
        dto.setHinhAnhDauTien(hinhAnhs.isEmpty() ? null : hinhAnhs.get(0));
        dto.setHinhAnhThuHai(hinhAnhs.size() > 1 ? hinhAnhs.get(1) : null);

        return dto;
    }
}
