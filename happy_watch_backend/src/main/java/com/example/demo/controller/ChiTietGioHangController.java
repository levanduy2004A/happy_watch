package com.example.demo.controller;

import java.math.BigDecimal;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.Optional;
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

import com.example.demo.dto.ChiTietHoaDonDTO;
import com.example.demo.dto.GioHangChiTietDTO;
import com.example.demo.dto.HoaDonChiTietDTO;
import com.example.demo.dto.ResponseGioHangChiTietDTO;
import com.example.demo.model.ChiTietGioHang;
import com.example.demo.model.ChiTietHoaDon;
import com.example.demo.model.ChiTietSanPham;
import com.example.demo.model.GioHang;
import com.example.demo.model.HoaDon;
import com.example.demo.repository.ChiTietGioHangRepository;
import com.example.demo.repository.ChiTietSanPhamRepository;
import com.example.demo.repository.GioHangRepository;
import com.example.demo.service.ChiTietHoaDonService;
import com.example.demo.service.GioHangService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/cart-details")
@RequiredArgsConstructor
public class ChiTietGioHangController {

    private final GioHangRepository gioHangRepository;
    private final ChiTietGioHangRepository chiTietGioHangRepository;
    private final GioHangService gioHangService;
    private final ChiTietSanPhamRepository chiTietSanPhamRepository;
    private final ChiTietHoaDonService chiTietHoaDonService;

    @GetMapping
    public ResponseEntity<Object> getAllCartDetail() {
        Set<ResponseGioHangChiTietDTO> result = chiTietGioHangRepository.findAll().stream()
                .map(cartDetail -> gioHangService.convertToResponseGioHangChiTietDTO(cartDetail))
                .collect(Collectors.toSet());
        if (result == null || result.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Cart not found or is empty");
        }
        return ResponseEntity.ok(result);
    }

    @GetMapping(value = "id/{id}")
    public ResponseEntity<Object> getCartDetailById(@PathVariable Long id) {
        ChiTietGioHang cartDetail = chiTietGioHangRepository.findById(id).orElse(null);
        if (cartDetail == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Cart not found or is empty");
        }
        ResponseGioHangChiTietDTO responseGioHangChiTietDTO = gioHangService
                .convertToResponseGioHangChiTietDTO(cartDetail);
        return ResponseEntity.ok(responseGioHangChiTietDTO);
    }

    @GetMapping(value = "user/{id}")
    public ResponseEntity<Object> getCartDetailByUserId(@PathVariable Long id) {
        Set<ChiTietGioHang> cartDetails = chiTietGioHangRepository.findByGioHangNguoiDungId(id);
        if (cartDetails == null || cartDetails.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Cart not found or is empty");
        }
        Set<ResponseGioHangChiTietDTO> responseGioHangChiTietDTO = cartDetails.stream()
                .map(cartDetail -> gioHangService.convertToResponseGioHangChiTietDTO(cartDetail))
                .collect(Collectors.toSet());
        return ResponseEntity.ok(responseGioHangChiTietDTO);
    }

    @GetMapping(value = "/{cartCode}")
    public ResponseEntity<Object> getCartDetailsByCartCode(@PathVariable String cartCode) {
        GioHang gioHang = gioHangRepository.findByMa(cartCode);
        if (gioHang == null) {
            return ResponseEntity.notFound().build();
        }
        Set<ResponseGioHangChiTietDTO> response = gioHang.getCartDetails().stream()
                .map(cartDetail -> gioHangService.convertToResponseGioHangChiTietDTO(cartDetail))
                .collect(Collectors.toSet());

        if (response.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(response);
    }

    @PostMapping("/bill-details/{cartCode}")
    public ResponseEntity<Object> saveBillDetails(@PathVariable String cartCode,
            @RequestBody Set<GioHangChiTietDTO> cartDetails) {

        GioHang gioHang = gioHangRepository.findByMa(cartCode);
        if (gioHang == null || gioHang.getCartDetails().isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Cart not found or is empty");
        }

        Set<ChiTietGioHang> selectedCartDetails = gioHang.getCartDetails().stream().collect(Collectors.toSet());

        Set<ChiTietHoaDon> billDetails = gioHangService.convertToChiTietHoaDon(selectedCartDetails);
        Optional<HoaDon> savedHoaDOn = chiTietHoaDonService.saveChiTietHoaDonFromGioHang(cartCode, billDetails);
        if (savedHoaDOn.isEmpty()) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Failed to save bill details");
        }
        List<ChiTietHoaDonDTO> savedChiTietHoaDons = chiTietHoaDonService.getAllChiTietHoaDonWithDetails().stream()
                .filter(cthd -> savedHoaDOn.get().getId().equals(cthd.getHoaDonId())).collect(Collectors.toList());
        return ResponseEntity.ok(savedChiTietHoaDons);
    }

