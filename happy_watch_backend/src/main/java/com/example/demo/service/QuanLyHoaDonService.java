package com.example.demo.service;

import com.example.demo.TrangThai;
import com.example.demo.appException.AppException;
import com.example.demo.dto.*;
import com.example.demo.model.*;
import com.example.demo.repository.*;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import static com.example.demo.jwt.JwtTokenProvider.getCurrentTokenInfo;
import static com.example.demo.jwt.JwtTokenProvider.getTokenFromRequest;

@Service
public class QuanLyHoaDonService {
    @Autowired
    HoaDonRepository hoaDonRepository;
    @Autowired
    ChiTietHoaDonRepository chiTietHoaDonRepository;
    @Autowired
    HinhAnhChiTietRepository hinhAnhChiTietRepository;
    @Autowired
    KhuyenMaiNguoiDungRepository khuyenMaiNguoiDungRepository;
    @Autowired
    NguoiDungRepository nguoiDungRepository;
    @Autowired
    QuanLyHoaDonRepository quanLyHoaDonRepository;
    @Autowired
    LichSuTrangThaiRepository lichSuTrangThaiRepository;
    private NguoiDungDTO taoNguoiDungDTO(NguoiDung nguoiDung) {
        return new NguoiDungDTO(
                nguoiDung.getId(),
                nguoiDung.getMa(),
                nguoiDung.getAvatar(),
                nguoiDung.getTen(),
                nguoiDung.getUsername(),
                nguoiDung.getEmail(),
                nguoiDung.getGioiTinh(),
                nguoiDung.isTrangThai(),
                nguoiDung.getDienThoai()
        );
    }
    private KhuyenMaiHoaDonDTO taoKhuyenMaiHoaDonDTO(KhuyenMaiHoaDon khuyenMaiHoaDon) {
        if (khuyenMaiHoaDon == null) {
            return null;
        }
        List<Long> userIds = khuyenMaiNguoiDungRepository.findUserIdsByKhuyenMaiId(khuyenMaiHoaDon.getId());
        return new KhuyenMaiHoaDonDTO(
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
                userIds
        );
    }
    private List<HoaDonChiTietDTO> taoDanhSachHoaDonChiTietDTO(List<ChiTietHoaDon> chiTietHoaDonList) {
        return chiTietHoaDonList.stream()
                .map(ct -> {
                    ChiTietSanPham chiTietSanPham = ct.getChiTietSanPham();

                    // Lấy hình ảnh và màu sắc
                    String hinhAnhChiTiet = layHinhAnhTheoIdChiTietSanPham(chiTietSanPham.getId());
                    String mauSac = chiTietSanPham.getMauSac().getTen();

                    return new HoaDonChiTietDTO(
                            ct.getId(),
                            ct.getHoaDon().getId(),
                            chiTietSanPham.getId(),
                            ct.getSoLuong(),
                            ct.getCanNang(),
                            ct.getGiaTungSanPham(),
                            hinhAnhChiTiet, // Gán hình ảnh chi tiết vào DTO
                            mauSac // Gán màu sắc vào DTO
                    );
                })
                .collect(Collectors.toList());
    }
    private String layHinhAnhTheoIdChiTietSanPham(Long idChiTietSanPham) {
        List<HinhAnhChiTiet> hinhAnhChiTietList = hinhAnhChiTietRepository.findByChiTietSanPham_Id(idChiTietSanPham);
        if (hinhAnhChiTietList != null && !hinhAnhChiTietList.isEmpty()) {
            return hinhAnhChiTietList.get(0).getUrlImage();
        }

        return null;
    }

