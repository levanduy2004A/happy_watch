package com.example.demo.controller;

import com.example.demo.appException.AppException;
import com.example.demo.dto.DiaChiDauTienDTO;
import com.example.demo.dto.HoaDonChoGiaoHangDTO;
import com.example.demo.dto.NguoiDungDTO;
import com.example.demo.model.DiaChi;
import com.example.demo.model.NguoiDung;
import com.example.demo.service.DiaChiService;
import com.example.demo.service.HoaDonService;
import com.example.demo.service.KhachHangService;
import com.example.demo.service.NguoiDungService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/khach-hang")
@CrossOrigin
public class KhachHangController {
    @Autowired
    private KhachHangService nguoiDungService;
    @Autowired
    private NguoiDungService nguoiDungSv;
    @Autowired
    private HoaDonService hoaDonService;
    @Autowired
    private DiaChiService diaChiService;

    @GetMapping("/all")
    public ResponseEntity<List<NguoiDungDTO>> getAllKhachHang() {
        List<NguoiDungDTO> khachHangList = nguoiDungService.getAllCustomersWithPhone();
        return ResponseEntity.ok(khachHangList);
    }
    @GetMapping("/{idHoaDon}/khach-hang")
    public ResponseEntity<NguoiDungDTO> getKhachHangByHoaDon(@PathVariable Long idHoaDon) {
        NguoiDungDTO khachHang = hoaDonService.getKhachHangByHoaDon(idHoaDon);
        return ResponseEntity.ok(khachHang);
    }

    @GetMapping("/cho-giao-hang")
    public ResponseEntity<List<HoaDonChoGiaoHangDTO>> getHoaDonChoGiaoHang() {
        List<HoaDonChoGiaoHangDTO> hoaDons = hoaDonService.getHoaDonChoGiaoHang();
        return ResponseEntity.ok(hoaDons);
    }

    @GetMapping("/hoa-don")
    public ResponseEntity<List<HoaDonChoGiaoHangDTO>> getAllHoaDonChoKhachHang() {
        List<HoaDonChoGiaoHangDTO> hoaDons = hoaDonService.getAllHoaDonKhachHang();
        return ResponseEntity.ok(hoaDons);
    }

    @GetMapping("/dia-chi-dau-tien")
    public ResponseEntity<DiaChiDauTienDTO> getDiaChiDauTien() {
        DiaChiDauTienDTO diaChi = hoaDonService.getDiaChiDauTien();
        return ResponseEntity.ok(diaChi);
    }

    @GetMapping("/list-dia-chi")
    public ResponseEntity<List<DiaChiDauTienDTO>> listDiaChiToken() {
        List<DiaChiDauTienDTO> listDiaChi = hoaDonService.listDiaChiToken();
        return ResponseEntity.ok(listDiaChi);
    }

    @PostMapping("/add-dia-chi-token")
    public ResponseEntity<?> addDiaChiForNguoiDungToken(
            @RequestBody DiaChi diaChi) {
        try {
            DiaChi savedDiaChi = diaChiService.addDiaChiForNguoiDungToken(diaChi);
            return ResponseEntity.ok(savedDiaChi);
        } catch (AppException ex) {
            return ResponseEntity.status(ex.getCode()).body(ex.getMessage());
        }
    }

    @PutMapping("/update-dia-chi-token")
    public ResponseEntity<?> updateDiaChiForNguoiDungToken(
            @RequestBody DiaChi diaChi) {
        try {
            DiaChi savedDiaChi = diaChiService.updateDiaChiForNguoiDungToken(diaChi);
            return ResponseEntity.ok(savedDiaChi);
        } catch (AppException ex) {
            return ResponseEntity.status(ex.getCode()).body(ex.getMessage());
        }
    }

    @GetMapping
    public ResponseEntity<List<NguoiDung>> findAllKhachHang() {
        List<NguoiDung> khachHangList = nguoiDungService.getAllCustomers();
        return ResponseEntity.ok(khachHangList);
    }

    @PostMapping
    public ResponseEntity<Object> createKhachHang(@RequestBody NguoiDung nguoiDung) {
        NguoiDung createdKhachHang = nguoiDungService.addCustomer(nguoiDung);
        return ResponseEntity.ok(createdKhachHang);
    }

    @PutMapping("/{id}")
    public ResponseEntity<NguoiDung> updateKhachHang(@PathVariable Long id, @RequestBody NguoiDung nguoiDungDTO) {
        Optional<NguoiDung> updatedKhachHang = nguoiDungService.updateCustomer(id, nguoiDungDTO);
        return updatedKhachHang.map(ResponseEntity::ok)
                               .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Object> deleteKhachHang(@PathVariable Long id) {
        Optional<NguoiDung> deletedKhachHang = nguoiDungService.deleteCustomer(id);
        return deletedKhachHang.map(khachHang -> ResponseEntity.noContent().build())
                               .orElseGet(() -> ResponseEntity.notFound().build());
}

    @GetMapping("/hien-thi-theo-token")
    public ResponseEntity<NguoiDung> getNguoiDungById() {
        NguoiDung nguoiDung = nguoiDungSv.getNguoiDungById();
        return ResponseEntity.ok(nguoiDung);
    }
}
