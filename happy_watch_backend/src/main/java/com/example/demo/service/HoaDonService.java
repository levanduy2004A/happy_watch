package com.example.demo.service;

import com.example.demo.TrangThai;
import com.example.demo.appException.AppException;
import com.example.demo.dto.*;
import com.example.demo.model.*;
import com.example.demo.repository.*;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

import static com.example.demo.jwt.JwtTokenProvider.getCurrentTokenInfo;

@Service
public class HoaDonService {
@Autowired
private ChiTietSanPhamRepository chiTietSanPhamRepository;
@Autowired
private ChiTietHoaDonRepository chiTietHoaDonRepository;
    @Autowired
    private HoaDonRepository hoaDonRepository;
    @Autowired
    private KhuyenMaiHoaDonRepository khuyenMaiHoaDonRepository;
    @Autowired
    private NguoiDungRepository nguoiDungRepository;
    @Autowired
    private LichSuTrangThaiRepository lichSuTrangThaiRepository;
    @Autowired
    private ThanhToanRepository thanhToanRepository;
    @Autowired
    private DiaChiRepository diaChiRepository;

    public List<HoaDonDTO> getAllHoaDonWithDetails() {

        List<HoaDon> hoaDons = hoaDonRepository.findAll(); // Lấy tất cả hóa đơn
        List<HoaDonDTO> result = new ArrayList<>();

        for (HoaDon hoaDon : hoaDons) {
            NguoiDung nguoiDung = hoaDon.getNguoiDung();
            VaiTro vaiTro = nguoiDung.getVaiTro();
            ThanhToan thanhToan = hoaDon.getThanhToan();
            NguoiDung nguoiTao = hoaDon.getNhanVien();

            HoaDonDTO dto = new HoaDonDTO();
            dto.setHoaDonId(hoaDon.getId());
            dto.setHoaDonMa(hoaDon.getMa());
            dto.setTenNguoiNhan(hoaDon.getTenNguoiNhan());
            dto.setGia(hoaDon.getGia());
            dto.setTinhThanhPho(hoaDon.getTinhThanhPho());
            dto.setQuanHuyen(hoaDon.getQuanHuyen());
            dto.setXaPhuongThiTran(hoaDon.getXaPhuongThiTran());
            dto.setDiaChiCuThe(hoaDon.getDiaChiCuThe());
            dto.setDienThoai(hoaDon.getDienThoai());
            dto.setNgayTao(hoaDon.getNgayTao());
            dto.setLoaiHoaDon(hoaDon.getLoaiHoaDon());
            dto.setTrangThai(hoaDon.getTrangThai());
            dto.setTongCanNang(tinhTongCanNang(hoaDon.getId()));
            dto.setNguoiDungId(nguoiDung.getId());
            dto.setNguoiDungMa(nguoiDung.getMa());
            dto.setNguoiDungTen(nguoiDung.getTen());
            dto.setNguoiDungUsername(nguoiDung.getUsername());

            List<DiaChi> diaChiList = diaChiRepository.findDiaChiByNguoiDungId(nguoiDung.getId());

            dto.setVaiTroId(vaiTro.getId());
            dto.setVaiTroTen(vaiTro.getTenVaiTro());

            dto.setThanhToanId(thanhToan.getId());
            dto.setMaThanhToan(thanhToan.getMa());
            dto.setPhuongThucThanhToan(thanhToan.getPhuongThuc());
            dto.setSoTien(thanhToan.getSoTien());

            dto.setNguoiTaoId(nguoiTao.getId());
            dto.setNguoiTaoMa(nguoiTao.getMa());
            dto.setNguoiTaoTen(nguoiTao.getTen());
            dto.setNguoiTaoUsername(nguoiTao.getUsername());

            result.add(dto);
        }

        return result; // Trả về danh sách DTO
    }


    public Optional<HoaDonDTO> getHoaDonByMaChiTiet(String maChiTiet) {
        Optional<HoaDon> hoaDonOptional = hoaDonRepository.findByMa(maChiTiet);
        if (hoaDonOptional.isPresent()) {
            HoaDon hoaDon = hoaDonOptional.get();
            NguoiDung nguoiDung = hoaDon.getNguoiDung();
            VaiTro vaiTro = nguoiDung.getVaiTro();
            ThanhToan thanhToan = hoaDon.getThanhToan();
            NguoiDung nguoiTao = hoaDon.getNhanVien();

            HoaDonDTO dto = new HoaDonDTO();
            dto.setHoaDonId(hoaDon.getId());
            dto.setHoaDonMa(hoaDon.getMa());
            dto.setTenNguoiNhan(hoaDon.getTenNguoiNhan());
            dto.setGia(hoaDon.getGia());
            dto.setTinhThanhPho(hoaDon.getTinhThanhPho());
            dto.setQuanHuyen(hoaDon.getQuanHuyen());
            dto.setXaPhuongThiTran(hoaDon.getXaPhuongThiTran());
            dto.setDiaChiCuThe(hoaDon.getDiaChiCuThe());
            dto.setNgayTao(hoaDon.getNgayTao());
            dto.setLoaiHoaDon(hoaDon.getLoaiHoaDon());
            dto.setTrangThai(hoaDon.getTrangThai());
            dto.setTongCanNang(tinhTongCanNang(hoaDon.getId()));
            dto.setNguoiDungId(nguoiDung.getId());
            dto.setNguoiDungMa(nguoiDung.getMa());
            dto.setNguoiDungTen(nguoiDung.getTen());
            dto.setNguoiDungUsername(nguoiDung.getUsername());
            dto.setTinhThanhPho(hoaDon.getTinhThanhPho());
            dto.setQuanHuyen(hoaDon.getQuanHuyen());
            dto.setXaPhuongThiTran(hoaDon.getXaPhuongThiTran());
            dto.setDiaChiCuThe(hoaDon.getDiaChiCuThe());
            dto.setDienThoai(hoaDon.getDienThoai());

            dto.setVaiTroId(vaiTro.getId());
            dto.setVaiTroTen(vaiTro.getTenVaiTro());

            dto.setThanhToanId(thanhToan.getId());
            dto.setMaThanhToan(thanhToan.getMa());
            dto.setPhuongThucThanhToan(thanhToan.getPhuongThuc());
            dto.setSoTien(thanhToan.getSoTien());

            dto.setNguoiTaoId(nguoiTao.getId());
            dto.setNguoiTaoMa(nguoiTao.getMa());
            dto.setNguoiTaoTen(nguoiTao.getTen());
            dto.setNguoiTaoUsername(nguoiTao.getUsername());


            return Optional.of(dto);
        }
        return Optional.empty();
    }

    public Optional<HoaDon> addHoaDon(HoaDon hoaDon) {
        HoaDon hoaDonNew = new HoaDon();
        String maHoaDon = "HD" + UUID.randomUUID().toString().substring(0, 5);
        hoaDonNew.setMa(maHoaDon);
        hoaDonNew.setTenNguoiNhan(hoaDon.getTenNguoiNhan());
        hoaDonNew.setNguoiDung(hoaDon.getNguoiDung());
        hoaDonNew.setGia(BigDecimal.valueOf(0.0));
        hoaDonNew.setTinhThanhPho(hoaDon.getTinhThanhPho());
        hoaDonNew.setGia(hoaDon.getGia());
        hoaDonNew.setQuanHuyen(hoaDon.getQuanHuyen());
        hoaDonNew.setXaPhuongThiTran(hoaDon.getXaPhuongThiTran());
        hoaDonNew.setDiaChiCuThe(hoaDon.getDiaChiCuThe());
        hoaDonNew.setDienThoai(hoaDon.getDienThoai());
        LocalDateTime ngaytao = LocalDateTime.now();
        hoaDonNew.setNgayTao(ngaytao);
        hoaDonNew.setTongCanNang(hoaDon.getTongCanNang());
        hoaDonNew.setLoaiHoaDon("Trực tuyến");
        hoaDonNew.setTrangThai("Pending Payment");
        hoaDonNew.setThanhToan(hoaDon.getThanhToan());
        hoaDonNew.setNhanVien(hoaDon.getNhanVien());
        hoaDonNew.setKhuyenMaiHoaDon(hoaDon.getKhuyenMaiHoaDon());
        hoaDonRepository.save(hoaDonNew);
        return Optional.of(hoaDonNew);
    }

    public Optional<HoaDon> addHoaDonTaiQuay(HoaDon hoaDon) {
        HoaDon hoaDonNew = new HoaDon();
        String maHoaDon = "HD" + UUID.randomUUID().toString().substring(0, 5);
        hoaDonNew.setMa(maHoaDon);
        hoaDonNew.setTenNguoiNhan(hoaDon.getTenNguoiNhan());
        hoaDonNew.setNguoiDung(hoaDon.getNguoiDung());
        hoaDonNew.setGia(BigDecimal.valueOf(0.0));
        hoaDonNew.setTinhThanhPho(hoaDon.getTinhThanhPho());
        hoaDonNew.setGia(hoaDon.getGia());
        hoaDonNew.setQuanHuyen(hoaDon.getQuanHuyen());
        hoaDonNew.setXaPhuongThiTran(hoaDon.getXaPhuongThiTran());
        hoaDonNew.setDiaChiCuThe(hoaDon.getDiaChiCuThe());
        hoaDonNew.setDienThoai(hoaDon.getDienThoai());
        LocalDateTime ngaytao = LocalDateTime.now();
        hoaDonNew.setNgayTao(ngaytao);
        hoaDonNew.setTongCanNang(hoaDon.getTongCanNang());
        hoaDonNew.setLoaiHoaDon("Tại quầy");
        hoaDonNew.setTrangThai("Pending Payment");
        hoaDonNew.setHienThi(0);
        hoaDonNew.setThanhToan(hoaDon.getThanhToan());

        Map<String,Object> token = getCurrentTokenInfo();
        Long idNhanVien = ((Integer) token.get("id")).longValue();
        Optional<NguoiDung> nguoiDung = nguoiDungRepository.findById(idNhanVien);
        if (nguoiDung.isPresent()) {
            hoaDonNew.setNhanVien(nguoiDung.get());
        } else {
            // Xử lý nếu không tìm thấy người dùng (có thể throw exception, trả về null, hoặc gán giá trị mặc định)
            throw new AppException(404, "Không tìm thấy nhân viên với ID: " + idNhanVien);
        }

        hoaDonNew.setNhanVien(nguoiDung.get());
        hoaDonNew.setKhuyenMaiHoaDon(hoaDon.getKhuyenMaiHoaDon());
        hoaDonRepository.save(hoaDonNew);
        return Optional.of(hoaDonNew);
    }