    public List<LichSuTrangThaiDTO> layLichSuTrangThaiDTOList(Long hoaDonId) {
        List<LichSuTrangThai> lichSuList = lichSuTrangThaiRepository.findByHoaDonIdOrdered(hoaDonId);

        return lichSuList.stream()
                .map(lichSuTrangThai -> {
                    String trangThaiMoTa;
                    try {
                        TrangThai trangThaiEnum = TrangThai.fromDescription(lichSuTrangThai.getTrangThaiDaLuu());
                        trangThaiMoTa = trangThaiEnum.getMoTa();
                    } catch (IllegalArgumentException e) {
                        trangThaiMoTa = "Trạng thái không hợp lệ";
                    }

                    // Kiểm tra null cho NguoiDung
                    String nguoiDungTen = (lichSuTrangThai.getNguoiDung() != null)
                            ? lichSuTrangThai.getNguoiDung().getTen()
                            : ""; // Trả về chuỗi rỗng nếu null

                    return new LichSuTrangThaiDTO(
                            lichSuTrangThai.getId(),
                            lichSuTrangThai.getMa(),
                            trangThaiMoTa,
                            lichSuTrangThai.getNgayChinhSua(),
                            nguoiDungTen,
                            lichSuTrangThai.getGhiChu()
                    );
                })
                .sorted(Comparator.comparing(LichSuTrangThaiDTO::getNgayChinhSua, Comparator.nullsLast(Comparator.reverseOrder())))
                // Sắp xếp ngược theo ngày chỉnh sửa, và xử lý trường hợp null
                .collect(Collectors.toList());
    }

    public HoaDonDetailDTO getHoaDonDetailByMa(String maHoaDon) {
        HoaDon hoaDon = hoaDonRepository.findByMa(maHoaDon)
                .orElseThrow(() -> new AppException(404, "Không tìm thấy hóa đơn với mã: " + maHoaDon));

        // Lấy thông tin người dùng (Khách hàng)
        String tenKhachHang = hoaDon.getNguoiDung() != null ? hoaDon.getNguoiDung().getTen() : null;

        // Lấy thông tin từ bảng hoa_don
        String tenNguoiNhan = hoaDon.getTenNguoiNhan();
        String dienThoai = hoaDon.getDienThoai();
        String loaiHoaDon = hoaDon.getLoaiHoaDon();

        // Kiểm tra nếu người dùng hoặc nhân viên là null
        NguoiDungDTO nguoiDungDTO = (hoaDon.getNguoiDung() != null) ? taoNguoiDungDTO(hoaDon.getNguoiDung()) : null;
        NguoiDungDTO nhanVienDTO = (hoaDon.getNhanVien() != null) ? taoNguoiDungDTO(hoaDon.getNhanVien()) : null;

        KhuyenMaiHoaDonDTO khuyenMaiHoaDonDTO = taoKhuyenMaiHoaDonDTO(hoaDon.getKhuyenMaiHoaDon());
        List<HoaDonChiTietDTO> chiTietHoaDonDTOList = taoDanhSachHoaDonChiTietDTO(chiTietHoaDonRepository.findByHoaDonId(hoaDon.getId()));

        // Xử lý lấy trạng thái mô tả
        String trangThaiMoTa;
        try {
            TrangThai trangThaiEnum = TrangThai.fromDescription(hoaDon.getTrangThai());
            trangThaiMoTa = trangThaiEnum.getMoTa();
        } catch (IllegalArgumentException e) {
            trangThaiMoTa = "Trạng thái không hợp lệ";
        }

        // Tìm thứ tự hiện tại của trạng thái
        int thuTuHienTai = TrangThai.fromDescription(hoaDon.getTrangThai()).getThuTu();

        // Tìm trạng thái trước và trạng thái tiếp theo
        String trangThaiTruocDo = null;
        String trangThaiTiepTheo = null;

        // Lấy trạng thái trước đó (nếu có)
        if (thuTuHienTai > 1) {
            trangThaiTruocDo = Arrays.stream(TrangThai.values())
                    .filter(tt -> tt.getThuTu() == thuTuHienTai - 1)
                    .map(TrangThai::getMoTa)
                    .findFirst()
                    .orElse(null);
        }

        // Lấy trạng thái tiếp theo (nếu có)
        if (thuTuHienTai < TrangThai.values().length) {
            trangThaiTiepTheo = Arrays.stream(TrangThai.values())
                    .filter(tt -> tt.getThuTu() == thuTuHienTai + 1)
                    .map(TrangThai::getMoTa)
                    .findFirst()
                    .orElse(null);
        }
        // Lấy tên hiển thị phù hợp cho button

        String tenButton = trangThaiTiepTheo != null ? getButtonLabel(TrangThai.fromMoTa(trangThaiTiepTheo)) : null;
        if(thuTuHienTai == 5){
            tenButton = getButtonLabel(TrangThai.fromMoTa(TrangThai.HOAN_THANH.getMoTa()));
        }

        return new HoaDonDetailDTO(
                hoaDon.getId(),
                hoaDon.getMa(),
                hoaDon.getGia(),
                trangThaiMoTa,
                tenButton,
                trangThaiTruocDo,
                tenKhachHang, // Thêm tên khách hàng
                tenNguoiNhan, // Thêm tên người nhận
                dienThoai,    // Thêm điện thoại
                loaiHoaDon,   // Thêm loại hóa đơn
                nguoiDungDTO,
                nhanVienDTO,
                khuyenMaiHoaDonDTO,
                chiTietHoaDonDTOList,
                lichSuTrangThaiRepository.findByHoaDonId(hoaDon.getId()).stream()
                        .map(this::toLichSuTrangThaiDTO)
                        .collect(Collectors.toList())
        );
    }

