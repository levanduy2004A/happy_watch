package com.example.demo;

import com.example.demo.model.ChiTietSanPham;
import com.example.demo.model.KhuyenMai;
import com.example.demo.model.KhuyenMaiHoaDon;
import com.example.demo.repository.ChiTietSanPhamRepository;
import com.example.demo.repository.KhuyenMaiHoaDonRepository;
import com.example.demo.repository.KhuyenMaiRepository;
import com.example.demo.repository.SanPhamRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@SpringBootApplication
@EnableScheduling
public class Demo1Application {
    @Autowired
    private KhuyenMaiHoaDonRepository khuyenMaiHoaDonRepository;
    @Autowired
    private KhuyenMaiRepository khuyenMaiRepository;
    @Autowired
    private SanPhamRepository sanPhamRepository;
    @Autowired
    private ChiTietSanPhamRepository chiTietSanPhamRepository;
    public static void main(String[] args) {
        SpringApplication.run(Demo1Application.class, args);
    }
//    @Scheduled(fixedDelayString = "PT1M", initialDelay = 5000L)
//    public void updateKMHD() {
//        System.out.println("Bắt đầu cập nhật trạng thái khuyến mãi: " + LocalDateTime.now());
//        LocalDateTime now = LocalDateTime.now();
//        List<KhuyenMaiHoaDon> danhSachKhuyenMai = khuyenMaiHoaDonRepository.findAll();
//
//        danhSachKhuyenMai.forEach(khuyenMai -> {
//            // Cập nhật trạng thái theo thời gian bắt đầu và kết thúc
//            if (khuyenMai.getNgayBatDau().isAfter(now)) {
//                khuyenMai.setTrangThai("Chưa bắt đầu"); // Trạng thái trước khi khuyến mãi bắt đầu
//            } else if (khuyenMai.getNgayKetThuc().isBefore(now)) {
//                khuyenMai.setTrangThai("Đã kết thúc"); // Trạng thái khi khuyến mãi kết thúc
//            } else {
//                khuyenMai.setTrangThai("Đang diễn ra"); // Trạng thái khi khuyến mãi đang diễn ra
//            }
//
//            khuyenMaiHoaDonRepository.save(khuyenMai);
//            System.out.println("Cập nhật trạng thái cho khuyến mãi: " + khuyenMai.getMa());
//        });
//
//        System.out.println("Hoàn tất cập nhật trạng thái khuyến mãi: " + LocalDateTime.now());
//    }
//
//    @Scheduled(fixedDelayString = "PT1M", initialDelay = 5000L)
//    public void updateKMSanPham() {
//        System.out.println("Bắt đầu cập nhật trạng thái khuyến mãi sản phẩm: " + LocalDateTime.now());
//        LocalDateTime now = LocalDateTime.now();
//        List<KhuyenMai> danhSachKhuyenMai = khuyenMaiRepository.findAll();
//
//        danhSachKhuyenMai.forEach(khuyenMai -> {
//            // Cập nhật trạng thái theo thời gian bắt đầu và kết thúc
//            if (khuyenMai.getNgayBatDau().isAfter(now)) {
//                khuyenMai.setTrangThai("Chưa bắt đầu"); // Trạng thái trước khi khuyến mãi bắt đầu
//            } else if (khuyenMai.getNgayKetThuc().isBefore(now)) {
//                khuyenMai.setTrangThai("Đã kết thúc"); // Trạng thái khi khuyến mãi kết thúc
//            } else {
//                khuyenMai.setTrangThai("Đang diễn ra"); // Trạng thái khi khuyến mãi đang diễn ra
//            }
//
//            khuyenMaiRepository.save(khuyenMai);
//            System.out.println("Cập nhật trạng thái cho khuyến mãi: " + khuyenMai.getMa());
//        });
//
//        System.out.println("Hoàn tất cập nhật trạng thái khuyến mãi sản phẩm: " + LocalDateTime.now());
//    }
//    @Scheduled(fixedDelayString = "PT1M", initialDelay = 5000L)
//    public void XoaKhuyenMaiFromChiTietSanPham() {
//        System.out.println("Bắt đầu kiểm tra và cập nhật sản phẩm không hợp lệ: " + LocalDateTime.now());
//        LocalDateTime now = LocalDateTime.now();
//
//        List<Long> khuyenMaiDangDienRaIds = khuyenMaiRepository.findAll().stream()
//                .filter(khuyenMai -> khuyenMai.getNgayBatDau().isBefore(now)
//                        && khuyenMai.getNgayKetThuc().isAfter(now))
//                .map(KhuyenMai::getId)
//                .collect(Collectors.toList());
//
//        System.out.println("Tổng số khuyến mãi đang diễn ra: " + khuyenMaiDangDienRaIds.size());
//
//        List<ChiTietSanPham> danhSachChiTietSanPham = chiTietSanPhamRepository.findChiTietSanPhamWithKhuyenMai();
//        System.out.println("Tổng số sản phẩm cần kiểm tra: " + danhSachChiTietSanPham.size());
//
//        danhSachChiTietSanPham.forEach(chiTietSanPham -> {
//            if (!khuyenMaiDangDienRaIds.contains(chiTietSanPham.getKhuyenMai())) {
//                chiTietSanPham.setKhuyenMai(null); // Xóa liên kết khuyến mãi
//                chiTietSanPhamRepository.save(chiTietSanPham); // Lưu thay đổi
//                System.out.println("Đã xóa khuyến mãi cho sản phẩm: " + chiTietSanPham.getMa());
//            }
//        });
//
//        System.out.println("Hoàn tất kiểm tra và cập nhật sản phẩm không hợp lệ: " + LocalDateTime.now());
//    }
//@Scheduled(fixedDelayString = "PT1M", initialDelay = 5000L)
//public void capNhatTrangThaiChiTietSanPhamHetHang() {
//    System.out.println("Bắt đầu kiểm tra và cập nhật trạng thái sản phẩm hết hàng: " + LocalDateTime.now());
//
//    // Lấy danh sách tất cả các ChiTietSanPham
//    List<ChiTietSanPham> danhSachChiTietSanPham = chiTietSanPhamRepository.findAll();
//    System.out.println("Tổng số sản phẩm cần kiểm tra: " + danhSachChiTietSanPham.size());
//
//    // Lặp qua danh sách và cập nhật trạng thái
//    danhSachChiTietSanPham.forEach(chiTietSanPham -> {
//        if (chiTietSanPham.getSoLuong() == 0) {
//            chiTietSanPham.setTrangThai("Hết hàng"); // Cập nhật trạng thái thành 'Hết hàng'
//            chiTietSanPhamRepository.save(chiTietSanPham); // Lưu thay đổi vào DB
//            System.out.println("Đã chuyển trạng thái thành 'Hết hàng' cho sản phẩm: " + chiTietSanPham.getMa());
//        }
//    });
//
//    System.out.println("Hoàn tất kiểm tra và cập nhật trạng thái sản phẩm hết hàng: " + LocalDateTime.now());
//}
}