    public Optional<HoaDon> updateHoaDon(HoaDon hoaDon) {
        // Tìm hóa đơn theo mã
        Optional<HoaDon> hoaDonOptional = hoaDonRepository.findByMa(hoaDon.getMa());

        if (hoaDonOptional.isPresent()) {
            HoaDon existingHoaDon = hoaDonOptional.get();

            // Nếu bạn có ID của NguoiDung, hãy lấy nó từ repository
            if (hoaDon.getNguoiDung() != null && hoaDon.getNguoiDung().getId() != null) {
                Optional<NguoiDung> nguoiDungOpt = nguoiDungRepository.findById(hoaDon.getNguoiDung().getId());
                if (nguoiDungOpt.isPresent()) {
                    existingHoaDon.setNguoiDung(nguoiDungOpt.get());
                } else {
                    // Xử lý trường hợp NguoiDung không tồn tại
                    throw new EntityNotFoundException("NguoiDung not found with id: " + hoaDon.getNguoiDung().getId());
                }
            } else {
                // Xử lý trường hợp NguoiDung không được cung cấp hoặc không có ID
                existingHoaDon.setNguoiDung(null);
            }

            if (hoaDon.getThanhToan() != null && hoaDon.getThanhToan().getId() != null) {
                Optional<ThanhToan> thanhToanOptional = thanhToanRepository.findById(hoaDon.getThanhToan().getId());
                if (thanhToanOptional.isPresent()) {
                    existingHoaDon.setThanhToan(thanhToanOptional.get());
                } else {
                    // Xử lý trường hợp NguoiDung không tồn tại
                    throw new EntityNotFoundException("NguoiDung not found with id: " + hoaDon.getNguoiDung().getId());
                }
            } else {
                // Xử lý trường hợp NguoiDung không được cung cấp hoặc không có ID
                existingHoaDon.setNguoiDung(null);
            }

            if (hoaDon.getNhanVien() != null && hoaDon.getNhanVien().getId() != null) {
                Optional<NguoiDung> nguoiTaoOptional = nguoiDungRepository.findById(hoaDon.getNhanVien().getId());
                if (nguoiTaoOptional.isPresent()) {
                    existingHoaDon.setNhanVien(nguoiTaoOptional.get());
                } else {
                    // Xử lý trường hợp NguoiDung không tồn tại
                    throw new EntityNotFoundException("NguoiDung not found with id: " + hoaDon.getNhanVien().getId());
                }
            } else {
                // Xử lý trường hợp NguoiDung không được cung cấp hoặc không có ID
                existingHoaDon.setNhanVien(null);
            }

            existingHoaDon.setTenNguoiNhan(hoaDon.getTenNguoiNhan());
            existingHoaDon.setGia(hoaDon.getGia());
            existingHoaDon.setTongCanNang(hoaDon.getTongCanNang());
            existingHoaDon.setTinhThanhPho(hoaDon.getTinhThanhPho());
            existingHoaDon.setQuanHuyen(hoaDon.getQuanHuyen());
            existingHoaDon.setXaPhuongThiTran(hoaDon.getXaPhuongThiTran());
            existingHoaDon.setDiaChiCuThe(hoaDon.getDiaChiCuThe());
            existingHoaDon.setDienThoai(hoaDon.getDienThoai());
            existingHoaDon.setTrangThai(hoaDon.getTrangThai());
            existingHoaDon.setLoaiHoaDon(hoaDon.getLoaiHoaDon());
            existingHoaDon.setTongCanNang(hoaDon.getTongCanNang());
            // Lưu lại hóa đơn đã cập nhật
            hoaDonRepository.save(existingHoaDon);

            return Optional.of(existingHoaDon);
        }

        return Optional.empty();
    }

    public Optional<HoaDon> deleteHoaDon(String maHoaDon) {
        // Tìm hóa đơn theo mã
        Optional<HoaDon> hoaDonOptional = hoaDonRepository.findByMa(maHoaDon);

        if (hoaDonOptional.isPresent()) {
            HoaDon existingHoaDon = hoaDonOptional.get();
            // Lưu lại hóa đơn đã cập nhật
            hoaDonRepository.delete(existingHoaDon);

            return Optional.of(existingHoaDon);
        }

        return Optional.empty();
    }

