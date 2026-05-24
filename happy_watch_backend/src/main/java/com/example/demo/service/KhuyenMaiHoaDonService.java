package com.example.demo.service;

import com.example.demo.appException.AppException;
import com.example.demo.dto.KhuyenMaiHoaDonDTO;
import com.example.demo.dto.KhuyenMaiHoaDonDTO1;
import com.example.demo.dto.KhuyenMaiHoaDonDTO2;
import com.example.demo.dto.KhuyenMaiResponse;
import com.example.demo.model.*;
import com.example.demo.repository.HoaDonRepository;
import com.example.demo.repository.KhuyenMaiHoaDonRepository;
import com.example.demo.repository.KhuyenMaiNguoiDungRepository;
import com.example.demo.repository.NguoiDungRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.*;
import java.util.stream.Collectors;

import static com.example.demo.jwt.JwtTokenProvider.getCurrentTokenInfo;

@Service
public class KhuyenMaiHoaDonService {
    @Autowired
    private KhuyenMaiHoaDonRepository khuyenMaiHoaDonRepository;
    @Autowired
    private KhuyenMaiNguoiDungRepository khuyenMaiNguoiDungRepository;
    @Autowired
    private NguoiDungRepository nguoiDungRepository;
    public KhuyenMaiHoaDon addKhuyenMai(KhuyenMaiHoaDon khuyenMai) {
        return khuyenMaiHoaDonRepository.save(khuyenMai);
    }

//    public KhuyenMaiHoaDon khuyenMaiTotNhat(BigDecimal tongTienHoaDon) {
//        // Lấy danh sách khuyến mãi từ repository
//        List<KhuyenMaiHoaDon> khuyenMaiList = khuyenMaiHoaDonRepository.findAll();
//
//        // Tìm mã khuyến mãi tốt nhất
//        KhuyenMaiHoaDon khuyenMaiTotNhat = null;
//        BigDecimal giaGiamTotNhat = BigDecimal.ZERO;
//        // Duyệt qua danh sách khuyến mãi
//        for (KhuyenMaiHoaDon km : khuyenMaiList) {
//            // Kiểm tra nếu khuyenMaiTuGia không null và tổng tiền đủ điều kiện
//            if (km.getKhuyenMaiTuGia() == null || tongTienHoaDon.compareTo(km.getKhuyenMaiTuGia()) >= 0) {
//                BigDecimal giaGiam = BigDecimal.ZERO;
//
//                // Tính toán số tiền giảm dựa trên phần trăm hoặc số tiền
//                if (km.getPhanTramGiamGia() != null) {
//                    giaGiam = tongTienHoaDon.multiply(BigDecimal.valueOf(km.getPhanTramGiamGia() / 100));
//                } else if (km.getSoTienGiam() != null) {
//                    giaGiam = km.getSoTienGiam();
//                }
//
//                // Cập nhật mã khuyến mãi tốt nhất nếu tìm thấy mức giảm tốt hơn
//                if (giaGiam.compareTo(giaGiamTotNhat) > 0) {
//                    giaGiamTotNhat = giaGiam;
//                    khuyenMaiTotNhat = km;
//                }
//            }
//        }
//        return khuyenMaiTotNhat;
//    }
public KhuyenMaiHoaDon khuyenMaiTotNhat(BigDecimal tongTienHoaDon, Long userId) {
    // Lấy danh sách khuyến mãi toàn bộ
    List<KhuyenMaiHoaDon> khuyenMaiToanBo = khuyenMaiHoaDonRepository.findByLoaiApDung("TOAN_BO");

    // Lấy danh sách khuyến mãi cá nhân cho người dùng
    List<KhuyenMaiNguoiDung> khuyenMaiNguoiDungList = khuyenMaiNguoiDungRepository.findByNguoiDungId(userId);

    // Biến lưu khuyến mãi tốt nhất và giá trị giảm tốt nhất
    KhuyenMaiHoaDon khuyenMaiTotNhat = null;
    BigDecimal giaGiamTotNhat = BigDecimal.ZERO;

    // Gộp danh sách khuyến mãi toàn bộ và cá nhân
    List<KhuyenMaiHoaDon> khuyenMaiList = new ArrayList<>(khuyenMaiToanBo);
    khuyenMaiList.addAll(khuyenMaiNguoiDungList.stream()
            .map(KhuyenMaiNguoiDung::getKhuyenMaiHoaDon)
            .collect(Collectors.toList()));

    // Duyệt qua danh sách khuyến mãi để tìm khuyến mãi tốt nhất
    for (KhuyenMaiHoaDon km : khuyenMaiList) {
        // Kiểm tra điều kiện áp dụng
        if (km.getKhuyenMaiTuGia() == null || tongTienHoaDon.compareTo(km.getKhuyenMaiTuGia()) >= 0) {
            BigDecimal giaGiam = BigDecimal.ZERO;

            // Tính số tiền giảm dựa trên phần trăm hoặc số tiền giảm cố định
            if (km.getPhanTramGiamGia() != null) {
                giaGiam = tongTienHoaDon.multiply(BigDecimal.valueOf(km.getPhanTramGiamGia() / 100));
            } else if (km.getSoTienGiam() != null) {
                giaGiam = km.getSoTienGiam();
            }

            // So sánh với giá trị giảm tốt nhất
            if (giaGiam.compareTo(giaGiamTotNhat) > 0) {
                giaGiamTotNhat = giaGiam;
                khuyenMaiTotNhat = km;
            }
        }
    }

    return khuyenMaiTotNhat;
}
    public KhuyenMaiHoaDon addKhuyenMaiHoaDon(KhuyenMaiHoaDonDTO1 dto) {
        boolean isDuplicateCode = khuyenMaiHoaDonRepository.existsByMa(dto.getMa());
        if (isDuplicateCode) {
            throw new IllegalArgumentException("Mã khuyến mãi '" + dto.getMa() + "' đã tồn tại.");
        }
        if (dto.getNgayBatDau().isAfter(dto.getNgayKetThuc())) {
            throw new IllegalArgumentException("Ngày bắt đầu không được sau ngày kết thúc.");
        }
        if (dto.getLoaiKhuyenMai().equalsIgnoreCase("phan tram")) {
            if (dto.getPhanTramGiamGia() <= 0 || dto.getPhanTramGiamGia() >= 100) {
                throw new IllegalArgumentException("Phần trăm giảm giá phải lớn hơn 0 và nhỏ hơn 100.");
            }
        } else if (dto.getLoaiKhuyenMai().equalsIgnoreCase("so tien")) {
            if (dto.getSoTienGiam().compareTo(BigDecimal.ZERO) <= 0) {
                throw new IllegalArgumentException("Số tiền giảm giá phải lớn hơn 0.");
            }
            // Kiểm tra nếu số tiền giảm lớn hơn điều kiện áp dụng
            if (dto.getKhuyenMaiTuGia() != null && dto.getSoTienGiam().compareTo(dto.getKhuyenMaiTuGia()) > 0) {
                throw new IllegalArgumentException("Số tiền giảm không được lớn hơn điều kiện áp dụng.");
            }
        } else {
            throw new IllegalArgumentException("Loại khuyến mãi không hợp lệ.");
        }
        // Tạo thực thể khuyến mãi
        KhuyenMaiHoaDon khuyenMaiHoaDon = new KhuyenMaiHoaDon();
        khuyenMaiHoaDon.setMa(dto.getMa());
        khuyenMaiHoaDon.setTen(dto.getTen());
        khuyenMaiHoaDon.setLoaiKhuyenMai(dto.getLoaiKhuyenMai());
        if (dto.getLoaiKhuyenMai().equalsIgnoreCase("phan tram")) {
            khuyenMaiHoaDon.setPhanTramGiamGia(dto.getPhanTramGiamGia());
        } else if (dto.getLoaiKhuyenMai().equalsIgnoreCase("so tien")) {
            khuyenMaiHoaDon.setSoTienGiam(dto.getSoTienGiam());
        }
        khuyenMaiHoaDon.setNgayBatDau(dto.getNgayBatDau());
        khuyenMaiHoaDon.setNgayKetThuc(dto.getNgayKetThuc());
        khuyenMaiHoaDon.setSoLuong(dto.getSoLuong());
        khuyenMaiHoaDon.setDieuKien(dto.getDieuKien());
        khuyenMaiHoaDon.setKhuyenMaiTuGia(dto.getKhuyenMaiTuGia());
        khuyenMaiHoaDon.setLoaiApDung(dto.getLoaiApDung());

        // Kiểm tra trạng thái dựa trên ngày bắt đầu và ngày kết thúc
        LocalDateTime now = LocalDateTime.now(ZoneId.of("Asia/Ho_Chi_Minh"));;
        if (dto.getNgayBatDau() != null && dto.getNgayKetThuc() != null) {
            if (now.isBefore(dto.getNgayBatDau())) {
                khuyenMaiHoaDon.setTrangThai("Chưa bắt đầu"); // Trạng thái trước ngày bắt đầu
            } else if (now.isAfter(dto.getNgayKetThuc())) {
                khuyenMaiHoaDon.setTrangThai("Đã kết thúc"); // Trạng thái sau ngày kết thúc
            } else {
                khuyenMaiHoaDon.setTrangThai("Đang diễn ra"); // Trạng thái trong khoảng thời gian
            }
        } else {
            khuyenMaiHoaDon.setTrangThai("Không xác định"); // Nếu thiếu ngày bắt đầu hoặc kết thúc
        }

        // Lưu khuyến mãi vào cơ sở dữ liệu
        KhuyenMaiHoaDon saved = khuyenMaiHoaDonRepository.save(khuyenMaiHoaDon);

        // Xử lý áp dụng khuyến mãi
        if ("CA_NHAN".equalsIgnoreCase(dto.getLoaiApDung())) {
            List<Long> userIds = dto.getUserIds();
            if (userIds != null && !userIds.isEmpty()) {
                userIds.forEach(userId -> {
                    Optional<NguoiDung> nguoiDung = nguoiDungRepository.findById(userId);
                    if (nguoiDung.isPresent()) {
                        KhuyenMaiNguoiDung khuyenMaiNguoiDung = new KhuyenMaiNguoiDung();
                        khuyenMaiNguoiDung.setKhuyenMaiHoaDon(saved);
                        khuyenMaiNguoiDung.setNguoiDung(nguoiDung.get());
                        khuyenMaiNguoiDungRepository.save(khuyenMaiNguoiDung);
                    } else {
                        System.out.println("Người dùng với ID " + userId + " không tồn tại.");
                    }
                });
            } else {
                throw new IllegalArgumentException("Danh sách userIds rỗng hoặc không được truyền cho loại áp dụng 'CA_NHAN'.");
            }
        } else if (!"TOAN_BO".equalsIgnoreCase(dto.getLoaiApDung())) {
            throw new IllegalArgumentException("Loại áp dụng không hợp lệ: " + dto.getLoaiApDung());
        }

        return saved;
    }
    @Transactional
    public KhuyenMaiHoaDon updateKhuyenMaiHoaDon(KhuyenMaiHoaDonDTO1 dto, List<Long> userIds) {

        KhuyenMaiHoaDon khuyenMaiHoaDon = khuyenMaiHoaDonRepository.findById(dto.getId()).orElse(null);
        if (khuyenMaiHoaDon == null) {
            return null; // Trả về null nếu không tìm thấy khuyến mãi
        }
        if (!khuyenMaiHoaDon.getMa().equals(dto.getMa()) && khuyenMaiHoaDonRepository.existsByMa(dto.getMa())) {
            throw new IllegalArgumentException("Mã khuyến mãi đã tồn tại.");
        }
        if (dto.getNgayBatDau().isAfter(dto.getNgayKetThuc())) {
            throw new IllegalArgumentException("Ngày bắt đầu không được sau ngày kết thúc.");
        }
        if (dto.getLoaiKhuyenMai().equalsIgnoreCase("phan tram")) {
            if (dto.getPhanTramGiamGia() <= 0 || dto.getPhanTramGiamGia() >= 100) {
                throw new IllegalArgumentException("Phần trăm giảm giá phải lớn hơn 0 và nhỏ hơn 100.");
            }
        } else if (dto.getLoaiKhuyenMai().equalsIgnoreCase("so tien")) {
            if (dto.getSoTienGiam().compareTo(BigDecimal.ZERO) <= 0) {
                throw new IllegalArgumentException("Số tiền giảm giá phải lớn hơn 0.");
            }
            // Kiểm tra nếu số tiền giảm lớn hơn điều kiện áp dụng
            if (dto.getKhuyenMaiTuGia() != null && dto.getSoTienGiam().compareTo(dto.getKhuyenMaiTuGia()) > 0) {
                throw new IllegalArgumentException("Số tiền giảm không được lớn hơn điều kiện áp dụng.");
            }
        } else {
            throw new IllegalArgumentException("Loại khuyến mãi không hợp lệ.");
        }
        // Cập nhật thông tin khuyến mãi từ DTO
        khuyenMaiHoaDon.setMa(dto.getMa());
        khuyenMaiHoaDon.setTen(dto.getTen());
        khuyenMaiHoaDon.setLoaiKhuyenMai(dto.getLoaiKhuyenMai());
        if (dto.getLoaiKhuyenMai().equalsIgnoreCase("phan tram")) {
            khuyenMaiHoaDon.setPhanTramGiamGia(dto.getPhanTramGiamGia());
        } else if (dto.getLoaiKhuyenMai().equalsIgnoreCase("so tien")) {
            khuyenMaiHoaDon.setSoTienGiam(dto.getSoTienGiam());
        }
        khuyenMaiHoaDon.setNgayBatDau(dto.getNgayBatDau());
        khuyenMaiHoaDon.setNgayKetThuc(dto.getNgayKetThuc());
        khuyenMaiHoaDon.setSoLuong(dto.getSoLuong());
        khuyenMaiHoaDon.setDieuKien(dto.getDieuKien());
        khuyenMaiHoaDon.setKhuyenMaiTuGia(dto.getKhuyenMaiTuGia());
        LocalDateTime now = LocalDateTime.now(ZoneId.of("Asia/Ho_Chi_Minh"));;
        if (dto.getNgayBatDau() != null && dto.getNgayKetThuc() != null) {
            if (now.isBefore(dto.getNgayBatDau())) {
                khuyenMaiHoaDon.setTrangThai("Chưa bắt đầu");
            } else if (now.isAfter(dto.getNgayKetThuc())) {
                khuyenMaiHoaDon.setTrangThai("Đã kết thúc");
            } else {
                khuyenMaiHoaDon.setTrangThai("Đang diễn ra");
            }
        } else {
            khuyenMaiHoaDon.setTrangThai("Không xác định");
        }
        khuyenMaiHoaDon.setLoaiApDung(dto.getLoaiApDung());

        // Cập nhật loại áp dụng
        if ("TOAN_BO".equals(dto.getLoaiApDung())) {
            khuyenMaiNguoiDungRepository.deleteByKhuyenMaiHoaDon(khuyenMaiHoaDon);
        } else if ("CA_NHAN".equals(dto.getLoaiApDung())) {
            if (userIds != null && !userIds.isEmpty()) {
                userIds.forEach(userId -> {
                    Optional<NguoiDung> nguoiDung = nguoiDungRepository.findById(userId);
                    nguoiDung.ifPresent(nguoi -> {
                        KhuyenMaiNguoiDung khuyenMaiNguoiDung = new KhuyenMaiNguoiDung();
                        khuyenMaiNguoiDung.setKhuyenMaiHoaDon(khuyenMaiHoaDon);
                        khuyenMaiNguoiDung.setNguoiDung(nguoi);
                        khuyenMaiNguoiDungRepository.save(khuyenMaiNguoiDung);
                    });
                    if (nguoiDung.isEmpty()) {
                        throw new AppException(404,"Ko tìm thấy người dùng");
                    }
                });
            }
        }

        // Lưu khuyến mãi đã cập nhật và trả về
        return khuyenMaiHoaDonRepository.save(khuyenMaiHoaDon);
    }
    public void deleteKhuyenMaiHoaDon(Long id) {
        if (!khuyenMaiHoaDonRepository.existsById(id)) {
            throw new IllegalArgumentException("Khuyến mại không tồn tại với ID: " + id);
        }
        khuyenMaiHoaDonRepository.deleteById(id);
    }
    public KhuyenMaiResponse getKhuyenMai() {
        Map<String,Object> token = getCurrentTokenInfo();
        Long idKhachHang = ((Integer) token.get("id")).longValue();
        List<KhuyenMaiHoaDon> khuyenMaiHoaDonsToanBo = khuyenMaiHoaDonRepository.findByLoaiApDung("TOAN_BO");
        List<KhuyenMaiHoaDonDTO2> khuyenMaiToanBo = khuyenMaiHoaDonsToanBo.stream()
                .map(khuyenMaiHoaDon -> new KhuyenMaiHoaDonDTO2(
                        khuyenMaiHoaDon.getId(),
                        khuyenMaiHoaDon.getMa(),
                        khuyenMaiHoaDon.getTen(),
                        khuyenMaiHoaDon.getLoaiKhuyenMai(),
                        khuyenMaiHoaDon.getPhanTramGiamGia(),
                        khuyenMaiHoaDon.getSoTienGiam(),
                        khuyenMaiHoaDon.getNgayBatDau(),
                        khuyenMaiHoaDon.getNgayKetThuc(),
                        khuyenMaiHoaDon.getSoLuong(),
                        khuyenMaiHoaDon.getDieuKien(),
                        khuyenMaiHoaDon.getKhuyenMaiTuGia(),
                        khuyenMaiHoaDon.getTrangThai(),
                        khuyenMaiHoaDon.getLoaiApDung(),
                        null // Không cần userIds cho khuyến mãi toàn bộ
                ))
                .collect(Collectors.toList());

        // Lấy các khuyến mãi cá nhân cho userId
        List<KhuyenMaiNguoiDung> khuyenMaiNguoiDungs = khuyenMaiNguoiDungRepository.findByNguoiDungId(idKhachHang);

        List<KhuyenMaiHoaDonDTO2> khuyenMaiCanhan = khuyenMaiNguoiDungs.stream()
                .map(khuyenMaiNguoiDung -> new KhuyenMaiHoaDonDTO2(
                        khuyenMaiNguoiDung.getKhuyenMaiHoaDon().getId(),
                        khuyenMaiNguoiDung.getKhuyenMaiHoaDon().getMa(),
                        khuyenMaiNguoiDung.getKhuyenMaiHoaDon().getTen(),
                        khuyenMaiNguoiDung.getKhuyenMaiHoaDon().getLoaiKhuyenMai(),
                        khuyenMaiNguoiDung.getKhuyenMaiHoaDon().getPhanTramGiamGia(),
                        khuyenMaiNguoiDung.getKhuyenMaiHoaDon().getSoTienGiam(),
                        khuyenMaiNguoiDung.getKhuyenMaiHoaDon().getNgayBatDau(),
                        khuyenMaiNguoiDung.getKhuyenMaiHoaDon().getNgayKetThuc(),
                        khuyenMaiNguoiDung.getKhuyenMaiHoaDon().getSoLuong(),
                        khuyenMaiNguoiDung.getKhuyenMaiHoaDon().getDieuKien(),
                        khuyenMaiNguoiDung.getKhuyenMaiHoaDon().getKhuyenMaiTuGia(),
                        khuyenMaiNguoiDung.getKhuyenMaiHoaDon().getTrangThai(),
                        khuyenMaiNguoiDung.getKhuyenMaiHoaDon().getLoaiApDung(),
                        Arrays.asList(idKhachHang) // Truyền userId vào userIds
                ))
                .collect(Collectors.toList());

        return new KhuyenMaiResponse(khuyenMaiToanBo, khuyenMaiCanhan);
    }

