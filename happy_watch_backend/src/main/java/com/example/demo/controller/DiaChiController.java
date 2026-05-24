package com.example.demo.controller;

import com.example.demo.appException.AppException;
import com.example.demo.dto.UpdateDiaChNhanHangDTO;
import com.example.demo.model.DiaChi;
import com.example.demo.model.HoaDon;
import com.example.demo.repository.HoaDonRepository;
import com.example.demo.service.DiaChiService;
import com.example.demo.service.HoaDonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/khach-hang")
@CrossOrigin
public class DiaChiController {

    @Autowired
    private DiaChiService diaChiService;
    @Autowired
    private HoaDonRepository hoaDonRepository;
    @Autowired
    private HoaDonService hoaDonService;
    @GetMapping("/dia-chi/{id}")
    public ResponseEntity<List<DiaChi>> getDiaChiByNguoiDungId(@PathVariable("id") Long idNguoiDung) {
        List<DiaChi> diaChis = diaChiService.getDiaChiByNguoiDungId(idNguoiDung);
        return ResponseEntity.ok(diaChis);
    }

    @PutMapping("/dia-chi/first/{id}")
    public ResponseEntity<?> updateHoaDonWithNguoiDungAndGetFirstDiaChi(
            @PathVariable Long id,
            @RequestParam Long idNguoiDung) {
        try {
            DiaChi diaChi = diaChiService.updateHoaDonWithNguoiDungAndGetFirstDiaChi(id, idNguoiDung);
            return ResponseEntity.ok(diaChi);
        } catch (AppException e) {
            return ResponseEntity.status(e.getCode()).body(e.getMessage());
        }
    }


    @GetMapping("/{idNguoiDung}/diachi/{idDiaChi}")
    public ResponseEntity<DiaChi> getDiaChiByNguoiDungIdAndDiaChiId(
            @PathVariable("idNguoiDung") Long idNguoiDung,
            @PathVariable("idDiaChi") Long idDiaChi) {

        Optional<DiaChi> diaChi = diaChiService.getDiaChiByNguoiDungIdAndDiaChiId(idNguoiDung, idDiaChi);

        return diaChi.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/add/{idNguoiDung}")
    public ResponseEntity<?> addDiaChiForNguoiDung(
            @PathVariable Long idNguoiDung,
            @RequestBody DiaChi diaChi) {
        try {
            DiaChi savedDiaChi = diaChiService.addDiaChiForNguoiDung(idNguoiDung, diaChi);
            return ResponseEntity.ok(savedDiaChi);
        } catch (AppException ex) {
            return ResponseEntity.status(ex.getCode()).body(ex.getMessage());
        }
    }

    @GetMapping("/diachinhanhang/{maHoaDon}")
    public ResponseEntity<UpdateDiaChNhanHangDTO> getDiaChiNhanHang(@PathVariable String maHoaDon) {
        // Tìm hóa đơn dựa trên `maHoaDon`
        HoaDon hoaDon = hoaDonService.getHoaDonByMa(maHoaDon)
                .orElseThrow(() -> new AppException(404, "Không tìm thấy hóa đơn với mã: " + maHoaDon));

        // Chuyển dữ liệu từ `HoaDon` sang `UpdateDiaChNhanHangDTO`
        UpdateDiaChNhanHangDTO diaChiDTO = new UpdateDiaChNhanHangDTO();
        diaChiDTO.setTenNguoiNhan(hoaDon.getTenNguoiNhan());
        diaChiDTO.setTinhThanhPho(hoaDon.getTinhThanhPho());
        diaChiDTO.setQuanHuyen(hoaDon.getQuanHuyen());
        diaChiDTO.setXaPhuongThiTran(hoaDon.getXaPhuongThiTran());
        diaChiDTO.setDiaChiCuThe(hoaDon.getDiaChiCuThe());
        diaChiDTO.setDienThoai(hoaDon.getDienThoai());

        return ResponseEntity.ok(diaChiDTO);
    }

    @DeleteMapping("delete/{id}")
    public ResponseEntity<String> xoaDiaChi(@PathVariable Long id) {
        boolean isDeleted = diaChiService.xoaDiaChi(id);
        if (isDeleted) {
            return new ResponseEntity<>("Xóa địa chỉ thành công", HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Không tìm thấy địa chỉ", HttpStatus.NOT_FOUND);
        }
    }
}