    @Transactional
    public HoaDon updateHoaDonStatusToPaid(Long hoaDonId, BigDecimal tienKhachDua, String phuongThuc,
                                           BigDecimal gia, String maGiaoDich, String maKhuyenMaiHoaDon) {

        HoaDon hoaDon = hoaDonRepository.findById(hoaDonId)
                .orElseThrow(() -> new AppException(404, "Hóa đơn không tồn tại với ID: " + hoaDonId));

        Map<String, Object> token = getCurrentTokenInfo();
        Long idNhanVien = ((Integer) token.get("id")).longValue();
        NguoiDung nhanVien = nguoiDungRepository.findById(idNhanVien)
                .orElseThrow(() -> new AppException(404, "Nhân viên không tồn tại với ID: " + idNhanVien));
        if(hoaDon.getNguoiDung()==null){
            throw new AppException(400, "Bạn chưa chọn khách hàng");
        }
        // Kiểm tra nếu hóa đơn đã thanh toán
        if (hoaDon.getThanhToan() != null) {
            throw new AppException(400, "Hóa đơn đã được thanh toán trước đó và không thể tiếp tục thanh toán.");
        }
        // Cập nhật khuyến mãi nếu có
        if (maKhuyenMaiHoaDon != null && !maKhuyenMaiHoaDon.isEmpty()) {
            KhuyenMaiHoaDon khuyenMaiHoaDon = khuyenMaiHoaDonRepository.findByMa(maKhuyenMaiHoaDon)
                    .orElseThrow(() -> new AppException(404, "Khuyến mãi không tồn tại với mã: " + maKhuyenMaiHoaDon));

            // Kiểm tra số lượng khuyến mãi
            if (khuyenMaiHoaDon.getSoLuong() <= 0) {
                throw new AppException(400, "Khuyến mãi đã hết số lượng, không thể áp dụng.");
            }

            // Giảm số lượng mã khuyến mãi
            khuyenMaiHoaDon.setSoLuong(khuyenMaiHoaDon.getSoLuong() - 1);
            khuyenMaiHoaDonRepository.save(khuyenMaiHoaDon); // Lưu lại thông tin khuyến mãi
            hoaDon.setKhuyenMaiHoaDon(khuyenMaiHoaDon);
        }
        // Kiểm tra phương thức thanh toán và mã giao dịch
        if ("chuyển khoản".equalsIgnoreCase(phuongThuc) && (maGiaoDich == null || maGiaoDich.trim().isEmpty())) {
            throw new AppException(400, "Mã giao dịch là bắt buộc khi thanh toán bằng chuyển khoản.");
        }

        if ("tiền mặt".equalsIgnoreCase(phuongThuc)) {
            maGiaoDich = null;
        }

        // Kiểm tra nếu hóa đơn có sản phẩm
        List<ChiTietHoaDon> chiTietHoaDonList = chiTietHoaDonRepository.findByHoaDonId(hoaDonId);

        if (chiTietHoaDonList.isEmpty()) {
            throw new AppException(400, "Hóa đơn không có sản phẩm, không thể thanh toán.");
        }

        LocalDateTime ngayThanhToan = LocalDateTime.now();

        // Kiểm tra số tiền khách đưa
        if (tienKhachDua.compareTo(gia) >= 0) {
            // Tạo bản ghi thanh toán
            ThanhToan thanhToan = new ThanhToan();
            thanhToan.setMa(UUID.randomUUID().toString());
            thanhToan.setSoTien(tienKhachDua);
            thanhToan.setMaGiaoDich(maGiaoDich);
            thanhToan.setNgayThanhToan(ngayThanhToan);
            thanhToan.setNhanVien(nhanVien);
            thanhToan.setPhuongThuc(phuongThuc);
            ThanhToan savedThanhToan = thanhToanRepository.save(thanhToan);

            // Cập nhật trạng thái hóa đơn và gắn thanh toán vào hóa đơn
            hoaDon.setTrangThai(TrangThai.DA_THANH_TOAN.getDescription());
            hoaDon.setGia(gia);
            hoaDon.setThanhToan(savedThanhToan);

            // Tạo bản ghi lịch sử trạng thái với thông tin nhân viên
            LichSuTrangThai lichSu = new LichSuTrangThai();
            lichSu.setMa(hoaDon.getMa());  // Mã hóa đơn
            lichSu.setTrangThaiDaLuu(TrangThai.DA_THANH_TOAN.getDescription());
            lichSu.setNgayChinhSua(LocalDateTime.now());
            lichSu.setGhiChu("Hóa đơn đã được thanh toán.");
            lichSu.setHoaDon(hoaDon);
            lichSu.setNguoiDung(nhanVien); // Thiết lập nhân viên thực hiện cập nhật
            lichSuTrangThaiRepository.save(lichSu);

            // Lưu hóa đơn và trả về kết quả
            return hoaDonRepository.save(hoaDon);
        } else {
            throw new AppException(400, "Số tiền khách đưa không đủ để thanh toán hóa đơn.");
        }
    }
    @Transactional
    public HoaDon updateHoaDonStatusToPaidMoi(Long hoaDonId, BigDecimal tienKhachDua, String phuongThuc,
                                              BigDecimal gia, String maGiaoDich, String maKhuyenMaiHoaDon,
                                              String tenNguoiNhan, String tinhThanhPho, String quanHuyen,
                                              String xaPhuongThiTran, String diaChiCuThe, String dienThoai,BigDecimal phiShip) {

        HoaDon hoaDon = hoaDonRepository.findById(hoaDonId)
                .orElseThrow(() -> new AppException(404, "Hóa đơn không tồn tại với ID: " + hoaDonId));

        Map<String, Object> token = getCurrentTokenInfo();
        Long idNhanVien = ((Integer) token.get("id")).longValue();
        NguoiDung nhanVien = nguoiDungRepository.findById(idNhanVien)
                .orElseThrow(() -> new AppException(404, "Nhân viên không tồn tại với ID: " + idNhanVien));
        if(hoaDon.getNguoiDung()==null ){
            throw new AppException(400, "Bạn chưa chọn khách hàng");
        }
        // Kiểm tra nếu hóa đơn đã thanh toán
        if (hoaDon.getThanhToan() != null) {
            throw new AppException(400, "Hóa đơn đã được thanh toán trước đó và không thể tiếp tục thanh toán.");
        }
        // Cập nhật khuyến mãi nếu có
        if (maKhuyenMaiHoaDon != null && !maKhuyenMaiHoaDon.isEmpty()) {
            KhuyenMaiHoaDon khuyenMaiHoaDon = khuyenMaiHoaDonRepository.findByMa(maKhuyenMaiHoaDon)
                    .orElseThrow(() -> new AppException(404, "Khuyến mãi không tồn tại với mã: " + maKhuyenMaiHoaDon));

            // Kiểm tra số lượng khuyến mãi
            if (khuyenMaiHoaDon.getSoLuong() <= 0) {
                throw new AppException(400, "Khuyến mãi đã hết số lượng, không thể áp dụng.");
            }

            // Giảm số lượng mã khuyến mãi
            khuyenMaiHoaDon.setSoLuong(khuyenMaiHoaDon.getSoLuong() - 1);
            khuyenMaiHoaDonRepository.save(khuyenMaiHoaDon); // Lưu lại thông tin khuyến mãi
            hoaDon.setKhuyenMaiHoaDon(khuyenMaiHoaDon);
        }
        // Kiểm tra phương thức thanh toán và mã giao dịch
        if ("chuyển khoản".equalsIgnoreCase(phuongThuc) && (maGiaoDich == null || maGiaoDich.trim().isEmpty())) {
            throw new AppException(400, "Mã giao dịch là bắt buộc khi thanh toán bằng chuyển khoản.");
        }

        if ("tiền mặt".equalsIgnoreCase(phuongThuc)) {
            maGiaoDich = null;
        }

        // Kiểm tra nếu hóa đơn có sản phẩm
        List<ChiTietHoaDon> chiTietHoaDonList = chiTietHoaDonRepository.findByHoaDonId(hoaDonId);

        if (chiTietHoaDonList.isEmpty()) {
            throw new AppException(400, "Hóa đơn không có sản phẩm, không thể thanh toán.");
        }

        LocalDateTime ngayThanhToan = LocalDateTime.now();

        // Kiểm tra số tiền khách đưa
        if (tienKhachDua.compareTo(gia) >= 0) {
            // Tạo bản ghi thanh toán
            ThanhToan thanhToan = new ThanhToan();
            thanhToan.setMa(UUID.randomUUID().toString());
            thanhToan.setSoTien(tienKhachDua);
            thanhToan.setMaGiaoDich(maGiaoDich);
            thanhToan.setNgayThanhToan(ngayThanhToan);
            thanhToan.setNhanVien(nhanVien);
            thanhToan.setPhuongThuc(phuongThuc);
            ThanhToan savedThanhToan = thanhToanRepository.save(thanhToan);

            // Cập nhật trạng thái hóa đơn và gắn thanh toán vào hóa đơn
            hoaDon.setTrangThai(TrangThai.DA_THANH_TOAN.getDescription());
            hoaDon.setTenNguoiNhan(tenNguoiNhan);
            hoaDon.setTinhThanhPho(tinhThanhPho);
            hoaDon.setQuanHuyen(quanHuyen);
            hoaDon.setXaPhuongThiTran(xaPhuongThiTran);
            hoaDon.setDiaChiCuThe(diaChiCuThe);
            hoaDon.setDienThoai(dienThoai);
            hoaDon.setPhiShip(phiShip);
            hoaDon.setGia(gia);
            hoaDon.setThanhToan(savedThanhToan);

            // Tạo bản ghi lịch sử trạng thái với thông tin nhân viên
            LichSuTrangThai lichSu = new LichSuTrangThai();
            lichSu.setMa(hoaDon.getMa());  // Mã hóa đơn
            lichSu.setTrangThaiDaLuu(TrangThai.DA_THANH_TOAN.getDescription());
            lichSu.setNgayChinhSua(LocalDateTime.now());
            lichSu.setGhiChu("Hóa đơn đã được thanh toán.");
            lichSu.setHoaDon(hoaDon);
            lichSu.setNguoiDung(nhanVien); // Thiết lập nhân viên thực hiện cập nhật
            lichSuTrangThaiRepository.save(lichSu);

            // Lưu hóa đơn và trả về kết quả
            return hoaDonRepository.save(hoaDon);
        } else {
            throw new AppException(400, "Số tiền khách đưa không đủ để thanh toán hóa đơn.");
        }
    }
    @Transactional
    public boolean confirmHoaDonWithAddress(Long idHoaDon, String tenNguoiNhan, String tinhThanhPho,
                                            String quanHuyen, String xaPhuongThiTran, String diaChiCuThe,
                                            String dienThoai, BigDecimal tongTienHoaDon, BigDecimal phiShip,
                                            String maKhuyenMaiHoaDon) {
        // Lấy thông tin token hiện tại
        Map<String, Object> token = getCurrentTokenInfo();
        Long idNhanVien = ((Integer) token.get("id")).longValue();
        NguoiDung nhanVien = nguoiDungRepository.findById(idNhanVien)
                .orElseThrow(() -> new AppException(404, "Không tìm thấy nhân viên với ID: " + idNhanVien));

        // Tìm hóa đơn theo ID
        HoaDon hoaDon = hoaDonRepository.findById(idHoaDon)
                .orElseThrow(() -> new AppException(404, "Hóa đơn không tồn tại với ID: " + idHoaDon));

        // Kiểm tra nếu hóa đơn không có người dùng gắn kèm
        if (hoaDon.getNguoiDung() == null) {
            throw new AppException(400, "Hóa đơn này chưa có khách hàng, vui lòng liên kết với người dùng trước khi xác nhận.");
        }

        // Cập nhật thông tin khuyến mãi nếu có
        if (maKhuyenMaiHoaDon != null && !maKhuyenMaiHoaDon.isEmpty()) {
            KhuyenMaiHoaDon khuyenMaiHoaDon = khuyenMaiHoaDonRepository.findByMa(maKhuyenMaiHoaDon)
                    .orElseThrow(() -> new AppException(404, "Khuyến mãi không tồn tại với mã: " + maKhuyenMaiHoaDon));
            if(hoaDon.getThanhToan()==null){
                if (khuyenMaiHoaDon.getSoLuong() <= 0) {
                    throw new AppException(400, "Mã khuyến mãi này đã hết số lượng, không thể áp dụng.");
                }

                // Giảm số lượng mã khuyến mãi đi 1
                khuyenMaiHoaDon.setSoLuong(khuyenMaiHoaDon.getSoLuong() - 1);
                khuyenMaiHoaDonRepository.save(khuyenMaiHoaDon);
            }
            // Kiểm tra số lượng mã khuyến mãi
            hoaDon.setKhuyenMaiHoaDon(khuyenMaiHoaDon);
        } else {
            // Nếu không có mã khuyến mãi, đảm bảo khuyến mãi hiện tại được xóa (nếu có)
            hoaDon.setKhuyenMaiHoaDon(null);
        }
        // Cập nhật trạng thái, tổng tiền và phí ship của hóa đơn
        hoaDon.setTrangThai(TrangThai.DA_XAC_NHAN.getDescription());
        hoaDon.setGia(tongTienHoaDon); // Cập nhật tổng tiền đã làm tròn
        hoaDon.setHienThi(1);
        hoaDon.setPhiShip(phiShip); // Cập nhật phí ship đã làm tròn

        // Cập nhật thông tin người nhận
        int updatedRows = hoaDonRepository.updateHoaDonToConfirmedWithAddress(
                idHoaDon, tenNguoiNhan, tinhThanhPho, quanHuyen,
                xaPhuongThiTran, diaChiCuThe, dienThoai
        );

        // Tạo bản ghi lịch sử trạng thái
        LichSuTrangThai lichSu = new LichSuTrangThai();
        lichSu.setMa(hoaDon.getMa());
        lichSu.setTrangThaiDaLuu(TrangThai.DA_XAC_NHAN.getDescription());
        lichSu.setNgayChinhSua(LocalDateTime.now());
        lichSu.setNguoiDung(nhanVien);
        lichSu.setGhiChu("Hóa đơn đã được xác nhận và địa chỉ đã được cập nhật.");
        lichSu.setHoaDon(hoaDon);
        lichSuTrangThaiRepository.save(lichSu);

        return updatedRows > 0;
    }

