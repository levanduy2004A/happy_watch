package com.example.demo.controller;

import java.math.BigDecimal;
import java.util.List;

import com.example.demo.appException.AppException;
import com.example.demo.dto.AllChiTietSanPhamTrangChuDTO;
import com.example.demo.dto.SoLuongMuaRequest;
import com.example.demo.model.ChiTietSanPham;
import com.example.demo.repository.ChiTietSanPhamRepository;
import com.example.demo.service.GioHangService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.GioHang;
import com.example.demo.repository.GioHangRepository;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/carts")
@RequiredArgsConstructor
public class GioHangController {

    private final GioHangRepository gioHangRepository;
    private final GioHangService gioHangService;
    private final ChiTietSanPhamRepository chiTietSanPhamRepository;
    @GetMapping()
    public ResponseEntity<List<GioHang>> getAllCarts() {
        return ResponseEntity.ok(gioHangRepository.findAll());
    }

    @GetMapping("/{cartCode}")
    public ResponseEntity<GioHang> getCart(@PathVariable String cartCode) {
        GioHang gioHang = gioHangRepository.findByMa(cartCode);
        if (gioHang == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(gioHang);
    }

    @PutMapping("/{id}")
    public ResponseEntity<GioHang> updateCart(@PathVariable Long id, @RequestBody GioHang gioHang) {
        if (!gioHangRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(gioHangRepository.save(gioHang));
    }

    @PostMapping
    public ResponseEntity<GioHang> saveCart(@RequestBody GioHang gioHang) {
        gioHang.setId(Long.valueOf(0));
        gioHang.setTongGia(BigDecimal.valueOf(0));
        gioHang.setTongSoLuong(Integer.valueOf(0));
        return ResponseEntity.ok(gioHangRepository.save(gioHang));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<GioHang> deleteCart(@PathVariable Long id) {
        GioHang gioHang = gioHangRepository.findById(id).orElse(null);
        if (gioHang == null) {
            return ResponseEntity.notFound().build();
        }
        gioHangRepository.delete(gioHang);
        return ResponseEntity.ok(gioHang);
    }

    @GetMapping("/chi-tiet-san-pham/{idctsp}")
    public ResponseEntity<AllChiTietSanPhamTrangChuDTO> getChiTietSanPhamById(@PathVariable Long idctsp) {
        AllChiTietSanPhamTrangChuDTO dto = gioHangService.getChiTietSanPhamById(idctsp);
        return ResponseEntity.ok(dto);
    }
    @PostMapping("/kiem-tra-so-luong")
    public ResponseEntity<?> kiemTraSoLuong(@RequestBody SoLuongMuaRequest request) {
        try {
            // Lấy thông tin chi tiết sản phẩm từ id
            ChiTietSanPham chiTietSanPham = chiTietSanPhamRepository.findById(request.getIdChiTietSanPham())
                    .orElseThrow(() -> new AppException(404, "Chi tiết sản phẩm không tồn tại"));

            // Lấy số lượng tồn kho
            int soLuongTon = chiTietSanPham.getSoLuong();

            // Kiểm tra số lượng mua với số lượng tồn kho
            if (request.getSoLuongMua() > soLuongTon) {
                // Nếu số lượng mua lớn hơn tồn kho, ném exception với thông báo lỗi
                throw new AppException(404, "Sản phẩm vượt quá số lượng tồn kho");
            }

            // Nếu số lượng hợp lệ, trả về null (hoặc có thể thực hiện các thao tác khác sau này)
            return ResponseEntity.ok().build(); // Trả về thành công với status 200

        } catch (AppException e) {
            // Nếu có AppException, ném lại exception để trả về mã lỗi và thông báo
            throw e; // Ném lại AppException
        } catch (Exception e) {
            // Lỗi hệ thống khác
            throw new AppException(500, "Lỗi hệ thống khi kiểm tra số lượng sản phẩm");
        }
    }

}