    // Phương thức chuyển đổi lịch sử trạng thái sang DTO với mô tả tiếng Việt
    private LichSuTrangThaiDTO toLichSuTrangThaiDTO(LichSuTrangThai lichSu) {
        LichSuTrangThaiDTO dto = new LichSuTrangThaiDTO();
        dto.setId(lichSu.getId());
        dto.setNgayChinhSua(lichSu.getNgayChinhSua());
        dto.setGhiChu(lichSu.getGhiChu());

        // Chuyển đổi trạng thái lịch sử sang mô tả tiếng Việt
        String trangThaiMoTa;
        try {
            TrangThai trangThaiEnum = TrangThai.fromDescription(lichSu.getTrangThaiDaLuu());
            trangThaiMoTa = trangThaiEnum.getMoTa();
        } catch (IllegalArgumentException e) {
            trangThaiMoTa = "Trạng thái không hợp lệ";
        }
        dto.setTrangThaiDaLuu(trangThaiMoTa); // Gán mô tả tiếng Việt cho trạng thái

        // Lấy tên nhân viên thực hiện cập nhật (nếu có)
        String nguoiChinhSua = (lichSu.getNguoiDung() != null) ? lichSu.getNguoiDung().getTen() : "Chưa xác định";
        dto.setNguoiChinhSua(nguoiChinhSua); // Gán tên nhân viên
        return dto;
    }