    @PostMapping
    public ResponseEntity<Object> createNewCartDetail(@RequestBody GioHangChiTietDTO cartDetailsDTO) {
        Optional<GioHang> optionalGioHang = gioHangRepository.findById(cartDetailsDTO.getIdGioHang());
        Optional<ChiTietSanPham> optionalChiTietSanPham = chiTietSanPhamRepository
                .findById(cartDetailsDTO.getIdSanPhamChiTiet());

        if (!optionalGioHang.isPresent()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("GioHang not found");
        }
        if (!optionalChiTietSanPham.isPresent()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("ChiTietSanPham not found");
        }

        GioHang gioHang = optionalGioHang.get();
        ChiTietSanPham chiTietSanPham = optionalChiTietSanPham.get();
        int soLuong = cartDetailsDTO.getSoLuong() < 1 || cartDetailsDTO.getSoLuong() == null ? 1
                : cartDetailsDTO.getSoLuong();
        BigDecimal giaTungSanPham = cartDetailsDTO.getGiaTungSanPham();
        // Create and add a new ChiTietGioHang entity
        ChiTietGioHang cartDetail = gioHang.getCartDetails().stream()
                .filter(detail -> detail.getChiTietSanPham().getId().equals(cartDetailsDTO.getIdSanPhamChiTiet())
                        && detail.getGioHang().getId().equals(cartDetailsDTO.getIdGioHang()))
                .findFirst()
                .orElse(new ChiTietGioHang());

        if (!gioHang.getCartDetails().contains(cartDetail)) {
            cartDetail.setGioHang(gioHang);
            cartDetail.setChiTietSanPham(chiTietSanPham);
        }
        cartDetail.setSoLuong(cartDetail.getSoLuong() == null ? soLuong : cartDetail.getSoLuong() + soLuong);
        cartDetail.setGiaTungSanPham(giaTungSanPham);

        gioHang.getCartDetails().add(cartDetail);
        gioHang.setTongSoLuong(gioHang.getTongSoLuong() + soLuong);
        gioHang.setTongGia(gioHang.getTongGia().add(giaTungSanPham.multiply(BigDecimal.valueOf(soLuong))));
        gioHangRepository.save(gioHang);

        // Save the GioHang entity (cascading will save the new ChiTietGioHang entity)
        ChiTietGioHang savedCartDetail = gioHang.getCartDetails().stream()
                .filter(detail -> detail.getChiTietSanPham().getId().equals(cartDetailsDTO.getIdSanPhamChiTiet())
                        && detail.getGioHang().getId().equals(cartDetailsDTO.getIdGioHang()))
                .findFirst()
                .orElse(null);
        if (savedCartDetail == null) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Failed to save cart detail");
        }
        ResponseGioHangChiTietDTO responseGioHangChiTietDTO = gioHangService.convertToResponseGioHangChiTietDTO(
                savedCartDetail);
        return ResponseEntity.status(HttpStatus.OK).body(responseGioHangChiTietDTO);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Object> updateCartDetail(@PathVariable Long id,
            @RequestBody GioHangChiTietDTO cartDetailsDTO) {
        Optional<ChiTietGioHang> optionalCartDetail = chiTietGioHangRepository.findById(id);

        if (!optionalCartDetail.isPresent()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Cart detail not found");
        }

        ChiTietGioHang cartDetail = optionalCartDetail.get();
        GioHang cart = cartDetail.getGioHang();

        int quantityDifference = cartDetail.getSoLuong() - cartDetailsDTO.getSoLuong();
        if (cartDetailsDTO.getSoLuong() == 0) {
            // Delete the cart detail if the quantity is 0
            chiTietGioHangRepository.delete(cartDetail);
            cart.getCartDetails().remove(cartDetail);
        } else {
            // Update the cart detail if the quantity is not 0
            cartDetail.setSoLuong(cartDetailsDTO.getSoLuong());
            cart.getCartDetails().add(cartDetail);
        }

        // Update the cart's total quantity and total price
        cart.setTongSoLuong(cart.getTongSoLuong() - quantityDifference);
        cart.setTongGia(cart.getTongGia()
                .subtract(cartDetail.getGiaTungSanPham().multiply(BigDecimal.valueOf(quantityDifference))));

        gioHangRepository.save(cart);

        ChiTietGioHang savedCartDetail = cart.getCartDetails().stream()
                .filter(detail -> detail.getChiTietSanPham().getId().equals(cartDetailsDTO.getIdSanPhamChiTiet())
                        && detail.getGioHang().getId().equals(cartDetailsDTO.getIdGioHang()))
                .findFirst()
                .orElse(null);
        if (savedCartDetail == null) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Failed to save cart detail");
        }
        ResponseGioHangChiTietDTO responseGioHangChiTietDTO = gioHangService.convertToResponseGioHangChiTietDTO(
                savedCartDetail);
        return ResponseEntity.status(HttpStatus.OK).body(responseGioHangChiTietDTO);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Object> deleteCart(@PathVariable Long id) {
        Optional<ChiTietGioHang> optionalCartDetail = chiTietGioHangRepository.findById(id);

        if (!optionalCartDetail.isPresent()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Cart detail not found");
        }

        ChiTietGioHang cartDetail = optionalCartDetail.get();
        GioHang cart = cartDetail.getGioHang();

        chiTietGioHangRepository.delete(cartDetail);
        cart.getCartDetails().remove(cartDetail);
        cart.setTongSoLuong(cart.getTongSoLuong() - cartDetail.getSoLuong());
        cart.setTongGia(cart.getTongGia()
                .subtract(cartDetail.getGiaTungSanPham().multiply(BigDecimal.valueOf(cartDetail.getSoLuong()))));
        gioHangRepository.save(cart);
        ResponseGioHangChiTietDTO responseGioHangChiTietDTO = gioHangService.convertToResponseGioHangChiTietDTO(
                cartDetail);
        return ResponseEntity.status(HttpStatus.OK).body(responseGioHangChiTietDTO);
    }

}