    @Transactional
    public boolean completedHoaDonWithAddress(Long idHoaDon, String tenNguoiNhan, String tinhThanhPho,
                                            String quanHuyen, String xaPhuongThiTran, String diaChiCuThe,
                                            String dienThoai, BigDecimal tongTienHoaDon, BigDecimal phiShip,
                                            String maKhuyenMaiHoaDon) {
        Map<String,Object> token = getCurrentTokenInfo();
        Long idNhanVien = ((Integer) token.get("id")).longValue();
        NguoiDung nhanVien = nguoiDungRepository.findById(idNhanVien)
                .orElseThrow(() -> new AppException(404, "Không tìm thấy nhân viên với ID: " + idNhanVien));
        // Tìm hóa đơn theo ID
        HoaDon hoaDon = hoaDonRepository.findById(idHoaDon)
                .orElseThrow(() -> new AppException(404, "Hóa đơn không tồn tại với ID: " + idHoaDon));

        // Kiểm tra nếu hóa đơn không có người dùng gắn kèm
        if (hoaDon.getNguoiDung() == null) {
            throw new AppException(400, "Hóa đơn này chưa có khách hàng, vui lòng chọn khách hàng.");
        }
        if (hoaDon.getThanhToan() == null) {
            throw new AppException(400, "Hóa đơn này chưa có thanh toán, vui lòng thanh toán trước");
        }
        // Cập nhật thông tin khuyến mãi nếu có
        if (maKhuyenMaiHoaDon != null && !maKhuyenMaiHoaDon.isEmpty()) {
            KhuyenMaiHoaDon khuyenMaiHoaDon = khuyenMaiHoaDonRepository.findByMa(maKhuyenMaiHoaDon)
                    .orElseThrow(() -> new AppException(404, "Khuyến mãi không tồn tại với mã: " + maKhuyenMaiHoaDon));
            hoaDon.setKhuyenMaiHoaDon(khuyenMaiHoaDon);
        }
        // Cập nhật trạng thái, tổng tiền và phí ship của hóa đơn
        hoaDon.setTrangThai(TrangThai.DA_XAC_NHAN.getDescription());
        hoaDon.setHienThi(1);
        hoaDon.setGia(tongTienHoaDon); // cập nhật tổng tiền
        hoaDon.setPhiShip(phiShip); // cập nhật phí ship

        // Cập nhật thông tin người nhận
        int updatedRows = hoaDonRepository.updateHoaDonToCompletedWithAddress(
                idHoaDon, tenNguoiNhan, tinhThanhPho, quanHuyen,
                xaPhuongThiTran, diaChiCuThe, dienThoai
        );

        // Tạo bản ghi lịch sử trạng thái
        LichSuTrangThai lichSu = new LichSuTrangThai();
        lichSu.setMa(hoaDon.getMa());
        lichSu.setTrangThaiDaLuu(TrangThai.HOAN_THANH.getDescription());
        lichSu.setNgayChinhSua(LocalDateTime.now());
        lichSu.setNguoiDung(nhanVien);
        lichSu.setGhiChu("Mua tại quầy");
        lichSu.setHoaDon(hoaDon);
        lichSuTrangThaiRepository.save(lichSu);

        return updatedRows > 0;
    }
    public List<HoaDon> getHoaDonsChoThanhToanByNguoiDungId(Long idNguoiDung) {
        return hoaDonRepository.findHoaDonByNguoiDungIdAndTrangThaiChoThanhToan(idNguoiDung);
    }


    public List<HoaDon> getAllHoaDonsChoThanhToan() {//Nháp
        String loaiHoaDon = "Tại quầy";
        return hoaDonRepository.findAllHoaDonChoThanhToan(loaiHoaDon);
    }


    public List<HoaDon> getAllHoaDonsPaid() {
        return hoaDonRepository.findAllHoaDonPaid();
    }

    // huủy hóa đơn
    @Transactional
    public boolean cancelHoaDon(Long id, String ghiChu) {
        // Tìm hóa đơn theo ID
        Optional<HoaDon> hoaDon = hoaDonRepository.findById(id);

        // Lấy thông tin token hiện tại
        Map<String, Object> token = getCurrentTokenInfo();
        Long idNhanVien = ((Number) token.get("id")).longValue();

        // Tìm nhân viên theo ID
        NguoiDung nhanVien = nguoiDungRepository.findById(idNhanVien)
                .orElseThrow(() -> new AppException(404, "Không tìm thấy nhân viên với ID: " + idNhanVien));

        // Kiểm tra nếu hóa đơn tồn tại
        if (hoaDon.isPresent()) {
            HoaDon hoaDonEntity = hoaDon.get();
        hoaDonEntity.setHienThi(1);
            // Lấy danh sách chi tiết hóa đơn để cập nhật số lượng sản phẩm trong kho
            List<ChiTietHoaDon> chiTietHoaDons = chiTietHoaDonRepository.findByHoaDonId(hoaDonEntity.getId());

            if (!chiTietHoaDons.isEmpty()) {
                // Duyệt qua từng chi tiết hóa đơn và cập nhật số lượng trong kho
                for (ChiTietHoaDon chiTiet : chiTietHoaDons) {
                    ChiTietSanPham chiTietSanPham = chiTiet.getChiTietSanPham();
                    if (chiTietSanPham != null) {
                        // Cập nhật lại số lượng trong kho của sản phẩm
                        int soLuongMoi = chiTietSanPham.getSoLuong() + chiTiet.getSoLuong();
                        chiTietSanPham.setSoLuong(soLuongMoi);

                        // Lưu lại thay đổi vào cơ sở dữ liệu
                        chiTietSanPhamRepository.save(chiTietSanPham);
                    }
                }
            }

            // Cập nhật trạng thái hóa đơn trong cơ sở dữ liệu
            int updatedRows = hoaDonRepository.updateTrangThaiHoaDonToCancelled(id);

            if (updatedRows > 0) {
                // Thêm lịch sử trạng thái
                themLichSuTrangThai(hoaDonEntity, nhanVien, TrangThai.DA_HUY.getDescription(), ghiChu);
                return true;
            } else {
                throw new AppException(400, "Không thể cập nhật trạng thái hóa đơn với ID: " + id);
            }
        } else {
            throw new AppException(404, "Không tìm thấy hóa đơn với ID: " + id);
        }
    }

    // lấy tất cả hóa đơn có trạng thái đã hủy
    public List<HoaDon> getAllHoaDonsCancelled() {
        return hoaDonRepository.findAllHoaDonCancelled();
    }

    // Phương thức cập nhật trạng thái hóa đơn thành "Confirmed"


    public int tinhTongCanNang(Long idHoaDon) {
        Optional<HoaDon> hoaDonOpt = hoaDonRepository.findById(idHoaDon);

        if (hoaDonOpt.isPresent()) {
            HoaDon hoaDon = hoaDonOpt.get();
            return hoaDon.getChiTietHoaDonList()
                    .stream()
                    .mapToInt(cthd -> cthd.getChiTietSanPham().getCanNang() * cthd.getSoLuong())
                    .sum();
        } else {
            throw new EntityNotFoundException("Không tìm thấy hóa đơn với ID: " + idHoaDon);
        }
    }

    public int tinhTongCanNang(String maHoaDon) {
        Optional<HoaDon> hoaDonOpt = hoaDonRepository.findByMa(maHoaDon);

        if (hoaDonOpt.isPresent()) {
            HoaDon hoaDon = hoaDonOpt.get();
            return hoaDon.getChiTietHoaDonList()
                    .stream()
                    .mapToInt(cthd -> cthd.getChiTietSanPham().getCanNang() * cthd.getSoLuong())
                    .sum();
        } else {
            throw new EntityNotFoundException("Không tìm thấy hóa đơn với mã: " + maHoaDon);
        }
    }

    //truyền loại hóa đơn
    public HoaDon updateLoaiHoaDon(Long id, String loaiHoaDon) {
        HoaDon hoaDon = hoaDonRepository.findById(id)
                .orElseThrow(() -> new AppException(404, "Hóa đơn không tồn tại với ID: " + id));
        hoaDon.setLoaiHoaDon(loaiHoaDon);
        return hoaDonRepository.save(hoaDon);
    }


    public NguoiDungDTO getKhachHangByHoaDon(Long idHoaDon) {
        HoaDon hoaDon = hoaDonRepository.findById(idHoaDon)
                .orElseThrow(() -> new AppException(404, "Hóa đơn không tồn tại"));
        if (hoaDon.getNguoiDung() != null) {
            NguoiDung nguoiDung = hoaDon.getNguoiDung();
            return new NguoiDungDTO(nguoiDung.getId(), nguoiDung.getMa(), nguoiDung.getAvatar(),
                    nguoiDung.getTen(), nguoiDung.getUsername(), nguoiDung.getEmail(),
                    nguoiDung.getGioiTinh(), nguoiDung.isTrangThai(), nguoiDung.getDienThoai());
        }
        return new NguoiDungDTO(null, "", "", "", "", "", "", false, "");
    }
    public List<QuanLyHoaDonDTO> getAllHoaDon() {
        List<HoaDon> hoaDons = hoaDonRepository.findAll();
        List<QuanLyHoaDonDTO> hoaDonDTOs = new ArrayList<>();

        for (HoaDon hoaDon : hoaDons) {
            // Chuyển đổi trạng thái từ DB sang mô tả từ enum
            String trangThaiDescription = null;
            try {
                TrangThai trangThai = TrangThai.fromDescription(hoaDon.getTrangThai());
                trangThaiDescription = trangThai.getMoTa();
            } catch (IllegalArgumentException e) {
                trangThaiDescription = "Trạng thái không xác định"; // Hoặc bất kỳ mô tả nào bạn muốn
            }

            // Tạo DTO cho hóa đơn
            QuanLyHoaDonDTO dto = new QuanLyHoaDonDTO(
                    hoaDon.getId(),
                    hoaDon.getMa(),
                    hoaDon.getTenNguoiNhan(),
                    hoaDon.getNgayTao(), // Thêm ngày tạo
                    hoaDon.getGia(),
                    trangThaiDescription
            );

            hoaDonDTOs.add(dto);
        }

        return hoaDonDTOs;
    }

