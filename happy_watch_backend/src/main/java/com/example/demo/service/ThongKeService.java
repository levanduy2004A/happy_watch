package com.example.demo.service;

import com.example.demo.TrangThai;
import com.example.demo.appException.AppException;
import com.example.demo.dto.*;
import com.example.demo.model.HinhAnhChiTiet;
import com.example.demo.repository.HinhAnhChiTietRepository;
import com.example.demo.repository.ThongKeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAdjusters;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class ThongKeService {
    @Autowired
    private ThongKeRepository thongKeRepository;

    @Autowired
    private HinhAnhChiTietRepository hinhAnhChiTietRepository;

    public ThongKeDTO getThongKe() {
        Double tongDoanhThu = thongKeRepository.findTotalRevenue();
        Long tongSoLuongHoaDonHoanThanh = thongKeRepository.countCompletedOrders();
        Long tongSoLuongHoaDonTraHang = thongKeRepository.countReturnedOrders();
        Long tongSoLuongHoaDonHuy = thongKeRepository.countCanceledOrders();
        Long tongSoLuongSanPhamDaBan = thongKeRepository.countTotalProductsSold();

        return new ThongKeDTO(
                tongDoanhThu != null ? tongDoanhThu : 0.0,
                tongSoLuongHoaDonHoanThanh != null ? tongSoLuongHoaDonHoanThanh : 0,
                tongSoLuongHoaDonTraHang != null ? tongSoLuongHoaDonTraHang : 0,
                tongSoLuongHoaDonHuy != null ? tongSoLuongHoaDonHuy : 0,
                tongSoLuongSanPhamDaBan != null ? tongSoLuongSanPhamDaBan : 0
        );
    }

    public ThongKeDTO layThongKeHomNay() {
        LocalDate homNay = LocalDate.now();
        LocalDateTime ngayDauNgay = homNay.atStartOfDay(); // Thời điểm bắt đầu của ngày
        LocalDateTime ngayKeTiep = homNay.plusDays(1).atStartOfDay(); // Thời điểm bắt đầu của ngày tiếp theo

        double tongDoanhThu = thongKeRepository.tongDoanhThuHomNay(ngayDauNgay, ngayKeTiep) != null
                ? thongKeRepository.tongDoanhThuHomNay(ngayDauNgay, ngayKeTiep)
                : 0.0;

        long tongSoHoaDonHoanThanh = thongKeRepository.demSoHoaDonHoanThanhHomNay(ngayDauNgay, ngayKeTiep) != null
                ? thongKeRepository.demSoHoaDonHoanThanhHomNay(ngayDauNgay, ngayKeTiep)
                : 0;

        long tongSoHoaDonTraHang = thongKeRepository.demSoHoaDonTraLaiHomNay(ngayDauNgay, ngayKeTiep) != null
                ? thongKeRepository.demSoHoaDonTraLaiHomNay(ngayDauNgay, ngayKeTiep)
                : 0;

        long tongSoHoaDonHuy = thongKeRepository.demSoHoaDonBiHuyHomNay(ngayDauNgay, ngayKeTiep) != null
                ? thongKeRepository.demSoHoaDonBiHuyHomNay(ngayDauNgay, ngayKeTiep)
                : 0;

        long tongSoSanPhamDaBan = thongKeRepository.demTongSoSanPhamBanRaHomNay(ngayDauNgay, ngayKeTiep) != null
                ? thongKeRepository.demTongSoSanPhamBanRaHomNay(ngayDauNgay, ngayKeTiep)
                : 0;

        return new ThongKeDTO(
                tongDoanhThu,
                tongSoHoaDonHoanThanh,
                tongSoHoaDonTraHang,
                tongSoHoaDonHuy,
                tongSoSanPhamDaBan
        );
    }
    public ThongKeDTO layThongKeTuanNay() {
        LocalDateTime startOfWeek = LocalDateTime.now().with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY)).toLocalDate().atStartOfDay();
        LocalDateTime endOfWeek = startOfWeek.plusDays(6).with(LocalTime.MAX); // Đảm bảo endOfWeek là 23:59:59.999

        Double tongDoanhThu = thongKeRepository.findTotalRevenueByWeek(startOfWeek, endOfWeek);
        Long tongSoLuongHoaDonHoanThanh = thongKeRepository.countCompletedOrdersByWeek(startOfWeek, endOfWeek);
        Long tongSoLuongHoaDonTraHang = thongKeRepository.countReturnedOrdersByWeek(startOfWeek, endOfWeek);
        Long tongSoLuongHoaDonHuy = thongKeRepository.countCanceledOrdersByWeek(startOfWeek, endOfWeek);
        Long tongSoLuongSanPhamDaBan = thongKeRepository.countTotalProductsSoldByWeek(startOfWeek, endOfWeek);

            return new ThongKeDTO(
                    tongDoanhThu != null ? tongDoanhThu : 0.0,
                    tongSoLuongHoaDonHoanThanh != null ? tongSoLuongHoaDonHoanThanh : 0,
                    tongSoLuongHoaDonTraHang != null ? tongSoLuongHoaDonTraHang : 0,
                    tongSoLuongHoaDonHuy != null ? tongSoLuongHoaDonHuy : 0,
                    tongSoLuongSanPhamDaBan != null ? tongSoLuongSanPhamDaBan : 0
            );
        }

    public ThongKeDTO layThongKeThangNay() {
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime startOfMonth = now.withDayOfMonth(1).toLocalDate().atStartOfDay();
        LocalDateTime endOfMonth = now.with(TemporalAdjusters.lastDayOfMonth()).toLocalDate().atTime(23, 59, 59);

        Double tongDoanhThu = thongKeRepository.findTotalRevenueForMonth(startOfMonth, endOfMonth);
        Long tongSoLuongHoaDonHoanThanh = thongKeRepository.countCompletedOrdersForMonth(startOfMonth, endOfMonth);
        Long tongSoLuongHoaDonTraHang = thongKeRepository.countReturnedOrdersForMonth(startOfMonth, endOfMonth);
        Long tongSoLuongHoaDonHuy = thongKeRepository.countCanceledOrdersForMonth(startOfMonth, endOfMonth);
        Long tongSoLuongSanPhamDaBan = thongKeRepository.countTotalProductsSoldForMonth(startOfMonth, endOfMonth);

        return new ThongKeDTO(
                tongDoanhThu != null ? tongDoanhThu : 0.0,
                tongSoLuongHoaDonHoanThanh != null ? tongSoLuongHoaDonHoanThanh : 0,
                tongSoLuongHoaDonTraHang != null ? tongSoLuongHoaDonTraHang : 0,
                tongSoLuongHoaDonHuy != null ? tongSoLuongHoaDonHuy : 0,
                tongSoLuongSanPhamDaBan != null ? tongSoLuongSanPhamDaBan : 0
        );
    }

    public ThongKeDTO getThongKeByDateRange(LocalDate startDate, LocalDate endDate) {
        // Chuyển đổi LocalDate thành LocalDateTime với thời gian bắt đầu và kết thúc khoảng thời gian
        LocalDateTime startOfDay = startDate.atStartOfDay();
        LocalDateTime endOfDay = endDate.atTime(23, 59, 59);

        Double tongDoanhThu = thongKeRepository.findTotalRevenueForDateRange(startOfDay, endOfDay);
        Long tongSoLuongHoaDonHoanThanh = thongKeRepository.countCompletedOrdersForDateRange(startOfDay, endOfDay);
        Long tongSoLuongHoaDonTraHang = thongKeRepository.countReturnedOrdersForDateRange(startOfDay, endOfDay);
        Long tongSoLuongHoaDonHuy = thongKeRepository.countCanceledOrdersForDateRange(startOfDay, endOfDay);
        Long tongSoLuongSanPhamDaBan = thongKeRepository.countTotalProductsSoldForDateRange(startOfDay, endOfDay);

        return new ThongKeDTO(
                tongDoanhThu != null ? tongDoanhThu : 0.0,
                tongSoLuongHoaDonHoanThanh != null ? tongSoLuongHoaDonHoanThanh : 0,
                tongSoLuongHoaDonTraHang != null ? tongSoLuongHoaDonTraHang : 0,
                tongSoLuongHoaDonHuy != null ? tongSoLuongHoaDonHuy : 0,
                tongSoLuongSanPhamDaBan != null ? tongSoLuongSanPhamDaBan : 0
        );
    }
    //sản phẩm bán chạy
    public List<IdCtspTongSoLuongGiaDTO> sanPhamBanChay() {
        List<IdCtspTongSoLuongGiaDTO> result = thongKeRepository.sanPhamBanChay();
        for (IdCtspTongSoLuongGiaDTO dto : result) {
            List<HinhAnhChiTiet> hinhAnhs = hinhAnhChiTietRepository.findByChiTietSanPham_Id(dto.getIdCtsp());

            // Lấy urlImage đầu tiên nếu có
            String urlImageFirst = hinhAnhs.stream()
                    .map(HinhAnhChiTiet::getUrlImage)
                    .findFirst()
                    .orElse("");
            dto.setUrlImages(urlImageFirst);
        }
        return result;
    }
    public List<IdCtspTongSoLuongGiaDTO> sanPhamBanChayHomNay() {
        List<IdCtspTongSoLuongGiaDTO> result = thongKeRepository.sanPhamBanChayHomNay();
        for (IdCtspTongSoLuongGiaDTO dto : result) {
            List<HinhAnhChiTiet> hinhAnhs = hinhAnhChiTietRepository.findByChiTietSanPham_Id(dto.getIdCtsp());

            // Lấy urlImage đầu tiên nếu có
            String urlImageFirst = hinhAnhs.stream()
                    .map(HinhAnhChiTiet::getUrlImage)
                    .findFirst()
                    .orElse("");
            dto.setUrlImages(urlImageFirst);
        }
        return result;
    }
    public List<IdCtspTongSoLuongGiaDTO> sanPhamBanChayTuanNay() {
        List<IdCtspTongSoLuongGiaDTO> result = thongKeRepository.sanPhamBanChayTuanNay();
        for (IdCtspTongSoLuongGiaDTO dto : result) {
            List<HinhAnhChiTiet> hinhAnhs = hinhAnhChiTietRepository.findByChiTietSanPham_Id(dto.getIdCtsp());

            // Lấy urlImage đầu tiên nếu có
            String urlImageFirst = hinhAnhs.stream()
                    .map(HinhAnhChiTiet::getUrlImage)
                    .findFirst()
                    .orElse("");
            dto.setUrlImages(urlImageFirst);
        }
        return result;
    }
    public List<IdCtspTongSoLuongGiaDTO> sanPhamBanChayThangNay() {
        // Gọi repository với tham số thời gian để lấy dữ liệu
        List<IdCtspTongSoLuongGiaDTO> result = thongKeRepository.sanPhamBanChayThangNay();

        // Gán URL ảnh cho mỗi sản phẩm
        for (IdCtspTongSoLuongGiaDTO dto : result) {
            List<HinhAnhChiTiet> hinhAnhs = hinhAnhChiTietRepository.findByChiTietSanPham_Id(dto.getIdCtsp());

            String urlImageFirst = hinhAnhs.stream()
                    .map(HinhAnhChiTiet::getUrlImage)
                    .findFirst()
                    .orElse("");
            dto.setUrlImages(urlImageFirst);
        }
        return result;
    }
    public List<IdCtspTongSoLuongGiaDTO> getSanPhamBanChayTheoNgay(LocalDateTime startDate, LocalDateTime endDate) {
        List<IdCtspTongSoLuongGiaDTO> result =   thongKeRepository.sanPhamBanChayTheoNgay(startDate, endDate);
        for (IdCtspTongSoLuongGiaDTO dto : result) {
            List<HinhAnhChiTiet> hinhAnhs = hinhAnhChiTietRepository.findByChiTietSanPham_Id(dto.getIdCtsp());

            String urlImageFirst = hinhAnhs.stream()
                    .map(HinhAnhChiTiet::getUrlImage)
                    .findFirst()
                    .orElse("");
            dto.setUrlImages(urlImageFirst);
        }
        // Gọi repository với thời gian cụ thể
       return result;
    }
    public List<PhanTramHoaDonDTO> getHoaDonStats() {
        List<Object[]> rawData = thongKeRepository.phanTramHoaDon();
        List<PhanTramHoaDonDTO> stats = new ArrayList<>();

        // Tính tổng số hóa đơn
        long total = rawData.stream()
                .mapToLong(data -> (Long) data[1])
                .sum();

        // Chuyển dữ liệu từ rawData thành Map để dễ dàng tra cứu
        Map<String, Long> dataMap = rawData.stream()
                .collect(Collectors.toMap(data -> (String) data[0], data -> (Long) data[1]));

        // Duyệt qua tất cả các trạng thái trong enum
        for (TrangThai trangThai : TrangThai.values()) {
            String trangThaiEng = trangThai.getDescription();
            String trangThaiViet = trangThai.getMoTa();

            // Kiểm tra nếu trạng thái có trong cơ sở dữ liệu
            long count = dataMap.getOrDefault(trangThaiEng, 0L);
            int percentage = total > 0 ? (int) Math.round((double) count / total * 100) : 0;

            stats.add(new PhanTramHoaDonDTO(trangThaiEng, trangThaiViet, count, percentage));
        }

        return stats;
    }

    public List<PhanTramHoaDonDTO> phanTramHoaDonHomNay() {
        LocalDateTime startDate = LocalDate.now().atStartOfDay();
        LocalDateTime endDate = startDate.plusDays(1).minusSeconds(1);
        return getHoaDonStatsByDateRangeWithAllStatuses(startDate, endDate);
    }

    public List<PhanTramHoaDonDTO> phanTramHoaDonTuanNay() {
        LocalDate today = LocalDate.now();
        LocalDate weekStart = today.with(java.time.DayOfWeek.MONDAY); // Thứ Hai đầu tuần
        LocalDate weekEnd = weekStart.plusDays(6);
        LocalDateTime startDate = weekStart.atStartOfDay();
        LocalDateTime endDate = weekEnd.atTime(LocalTime.MAX);
        return getHoaDonStatsByDateRangeWithAllStatuses(startDate, endDate);
    }

    public List<PhanTramHoaDonDTO> phanTramHoaDonThangNay() {
        LocalDate today = LocalDate.now();
        LocalDate monthStart = today.withDayOfMonth(1); // Ngày đầu tháng
        LocalDate monthEnd = today.withDayOfMonth(today.lengthOfMonth()); // Ngày cuối tháng
        LocalDateTime startDate = monthStart.atStartOfDay();
        LocalDateTime endDate = monthEnd.atTime(LocalTime.MAX);
        return getHoaDonStatsByDateRangeWithAllStatuses(startDate, endDate);
    }

    private List<PhanTramHoaDonDTO> getHoaDonStatsByDateRangeWithAllStatuses(LocalDateTime startDate, LocalDateTime endDate) {
        List<Object[]> rawData = thongKeRepository.phanTramHoaDonByDateRange(startDate, endDate);

        // Tính tổng số hóa đơn
        long total = rawData.stream()
                .mapToLong(data -> (Long) data[1])
                .sum();

        // Map trạng thái có trong rawData
        Map<String, Long> statusMap = rawData.stream()
                .collect(Collectors.toMap(data -> (String) data[0], data -> (Long) data[1]));

        // Danh sách kết quả
        List<PhanTramHoaDonDTO> stats = new ArrayList<>();

        // Lặp qua tất cả trạng thái trong enum
        for (TrangThai trangThai : TrangThai.values()) {
            long count = statusMap.getOrDefault(trangThai.getDescription(), 0L);
            int percentage = total > 0 ? (int) Math.round((double) count / total * 100) : 0;
            stats.add(new PhanTramHoaDonDTO(trangThai.getDescription(), trangThai.getMoTa(), count, percentage));
        }

        return stats;
    }

    public List<PhanTramHoaDonDTO> getHoaDonStatsByDateRange(String startDate, String endDate) {
        // Chuyển đổi chuỗi ngày thành LocalDateTime
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        LocalDate start = LocalDate.parse(startDate, formatter);
        LocalDate end = LocalDate.parse(endDate, formatter);

        LocalDateTime startDateTime = start.atStartOfDay();       // 2024-12-05 00:00:00
        LocalDateTime endDateTime = end.atTime(LocalTime.MAX);    // 2024-12-05 23:59:59

        // Lấy dữ liệu thô từ repository
        List<Object[]> rawData = thongKeRepository.phanTramHoaDonTheoNgayThang(startDateTime, endDateTime);

        // Danh sách các trạng thái có thể có
        List<String> allStatuses = Arrays.stream(TrangThai.values())
                .map(TrangThai::getDescription)
                .collect(Collectors.toList());

        // Chuyển dữ liệu trả về từ query thành danh sách DTO
        List<PhanTramHoaDonDTO> stats = new ArrayList<>();
        long total = rawData.stream()
                .mapToLong(data -> ((Number) data[1]).longValue())
                .sum();

        // Tạo danh sách kết quả từ dữ liệu trả về
        for (Object[] data : rawData) {
            String trangThai = (String) data[0];
            long count = ((Number) data[1]).longValue();
            int percentage = total > 0 ? (int) Math.round((double) count / total * 100) : 0;

            // Lấy mô tả tiếng Việt từ enum
            String moTa = TrangThai.fromDescription(trangThai).getMoTa();
            stats.add(new PhanTramHoaDonDTO(trangThai, moTa, count, percentage));
        }

        // Thêm các trạng thái không có dữ liệu với số lượng là 0
        for (String status : allStatuses) {
            if (stats.stream().noneMatch(dto -> dto.getTrangThai().equals(status))) {
                stats.add(new PhanTramHoaDonDTO(status, TrangThai.fromDescription(status).getMoTa(), 0, 0));
            }
        }

        return stats;
    }

    public List<IdCtspTongSoLuongGiaDTO1> sanPhamSapHet(Long soLuong) {
        if(soLuong <=0){
            throw new AppException(404,"vui lòng nhập số lượng >0");
        }
        return thongKeRepository.sanPhamSapHet(soLuong);
    }
}
