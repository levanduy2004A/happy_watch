package com.example.demo.controller;

import com.example.demo.dto.*;
import com.example.demo.repository.ThongKeRepository;
import com.example.demo.service.ThongKeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;

@RestController
@RequestMapping("/api/thong-ke")

public class ThongKeController {
    @Autowired
    private ThongKeService thongKeService;
    @Autowired
    private ThongKeRepository thongKeRepository;
    @GetMapping("/all")
    public ResponseEntity<ThongKeDTO> getOrderStatistics() {
        ThongKeDTO statistics = thongKeService.getThongKe();
        return ResponseEntity.ok(statistics);
    }
    @GetMapping("/thong-ke-hom-nay")
    public ResponseEntity<ThongKeDTO> layThongKeHomNay() {
        return ResponseEntity.ok(thongKeService.layThongKeHomNay());
    }
    @GetMapping("/thong-ke-tuan-nay")
    public ResponseEntity<ThongKeDTO> layThongKeTuanNay() {
        return ResponseEntity.ok(thongKeService.layThongKeTuanNay());
    }

    @GetMapping("/thong-ke-thang-nay")
    public ResponseEntity<ThongKeDTO> layThongKeThangNay() {
        return ResponseEntity.ok(thongKeService.layThongKeThangNay());
    }

    @GetMapping("/thong-ke-theo-ngay")
    public ResponseEntity<ThongKeDTO> getThongKeByDateRange(
            @RequestParam("startDate") String startDateStr,
            @RequestParam("endDate") String endDateStr) {
        try {
            // Chuyển đổi chuỗi ngày (yyyy-MM-dd) thành LocalDate
            LocalDate startDate = LocalDate.parse(startDateStr);
            LocalDate endDate = LocalDate.parse(endDateStr);

            // Gọi phương thức dịch vụ để lấy dữ liệu thống kê
            ThongKeDTO thongKeDTO = thongKeService.getThongKeByDateRange(startDate, endDate);

            return ResponseEntity.ok(thongKeDTO);
        } catch (Exception e) {
            // Xử lý lỗi nếu có
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/san-pham-ban-chay")
    public ResponseEntity<List<IdCtspTongSoLuongGiaDTO>> sanPhamBanChay() {
        List<IdCtspTongSoLuongGiaDTO> result = thongKeService.sanPhamBanChay();
        return ResponseEntity.ok(result);
    }

    @GetMapping("/san-pham-ban-chay-hom-nay")
    public ResponseEntity<List<IdCtspTongSoLuongGiaDTO>> sanPhamBanChayHomNay() {
        List<IdCtspTongSoLuongGiaDTO> result = thongKeService.sanPhamBanChayHomNay();
        return ResponseEntity.ok(result);
    }

    @GetMapping("/san-pham-ban-chay-tuan-nay")
    public ResponseEntity<List<IdCtspTongSoLuongGiaDTO>> sanPhamBanChayTuanNay() {
        List<IdCtspTongSoLuongGiaDTO> result = thongKeService.sanPhamBanChayTuanNay();
        return ResponseEntity.ok(result);
    }

    @GetMapping("/san-pham-ban-chay-thang-nay")
    public ResponseEntity<List<IdCtspTongSoLuongGiaDTO>> getSanPhamBanChayThangNay() {
        List<IdCtspTongSoLuongGiaDTO> result = thongKeService.sanPhamBanChayThangNay();
        return ResponseEntity.ok(result);
    }
    @GetMapping("/san-pham-ban-chay-theo-ngay")
    public ResponseEntity<List<IdCtspTongSoLuongGiaDTO>> sanPhamBanChayTheoNgay(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {

        // Chuyển đổi LocalDate thành LocalDateTime với thời gian bắt đầu là 00:00:00 và kết thúc là 23:59:59
        LocalDateTime startDateTime = startDate.atStartOfDay();
        LocalDateTime endDateTime = endDate.atTime(23, 59, 59);

        List<IdCtspTongSoLuongGiaDTO> result = thongKeService.getSanPhamBanChayTheoNgay(startDateTime, endDateTime);
        return ResponseEntity.ok(result);
    }
    @GetMapping("/phan-tram-hoa-don")
    public ResponseEntity<List<PhanTramHoaDonDTO>> getHoaDonStats() {
        List<PhanTramHoaDonDTO> stats = thongKeService.getHoaDonStats();
        return ResponseEntity.ok(stats);
    }

    @GetMapping("/phan-tram-hoa-don-hom-nay")
    public List<PhanTramHoaDonDTO> getStatsToday() {
        return thongKeService.phanTramHoaDonHomNay();
    }

    @GetMapping("/phan-tram-hoa-don-tuan-nay")
    public List<PhanTramHoaDonDTO> getStatsThisWeek() {
        return thongKeService.phanTramHoaDonTuanNay();
    }

    @GetMapping("/phan-tram-hoa-don-thang-nay")
    public List<PhanTramHoaDonDTO> getStatsThisMonth() {
        return thongKeService.phanTramHoaDonThangNay();
    }

    @GetMapping("/phan-tram-hoa-don-theo-ngay")
    public List<PhanTramHoaDonDTO> phanTramHoaDonTheoNgay(
            @RequestParam("startDate") String startDate,
            @RequestParam("endDate") String endDate) {
        // Chuyển chuỗi ngày sang LocalDate
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        LocalDate start = LocalDate.parse(startDate, formatter);
        LocalDate end = LocalDate.parse(endDate, formatter);

        // Gọi service với LocalDate
        return thongKeService.getHoaDonStatsByDateRange(start.toString(), end.toString());
    }

    @GetMapping("/san-pham-sap-het")
    public List<IdCtspTongSoLuongGiaDTO1> getSanPhamSapHet(@RequestParam Long soLuong) {
        return thongKeService.sanPhamSapHet(soLuong);
    }
}