    public ThanhToan xacNhanThanhToan(String maHoaDon, ThanhToan thanhToan) {
        HoaDon hoaDon = hoaDonRepository.findByMa(maHoaDon)
                .orElseThrow(() -> new AppException(404, "Hóa đơn không tồn tại với mã: " + maHoaDon));
        Map<String,Object> token = getCurrentTokenInfo();
        Long idNhanVien = ((Integer) token.get("id")).longValue();
        Optional<NguoiDung> nhanVien = nguoiDungRepository.findById(idNhanVien);
        NguoiDung nhanVien1 = nguoiDungRepository.getById(idNhanVien);
        if (hoaDon.getThanhToan() != null) {
            throw new AppException(404, "Hóa đơn đã thanh toán !");
        }

        if (hoaDon.getTrangThai().equals(TrangThai.DA_GIAO.getDescription())){
            if (thanhToan.getSoTien().compareTo(hoaDon.getGia()) >= 0) {
                ThanhToan daThanhToan = null; // Khai báo biến bên ngoài các khối if

                if (thanhToan.getPhuongThuc().equals("Tiền mặt")) {
                    String maThanhToan = "TT" + UUID.randomUUID().toString().substring(0, 5);
                    thanhToan.setMa(maThanhToan);
                    thanhToan.setPhuongThuc("Tiền mặt");
                    thanhToan.setSoTien(thanhToan.getSoTien());
                    thanhToan.setNgayThanhToan(LocalDateTime.now());
                    thanhToan.setNhanVien(nhanVien.get());

                    daThanhToan = thanhToanRepository.save(thanhToan);

                } else if (thanhToan.getPhuongThuc().equals("Chuyển khoản")) {
                    String maThanhToan = "TT" + UUID.randomUUID().toString().substring(0, 5);
                    thanhToan.setMa(maThanhToan);
                    thanhToan.setPhuongThuc("Chuyển khoản");
                    String maGiaoDich = "GD" + UUID.randomUUID().toString().substring(0, 5);
                    thanhToan.setMaGiaoDich(maGiaoDich);
                    thanhToan.setSoTien(thanhToan.getSoTien());
                    thanhToan.setNgayThanhToan(LocalDateTime.now());
                    thanhToan.setNhanVien(nhanVien.get());
                    daThanhToan = thanhToanRepository.save(thanhToan);
                }
                hoaDon.setThanhToan(daThanhToan);
                themLichSuTrangThai(hoaDon, nhanVien1, TrangThai.DA_THANH_TOAN.getDescription(),"Đã thanh toán");//thêm lịch sử trạng thái là Đã Thanh Toán
                hoaDonRepository.save(hoaDon);

                return daThanhToan;
            } else {
                throw new AppException(404, "Số tiền phải lớn hơn hoặc bằng tiền hóa đơn");
            }
        } else {
            throw new AppException(404, "Hóa đơn chưa được giao !");
        }
    }

    public ThanhToan xacNhanThanhToan2(String maHoaDon, ThanhToan thanhToan) {
        HoaDon hoaDon = hoaDonRepository.findByMa(maHoaDon)
                .orElseThrow(() -> new AppException(404, "Hóa đơn không tồn tại với mã: " + maHoaDon));
        Map<String,Object> token = getCurrentTokenInfo();
        Long idNhanVien = ((Integer) token.get("id")).longValue();
        Optional<NguoiDung> nhanVien = nguoiDungRepository.findById(idNhanVien);
        NguoiDung nhanVien1 = nguoiDungRepository.getById(idNhanVien);
        if (hoaDon.getThanhToan() != null) {
            throw new AppException(404, "Hóa đơn đã thanh toán !");
        }

            if (thanhToan.getSoTien().compareTo(hoaDon.getGia()) >= 0) {
                ThanhToan daThanhToan = null; // Khai báo biến bên ngoài các khối if

                if (thanhToan.getPhuongThuc().equals("Tiền mặt")) {
                    String maThanhToan = "TT" + UUID.randomUUID().toString().substring(0, 5);
                    thanhToan.setMa(maThanhToan);
                    thanhToan.setPhuongThuc("Tiền mặt");
                    thanhToan.setSoTien(thanhToan.getSoTien());
                    thanhToan.setNgayThanhToan(LocalDateTime.now());
                    thanhToan.setNhanVien(nhanVien.get());
                    daThanhToan = thanhToanRepository.save(thanhToan);

                } else if (thanhToan.getPhuongThuc().equals("Chuyển khoản")) {
                    String maThanhToan = "TT" + UUID.randomUUID().toString().substring(0, 5);
                    thanhToan.setMa(maThanhToan);
                    thanhToan.setPhuongThuc("Chuyển khoản");
                    String maGiaoDich = "GD" + UUID.randomUUID().toString().substring(0, 5);
                    thanhToan.setMaGiaoDich(maGiaoDich);
                    thanhToan.setSoTien(thanhToan.getSoTien());
                    thanhToan.setNgayThanhToan(LocalDateTime.now());
                    thanhToan.setNhanVien(nhanVien.get());

                    daThanhToan = thanhToanRepository.save(thanhToan);
                }
                hoaDon.setHienThi(1);
                hoaDon.setThanhToan(daThanhToan);
                themLichSuTrangThai(hoaDon, null, TrangThai.DA_THANH_TOAN.getDescription(),"Đã thanh toán bằng hình thức chuyển tiền");//thêm lịch sử trạng thái là Đã Thanh Toán
                themLichSuTrangThai(hoaDon, null, TrangThai.DANG_CHO.getDescription(),"Hóa đơn đang chờ");
                hoaDonRepository.save(hoaDon);

                return daThanhToan;
            } else {
                throw new AppException(404, "Số tiền phải lớn hơn hoặc bằng tiền hóa đơn");
            }
    }
    public ThanhToan lichSuThanhToan(String maHoaDon) {
        ThanhToan thanhToan = thanhToanRepository.lichSuThanhToanHoaDon(maHoaDon);

        HoaDon hoaDon = hoaDonRepository.findByMa(maHoaDon)
                .orElseThrow(() -> new AppException(404, "Hóa đơn không tồn tại với mã: " + maHoaDon));

        if(hoaDon.getThanhToan() == null) {
            throw new AppException(404, "Hóa đơn chưa thanh toán !");
        }

        if(thanhToan.getId() == null) {
            throw new AppException(404, "Không có lịch sử thanh toán !");
        }

        return thanhToan;
    }

    public List<HoaDon> hoaDonNhanVien(String maNhanVien) {
        List<HoaDon> hoaDon = hoaDonRepository.findHoaDonByMaNhanVien(maNhanVien);

        NguoiDung nguoiDung = nguoiDungRepository.findNhanVienByMa(maNhanVien);

        if (nguoiDung == null) {
            throw new AppException(404, "không tồn tại nhân viên với mã "+maNhanVien+" !");
        }

        if (hoaDon.isEmpty()) {
            throw new AppException(404, "Nhân viên này chưa có hóa đơn !");
        }

        return hoaDon;
    }

    public HoaDon updatePhiShip(String maHoaDon, BigDecimal phiShip) {
        HoaDon hoaDon = hoaDonRepository.findByMa(maHoaDon)
                .orElseThrow(() -> new EntityNotFoundException("Không tìm thấy hóa đơn với mã: " + maHoaDon));

        hoaDon.setPhiShip(phiShip);
        HoaDonResponseDTO hoaDonResponseDTO = getThongTinHoaDon(hoaDon.getMa());
        hoaDon.setGia(hoaDonResponseDTO.getTongTien());
        return hoaDonRepository.save(hoaDon);
    }

    public Optional<HoaDon> getHoaDonById(Long id) {
        return hoaDonRepository.findById(id);
    }

    public NguoiDung getNguoiDungOnHoaDon(Integer idHD) {
        NguoiDung nguoiDung = hoaDonRepository.getNguoiDungOnHoaDon(idHD);

        if (nguoiDung == null) {
            throw new AppException(404, "không tồn tại nhân viên với mã "+idHD+" !");
        }

        return nguoiDung;
    }