    public HoaDonDetailDTO updateHoaDonTrangThaiByMa(String maHoaDon, String ghiChu) {
        Map<String,Object> token = getCurrentTokenInfo();
        Long idNhanVien = ((Integer) token.get("id")).longValue();
        HoaDon hoaDon = hoaDonRepository.findByMa(maHoaDon)
                .orElseThrow(() -> new AppException(404, "Không tìm thấy hóa đơn với mã: " + maHoaDon));
        boolean daXacNhan = lichSuTrangThaiRepository.existsByHoaDonAndTrangThaiDaLuu(hoaDon, TrangThai.DA_XAC_NHAN.getDescription());
        System.out.println("Đã xác nhận: " + daXacNhan);

        boolean daThanhToan = hoaDon.getTrangThai().equals(TrangThai.DA_THANH_TOAN.getDescription());


        NguoiDung nhanVien = nguoiDungRepository.findById(idNhanVien)
                .orElseThrow(() -> new AppException(404, "Không tìm thấy nhân viên với ID: " + idNhanVien));
        System.out.println("Nhân Viên: " + nhanVien);

        TrangThai trangThaiHienTai = TrangThai.fromDescription(hoaDon.getTrangThai());
        final int thuTuHienTai = trangThaiHienTai.getThuTu();
        System.out.println("Trạng Thái Hiện Tại: " + trangThaiHienTai + ", Thứ Tự: " + thuTuHienTai);


        if (thuTuHienTai == 7) {
            throw new AppException(404, "Đơn hàng đã hoàn thành bạn không thể cập nhật");
        }

        int thuTuMoi = (thuTuHienTai == 5 ) ? thuTuHienTai + 2 : thuTuHienTai + 1;
        System.out.println("Thứ Tự Mới: " + thuTuMoi);
        if(thuTuHienTai == 5 && hoaDon.getThanhToan() ==null){
            throw new AppException(404, "Bạn phải thanh toán trước");
        }
        TrangThai trangThaiMoi = Arrays.stream(TrangThai.values())
                .filter(tt -> tt.getThuTu() == thuTuMoi)
                .findFirst()
                .orElseThrow(() -> new AppException(400, "Không thể cập nhật trạng thái"));
        System.out.println("Thứ tự mới: " +  thuTuMoi);
        if (thuTuHienTai == 6 && !daXacNhan) {
            throw new AppException(404, "Bạn chưa xác nhận hóa đơn vui lòng xác nhận trước");
        }
        System.out.println("Thứ Tự hiện tại đã xác nhận: " + thuTuHienTai);
        System.out.println("Trạng Thái Mới: " + trangThaiMoi);
            hoaDon.setTrangThai(trangThaiMoi.getDescription());
            System.out.println("Trạng thái mới: " +  hoaDon.getTrangThai());
        hoaDonRepository.save(hoaDon);
        System.out.println("daXacNhan: " + daXacNhan);
        System.out.println("daThanhToan: " + daThanhToan);
        LichSuTrangThai lichSu = new LichSuTrangThai();
        lichSu.setMa(hoaDon.getMa());
        lichSu.setTrangThaiDaLuu(trangThaiMoi.getDescription());
        lichSu.setNgayChinhSua(LocalDateTime.now());
        lichSu.setNguoiDung(nhanVien);
        lichSu.setGhiChu(ghiChu != null ? ghiChu : "Cập nhật trạng thái tự động");
        lichSu.setHoaDon(hoaDon);
        lichSuTrangThaiRepository.save(lichSu);

        TrangThai trangThaiHienTai1 = TrangThai.fromDescription(hoaDon.getTrangThai());
        final int thuTuHienTai1 = trangThaiHienTai1.getThuTu();
        int thuTuTiepTheo = (thuTuHienTai1 == 5 ) ? thuTuHienTai1 + 2 : thuTuHienTai1 + 1;
        System.out.println("Thứ Tự Trạng Thái hiện tại: " + thuTuHienTai + "thuTuHienTai1:" +thuTuHienTai1 );
        System.out.println("Thứ Tự Trạng Thái Tiếp Theo: " + thuTuTiepTheo);

        TrangThai trangThaiTruocDo = Arrays.stream(TrangThai.values())
                .filter(tt -> tt.getThuTu() == thuTuHienTai)
                .findFirst()
                .orElse(null);
        TrangThai trangThaiTiepTheo = Arrays.stream(TrangThai.values())
                .filter(tt -> tt.getThuTu() == thuTuTiepTheo)
                .findFirst()
                .orElse(null);
        String tenButton = trangThaiTiepTheo != null ? getButtonLabel(trangThaiTiepTheo) : null;

        NguoiDungDTO nguoiDungDTO = (hoaDon.getNguoiDung() != null) ? taoNguoiDungDTO(hoaDon.getNguoiDung()) : null;
        NguoiDungDTO nhanVienDTO = (hoaDon.getNhanVien() != null) ? taoNguoiDungDTO(hoaDon.getNhanVien()) : null;
        KhuyenMaiHoaDonDTO khuyenMaiHoaDonDTO = taoKhuyenMaiHoaDonDTO(hoaDon.getKhuyenMaiHoaDon());
        List<HoaDonChiTietDTO> chiTietHoaDonDTOList = taoDanhSachHoaDonChiTietDTO(chiTietHoaDonRepository.findByHoaDonId(hoaDon.getId()));
        List<LichSuTrangThaiDTO> lichSuTrangThaiDTOList = layLichSuTrangThaiDTOList(hoaDon.getId());

        String tenKhachHang = nguoiDungDTO != null ? nguoiDungDTO.getTen() : null;
        String tenNguoiNhan = hoaDon.getTenNguoiNhan();
        String dienThoai = hoaDon.getDienThoai();
        String loaiHoaDon = hoaDon.getLoaiHoaDon();


        return new HoaDonDetailDTO(
                hoaDon.getId(),
                hoaDon.getMa(),
                hoaDon.getGia(),
                trangThaiMoi.getMoTa(),
                tenButton,
                trangThaiTruocDo != null ? trangThaiTruocDo.getMoTa() : null,
                tenKhachHang,
                tenNguoiNhan,
                dienThoai,
                loaiHoaDon,
                nguoiDungDTO,
                nhanVienDTO,
                khuyenMaiHoaDonDTO,
                chiTietHoaDonDTOList,
                lichSuTrangThaiDTOList
        );
    }