    public List<KhuyenMaiHoaDonDTO> getTatCaKhuyenMaiHoaDon() {
        List<KhuyenMaiHoaDon> khuyenMaiHoaDons = khuyenMaiHoaDonRepository.findAll();

        // Sử dụng stream để map và collect danh sách DTO
        List<KhuyenMaiHoaDonDTO> result = khuyenMaiHoaDons.stream()
                .map(khuyenMai -> {
                    // Lấy danh sách id người dùng từ bảng khuyen_mai_nguoi_dung
                    List<Long> userIds = khuyenMaiNguoiDungRepository.findUserIdsByKhuyenMaiId(khuyenMai.getId());

                    return new KhuyenMaiHoaDonDTO(
                            khuyenMai.getId(),
                            khuyenMai.getMa(),
                            khuyenMai.getTen(),
                            khuyenMai.getLoaiKhuyenMai(),
                            khuyenMai.getPhanTramGiamGia(),
                            khuyenMai.getSoTienGiam(),
                            khuyenMai.getNgayBatDau(),
                            khuyenMai.getNgayKetThuc(),
                            khuyenMai.getSoLuong(),
                            khuyenMai.getDieuKien(),
                            khuyenMai.getKhuyenMaiTuGia(),
                            khuyenMai.getTrangThai(),
                            "CA_NHAN".equals(khuyenMai.getLoaiApDung()) ? "Cá nhân" : "Toàn bộ",
                            userIds // Gán danh sách userIds
                    );
                })
                .collect(Collectors.toList());

        // Đảo ngược danh sách
        Collections.reverse(result);

        return result;
    }

    public void capNhatTrangThaiThanhDaKetThuc(Integer id) {
        // Thời gian hiện tại
        LocalDateTime ngayHienTai = LocalDateTime.now();
        // Trạng thái mới
        String trangThaiMoi = "Đã kết thúc";

        // Cập nhật trạng thái và ngày kết thúc
        khuyenMaiHoaDonRepository.capNhatTrangThaiVaNgayKetThuc(id, trangThaiMoi, ngayHienTai);
    }
}