    public HoaDonResponseDTO getThongTinHoaDon(String maHoaDon) {
        // Tìm hóa đơn theo mã
        HoaDon hoaDon = hoaDonRepository.findByMa(maHoaDon)
                .orElseThrow(() -> new AppException(404, "Hóa đơn không tìm thấy"));

        // Tính giá trị gốc từ các chi tiết hóa đơn
        BigDecimal gia = tinhGiaHoaDon(hoaDon.getId());

        // Lấy phí ship từ hóa đơn, nếu không có sẽ mặc định là 0
        BigDecimal phiShip = Optional.ofNullable(hoaDon.getPhiShip()).orElse(BigDecimal.ZERO);

        // Kiểm tra đủ điều kiện áp dụng khuyến mãi
        BigDecimal giamGia = BigDecimal.ZERO;
        if (hoaDon.getKhuyenMaiHoaDon() != null && isValidKhuyenMai(hoaDon.getKhuyenMaiHoaDon(), gia)) {
            giamGia = calculateDiscount(hoaDon.getKhuyenMaiHoaDon(), gia);

            // Giới hạn giá trị giảm giá không vượt quá tổng giá trị
            if (giamGia.compareTo(gia) > 0) {
                giamGia = gia;
            }
        }

        // Tính tổng tiền và đảm bảo không âm
        BigDecimal tongTien = gia.subtract(giamGia).add(phiShip);
        if (tongTien.compareTo(BigDecimal.ZERO) < 0) {
            tongTien = BigDecimal.ZERO;
        }

        // Làm tròn giá trị
        long giamGiaLamTron = giamGia.longValue();        // Làm tròn giảm giá về số nguyên
        long tongTienLamTron = tongTien.longValue();      // Làm tròn tổng tiền về số nguyên

        // Lấy tên khuyến mãi hoặc "Không có" nếu không có khuyến mãi
        String tenKhuyenMai = hoaDon.getKhuyenMaiHoaDon() != null ? hoaDon.getKhuyenMaiHoaDon().getTen() : "Không có";

        // Trả về DTO với giá trị đã được kiểm tra
        return new HoaDonResponseDTO(
                gia,
                hoaDon.getMa(),
                tenKhuyenMai,
                phiShip,
                BigDecimal.valueOf(giamGiaLamTron),
                BigDecimal.valueOf(tongTienLamTron)
        );
    }
    public HoaDonResponseDTO getThongTinHoaDon1(String maHoaDon) {
        // Tìm hóa đơn theo mã
        HoaDon hoaDon = hoaDonRepository.findByMa(maHoaDon)
                .orElseThrow(() -> new AppException(404, "Hóa đơn không tìm thấy"));

        // Tính giá trị gốc từ các chi tiết hóa đơn
        BigDecimal gia = tinhGiaHoaDon(hoaDon.getId());

        // Lấy phí ship từ hóa đơn, nếu không có sẽ mặc định là 0
        BigDecimal phiShip = Optional.ofNullable(hoaDon.getPhiShip()).orElse(BigDecimal.ZERO);

        // Kiểm tra đủ điều kiện áp dụng khuyến mãi
        BigDecimal giamGia = BigDecimal.ZERO;
        if (hoaDon.getKhuyenMaiHoaDon() != null && isValidKhuyenMai(hoaDon.getKhuyenMaiHoaDon(), gia)) {
            giamGia = calculateDiscount1(hoaDon.getKhuyenMaiHoaDon(), gia);

            // Giới hạn giá trị giảm giá không vượt quá tổng giá trị
            if (giamGia.compareTo(gia) > 0) {
                giamGia = gia;
            }
        }

        // Tính tổng tiền và đảm bảo không âm
        BigDecimal tongTien = gia.subtract(giamGia).add(phiShip);
        if (tongTien.compareTo(BigDecimal.ZERO) < 0) {
            tongTien = BigDecimal.ZERO;
        }

        // Làm tròn giá trị
        long giamGiaLamTron = giamGia.longValue();        // Làm tròn giảm giá về số nguyên
        long tongTienLamTron = tongTien.longValue();      // Làm tròn tổng tiền về số nguyên
        String tenKhuyenMai =  "Không có";
        // Lấy tên khuyến mãi hoặc "Không có" nếu không có khuyến mãi
        if (hoaDon.getKhuyenMaiHoaDon() != null) {
            if (hoaDon.getKhuyenMaiHoaDon().getLoaiKhuyenMai().equalsIgnoreCase("phan tram")) {
                // Chuyển đổi phanTramGiamGia từ Float sang BigDecimal để sử dụng stripTrailingZeros
                BigDecimal phanTramGiamGia = BigDecimal.valueOf(hoaDon.getKhuyenMaiHoaDon().getPhanTramGiamGia());
                tenKhuyenMai = hoaDon.getKhuyenMaiHoaDon().getTen() +
                        " - " + phanTramGiamGia.stripTrailingZeros().toPlainString() + "%" +
                        " - cho hóa đơn từ: " +
                        hoaDon.getKhuyenMaiHoaDon().getKhuyenMaiTuGia().stripTrailingZeros().toPlainString()+ " đ";
            } else {
                tenKhuyenMai = hoaDon.getKhuyenMaiHoaDon().getTen() +
                        " - " + hoaDon.getKhuyenMaiHoaDon().getSoTienGiam().stripTrailingZeros().toPlainString()+ " đ" +
                        " - cho hóa đơn từ: " +
                        hoaDon.getKhuyenMaiHoaDon().getKhuyenMaiTuGia().stripTrailingZeros().toPlainString()+ " đ";
            }
        }
        // Trả về DTO với giá trị đã được kiểm tra
        return new HoaDonResponseDTO(
                gia,
                hoaDon.getMa(),
                tenKhuyenMai,
                phiShip,
                BigDecimal.valueOf(giamGiaLamTron),
                BigDecimal.valueOf(tongTienLamTron)
        );
    }
    /**
     * Kiểm tra điều kiện áp dụng khuyến mãi.
     */
    private boolean isValidKhuyenMai(KhuyenMaiHoaDon khuyenMai, BigDecimal giaHoaDon) {
        // Kiểm tra giá trị tối thiểu để áp dụng khuyến mãi
        if (khuyenMai.getKhuyenMaiTuGia() != null && giaHoaDon.compareTo(khuyenMai.getKhuyenMaiTuGia()) < 0) {
            return false; // Không đạt giá trị tối thiểu
        }
        return true; // Đủ điều kiện
    }


    // Phương thức tính giảm giá dựa vào loại khuyến mãi
    public BigDecimal calculateDiscount(KhuyenMaiHoaDon khuyenMai, BigDecimal gia) {
        if (khuyenMai == null || gia == null) {
            return BigDecimal.ZERO;
        }

        String loaiKhuyenMai = khuyenMai.getLoaiKhuyenMai();

        // Tính giảm giá theo phần trăm
        if ("phan tram".equalsIgnoreCase(loaiKhuyenMai)) {
            return gia.multiply(BigDecimal.valueOf(khuyenMai.getPhanTramGiamGia())).divide(BigDecimal.valueOf(100));
        }
        // Tính giảm giá theo số tiền cố định
        else if ("so tien".equalsIgnoreCase(loaiKhuyenMai)) {
            return Optional.ofNullable(khuyenMai.getSoTienGiam()).orElse(BigDecimal.ZERO);
        }

        return BigDecimal.ZERO;
    }

    public BigDecimal calculateDiscount1(KhuyenMaiHoaDon khuyenMai, BigDecimal gia) {
        if (khuyenMai == null || gia == null) {
            return BigDecimal.ZERO;
        }

        String loaiKhuyenMai = khuyenMai.getLoaiKhuyenMai();

        // Tính giảm giá theo phần trăm
        if ("phan tram".equalsIgnoreCase(loaiKhuyenMai)) {
            return gia.multiply(BigDecimal.valueOf(khuyenMai.getPhanTramGiamGia())).divide(BigDecimal.valueOf(100));
        }
        // Tính giảm giá theo số tiền cố định
        else if ("so tien".equalsIgnoreCase(loaiKhuyenMai)) {
            return Optional.ofNullable(khuyenMai.getSoTienGiam()).orElse(BigDecimal.ZERO);
        }

        return BigDecimal.ZERO;
    }
    public List<QuanLyHoaDonDTO> getAllHoaDonByNguoiDungId() {
        Map<String,Object> token = getCurrentTokenInfo();
        Long idNguoiDung = ((Integer) token.get("id")).longValue();
        List<HoaDon> hoaDons = hoaDonRepository.findByNguoiDungId(idNguoiDung);
        List<QuanLyHoaDonDTO> hoaDonDTOs = new ArrayList<>();

        for (HoaDon hoaDon : hoaDons) {
            // Chuyển đổi trạng thái từ DB sang mô tả từ enum
            String trangThaiDescription;
            try {
                TrangThai trangThai = TrangThai.fromDescription(hoaDon.getTrangThai());
                trangThaiDescription = trangThai.getMoTa();
            } catch (IllegalArgumentException e) {
                trangThaiDescription = "Trạng thái không xác định";
            }

            // Tạo DTO cho hóa đơn
            QuanLyHoaDonDTO dto = new QuanLyHoaDonDTO(
                    hoaDon.getId(),
                    hoaDon.getMa(),
                    hoaDon.getTenNguoiNhan(),
                    hoaDon.getNgayTao(),
                    hoaDon.getGia(),
                    trangThaiDescription
            );

            hoaDonDTOs.add(dto);
        }

        return hoaDonDTOs;
    }

    public List<HoaDonChoGiaoHangDTO> getHoaDonChoGiaoHang() {
        Map<String,Object> token = getCurrentTokenInfo();
        Long idNguoiDung = ((Integer) token.get("id")).longValue();
        String trangThai = TrangThai.CHO_GIAO_HANG.getDescription();
        List<HoaDon> hoaDons = hoaDonRepository.findByNguoiDungIdAndTrangThai(idNguoiDung, trangThai);

        return hoaDons.stream()
                .map(hoaDon -> new HoaDonChoGiaoHangDTO(
                        hoaDon.getMa(),
                        hoaDon.getNgayTao(),
                        hoaDon.getPhiShip(),
                        hoaDon.getGia(),
                        hoaDon.getTrangThai()
                ))
                .collect(Collectors.toList());
    }