    // Hàm xác định tên nút chuyển trạng thái dựa trên trạng thái tiếp theo
    private String getButtonLabel(TrangThai trangThaiTiepTheo) {
        switch (trangThaiTiepTheo) {
            case DA_XAC_NHAN:
                return "Xác nhận đơn hàng";
            case CHO_GIAO_HANG:
                return "Chuẩn bị giao hàng";
            case DANG_GIAO_HANG:
                return "Giao hàng ngay";
            case DA_GIAO:
                return "Xác nhận đã giao hàng";
            case DA_THANH_TOAN:
                return "Xác nhận thanh toán";
            case HOAN_THANH:
                return "Hoàn tất đơn hàng";
            case DA_HOAN:
                return "Xác nhận hoàn trả";
            case DA_HUY:
                return "Hủy đơn hàng";
            default:
                return trangThaiTiepTheo.getMoTa();
        }
    }


    public HoaDonDetailDTO updateHoaDonTrangThaiGiamByMa(String maHoaDon, String ghiChu) {
        // Tìm hóa đơn theo mã
        HoaDon hoaDon = hoaDonRepository.findByMa(maHoaDon)
                .orElseThrow(() -> new AppException(404, "Không tìm thấy hóa đơn với mã: " + maHoaDon));
        boolean daXacNhan = lichSuTrangThaiRepository.existsByHoaDonAndTrangThaiDaLuu(hoaDon, TrangThai.DA_XAC_NHAN.getDescription());
        if (!daXacNhan) {
            throw new AppException(400, "Hóa đơn này chưa được xác nhận, vui lòng xác nhận hóa đơn trước.");
        }
        Map<String,Object> token = getCurrentTokenInfo();
        Long idNhanVien = ((Integer) token.get("id")).longValue();
        // Lấy trạng thái hiện tại của hóa đơn
        TrangThai trangThaiHienTai = TrangThai.fromDescription(hoaDon.getTrangThai());
        int thuTuHienTai = trangThaiHienTai.getThuTu();

        // Kiểm tra nếu trạng thái đã hoàn thành hoặc đạt mức tối thiểu
        if (thuTuHienTai == 7) {
            throw new AppException(400, "Đơn hàng đã hoàn thành, không thể quay lại trạng thái trước.");
        }
        if (thuTuHienTai <= 2) {
            throw new AppException(400, "Không thể quay lại trạng thái trước.");
        }

        // Xác định trạng thái mới (thuTuMoi = thuTuHienTai - 1)
        int thuTuMoi = thuTuHienTai - 1;
        TrangThai trangThaiMoi = Arrays.stream(TrangThai.values())
                .filter(tt -> tt.getThuTu() == thuTuMoi)
                .findFirst()
                .orElseThrow(() -> new AppException(400, "Không thể cập nhật trạng thái"));

        // Cập nhật trạng thái của hóa đơn
        hoaDon.setTrangThai(trangThaiMoi.getDescription());
        hoaDonRepository.save(hoaDon);

        // Tạo bản ghi lịch sử trạng thái và lưu thông tin nhân viên
        LichSuTrangThai lichSu = new LichSuTrangThai();
        lichSu.setMa(hoaDon.getMa());
        lichSu.setTrangThaiDaLuu(trangThaiMoi.getDescription());
        lichSu.setNgayChinhSua(LocalDateTime.now());
        lichSu.setGhiChu(ghiChu != null ? ghiChu : "Cập nhật trạng thái tự động");
        lichSu.setHoaDon(hoaDon);

        // Tìm thông tin nhân viên từ idNhanVien và lưu vào LichSuTrangThai
        NguoiDung nhanVien = nguoiDungRepository.findById(idNhanVien)
                .orElseThrow(() -> new AppException(404, "Không tìm thấy nhân viên với ID: " + idNhanVien));
        lichSu.setNguoiDung(nhanVien);

        lichSuTrangThaiRepository.save(lichSu);

        // Xác định trạng thái tiếp theo và trước đó
        TrangThai trangThaiTiepTheo = Arrays.stream(TrangThai.values())
                .filter(tt -> tt.getThuTu() == thuTuMoi + 1)
                .findFirst()
                .orElse(null);
        TrangThai trangThaiTruocDo = Arrays.stream(TrangThai.values())
                .filter(tt -> tt.getThuTu() == thuTuMoi - 1)
                .findFirst()
                .orElse(null);

        // Lấy tên nút dựa trên trạng thái tiếp theo
        String tenButton = getButtonLabel(trangThaiTiepTheo);

        // Tạo các DTO cần thiết
        NguoiDungDTO nguoiDungDTO = (hoaDon.getNguoiDung() != null) ? taoNguoiDungDTO(hoaDon.getNguoiDung()) : null;
        NguoiDungDTO nhanVienDTO = (hoaDon.getNhanVien() != null) ? taoNguoiDungDTO(hoaDon.getNhanVien()) : null;
        KhuyenMaiHoaDonDTO khuyenMaiHoaDonDTO = taoKhuyenMaiHoaDonDTO(hoaDon.getKhuyenMaiHoaDon());
        List<HoaDonChiTietDTO> chiTietHoaDonDTOList = taoDanhSachHoaDonChiTietDTO(chiTietHoaDonRepository.findByHoaDonId(hoaDon.getId()));
        List<LichSuTrangThaiDTO> lichSuTrangThaiDTOList = layLichSuTrangThaiDTOList(hoaDon.getId());
        String tenKhachHang = nguoiDungDTO != null ? nguoiDungDTO.getTen() : null;
        String tenNguoiNhan = hoaDon.getTenNguoiNhan();
        String dienThoai = hoaDon.getDienThoai();
        String loaiHoaDon = hoaDon.getLoaiHoaDon();

        // Trả về DTO với thông tin cập nhật
        return new HoaDonDetailDTO(
                hoaDon.getId(),
                hoaDon.getMa(),
                hoaDon.getGia(),
                trangThaiMoi.getMoTa(),
                tenButton,
                trangThaiTruocDo != null ? trangThaiTruocDo.getMoTa() : null,
                tenKhachHang,
                tenNguoiNhan,
                dienThoai,
                loaiHoaDon,
                nguoiDungDTO,
                nhanVienDTO,
                khuyenMaiHoaDonDTO,
                chiTietHoaDonDTOList,
                lichSuTrangThaiDTOList
        );
    }

