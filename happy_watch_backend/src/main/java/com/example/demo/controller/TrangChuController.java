package com.example.demo.controller;

import com.example.demo.dto.*;
import com.example.demo.service.SanPhamService;
import com.example.demo.service.TrangChuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/home")
public class TrangChuController {
    @Autowired
    private TrangChuService trangChuService;

    @Autowired
    private SanPhamService sanPhamService;

    //hiển thị thông tin khi ấn vào 1 sản phẩm trên trang chủ
    @GetMapping("/chi-tiet/{id}")
    public ResponseEntity<SanPhamTrangChuDTO> getSanPhamTrangChuById(@PathVariable Long id) {
        SanPhamTrangChuDTO sanPhamDto = trangChuService.getSanPhamTrangChuById(id);
        return ResponseEntity.ok(sanPhamDto);
    }

    //lấy ra tất cả sản phẩm hiển thị lên trang chủ(hình ảnh, tên , giá, giá sau giảm)
    @GetMapping("/all")
    public ResponseEntity<List<AllSanPhamTrangChuDTO>> getAllSanPham() {
        List<AllSanPhamTrangChuDTO> sanPhamDtos = trangChuService.getAllSanPhamTrangChu();
        return ResponseEntity.ok(sanPhamDtos);
    }

    //lấy ra tất cả chi tiết sản phẩm hiển phân trang thị lên trang chủ(hình ảnh, tên , giá, giá sau giảm)
    @GetMapping("/all-ctsp")
    public Page<AllChiTietSanPhamTrangChuDTO> getAllChiTietSanPham(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return trangChuService.getAllChiTietSanPham(page, size);
    }
    //lấy ra chi tiết sản phẩm theo mã chi tiết
    @GetMapping("/id/{idChiTietSanPham}")
    public ResponseEntity<ChiTietSanPhamDayDuDTO> getChiTietSanPhamById(@PathVariable Long idChiTietSanPham) {
        ChiTietSanPhamDayDuDTO chiTietSanPhamDto = trangChuService.getChiTietSanPhamById(idChiTietSanPham);
        return ResponseEntity.ok(chiTietSanPhamDto);
    }
}