    public List<HoaDonChoGiaoHangDTO> getAllHoaDonKhachHang() {
        Map<String, Object> token = getCurrentTokenInfo();
        Long idNguoiDung = ((Integer) token.get("id")).longValue();
        List<HoaDon> hoaDons = hoaDonRepository.findByNguoiDungId(idNguoiDung);

        List<HoaDonChoGiaoHangDTO> danhSachDTO = hoaDons.stream()
                .map(hoaDon -> new HoaDonChoGiaoHangDTO(
                        hoaDon.getMa(),
                        hoaDon.getNgayTao(),
                        hoaDon.getPhiShip(),
                        hoaDon.getGia(),
                        hoaDon.getTrangThai()
                ))
                .collect(Collectors.toList());

        // Đảo ngược danh sách DTO
        Collections.reverse(danhSachDTO);

        return danhSachDTO;
    }
    public BigDecimal tinhGiaHoaDon(Long hoaDonId) {
        BigDecimal tongGia = chiTietHoaDonRepository.findTongGiaByHoaDonId(hoaDonId);
        return tongGia != null ? tongGia : BigDecimal.ZERO;
    }
    @Transactional(rollbackFor = {AppException.class, Exception.class})
    public HoaDonResponseDTO capNhatHoaDon(HoaDonChiTietRequest request) {
        try {
            HoaDon hoaDon = request.getHoaDon();
            HoaDon updatedHoaDon;
            Map<String, Object> token = getCurrentTokenInfo();
            Long idNguoiDung = token != null && token.containsKey("id") ? ((Integer) token.get("id")).longValue() : null;
            NguoiDung khachHang = null;
            if (idNguoiDung != null) {
                khachHang = nguoiDungRepository.findById(idNguoiDung)
                        .orElseThrow(() -> new AppException(404, "Người dùng không tồn tại"));
            }

            if (hoaDon.getId() == null) {
                // Tạo hóa đơn mới
                hoaDon.setNguoiDung(khachHang);
                hoaDon.setMa(taoMaHoaDon());
                hoaDon.setNgayTao(LocalDateTime.now());
                hoaDon.setTrangThai(TrangThai.DANG_CHO.getDescription());
                hoaDon.setPhiShip(Optional.ofNullable(request.getHoaDon().getPhiShip()).orElse(BigDecimal.ZERO));
                if (hoaDon.getKhuyenMaiHoaDon() != null &&
                        (hoaDon.getKhuyenMaiHoaDon().getId() != 0 && hoaDon.getKhuyenMaiHoaDon().getId() != null)) {
                    // Lấy thông tin mã khuyến mãi
                    KhuyenMaiHoaDon khuyenMaiHoaDon = khuyenMaiHoaDonRepository.findById(hoaDon.getKhuyenMaiHoaDon().getId())
                            .orElseThrow(() -> new AppException(404, "Khuyến mãi không tồn tại"));

                    // Kiểm tra số lượng khả dụng
                    if (khuyenMaiHoaDon.getSoLuong() <= 0) {
                        throw new AppException(400, "Khuyến mãi đã hết số lượng khả dụng");
                    }

                    // Trừ số lượng khuyến mãi
                    khuyenMaiHoaDon.setSoLuong(khuyenMaiHoaDon.getSoLuong() - 1);
                    khuyenMaiHoaDonRepository.save(khuyenMaiHoaDon);

                    // Gán lại khuyến mãi cho hóa đơn
                    hoaDon.setKhuyenMaiHoaDon(khuyenMaiHoaDon);
                } else {
                    // Nếu không có mã khuyến mãi hoặc không hợp lệ, xóa khuyến mãi khỏi hóa đơn
                    hoaDon.setKhuyenMaiHoaDon(null);
                }
                updatedHoaDon = hoaDonRepository.save(hoaDon);
                themLichSuTrangThai(updatedHoaDon, null, TrangThai.DANG_CHO.getDescription(), "Hóa đơn mới");
            } else {
                // Cập nhật hóa đơn
                updatedHoaDon = hoaDonRepository.findById(hoaDon.getId())
                        .orElseThrow(() -> new AppException(404, "Hóa đơn không tồn tại"));

                String trangThaiTruoc = updatedHoaDon.getTrangThai();
                if (hoaDon.getTrangThai() != null) {
                    updatedHoaDon.setTrangThai(hoaDon.getTrangThai());
                }
                if (request.getHoaDon().getPhiShip() != null) {
                    updatedHoaDon.setPhiShip(request.getHoaDon().getPhiShip());
                }
                themLichSuTrangThai(updatedHoaDon, null, trangThaiTruoc, "Cập nhật trạng thái");
            }

            // Xử lý chi tiết hóa đơn
            for (ChiTietHoaDon chiTiet : request.getChiTietHoaDon()) {
                try {
                    // Lấy chi tiết sản phẩm từ mã
                    ChiTietSanPham chiTietSanPham = chiTietSanPhamRepository.findByMa(chiTiet.getChiTietSanPham().getMa())
                            .orElseThrow(() -> new AppException(404, "Sản phẩm không tồn tại"));

                    // Kiểm tra và trừ số lượng trong kho
                    int soLuongMua = chiTiet.getSoLuong();
                    int soLuongTon = chiTietSanPham.getSoLuong();
                    // Cập nhật số lượng tồn kho
                    chiTietSanPham.setSoLuong(soLuongTon - soLuongMua);
                    chiTietSanPhamRepository.save(chiTietSanPham);

                    // Lưu chi tiết hóa đơn
                    chiTiet.setChiTietSanPham(chiTietSanPham);
                    chiTiet.setHoaDon(updatedHoaDon);
                    chiTietHoaDonRepository.save(chiTiet);

                } catch (Exception e) {
                    System.out.println("Lỗi khi xử lý chi tiết hóa đơn: " + e.getMessage());
                    e.printStackTrace();
                    throw e;
                }
            }
            // Tính toán giá trị hóa đơn
            updatedHoaDon.setHienThi(1);
            BigDecimal gia = tinhGiaHoaDon(updatedHoaDon.getId());
            BigDecimal phiShip = Optional.ofNullable(updatedHoaDon.getPhiShip()).orElse(BigDecimal.ZERO);
            BigDecimal giamGia = calculateDiscount(updatedHoaDon.getKhuyenMaiHoaDon(), gia);
            BigDecimal tongTien = gia.subtract(giamGia).add(phiShip);

            long giamGiaLamTron = giamGia.longValue();
            long tongTienLamTron = tongTien.longValue();
            updatedHoaDon.setHienThi(1);
            updatedHoaDon.setGia(BigDecimal.valueOf(tongTienLamTron));
            updatedHoaDon = hoaDonRepository.save(updatedHoaDon);

            String tenKhuyenMai = updatedHoaDon.getKhuyenMaiHoaDon() != null
                    ? updatedHoaDon.getKhuyenMaiHoaDon().getTen()
                    : "Không có";

            return new HoaDonResponseDTO(gia, hoaDon.getMa(), tenKhuyenMai, phiShip,
                    BigDecimal.valueOf(giamGiaLamTron), BigDecimal.valueOf(tongTienLamTron));
        } catch (AppException e) {
            System.out.println("AppException: " + e.getMessage());
            if (e.getCause() != null) {
                System.out.println("Nguyên nhân gốc: " + e.getCause().getMessage());
            }
            e.printStackTrace();
            throw e;
        } catch (Exception e) {
            System.out.println("Exception xảy ra: " + e.getMessage());
            if (e.getCause() != null) {
                System.out.println("Nguyên nhân gốc: " + e.getCause().getMessage());
            }
            e.printStackTrace();
            throw new AppException(500, "Lỗi hệ thống khi cập nhật hóa đơn");
        }
    }
    @Transactional
    public HoaDonResponseDTO capNhatHoaDonKoCoLichSu(HoaDonChiTietRequest request) {
        try {
            // Lấy thông tin hóa đơn từ request
            HoaDon hoaDon = request.getHoaDon();
            HoaDon updatedHoaDon;
            Map<String, Object> token = getCurrentTokenInfo();
            Long idNguoiDung = token != null && token.containsKey("id") ? ((Integer) token.get("id")).longValue() : null;
            NguoiDung khachHang = null;
            if (idNguoiDung != null) {
                khachHang = nguoiDungRepository.findById(idNguoiDung)
                        .orElseThrow(() -> new AppException(404, "Người dùng không tồn tại"));
            }
            // Kiểm tra nếu là hóa đơn mới, tạo mã hóa đơn và gán ngày tạo
            if (hoaDon.getId() == null) {
                hoaDon.setNguoiDung(khachHang);
                hoaDon.setMa(taoMaHoaDon()); // Tạo mã hóa đơn tự động
                hoaDon.setNgayTao(LocalDateTime.now()); // Gán thời gian hiện tại
                if (hoaDon.getKhuyenMaiHoaDon() != null &&
                        (hoaDon.getKhuyenMaiHoaDon().getId() != 0 && hoaDon.getKhuyenMaiHoaDon().getId() != null)) {
                    // Lấy thông tin mã khuyến mãi
                    KhuyenMaiHoaDon khuyenMaiHoaDon = khuyenMaiHoaDonRepository.findById(hoaDon.getKhuyenMaiHoaDon().getId())
                            .orElseThrow(() -> new AppException(404, "Khuyến mãi không tồn tại"));

                    // Kiểm tra số lượng khả dụng
                    if (khuyenMaiHoaDon.getSoLuong() <= 0) {
                        throw new AppException(400, "Khuyến mãi đã hết số lượng khả dụng");
                    }

                    // Trừ số lượng khuyến mãi
                    khuyenMaiHoaDon.setSoLuong(khuyenMaiHoaDon.getSoLuong() - 1);
                    khuyenMaiHoaDonRepository.save(khuyenMaiHoaDon);

                    // Gán lại khuyến mãi cho hóa đơn
                    hoaDon.setKhuyenMaiHoaDon(khuyenMaiHoaDon);
                } else {
                    // Nếu không có mã khuyến mãi hoặc không hợp lệ, xóa khuyến mãi khỏi hóa đơn
                    hoaDon.setKhuyenMaiHoaDon(null);
                }
                hoaDon.setTrangThai(TrangThai.DANG_CHO.getDescription());
                hoaDon.setPhiShip(Optional.ofNullable(request.getHoaDon().getPhiShip()).orElse(BigDecimal.ZERO));
                updatedHoaDon = hoaDonRepository.save(hoaDon);
            } else {
                updatedHoaDon = hoaDonRepository.findById(hoaDon.getId())
                        .orElseThrow(() -> new AppException(404, "Hóa đơn không tồn tại"));
                String trangThaiTruoc = updatedHoaDon.getTrangThai();
                if (hoaDon.getTrangThai() != null) {
                    updatedHoaDon.setTrangThai(hoaDon.getTrangThai());
                }

                // Cập nhật phí ship nếu có
                if (request.getHoaDon().getPhiShip() != null) {
                    updatedHoaDon.setPhiShip(request.getHoaDon().getPhiShip());
                }

            }

            // Kiểm tra nếu có mã khuyến mãi trong request và gán vào hóa đơn
            if (hoaDon.getKhuyenMaiHoaDon() != null) {
                Long idKhuyenMaiHoaDon = hoaDon.getKhuyenMaiHoaDon().getId();
                if (idKhuyenMaiHoaDon != null && idKhuyenMaiHoaDon != 0) {
                    KhuyenMaiHoaDon khuyenMai = khuyenMaiHoaDonRepository.findById(idKhuyenMaiHoaDon)
                            .orElseThrow(() -> new AppException(404, "Khuyến mãi không tồn tại"));
                    updatedHoaDon.setKhuyenMaiHoaDon(khuyenMai); // Gán mã khuyến mãi vào hóa đơn
                } else {
                    updatedHoaDon.setKhuyenMaiHoaDon(null); // Nếu id = 0 hoặc null thì gán khuyến mãi là null
                }
            }

            // Lưu các chi tiết hóa đơn
            for (ChiTietHoaDon chiTiet : request.getChiTietHoaDon()) {
                // Tìm sản phẩm theo mã và gán vào chi tiết hóa đơn
                ChiTietSanPham chiTietSanPham = chiTietSanPhamRepository.findByMa(chiTiet.getChiTietSanPham().getMa())
                        .orElseThrow(() -> new AppException(404, "Sản phẩm không tồn tại"));

                chiTiet.setChiTietSanPham(chiTietSanPham);
                chiTiet.setHoaDon(updatedHoaDon);
                chiTietHoaDonRepository.save(chiTiet);
            }

            // Tính toán tổng giá trị của hóa đơn
            BigDecimal gia = tinhGiaHoaDon(updatedHoaDon.getId());
            BigDecimal phiShip = Optional.ofNullable(updatedHoaDon.getPhiShip()).orElse(BigDecimal.ZERO);
            BigDecimal giamGia = calculateDiscount(updatedHoaDon.getKhuyenMaiHoaDon(), gia);
            BigDecimal tongTien = gia.subtract(giamGia).add(phiShip);
            long giamGiaLamTron = giamGia.longValue();
            long tongTienLamTron = tongTien.longValue();
            updatedHoaDon.setGia(BigDecimal.valueOf(tongTienLamTron));

            // Cập nhật thông tin mã hóa đơn và lưu lại
            updatedHoaDon = hoaDonRepository.save(updatedHoaDon);
            String tenKhuyenMai = updatedHoaDon.getKhuyenMaiHoaDon() != null ? updatedHoaDon.getKhuyenMaiHoaDon().getTen() : "Không có";

            // Trả về DTO với thông tin hóa đơn đã được tính toán
            return new HoaDonResponseDTO(gia,hoaDon.getMa(), tenKhuyenMai, phiShip, BigDecimal.valueOf(giamGiaLamTron), BigDecimal.valueOf(tongTienLamTron));

        } catch (AppException e) {
            System.out.println("AppException occurred: " + e.getMessage()); // In thông báo lỗi ra console
            throw e; // Ném lại exception để rollback
        } catch (Exception e) {
            System.out.println("Exception occurred: " + e.getMessage()); // In thông báo lỗi ra console
            e.printStackTrace(); // In stack trace để biết chi tiết
            throw new AppException(500, "Lỗi hệ thống khi cập nhật hóa đơn");
        }
    }
    // Hàm thêm lịch sử trạng thái
    public void themLichSuTrangThai(HoaDon hoaDon, NguoiDung nguoiDung, String trangThai, String ghiChu) {
        LichSuTrangThai lichSu = new LichSuTrangThai();
        lichSu.setMa(taoMaLichSu());
        lichSu.setHoaDon(hoaDon);
        lichSu.setNguoiDung(nguoiDung);
        lichSu.setTrangThaiDaLuu(trangThai); // Set trạng thái từ tham số
        lichSu.setNgayChinhSua(LocalDateTime.now());
        lichSu.setGhiChu(ghiChu != null && !ghiChu.trim().isEmpty() ? ghiChu : "Cập nhật tự động");
        lichSuTrangThaiRepository.save(lichSu);
    }