    public Map<String, Object> getLichSuAndAdjacentStatesByMaHoaDon(String maHoaDon) {
        // Lấy danh sách lịch sử trạng thái
        List<LichSuTrangThai> lichSuList = lichSuTrangThaiRepository.findByHoaDon_MaOrderByNgayChinhSuaAsc(maHoaDon);

        // Chuyển đổi sang DTO và sắp xếp
        List<LichSuTrangThaiDTO> lichSuTrangThaiDTOList = lichSuList.stream()
                .map(lichSuTrangThai -> {
                    String trangThaiMoTa;
                    try {
                        TrangThai trangThaiEnum = TrangThai.fromDescription(lichSuTrangThai.getTrangThaiDaLuu());
                        trangThaiMoTa = trangThaiEnum.getMoTa();
                    } catch (IllegalArgumentException e) {
                        trangThaiMoTa = "Trạng thái không hợp lệ";
                    }

                    // Kiểm tra null cho NguoiDung
                    String nguoiDungTen = (lichSuTrangThai.getNguoiDung() != null)
                            ? lichSuTrangThai.getNguoiDung().getTen()
                            : ""; // Trả về chuỗi rỗng nếu null

                    return new LichSuTrangThaiDTO(
                            lichSuTrangThai.getId(),
                            lichSuTrangThai.getMa(),
                            trangThaiMoTa,
                            lichSuTrangThai.getNgayChinhSua(),
                            nguoiDungTen,
                            lichSuTrangThai.getGhiChu()
                    );
                })
                .sorted(Comparator.comparing(LichSuTrangThaiDTO::getNgayChinhSua).reversed()) // Sắp xếp ngược theo ngày chỉnh sửa
                .collect(Collectors.toList());

        // Xác định trạng thái trước và tiếp theo
        String trangThaiTruocDo = null;
        String trangThaiTiepTheo = null;
        String buttonLabel = null;

        if (!lichSuList.isEmpty()) {
            // Lấy trạng thái gần nhất
            LichSuTrangThai latestStatus = lichSuList.get(lichSuList.size() - 1);
            TrangThai trangThaiEnum = TrangThai.fromDescription(latestStatus.getTrangThaiDaLuu());

            int currentOrdinal = trangThaiEnum.ordinal();

            trangThaiTruocDo = (currentOrdinal > 0)
                    ? TrangThai.values()[currentOrdinal - 1].getMoTa()
                    : null;
            trangThaiTiepTheo = (currentOrdinal < TrangThai.values().length - 1)
                    ? TrangThai.values()[currentOrdinal + 1].getMoTa()
                    : null;
            HoaDon hoaDon = hoaDonRepository.findByMa(maHoaDon)
                    .orElseThrow(() -> new AppException(404, "Không tìm thấy hóa đơn với mã: " + maHoaDon));
            // Xác định nhãn nút dựa trên trạng thái tiếp theo
            if (trangThaiTiepTheo != null) {
                TrangThai trangThaiEnumTiepTheo = TrangThai.fromDescription(trangThaiTiepTheo);
                buttonLabel = getButtonLabel(trangThaiEnumTiepTheo);
            }
        }

        // Tạo response
        Map<String, Object> response = new HashMap<>();
        response.put("lichSuTrangThai", lichSuTrangThaiDTOList);
        response.put("trangThaiTruocDo", trangThaiTruocDo);
        response.put("trangThaiTiepTheo", buttonLabel);
        response.put("buttonLabel", buttonLabel);

        return response;
    }

