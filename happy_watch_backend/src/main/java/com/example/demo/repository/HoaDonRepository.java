package com.example.demo.repository;

import com.example.demo.model.HoaDon;
import com.example.demo.model.NguoiDung;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface HoaDonRepository extends JpaRepository<HoaDon, Long> {
    Page<HoaDon> findAll(Pageable pageable);

    @Query("SELECT hd FROM HoaDon hd WHERE hd.id = :hoaDonId")
    List<HoaDon> findHoaDonById(@Param("hoaDonId") Long hoaDonId);
    @Query("SELECT hd FROM HoaDon hd WHERE hd.nhanVien.ma = :maNhanVien")
    List<HoaDon> findHoaDonByMaNhanVien(@Param("maNhanVien") String maNhanVien);

    Optional<HoaDon> findByMa(String ma);
    Optional<HoaDon> findById(Long id);
    @Query("SELECT h.ma FROM HoaDon h ORDER BY h.ma DESC LIMIT 1")
    String findLastMaHoaDon();

    @Query("SELECT hd FROM HoaDon hd WHERE hd.trangThai = 'Pending Payment' AND hd.nguoiDung.id = :idNguoiDung")
    List<HoaDon> findHoaDonByNguoiDungIdAndTrangThaiChoThanhToan(@Param("idNguoiDung") Long idNguoiDung);

    @Query("SELECT hd FROM HoaDon hd " +
            "WHERE (hd.trangThai = 'Pending Payment' AND hd.loaiHoaDon = :loaiHoaDon) " +
            "OR (hd.id IN (SELECT l.hoaDon.id FROM LichSuTrangThai l " +
            "GROUP BY l.hoaDon.id " +
            "HAVING COUNT(l) = 1 AND MAX(l.trangThaiDaLuu) = 'Paid'))")
    List<HoaDon> findAllHoaDonChoThanhToan(@Param("loaiHoaDon") String loaiHoaDon);

    //hiển thị hóa đơn đã thanh toán
    @Query("SELECT hd FROM HoaDon hd WHERE hd.trangThai = 'Paid'")
    List<HoaDon> findAllHoaDonPaid();

    @Modifying
    @Transactional
    @Query("UPDATE HoaDon hd SET hd.trangThai = 'Cancelled' WHERE hd.id = :id")
    int updateTrangThaiHoaDonToCancelled(@Param("id") Long id);

    //lấy tất cả các hóa đơn có trạng thái đã hủy
    @Query("SELECT hd FROM HoaDon hd WHERE hd.trangThai = 'Cancelled'")
    List<HoaDon> findAllHoaDonCancelled();

    @Query("""
        SELECT nd FROM NguoiDung nd 
        JOIN HoaDon hd ON hd.nguoiDung.id = nd.id
        WHERE hd.id = :idHD
""")
    NguoiDung getNguoiDungOnHoaDon(@Param("idHD") Integer idHD);

    // Cập nhật trạng thái của hóa đơn thành "Confirmed"
    @Modifying
    @Transactional
    @Query("UPDATE HoaDon hd SET hd.trangThai = 'Confirmed', hd.tenNguoiNhan = :tenNguoiNhan, "
            +"hd.tinhThanhPho = :tinhThanhPho,"
            + "hd.quanHuyen = :quanHuyen, hd.xaPhuongThiTran = :xaPhuongThiTran, "
            + "hd.diaChiCuThe = :diaChiCuThe, hd.dienThoai = :dienThoai "
            + "WHERE hd.id = :id")
    int updateHoaDonToConfirmedWithAddress(
            @Param("id") Long id,
            @Param("tenNguoiNhan") String tenNguoiNhan,
            @Param("tinhThanhPho") String tinhThanhPho,
            @Param("quanHuyen") String quanHuyen,
            @Param("xaPhuongThiTran") String xaPhuongThiTran,
            @Param("diaChiCuThe") String diaChiCuThe,
            @Param("dienThoai") String dienThoai
    );
    @Modifying
    @Transactional
    @Query("UPDATE HoaDon hd SET hd.trangThai = 'Completed', hd.tenNguoiNhan = :tenNguoiNhan, "
            +"hd.tinhThanhPho = :tinhThanhPho,"
            + "hd.quanHuyen = :quanHuyen, hd.xaPhuongThiTran = :xaPhuongThiTran, "
            + "hd.diaChiCuThe = :diaChiCuThe, hd.dienThoai = :dienThoai "
            + "WHERE hd.id = :id")
    int updateHoaDonToCompletedWithAddress(
            @Param("id") Long id,
            @Param("tenNguoiNhan") String tenNguoiNhan,
            @Param("tinhThanhPho") String tinhThanhPho,
            @Param("quanHuyen") String quanHuyen,
            @Param("xaPhuongThiTran") String xaPhuongThiTran,
            @Param("diaChiCuThe") String diaChiCuThe,
            @Param("dienThoai") String dienThoai
    );
    List<HoaDon> findByNguoiDungId(Long idNguoiDung);

    List<HoaDon> findByNguoiDungIdAndTrangThai(Long idNguoiDung, String trangThai);
}
