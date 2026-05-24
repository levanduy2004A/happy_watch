package com.example.demo.service;

import com.example.demo.appException.AppException;
import com.example.demo.dto.*;
import com.example.demo.model.*;
import com.example.demo.repository.ChiTietSanPhamRepository;
import com.example.demo.repository.HinhAnhChiTietRepository;
import com.example.demo.repository.HinhAnhRepository;
import com.example.demo.repository.SanPhamRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TrangChuService {
    @Autowired
    private SanPhamRepository sanPhamRepository;
    @Autowired
    private HinhAnhChiTietRepository hinhAnhChiTietRepository;
    @Autowired
    private HinhAnhRepository hinhAnhRepository;
    @Autowired
    private SanPhamService sanPhamService;
    @Autowired
    private ChiTietSanPhamRepository chiTietSanPhamRepository;
    //hiển thị thông tin khi ấn vào 1 sản phẩm trên trang chủ
    public SanPhamTrangChuDTO getSanPhamTrangChuById(Long idCTSP) {
        // Tìm chi tiết sản phẩm theo ID
        ChiTietSanPham chiTietSanPham = chiTietSanPhamRepository.findById(idCTSP)
                .orElseThrow(() -> new AppException(404, "Không tìm thấy chi tiết sản phẩm với ID: " + idCTSP));

        // Lấy sản phẩm từ chi tiết sản phẩm
        SanPham sanPham = chiTietSanPham.getSanPham();
        SanPhamTrangChuDTO sanPhamDto = new SanPhamTrangChuDTO();
        sanPhamDto.setId(sanPham.getId());
        sanPhamDto.setMa(sanPham.getMa());
        sanPhamDto.setTen(sanPham.getTen());
        sanPhamDto.setMoTa(sanPham.getMoTa()); // Thêm mô tả sản phẩm

        // Lấy danh sách URL hình ảnh từ bảng hinh_anh theo Id của sản phẩm
        List<String> hinhAnhUrls = hinhAnhRepository.findBySanPham_Id(sanPham.getId())
                .stream()
                .map(HinhAnh::getUrlImage)
                .collect(Collectors.toList());
        sanPhamDto.setHinhAnhUrls(hinhAnhUrls);

        // Tạo danh sách chi tiết sản phẩm
        List<Object> chiTietDtos = new ArrayList<>();
        boolean first = true;

        // Lặp qua tất cả các chi tiết sản phẩm của sản phẩm này
        for (ChiTietSanPham chiTiet : sanPham.getChiTietSanPhams()) {
            if (first) {
                // Tạo DTO đầy đủ cho chi tiết sản phẩm đầu tiên
                ChiTietSanPhamDayDuDTO firstDto = new ChiTietSanPhamDayDuDTO();
                firstDto.setId(chiTiet.getId());
                firstDto.setMa(chiTiet.getMa());
                firstDto.setTenSanPham(sanPham.getTen()); // Thêm tên sản phẩm vào DTO
                firstDto.setGia(chiTiet.getGia());
                firstDto.setKichThuoc(chiTiet.getKichThuoc());
                firstDto.setChongNuoc(chiTiet.getChongNuoc());
                firstDto.setXuatXu(chiTiet.getXuatXu());
                firstDto.setBaoHanh(chiTiet.getBaoHanh());
                firstDto.setSoLuong(chiTiet.getSoLuong());
                firstDto.setCanNang(chiTiet.getCanNang());
                firstDto.setGioiTinh(sanPham.getGioiTinh().getTen()); // Thêm giới tính vào DTO
                firstDto.setMoTaChiTiet(chiTiet.getMoTa());
                firstDto.setMauSac(chiTiet.getMauSac().getTen());
                firstDto.setLoaiMay(chiTiet.getLoaiMay().getTen());
                firstDto.setChatLieuVo(chiTiet.getChatLieuVo().getTen());
                firstDto.setChatLieuDay(chiTiet.getChatLieuDay().getTen());
                firstDto.setLoaiKinh(chiTiet.getLoaiKinh().getTen());
                firstDto.setHinhDang(chiTiet.getHinhDang().getTen());
                if (sanPham.getThuongHieu() != null) {
                    firstDto.setThuongHieu(sanPham.getThuongHieu().getTen());
                } else {
                    firstDto.setThuongHieu("Chưa có thương hiệu"); // Hoặc xử lý phù hợp
                }
                KhuyenMai khuyenMai = chiTietSanPham.getKhuyenMai();
                firstDto.setGiaSauGiam(khuyenMai != null ?
                        sanPhamService.tinhGiaSauGiam(chiTiet.getGia(), khuyenMai) :
                        chiTiet.getGia());

                // Hình ảnh chi tiết
                List<String> hinhAnhChiTietUrls = hinhAnhChiTietRepository.findByChiTietSanPham_Id(chiTiet.getId())
                        .stream()
                        .map(HinhAnhChiTiet::getUrlImage)
                        .collect(Collectors.toList());
                firstDto.setHinhAnhUrls(hinhAnhChiTietUrls.isEmpty() ?
                        List.of("default-image-url.jpg") :
                        hinhAnhChiTietUrls);

                chiTietDtos.add(firstDto);
                first = false;
            } else {
                // Sử dụng DTO đơn giản cho các sản phẩm còn lại
                ChiTietSanPhamTrangChuDTO dto = new ChiTietSanPhamTrangChuDTO();
                dto.setId(chiTiet.getId());
                dto.setMa(chiTiet.getMa());
                dto.setGia(chiTiet.getGia());

                KhuyenMai khuyenMai = chiTiet.getKhuyenMai();
                dto.setGiaSauGiam(khuyenMai != null ?
                        sanPhamService.tinhGiaSauGiam(chiTiet.getGia(), khuyenMai) :
                        chiTiet.getGia());

                List<String> hinhAnhChiTietUrls = hinhAnhChiTietRepository.findByChiTietSanPham_Id(chiTiet.getId())
                        .stream()
                        .map(HinhAnhChiTiet::getUrlImage)
                        .collect(Collectors.toList());
                dto.setHinhAnhUrls(hinhAnhChiTietUrls.isEmpty() ?
                        List.of("default-image-url.jpg") :
                        hinhAnhChiTietUrls);

                chiTietDtos.add(dto);
            }
        }

        sanPhamDto.setChiTietSanPhamList(chiTietDtos);
        return sanPhamDto;
    }




    public List<AllSanPhamTrangChuDTO> getAllSanPhamTrangChu() {
        List<SanPham> sanPhamList = sanPhamRepository.findAll(); // Lấy tất cả sản phẩm
        List<AllSanPhamTrangChuDTO> dtos = new ArrayList<>();

        for (SanPham sanPham : sanPhamList) {
            // Lấy chi tiết sản phẩm đầu tiên
            ChiTietSanPham chiTietSanPhamDauTien = sanPham.getChiTietSanPhams().isEmpty() ? null : sanPham.getChiTietSanPhams().get(0);
            BigDecimal giaSauGiam = null;

            // Tạo DTO
            AllSanPhamTrangChuDTO dto = new AllSanPhamTrangChuDTO();
            dto.setId(sanPham.getId());
            dto.setMa(sanPham.getMa());
            dto.setTen(sanPham.getTen());

            if (chiTietSanPhamDauTien != null) {
                dto.setGia(chiTietSanPhamDauTien.getGia());

                // Tính giá sau giảm
                KhuyenMai khuyenMai = chiTietSanPhamDauTien.getKhuyenMai();
                if (khuyenMai != null) {
                    dto.setGiaSauGiam(sanPhamService.tinhGiaSauGiam(chiTietSanPhamDauTien.getGia(), khuyenMai));
                } else {
                    dto.setGiaSauGiam(chiTietSanPhamDauTien.getGia());
                }

                // Lấy hình ảnh
                List<String> hinhAnhUrls = hinhAnhRepository.findBySanPham_Id(sanPham.getId())
                        .stream()
                        .map(HinhAnh::getUrlImage)
                        .collect(Collectors.toList());

                if (!hinhAnhUrls.isEmpty()) {
                    dto.setHinhAnhDauTien(hinhAnhUrls.get(0)); // Hình ảnh đầu tiên
                    dto.setHinhAnhThuHai(hinhAnhUrls.size() > 1 ? hinhAnhUrls.get(1) : null); // Hình ảnh thứ hai
                }
            }

            dtos.add(dto);
        }

        return dtos;
    }

    public Page<AllChiTietSanPhamTrangChuDTO> getAllChiTietSanPham(int page, int size) {
        // Kiểm tra số phần tử tối thiểu và tối đa cho một trang
        if (size <= 0) {
            throw new IllegalArgumentException("Kích thước trang phải lớn hơn 0.");
        }

        Pageable pageable = PageRequest.of(page, size); // Tạo đối tượng Pageable
        Page<ChiTietSanPham> chiTietSanPhamPage = chiTietSanPhamRepository.findAll(pageable); // Lấy trang chi tiết sản phẩm
        List<AllChiTietSanPhamTrangChuDTO> dtos = new ArrayList<>();

        for (ChiTietSanPham chiTietSanPham : chiTietSanPhamPage.getContent()) {
            // Kiểm tra trạng thái chi tiết sản phẩm và trạng thái sản phẩm
            if (!"Còn hàng".equals(chiTietSanPham.getTrangThai()) ||
                    !"Đang kinh doanh".equals(chiTietSanPham.getSanPham().getTrangThai())) {
                continue; // Nếu trạng thái không đúng, bỏ qua chi tiết sản phẩm này
            }

            if (chiTietSanPham.getSoLuong() <= 0) {
                continue; // Nếu số lượng <= 0, bỏ qua sản phẩm này
            }

            AllChiTietSanPhamTrangChuDTO dto = new AllChiTietSanPhamTrangChuDTO();
            dto.setId(chiTietSanPham.getId());
            dto.setMa(chiTietSanPham.getMa());

            // Lấy tên sản phẩm từ bảng sản phẩm
            SanPham sanPham = chiTietSanPham.getSanPham();
            dto.setTen(sanPham != null ? sanPham.getTen() : null);

            dto.setGia(chiTietSanPham.getGia());

            // Tính giá sau giảm
            KhuyenMai khuyenMai = sanPham != null ? chiTietSanPham.getKhuyenMai() : null;
            if (khuyenMai != null) {
                dto.setGiaSauGiam(sanPhamService.tinhGiaSauGiam(chiTietSanPham.getGia(), khuyenMai));
            } else {
                dto.setGiaSauGiam(chiTietSanPham.getGia());
            }

            // Lấy các thuộc tính bổ sung từ chi tiết sản phẩm
            dto.setKichThuoc(chiTietSanPham.getKichThuoc());
            dto.setChongNuoc(chiTietSanPham.getChongNuoc());
            dto.setLoaiKinh(chiTietSanPham.getLoaiKinh() != null ? chiTietSanPham.getLoaiKinh().getTen() : null);
            dto.setHinhDang(chiTietSanPham.getHinhDang() != null ? chiTietSanPham.getHinhDang().getTen() : null);
            dto.setXuatXu(chiTietSanPham.getXuatXu());
            dto.setBaoHanh(chiTietSanPham.getBaoHanh());
            dto.setSoLuong(chiTietSanPham.getSoLuong());
            dto.setCanNang(chiTietSanPham.getCanNang());
            dto.setChatLieuVo(chiTietSanPham.getChatLieuVo().getTen());
            dto.setChatLieuDay(chiTietSanPham.getChatLieuDay().getTen());
            dto.setThuongHieu(sanPham.getThuongHieu().getTen());
            dto.setLoaiMay(chiTietSanPham.getLoaiMay().getTen());
            dto.setGioiTinh(sanPham.getGioiTinh().getTen());

            // Lấy danh sách hình ảnh liên quan đến chi tiết sản phẩm
            List<String> hinhAnhChiTietUrls = hinhAnhChiTietRepository.findByChiTietSanPham_Id(chiTietSanPham.getId())
                    .stream()
                    .map(HinhAnhChiTiet::getUrlImage)
                    .collect(Collectors.toList());

            if (!hinhAnhChiTietUrls.isEmpty()) {
                dto.setHinhAnhDauTien(hinhAnhChiTietUrls.get(0)); // Hình ảnh đầu tiên
                dto.setHinhAnhThuHai(hinhAnhChiTietUrls.size() > 1 ? hinhAnhChiTietUrls.get(1) : null); // Hình ảnh thứ hai
            }

            dtos.add(dto);
        }

        return new PageImpl<>(dtos, pageable, chiTietSanPhamPage.getTotalElements()); // Trả về Page chứa DTO
    }


    public ChiTietSanPhamDayDuDTO getChiTietSanPhamById(Long idChiTietSanPham) {
        ChiTietSanPham chiTietSanPham = chiTietSanPhamRepository.findById(idChiTietSanPham)
                .orElseThrow(() -> new AppException(404, "Không tìm thấy chi tiết sản phẩm với ID: " + idChiTietSanPham));

        ChiTietSanPhamDayDuDTO dto = new ChiTietSanPhamDayDuDTO();
        dto.setId(chiTietSanPham.getId());
        dto.setMa(chiTietSanPham.getMa());
        dto.setGia(chiTietSanPham.getGia());

        // Lấy sản phẩm liên kết với chi tiết sản phẩm
        SanPham sanPham = chiTietSanPham.getSanPham(); // Lấy sản phẩm từ chi tiết sản phẩm
        dto.setTenSanPham(sanPham.getTen()); // Thiết lập tên sản phẩm

        if (sanPham.getThuongHieu() != null) {
            dto.setThuongHieu(sanPham.getThuongHieu().getTen());
        } else {
            dto.setThuongHieu("Chưa có thương hiệu"); // Hoặc xử lý phù hợp
        }
        KhuyenMai khuyenMai = chiTietSanPham.getKhuyenMai(); // Lấy khuyến mãi từ sản phẩm
        if (khuyenMai != null) {
            dto.setGiaSauGiam(sanPhamService.tinhGiaSauGiam(chiTietSanPham.getGia(), khuyenMai));
        } else {
            dto.setGiaSauGiam(chiTietSanPham.getGia());
        }

        // Lấy các thông tin khác từ chi tiết sản phẩm
        dto.setKichThuoc(chiTietSanPham.getKichThuoc());
        dto.setChongNuoc(chiTietSanPham.getChongNuoc());
        dto.setXuatXu(chiTietSanPham.getXuatXu());
        dto.setBaoHanh(chiTietSanPham.getBaoHanh());
        dto.setSoLuong(chiTietSanPham.getSoLuong());
        dto.setCanNang(chiTietSanPham.getCanNang());
        dto.setGioiTinh(sanPham.getGioiTinh().getTen());
        dto.setMoTaChiTiet(chiTietSanPham.getMoTa());

        // Lấy thông tin từ bảng liên quan
        dto.setMauSac(chiTietSanPham.getMauSac().getTen());
        dto.setLoaiMay(chiTietSanPham.getLoaiMay().getTen());
        dto.setChatLieuVo(chiTietSanPham.getChatLieuVo().getTen());
        dto.setChatLieuDay(chiTietSanPham.getChatLieuDay().getTen());
        dto.setLoaiKinh(chiTietSanPham.getLoaiKinh().getTen());
        dto.setHinhDang(chiTietSanPham.getHinhDang().getTen());

        // Lấy danh sách URL hình ảnh từ bảng hinh_anh_chi_tiet
        List<String> hinhAnhChiTietUrls = hinhAnhChiTietRepository.findByChiTietSanPham_Id(chiTietSanPham.getId())
                .stream()
                .map(HinhAnhChiTiet::getUrlImage)
                .collect(Collectors.toList());
        dto.setHinhAnhUrls(hinhAnhChiTietUrls);

        return dto;
    }


}