    public List<HoaDonQuanLyDTO> getAllHoaDonA() {
        // Lấy danh sách hóa đơn có hienThi = 1
        List<HoaDon> hoaDons = quanLyHoaDonRepository.findAllWithHienThiEqualsOne();
        List<HoaDonQuanLyDTO> hoaDonDTOs = new ArrayList<>();

        for (HoaDon hoaDon : hoaDons) {
            HoaDonQuanLyDTO dto = new HoaDonQuanLyDTO();
            dto.setMaHoaDon(hoaDon.getMa());

            // Tính tổng số sản phẩm
            int tongSoSanPham = hoaDon.getChiTietHoaDonList().stream()
                    .mapToInt(ChiTietHoaDon::getSoLuong)
                    .sum();
            dto.setTongSoSanPham(tongSoSanPham);
            dto.setTongTien(hoaDon.getGia());

            // Kiểm tra nguoiDung trước khi lấy tên
            if (hoaDon.getNguoiDung() != null) {
                NguoiDung khachHang = nguoiDungRepository.findById(hoaDon.getNguoiDung().getId())
                        .orElseThrow(() -> new EntityNotFoundException("Không tìm thấy khách hàng với ID: " + hoaDon.getNguoiDung().getId()));
                dto.setTenKhachHang(khachHang.getTen());
            } else {
                dto.setTenKhachHang(null); // Hoặc có thể gán một giá trị mặc định
            }

            // Lấy ngày tạo, loại hóa đơn
            dto.setNgayTao(hoaDon.getNgayTao());
            dto.setLoaiHoaDon(hoaDon.getLoaiHoaDon());
            dto.setId(hoaDon.getId());

            // Chuyển đổi trạng thái sang mô tả từ enum
            String trangThaiDescription = null;
            try {
                TrangThai trangThai = TrangThai.fromDescription(hoaDon.getTrangThai());
                trangThaiDescription = trangThai.getMoTa();
            } catch (IllegalArgumentException e) {
                trangThaiDescription = "Trạng thái không xác định"; // Hoặc mô tả khác nếu cần
            }
            dto.setTrangThai(trangThaiDescription);

            hoaDonDTOs.add(dto);
        }
        return hoaDonDTOs;
    }

    public HoaDon updateDiaChiNhanHang(String ma, UpdateDiaChNhanHangDTO updateDiaChNhanHangDTO) {
        Optional<HoaDon> hoaDonOptional = hoaDonRepository.findByMa(ma);

        if (hoaDonOptional.isPresent()) {
            HoaDon hoaDon = hoaDonOptional.get();

            // Cập nhật thông tin hóa đơn
            hoaDon.setTenNguoiNhan(updateDiaChNhanHangDTO.getTenNguoiNhan());
            hoaDon.setTinhThanhPho(updateDiaChNhanHangDTO.getTinhThanhPho());
            hoaDon.setQuanHuyen(updateDiaChNhanHangDTO.getQuanHuyen());
            hoaDon.setXaPhuongThiTran(updateDiaChNhanHangDTO.getXaPhuongThiTran());
            hoaDon.setDiaChiCuThe(updateDiaChNhanHangDTO.getDiaChiCuThe());
            hoaDon.setDienThoai(updateDiaChNhanHangDTO.getDienThoai());

            hoaDonRepository.save(hoaDon); // Lưu lại vào database
            return hoaDon; // Trả về đối tượng hóa đơn đã được cập nhật
        }
        return null; // Trả về null nếu không tìm thấy hóa đơn
    }


}
