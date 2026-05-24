package com.example.demo.controller;

import com.example.demo.appException.AppException;
import com.example.demo.dto.*;
import com.example.demo.model.HoaDon;
import com.example.demo.repository.HoaDonRepository;
import com.example.demo.service.HoaDonService;
import com.example.demo.service.QuanLyHoaDonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

import static com.example.demo.jwt.JwtTokenProvider.getCurrentTokenInfo;
import static com.example.demo.jwt.JwtTokenProvider.getTokenFromRequest;

@RestController
@RequestMapping("/api/qlhd")
@CrossOrigin()
public class QuanLyHoaDonController {

    @Autowired
    private QuanLyHoaDonService quanLyHoaDonService;

    @Autowired
    private HoaDonService hoaDonService;

    @Autowired
    private HoaDonRepository hoaDonRepository;

    @GetMapping(value = "/hoa-don/{maHoaDon}", produces = "application/json")
    public ResponseEntity<?> getHoaDonDetailByMa(@PathVariable String maHoaDon) {
        try {
            HoaDonDetailDTO hoaDonDetail = quanLyHoaDonService.getHoaDonDetailByMa(maHoaDon);
            return ResponseEntity.ok(hoaDonDetail);
        } catch (AppException ex) {
            return ResponseEntity.status(ex.getCode()).body("Không tìm thấy hóa đơn với mã: " + maHoaDon);
        }
    }

    //lấy ra id, mã, tên người nhận, giá, trạng thái
    @GetMapping("/all")
    public ResponseEntity<List<QuanLyHoaDonDTO>> getAllHoaDon() {
        List<QuanLyHoaDonDTO> hoaDonDTOs = hoaDonService.getAllHoaDon();
        return ResponseEntity.ok(hoaDonDTOs);
    }

    @PutMapping(value = "/cap-nhat-trang-thai/{maHoaDon}", produces = "application/json")
    public ResponseEntity<?> updateHoaDonTrangThaiTangByMa(
            @PathVariable String maHoaDon,
            @RequestParam(value = "ghiChu", defaultValue = "Cập nhật tự động") String ghiChu) {
        try {
            HoaDonDetailDTO hoaDonDetail = quanLyHoaDonService.updateHoaDonTrangThaiByMa(maHoaDon, ghiChu); // Truyền idNhanVien vào
            return ResponseEntity.ok(hoaDonDetail);
        } catch (AppException ex) {
            return ResponseEntity.status(ex.getCode()).body(ex.getMessage());
        }
    }
    @PutMapping(value = "/quay-lai-trang-thai/{maHoaDon}", produces = "application/json")
    public ResponseEntity<?> updateHoaDonTrangThaiGiamByMa(
            @PathVariable String maHoaDon,
            @RequestParam(value = "ghiChu", defaultValue = "Cập nhật tự động") String ghiChu) {
        try {
            HoaDonDetailDTO hoaDonDetail = quanLyHoaDonService.updateHoaDonTrangThaiGiamByMa(maHoaDon, ghiChu); // Truyền idNhanVien vào
            return ResponseEntity.ok(hoaDonDetail);
        } catch (AppException ex) {
            return ResponseEntity.status(ex.getCode()).body(ex.getMessage());
        }
    }

    @GetMapping("/trang-thai/{maHoaDon}")
    public ResponseEntity<Map<String, Object>> getLichSuByMaHoaDon(@PathVariable String maHoaDon) {
        Map<String,Object> info = getCurrentTokenInfo();
        System.out.println(info);
        Map<String, Object> result = quanLyHoaDonService.getLichSuAndAdjacentStatesByMaHoaDon(maHoaDon);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/all-hd")
    public ResponseEntity<List<HoaDonQuanLyDTO>> getAllHoaDons() {
        List<HoaDonQuanLyDTO> hoaDonDTOs = quanLyHoaDonService.getAllHoaDonA();
        return ResponseEntity.ok(hoaDonDTOs);
    }

    //api uauate địa chỉ nhận hàng
    @PutMapping("/update-dia-chi-nhan-hang/{ma}")
    public ResponseEntity<HoaDon> updateHoaDon(
            @PathVariable("ma") String ma,
            @RequestBody UpdateDiaChNhanHangDTO updateDiaChNhanHangDTO) {

        HoaDon hoaDon = quanLyHoaDonService.updateDiaChiNhanHang(ma, updateDiaChNhanHangDTO);

        if (hoaDon != null) {
            return ResponseEntity.ok(hoaDon); // Trả về thông tin hóa đơn đã cập nhật
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null); // Hóa đơn không tìm thấy
        }
    }

    @GetMapping("/khach-hang/hoa-don")
    public ResponseEntity<List<QuanLyHoaDonDTO>> getHoaDonByNguoiDungId() {
        List<QuanLyHoaDonDTO> hoaDonList = hoaDonService.getAllHoaDonByNguoiDungId();
        return ResponseEntity.ok(hoaDonList);
    }
}

