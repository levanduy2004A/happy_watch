package com.example.demo.controller;

import com.example.demo.dto.ChiTietHoaDonTraHangDTO;
import com.example.demo.dto.KetQuaHoanTraDTO;
import com.example.demo.dto.TraHangDTO;
import com.example.demo.model.TraHang;
import com.example.demo.service.TraHangService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/tra-hang")
public class TraHangController {
    @Autowired
    private TraHangService traHangService;
    @PostMapping("/yeu-cau-tra-hang")
    public ResponseEntity<TraHang> addTraHang(@RequestBody TraHangDTO traHangDTO, @RequestParam(required = false) String ghiChu) {
        TraHang savedTraHang = traHangService.addTraHang(traHangDTO, ghiChu);
        return ResponseEntity.ok(savedTraHang);
    }
    @GetMapping("/by-ma-hoa-don/{maHoaDon}")
        public ResponseEntity<TraHangDTO> getTraHangByMaHoaDon(@PathVariable String maHoaDon) {
            TraHangDTO traHangDTO = traHangService.getTraHangByMaHoaDon(maHoaDon);
            return ResponseEntity.ok(traHangDTO);
        }

    @PostMapping("/tinh-gia-tri-hoan")
    public ResponseEntity<KetQuaHoanTraDTO> tinhGiaTriHoan(@RequestBody Map<String, Object> request) {
        String maHD = (String) request.get("maHD");
        List<Map<String, Object>> chiTietHoaDonTraHangDTOList = (List<Map<String, Object>>) request.get("chiTietHoaDonTraHangDTOList");

        List<ChiTietHoaDonTraHangDTO> chiTietDTOList = chiTietHoaDonTraHangDTOList.stream().map(map -> {
            Long idChiTietHoaDon = Long.valueOf(map.get("idChiTietHoaDon").toString());
            Integer soLuongTra = Integer.valueOf(map.get("soLuongTra").toString());
            return new ChiTietHoaDonTraHangDTO(idChiTietHoaDon, soLuongTra);
        }).collect(Collectors.toList());

        KetQuaHoanTraDTO ketQua = traHangService.tinhGiaTriHoan(chiTietDTOList, maHD);
        return ResponseEntity.ok(ketQua);
    }
}