    public String taoMaHoaDon() {
        String prefix = "HD";
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));
        return prefix + timestamp; // Ví dụ: HD20241115123045
    }
    public String taoMaLichSu() {
        String prefix = "lS";
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));
        return prefix + timestamp; // Ví dụ: HD20241115123045
    }
    public Optional<HoaDon> getHoaDonByMa(String maHoaDon) {
        return hoaDonRepository.findByMa(maHoaDon);
    }
    public DiaChiDauTienDTO getDiaChiDauTien() {
        Map<String, Object> token = getCurrentTokenInfo();
        Long idNguoiDung = ((Integer) token.get("id")).longValue();
        List<DiaChi> listDiaChi = diaChiRepository.findByIdNguoiDung(idNguoiDung);

        if (listDiaChi.isEmpty()) {
            // Trả về một đối tượng rỗng hoặc null nếu danh sách địa chỉ trống
            return new DiaChiDauTienDTO(null, "", "", "", "", "", "", "", null);
        }

        DiaChi diaChi = listDiaChi.get(0);

        return new DiaChiDauTienDTO(
                diaChi.getId(),
                diaChi.getMa(),
                diaChi.getTenNguoiNhan(),
                diaChi.getTinhThanhPho(),
                diaChi.getQuanHuyen(),
                diaChi.getXaPhuongThiTran(),
                diaChi.getDiaChiCuThe(),
                diaChi.getDienThoai(),
                diaChi.getNguoiDung()
        );
    }


    public List<DiaChiDauTienDTO> listDiaChiToken() {
        Map<String, Object> token = getCurrentTokenInfo();
        Long idNguoiDung = ((Integer) token.get("id")).longValue();

        // Lấy danh sách địa chỉ từ repository
        List<DiaChi> listDiaChi = diaChiRepository.findByIdNguoiDung(idNguoiDung);

        // Kiểm tra nếu danh sách trống thì trả về danh sách rỗng
        if (listDiaChi.isEmpty()) {
            return Collections.emptyList();
        }

        // Chuyển đổi danh sách DiaChi sang danh sách DiaChiDauTienDTO
        return listDiaChi.stream()
                .map(diaChi -> new DiaChiDauTienDTO(
                        diaChi.getId(),
                        diaChi.getMa(),
                        diaChi.getTenNguoiNhan(),
                        diaChi.getTinhThanhPho(),
                        diaChi.getQuanHuyen(),
                        diaChi.getXaPhuongThiTran(),
                        diaChi.getDiaChiCuThe(),
                        diaChi.getDienThoai(),
                        diaChi.getNguoiDung()))
                .collect(Collectors.toList());
    }
    private boolean isHoaDonTaiQuay(HoaDon hoaDon) {
        if (TrangThai.DA_XAC_NHAN.getDescription().equals(hoaDon.getTrangThai())) {
            return (hoaDon.getTenNguoiNhan() == null || hoaDon.getTenNguoiNhan().isEmpty())
                    || (hoaDon.getDienThoai() == null || hoaDon.getDienThoai().isEmpty())
                    || (hoaDon.getTinhThanhPho() == null || hoaDon.getTinhThanhPho().isEmpty())
                    || (hoaDon.getQuanHuyen() == null || hoaDon.getQuanHuyen().isEmpty())
                    || (hoaDon.getXaPhuongThiTran() == null || hoaDon.getXaPhuongThiTran().isEmpty())
                    || (hoaDon.getDiaChiCuThe() == null || hoaDon.getDiaChiCuThe().isEmpty());
        }
        return false;
    }

    public void capNhatTrangThaiHoaDon(String maHoaDon, TrangThai trangThaiMoi) {
        // Tìm hóa đơn theo mã
        HoaDon hoaDon = hoaDonRepository.findByMa(maHoaDon)
                .orElseThrow(() -> new NoSuchElementException("Không tìm thấy hóa đơn với mã: " + maHoaDon));

        // Kiểm tra danh sách chi tiết hóa đơn
        List<ChiTietHoaDon> chiTietHoaDons = chiTietHoaDonRepository.findByHoaDonId(hoaDon.getId());
        if (!chiTietHoaDons.isEmpty()) {
            for (ChiTietHoaDon cthd : chiTietHoaDons) {
                ChiTietSanPham ctsp = cthd.getChiTietSanPham();
                if (ctsp != null) {
                    // Cộng lại số lượng vào tồn kho
                    ctsp.setSoLuong(ctsp.getSoLuong() + cthd.getSoLuong());
                    chiTietSanPhamRepository.save(ctsp);
                }
            }
        }

        hoaDon.setTrangThai(trangThaiMoi.getDescription());
        themLichSuTrangThai(hoaDon, null, trangThaiMoi.getDescription(), "Đã hủy hóa đơn");
        hoaDonRepository.save(hoaDon);
    }

    public String getEmailByHoaDonId(Long id) {
        HoaDon hoaDon = hoaDonRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Không tìm thấy hóa đơn với Id: " + id));
        return hoaDon.getEmail();
    }
    public void addEmailToHoaDon(String email, String maHoaDon) {
        // Kiểm tra email hợp lệ
        if (email == null || !email.matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}$")) {
            throw new IllegalArgumentException("Email không hợp lệ.");
        }

        // Tìm hóa đơn theo mã
        Optional<HoaDon> hoaDonOptional = hoaDonRepository.findByMa(maHoaDon);
        if (!hoaDonOptional.isPresent()) {
            throw new IllegalArgumentException("Không tìm thấy hóa đơn với mã: " + maHoaDon);
        }

        // Cập nhật email cho hóa đơn
        HoaDon hoaDon = hoaDonOptional.get();
        hoaDon.setEmail(email);
        hoaDonRepository.save(hoaDon); // Lưu lại thay đổi
    }
}
