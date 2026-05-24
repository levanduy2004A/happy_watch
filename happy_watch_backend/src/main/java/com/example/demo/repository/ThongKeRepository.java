package com.example.demo.repository;

import com.example.demo.dto.ChiTietSanPhamDayDuDTO;
import com.example.demo.dto.IdCtspTongSoLuongGiaDTO;
import com.example.demo.dto.IdCtspTongSoLuongGiaDTO1;
import com.example.demo.dto.SanPhamBanChayDTO;
import com.example.demo.model.HoaDon;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ThongKeRepository extends JpaRepository<HoaDon,Long> {
    @Query("SELECT COALESCE(SUM(hd.gia), 0.0) " +
            "FROM HoaDon hd " +
            "WHERE hd.trangThai IN ('Completed', 'Returned')")
    Double findTotalRevenue();// Tổng doanh thu của các hóa đơn đã hoàn thành

    @Query("SELECT COALESCE(COUNT(hd), 0) " +
            "FROM HoaDon hd " +
            "WHERE hd.trangThai = 'Completed'")
    Long countCompletedOrders();// Tổng số lượng hóa đơn đã hoàn thành

    @Query("SELECT COALESCE(COUNT(hd), 0) " +
            "FROM HoaDon hd " +
            "WHERE hd.trangThai = 'Returned'")
    Long countReturnedOrders();// Tổng số lượng hóa đơn đã trả hàng

    @Query("SELECT COALESCE(COUNT(hd), 0) " +
            "FROM HoaDon hd " +
            "WHERE hd.trangThai = 'Cancelled'")
    Long countCanceledOrders();// Tổng số lượng hóa đơn bị hủy

    @Query("SELECT COALESCE(SUM(cthd.soLuong), 0) " +
            "FROM ChiTietHoaDon cthd JOIN cthd.hoaDon hd " +
            "WHERE hd.trangThai IN ('Completed', 'Returned')")
    Long countTotalProductsSold();// Tổng số lượng sản phẩm đã bán được

    //hôm nay
    @Query("SELECT COALESCE(SUM(hd.gia), 0.0) " +
            "FROM HoaDon hd " +
            "WHERE hd.trangThai IN ('Completed','Returned') AND hd.ngayTao >= :ngayDau AND hd.ngayTao < :ngayKeTiep")
    Double tongDoanhThuHomNay(@Param("ngayDau") LocalDateTime ngayDau, @Param("ngayKeTiep") LocalDateTime ngayKeTiep);

    @Query("SELECT COALESCE(COUNT(hd), 0) " +
            "FROM HoaDon hd " +
            "WHERE hd.trangThai = 'Completed' AND hd.ngayTao >= :ngayDau AND hd.ngayTao < :ngayKeTiep")
    Long demSoHoaDonHoanThanhHomNay(@Param("ngayDau") LocalDateTime ngayDau, @Param("ngayKeTiep") LocalDateTime ngayKeTiep);

    @Query("SELECT COALESCE(COUNT(hd), 0) " +
            "FROM HoaDon hd " +
            "WHERE hd.trangThai = 'Returned' AND hd.ngayTao >= :ngayDau AND hd.ngayTao < :ngayKeTiep")
    Long demSoHoaDonTraLaiHomNay(@Param("ngayDau") LocalDateTime ngayDau, @Param("ngayKeTiep") LocalDateTime ngayKeTiep);
    @Query("SELECT COALESCE(COUNT(hd), 0) " +
            "FROM HoaDon hd " +
            "WHERE hd.trangThai = 'Cancelled' AND hd.ngayTao >= :ngayDau AND hd.ngayTao <:ngayCuoi")
    Long demSoHoaDonBiHuyHomNay(@Param("ngayDau") LocalDateTime ngayDau, @Param("ngayCuoi") LocalDateTime ngayCuoi);

    @Query("SELECT COALESCE(SUM(cthd.soLuong), 0) " +
            "FROM ChiTietHoaDon cthd JOIN cthd.hoaDon hd " +
            "WHERE hd.trangThai IN ('Completed','Returned') AND hd.ngayTao >= :ngayDau AND  hd.ngayTao <:ngayCuoi")
    Long demTongSoSanPhamBanRaHomNay(@Param("ngayDau") LocalDateTime ngayDau, @Param("ngayCuoi") LocalDateTime ngayCuoi);

    //theo tuần
    @Query("SELECT COALESCE(SUM(hd.gia), 0.0) " +
            "FROM HoaDon hd " +
            "WHERE hd.trangThai IN ('Completed','Returned') AND hd.ngayTao BETWEEN :startOfWeek AND :endOfWeek")
    Double findTotalRevenueByWeek(@Param("startOfWeek") LocalDateTime startOfWeek, @Param("endOfWeek") LocalDateTime endOfWeek);

    @Query("SELECT COALESCE(COUNT(hd), 0) " +
            "FROM HoaDon hd " +
            "WHERE hd.trangThai = 'Completed' AND hd.ngayTao BETWEEN :startOfWeek AND :endOfWeek")
    Long countCompletedOrdersByWeek(@Param("startOfWeek") LocalDateTime startOfWeek, @Param("endOfWeek") LocalDateTime endOfWeek);

    @Query("SELECT COALESCE(COUNT(hd), 0) " +
            "FROM HoaDon hd " +
            "WHERE hd.trangThai = 'Returned' AND hd.ngayTao BETWEEN :startOfWeek AND :endOfWeek")
    Long countReturnedOrdersByWeek(@Param("startOfWeek") LocalDateTime startOfWeek, @Param("endOfWeek") LocalDateTime endOfWeek);

    @Query("SELECT COALESCE(COUNT(hd), 0) " +
            "FROM HoaDon hd " +
            "WHERE hd.trangThai = 'Cancelled' AND hd.ngayTao BETWEEN :startOfWeek AND :endOfWeek")
    Long countCanceledOrdersByWeek(@Param("startOfWeek") LocalDateTime startOfWeek, @Param("endOfWeek") LocalDateTime endOfWeek);

    @Query("SELECT COALESCE(SUM(cthd.soLuong), 0) " +
            "FROM ChiTietHoaDon cthd JOIN cthd.hoaDon hd " +
            "WHERE hd.trangThai IN ('Completed', 'Returned') AND hd.ngayTao BETWEEN :startOfWeek AND :endOfWeek")
    Long countTotalProductsSoldByWeek(@Param("startOfWeek") LocalDateTime startOfWeek, @Param("endOfWeek") LocalDateTime endOfWeek);


    //theo tháng
    @Query("SELECT COALESCE(SUM(hd.gia), 0.0) " +
            "FROM HoaDon hd " +
            "WHERE hd.trangThai IN ('Completed', 'Returned') AND hd.ngayTao BETWEEN :startOfMonth AND :endOfMonth")
    Double findTotalRevenueForMonth(@Param("startOfMonth") LocalDateTime startOfMonth, @Param("endOfMonth") LocalDateTime endOfMonth);

    @Query("SELECT COALESCE(COUNT(hd), 0) " +
            "FROM HoaDon hd " +
            "WHERE hd.trangThai = 'Completed' AND hd.ngayTao BETWEEN :startOfMonth AND :endOfMonth")
    Long countCompletedOrdersForMonth(@Param("startOfMonth") LocalDateTime startOfMonth, @Param("endOfMonth") LocalDateTime endOfMonth);

    @Query("SELECT COALESCE(COUNT(hd), 0) " +
            "FROM HoaDon hd " +
            "WHERE hd.trangThai = 'Returned' AND hd.ngayTao BETWEEN :startOfMonth AND :endOfMonth")
    Long countReturnedOrdersForMonth(@Param("startOfMonth") LocalDateTime startOfMonth, @Param("endOfMonth") LocalDateTime endOfMonth);

    @Query("SELECT COALESCE(COUNT(hd), 0) " +
            "FROM HoaDon hd " +
            "WHERE hd.trangThai = 'Cancelled' AND hd.ngayTao BETWEEN :startOfMonth AND :endOfMonth")
    Long countCanceledOrdersForMonth(@Param("startOfMonth") LocalDateTime startOfMonth, @Param("endOfMonth") LocalDateTime endOfMonth);

    @Query("SELECT COALESCE(SUM(cthd.soLuong), 0) " +
            "FROM ChiTietHoaDon cthd JOIN cthd.hoaDon hd " +
            "WHERE hd.trangThai IN ('Completed', 'Returned') AND hd.ngayTao BETWEEN :startOfMonth AND :endOfMonth")
    Long countTotalProductsSoldForMonth(@Param("startOfMonth") LocalDateTime startOfMonth, @Param("endOfMonth") LocalDateTime endOfMonth);

    @Query("SELECT COALESCE(SUM(hd.gia), 0.0) " +
            "FROM HoaDon hd " +
            "WHERE hd.trangThai IN ('Completed', 'Returned') AND hd.ngayTao BETWEEN :startOfDay AND :endOfDay")
    Double findTotalRevenueForDateRange(@Param("startOfDay") LocalDateTime startOfDay, @Param("endOfDay") LocalDateTime endOfDay);

    @Query("SELECT COALESCE(COUNT(hd), 0) " +
            "FROM HoaDon hd " +
            "WHERE hd.trangThai = 'Completed' AND hd.ngayTao BETWEEN :startOfDay AND :endOfDay")
    Long countCompletedOrdersForDateRange(@Param("startOfDay") LocalDateTime startOfDay, @Param("endOfDay") LocalDateTime endOfDay);

    @Query("SELECT COALESCE(COUNT(hd), 0) " +
            "FROM HoaDon hd " +
            "WHERE hd.trangThai = 'Returned' AND hd.ngayTao BETWEEN :startOfDay AND :endOfDay")
    Long countReturnedOrdersForDateRange(@Param("startOfDay") LocalDateTime startOfDay, @Param("endOfDay") LocalDateTime endOfDay);

    @Query("SELECT COALESCE(COUNT(hd), 0) " +
            "FROM HoaDon hd " +
            "WHERE hd.trangThai = 'Cancelled' AND hd.ngayTao BETWEEN :startOfDay AND :endOfDay")
    Long countCanceledOrdersForDateRange(@Param("startOfDay") LocalDateTime startOfDay, @Param("endOfDay") LocalDateTime endOfDay);

    @Query("SELECT COALESCE(SUM(cthd.soLuong), 0) " +
            "FROM ChiTietHoaDon cthd JOIN cthd.hoaDon hd " +
            "WHERE hd.trangThai IN ('Completed', 'Returned') AND hd.ngayTao BETWEEN :startOfDay AND :endOfDay")
    Long countTotalProductsSoldForDateRange(@Param("startOfDay") LocalDateTime startOfDay, @Param("endOfDay") LocalDateTime endOfDay);
    @Query("SELECT new com.example.demo.dto.IdCtspTongSoLuongGiaDTO(" +
            "cthd.chiTietSanPham.id, " +
            "sp.ten, " +
            "ctsp.ma, " +
            "sp.gioiTinh.ten, " +
            "SUM(cthd.soLuong), " +
            "ctsp.gia, " +
            "ctsp.kichThuoc, " +
            "ctsp.chongNuoc, " +
            "ctsp.baoHanh, " +
            "ctsp.mauSac.ten, " +
            "ctsp.loaiMay.ten, " +
            "ctsp.chatLieuVo.ten, " +
            "ctsp.chatLieuDay.ten, " +
            "ctsp.loaiKinh.ten, " +
            "ctsp.hinhDang.ten " +
            ") " +
            "FROM ChiTietHoaDon cthd " +
            "JOIN HoaDon hd ON cthd.hoaDon.id = hd.id " +
            "JOIN ChiTietSanPham ctsp ON cthd.chiTietSanPham.id = ctsp.id " +
            "JOIN SanPham sp ON ctsp.sanPham.id = sp.id " +
            "WHERE hd.trangThai IN ('Completed', 'Returned') " +
            "GROUP BY cthd.chiTietSanPham.id, sp.ten, ctsp.ma,sp.gioiTinh.ten, ctsp.gia, " +
            "ctsp.kichThuoc, ctsp.chongNuoc, ctsp.xuatXu, ctsp.baoHanh, " +
            "ctsp.mauSac, ctsp.loaiMay, ctsp.chatLieuVo, ctsp.chatLieuDay, " +
            "ctsp.loaiKinh, ctsp.hinhDang " +
            "ORDER BY SUM(cthd.soLuong) DESC")
    List<IdCtspTongSoLuongGiaDTO> sanPhamBanChay();
    @Query("SELECT new com.example.demo.dto.IdCtspTongSoLuongGiaDTO(" +
            "cthd.chiTietSanPham.id, " +
            "sp.ten, " +
            "ctsp.ma, " +
            "sp.gioiTinh.ten, " +
            "SUM(cthd.soLuong), " +  // Cộng dồn số lượng khi nhóm theo chi tiết sản phẩm
            "ctsp.gia, " +
            "ctsp.kichThuoc, " +
            "ctsp.chongNuoc, " +
            "ctsp.baoHanh, " +
            "ctsp.mauSac.ten, " +
            "ctsp.loaiMay.ten, " +
            "ctsp.chatLieuVo.ten, " +
            "ctsp.chatLieuDay.ten, " +
            "ctsp.loaiKinh.ten, " +
            "ctsp.hinhDang.ten " +
            ") " +
            "FROM ChiTietHoaDon cthd " +
            "JOIN HoaDon hd ON cthd.hoaDon.id = hd.id " +
            "JOIN ChiTietSanPham ctsp ON cthd.chiTietSanPham.id = ctsp.id " +
            "JOIN SanPham sp ON ctsp.sanPham.id = sp.id " +
            "WHERE hd.trangThai IN ('Completed', 'Returned') " +
            "AND CAST(hd.ngayTao AS DATE) = CAST(CURRENT_TIMESTAMP AS DATE) " +  // Sử dụng CAST để lấy phần ngày
            "GROUP BY cthd.chiTietSanPham.id, sp.ten, ctsp.ma, sp.gioiTinh.ten, ctsp.gia, " +
            "ctsp.kichThuoc, ctsp.chongNuoc, ctsp.xuatXu, ctsp.baoHanh, " +
            "ctsp.mauSac, ctsp.loaiMay, ctsp.chatLieuVo, ctsp.chatLieuDay, " +
            "ctsp.loaiKinh, ctsp.hinhDang " +
            "ORDER BY SUM(cthd.soLuong) DESC")
    List<IdCtspTongSoLuongGiaDTO> sanPhamBanChayHomNay();
    @Query("SELECT new com.example.demo.dto.IdCtspTongSoLuongGiaDTO(" +
            "cthd.chiTietSanPham.id, " +
            "sp.ten, " +
            "ctsp.ma, " +
            "sp.gioiTinh.ten, " +
            "SUM(cthd.soLuong), " +  // Cộng dồn số lượng khi nhóm theo chi tiết sản phẩm
            "ctsp.gia, " +
            "ctsp.kichThuoc, " +
            "ctsp.chongNuoc, " +
            "ctsp.baoHanh, " +
            "ctsp.mauSac.ten, " +
            "ctsp.loaiMay.ten, " +
            "ctsp.chatLieuVo.ten, " +
            "ctsp.chatLieuDay.ten, " +
            "ctsp.loaiKinh.ten, " +
            "ctsp.hinhDang.ten " +
            ") " +
            "FROM ChiTietHoaDon cthd " +
            "JOIN HoaDon hd ON cthd.hoaDon.id = hd.id " +
            "JOIN ChiTietSanPham ctsp ON cthd.chiTietSanPham.id = ctsp.id " +
            "JOIN SanPham sp ON ctsp.sanPham.id = sp.id " +
            "WHERE hd.trangThai IN ('Completed', 'Returned') " +
            "AND DATEPART(WEEK, hd.ngayTao) = DATEPART(WEEK, CURRENT_TIMESTAMP) " +  // Lấy tuần hiện tại
            "AND DATEPART(YEAR, hd.ngayTao) = DATEPART(YEAR, CURRENT_TIMESTAMP) " +  // Lấy năm hiện tại
            "GROUP BY cthd.chiTietSanPham.id, sp.ten, ctsp.ma, sp.gioiTinh.ten, ctsp.gia, " +
            "ctsp.kichThuoc, ctsp.chongNuoc, ctsp.xuatXu, ctsp.baoHanh, " +
            "ctsp.mauSac, ctsp.loaiMay, ctsp.chatLieuVo, ctsp.chatLieuDay, " +
            "ctsp.loaiKinh, ctsp.hinhDang " +
            "ORDER BY SUM(cthd.soLuong) DESC")
    List<IdCtspTongSoLuongGiaDTO> sanPhamBanChayTuanNay();
    @Query("SELECT new com.example.demo.dto.IdCtspTongSoLuongGiaDTO(" +
            "cthd.chiTietSanPham.id, " +
            "sp.ten, " +
            "ctsp.ma, " +
            "sp.gioiTinh.ten, " +
            "SUM(cthd.soLuong), " +  // Cộng dồn số lượng khi nhóm theo chi tiết sản phẩm
            "ctsp.gia, " +
            "ctsp.kichThuoc, " +
            "ctsp.chongNuoc, " +
            "ctsp.baoHanh, " +
            "ctsp.mauSac.ten, " +
            "ctsp.loaiMay.ten, " +
            "ctsp.chatLieuVo.ten, " +
            "ctsp.chatLieuDay.ten, " +
            "ctsp.loaiKinh.ten, " +
            "ctsp.hinhDang.ten " +
            ") " +
            "FROM ChiTietHoaDon cthd " +
            "JOIN HoaDon hd ON cthd.hoaDon.id = hd.id " +
            "JOIN ChiTietSanPham ctsp ON cthd.chiTietSanPham.id = ctsp.id " +
            "JOIN SanPham sp ON ctsp.sanPham.id = sp.id " +
            "WHERE hd.trangThai IN ('Completed', 'Returned') " +
            "AND DATEPART(MONTH, hd.ngayTao) = DATEPART(MONTH, CURRENT_TIMESTAMP) " +  // Lấy tháng hiện tại
            "AND DATEPART(YEAR, hd.ngayTao) = DATEPART(YEAR, CURRENT_TIMESTAMP) " +  // Lấy năm hiện tại
            "GROUP BY cthd.chiTietSanPham.id, sp.ten, ctsp.ma, sp.gioiTinh.ten, ctsp.gia, " +
            "ctsp.kichThuoc, ctsp.chongNuoc, ctsp.xuatXu, ctsp.baoHanh, " +
            "ctsp.mauSac, ctsp.loaiMay, ctsp.chatLieuVo, ctsp.chatLieuDay, " +
            "ctsp.loaiKinh, ctsp.hinhDang " +
            "ORDER BY SUM(cthd.soLuong) DESC")
    List<IdCtspTongSoLuongGiaDTO> sanPhamBanChayThangNay();

    @Query("SELECT new com.example.demo.dto.IdCtspTongSoLuongGiaDTO(" +
            "cthd.chiTietSanPham.id, " +
            "sp.ten, " +
            "ctsp.ma, " +
            "sp.gioiTinh.ten, " +
            "SUM(cthd.soLuong), " +
            "ctsp.gia, " +
            "ctsp.kichThuoc, " +
            "ctsp.chongNuoc, " +
            "ctsp.baoHanh, " +
            "ctsp.mauSac.ten, " +
            "ctsp.loaiMay.ten, " +
            "ctsp.chatLieuVo.ten, " +
            "ctsp.chatLieuDay.ten, " +
            "ctsp.loaiKinh.ten, " +
            "ctsp.hinhDang.ten " +
            ") " +
            "FROM ChiTietHoaDon cthd " +
            "JOIN HoaDon hd ON cthd.hoaDon.id = hd.id " +
            "JOIN ChiTietSanPham ctsp ON cthd.chiTietSanPham.id = ctsp.id " +
            "JOIN SanPham sp ON ctsp.sanPham.id = sp.id " +
            "WHERE hd.trangThai IN ('Completed', 'Returned') " +
            "AND hd.ngayTao BETWEEN :startDate AND :endDate " +
            "GROUP BY cthd.chiTietSanPham.id, sp.ten, ctsp.ma, sp.gioiTinh.ten, ctsp.gia, " +
            "ctsp.kichThuoc, ctsp.chongNuoc, ctsp.xuatXu, ctsp.baoHanh, " +
            "ctsp.mauSac, ctsp.loaiMay, ctsp.chatLieuVo, ctsp.chatLieuDay, " +
            "ctsp.loaiKinh, ctsp.hinhDang " +
            "ORDER BY SUM(cthd.soLuong) DESC")
    List<IdCtspTongSoLuongGiaDTO> sanPhamBanChayTheoNgay(@Param("startDate") LocalDateTime startDate, @Param("endDate") LocalDateTime endDate);
    ///phần trăm
    @Query("SELECT hd.trangThai, COUNT(hd) FROM HoaDon hd GROUP BY hd.trangThai")
    List<Object[]> phanTramHoaDon();

    @Query(value = """
    SELECT hd.trang_Thai AS trangThai, COUNT(hd.id) AS soLuong 
    FROM Hoa_Don hd 
    WHERE hd.ngay_Tao >= :startDateTime
      AND hd.ngay_Tao <= :endDateTime
    GROUP BY hd.trang_Thai
""", nativeQuery = true)
    List<Object[]> phanTramHoaDonTheoNgayThang(@Param("startDateTime") LocalDateTime startDateTime, @Param("endDateTime") LocalDateTime endDateTime);
    @Query("SELECT DISTINCT new com.example.demo.dto.IdCtspTongSoLuongGiaDTO1(ctsp.id, sp.ten, ctsp.ma, sp.gioiTinh.ten, ctsp.soLuong, ctsp.gia, " +
            "ctsp.kichThuoc, ctsp.chongNuoc, ctsp.baoHanh, ctsp.mauSac.ten, ctsp.loaiMay.ten, ctsp.chatLieuVo.ten, " +
            "ctsp.chatLieuDay.ten, ctsp.loaiKinh.ten, ctsp.hinhDang.ten, MIN(hact.urlImage)) " +  // Sử dụng MIN để chọn một hình ảnh
            "FROM ChiTietSanPham ctsp " +
            "JOIN ctsp.sanPham sp " +
            "JOIN HinhAnhChiTiet hact ON hact.chiTietSanPham.id = ctsp.id " +
            "WHERE ctsp.soLuong < :soLuong AND ctsp.soLuong > 0 " +  // Điều kiện kiểm tra soLuong
            "GROUP BY ctsp.id, sp.ten, ctsp.ma, sp.gioiTinh.ten, ctsp.soLuong, ctsp.gia, " +
            "ctsp.kichThuoc, ctsp.chongNuoc, ctsp.baoHanh, ctsp.mauSac.ten, ctsp.loaiMay.ten, " +
            "ctsp.chatLieuVo.ten, ctsp.chatLieuDay.ten, ctsp.loaiKinh.ten, ctsp.hinhDang.ten")
    List<IdCtspTongSoLuongGiaDTO1> sanPhamSapHet(@Param("soLuong") Long soLuong);

    @Query("SELECT hd.trangThai, COUNT(hd) " +
            "FROM HoaDon hd " +
            "WHERE hd.ngayTao BETWEEN :startDate AND :endDate " +
            "GROUP BY hd.trangThai")
    List<Object[]> phanTramHoaDonByDateRange(@Param("startDate") LocalDateTime startDate, @Param("endDate") LocalDateTime endDate);

}