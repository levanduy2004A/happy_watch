package com.example.demo.service;

import com.example.demo.TrangThai;
import com.example.demo.appException.AppException;
import com.example.demo.dto.HoaDonChiTietRequest;
import com.example.demo.dto.HoaDonResponseDTO;
import com.example.demo.dto.ThanhToanDTO;
import com.example.demo.model.*;
import com.example.demo.repository.*;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static com.example.demo.jwt.JwtTokenProvider.getCurrentTokenInfo;

@Service
public class ThanhToanService {
    @Autowired
    private ThanhToanRepository thanhToanRepository;
    @Autowired
    private NguoiDungRepository nguoiDungRepository;
    @Autowired
    private HoaDonRepository hoaDonRepository;
    @Autowired
    private HoaDonService hoaDonService;
    @Autowired
    private KhuyenMaiHoaDonRepository khuyenMaiHoaDonRepository;
    @Autowired
    private ChiTietHoaDonRepository chiTietHoaDonRepository;
    @Autowired
    private ChiTietSanPhamRepository chiTietSanPhamRepository;
    public List<ThanhToanDTO> getAllThanhToanWithHoaDonMa() {
        return thanhToanRepository.findAllThanhToanWithHoaDonMa();
    }

    public Optional<ThanhToan> getThanhToanByHoaDonId(Long hoaDonId) {
        // Lấy hóa đơn từ repository
        Optional<HoaDon> hoaDonOpt = hoaDonRepository.findById(hoaDonId);
        if (hoaDonOpt.isPresent()) {
            HoaDon hoaDon = hoaDonOpt.get();
            if (hoaDon.getThanhToan() != null) {
                return Optional.of(hoaDon.getThanhToan());
            } else {
                return Optional.empty();
            }
        } else {
            return Optional.empty();
        }
    }

}
