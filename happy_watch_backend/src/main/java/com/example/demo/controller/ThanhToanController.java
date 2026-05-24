package com.example.demo.controller;

import com.example.demo.appException.AppException;
import com.example.demo.dto.HoaDonChiTietRequest;
import com.example.demo.dto.HoaDonResponseDTO;
import com.example.demo.dto.ThanhToanDTO;
import com.example.demo.model.HoaDon;
import com.example.demo.model.KhuyenMaiHoaDon;
import com.example.demo.model.ThanhToan;
import com.example.demo.service.HoaDonService;
import com.example.demo.service.ThanhToanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static com.example.demo.jwt.JwtTokenProvider.getCurrentTokenInfo;

@RestController
@RequestMapping("/api/thanh-toan")
public class ThanhToanController {
    @Autowired
    private ThanhToanService thanhToanService;
    @Autowired
    private HoaDonService hoaDonService;

    @GetMapping("/all")
    public ResponseEntity<List<ThanhToanDTO>> getAllThanhToanWithHoaDonMa() {
        List<ThanhToanDTO> thanhToanList = thanhToanService.getAllThanhToanWithHoaDonMa();
        return ResponseEntity.ok(thanhToanList);
    }

    @GetMapping("/hien-thi/{hoaDonId}/")
    public ResponseEntity<?> getThanhToanByHoaDonId(@PathVariable Long hoaDonId) {
        Optional<ThanhToan> thanhToanOpt = thanhToanService.getThanhToanByHoaDonId(hoaDonId);
        if (thanhToanOpt.isPresent()) {
            return ResponseEntity.ok(thanhToanOpt.get());
        } else {
            return ResponseEntity.noContent().build();
        }
    }
    @PostMapping("/thanh-toan-ngay")
    public ResponseEntity<HoaDonResponseDTO> capNhatHoaDon(@RequestBody HoaDonChiTietRequest request) {
        try {
            // Gọi service để xử lý cập nhật hóa đơn
            HoaDonResponseDTO response = hoaDonService.capNhatHoaDonKoCoLichSu(request);
            return ResponseEntity.ok(response);
        } catch (AppException e) {
            throw e;
        } catch (Exception e) {
            e.printStackTrace();
            throw new AppException(500, "Lỗi hệ thống khi cập nhật hóa đơn");
        }
    }

}
