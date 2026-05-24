package com.example.demo.service;

import com.example.demo.appException.AppException;
import com.example.demo.dto.ChiTietSanPhamAddDTO;
import com.example.demo.model.ChiTietSanPham;
import com.example.demo.model.HinhAnhChiTiet;
import com.example.demo.model.SanPham;
import com.example.demo.repository.ChiTietSanPhamRepository;
import com.example.demo.repository.HinhAnhChiTietRepository;
import com.example.demo.repository.SanPhamRepository;
import com.example.demo.dto.ChiTietSanPhamReturnDTO;
import com.example.demo.dto.ChiTietSanPhamReturnListAnhDTO;
import com.example.demo.dto.SanPhamChiTietDTO;
import com.example.demo.model.*;
import com.example.demo.repository.*;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ChiTietSanPhamService {
    @Autowired
    private ChiTietSanPhamRepository chiTietSanPhamRepository;

    @Autowired
    private SanPhamRepository sanPhamRepository;
    @Autowired
    private SanPhamService sanPhamService;
    @Autowired
    private MauSacRepository mauSacRepository;
    @Autowired
    private LoaiMayRepository loaiMayRepository;
    @Autowired
    private ChatLieuVoRepository chatLieuVoRepository;
    @Autowired
    private ChatLieuDayRepository chatLieuDayRepository;
    @Autowired
    private LoaiKinhRepository loaiKinhRepository;
    @Autowired
    private HinhDangRepository hinhDangRepository;
    @Autowired
    private HinhAnhChiTietRepository hinhAnhChiTietRepository;

    public ChiTietSanPhamReturnDTO addChiTietSanPham(ChiTietSanPham chiTietSanPham) {
        // Validate SanPham
        Optional<SanPham> sanPhamOpt = sanPhamRepository.findSanPhamByma(chiTietSanPham.getSanPham().getMa());
        if (!sanPhamOpt.isPresent()) {
            throw new RuntimeException("Sản phẩm không tồn tại với mã: " + chiTietSanPham.getSanPham().getMa());
        }
        chiTietSanPham.setSanPham(sanPhamOpt.get());

        // Validate MauSac
        Optional<MauSac> mauSacOpt = mauSacRepository.findById(chiTietSanPham.getMauSac().getId());
        if (!mauSacOpt.isPresent()) {
            throw new RuntimeException("Màu sắc không tồn tại với ID: " + chiTietSanPham.getMauSac().getId());
        }
        chiTietSanPham.setMauSac(mauSacOpt.get());

        // Validate LoaiMay
        Optional<LoaiMay> loaiMayOpt = loaiMayRepository.findById(chiTietSanPham.getLoaiMay().getId());
        if (!loaiMayOpt.isPresent()) {
            throw new RuntimeException("Loại máy không tồn tại với ID: " + chiTietSanPham.getLoaiMay().getId());
        }
        chiTietSanPham.setLoaiMay(loaiMayOpt.get());

        // Validate ChatLieuVo
        Optional<ChatLieuVo> chatLieuVoOpt = chatLieuVoRepository.findById(chiTietSanPham.getChatLieuVo().getId());
        if (!chatLieuVoOpt.isPresent()) {
            throw new RuntimeException("Chất liệu vỏ không tồn tại với ID: " + chiTietSanPham.getChatLieuVo().getId());
        }
        chiTietSanPham.setChatLieuVo(chatLieuVoOpt.get());

        // Validate ChatLieuDay
        Optional<ChatLieuDay> chatLieuDayOpt = chatLieuDayRepository.findById(chiTietSanPham.getChatLieuDay().getId());
        if (!chatLieuDayOpt.isPresent()) {
            throw new RuntimeException("Chất liệu dây không tồn tại với ID: " + chiTietSanPham.getChatLieuDay().getId());
        }
        chiTietSanPham.setChatLieuDay(chatLieuDayOpt.get());

        // Validate LoaiKinh
        Optional<LoaiKinh> loaiKinhOpt = loaiKinhRepository.findById(chiTietSanPham.getLoaiKinh().getId());
        if (!loaiKinhOpt.isPresent()) {
            throw new RuntimeException("Loại kính không tồn tại với ID: " + chiTietSanPham.getLoaiKinh().getId());
        }
        chiTietSanPham.setLoaiKinh(loaiKinhOpt.get());

        // Validate HinhDang
        Optional<HinhDang> hinhDangOpt = hinhDangRepository.findById(chiTietSanPham.getHinhDang().getId());
        if (!hinhDangOpt.isPresent()) {
            throw new RuntimeException("Hình dáng không tồn tại với ID: " + chiTietSanPham.getHinhDang().getId());
        }
        chiTietSanPham.setHinhDang(hinhDangOpt.get());

        // Save ChiTietSanPham
        ChiTietSanPham ctsp = chiTietSanPhamRepository.save(chiTietSanPham);

        // Create Return DTO
        ChiTietSanPhamReturnDTO ctspReturnDTO = new ChiTietSanPhamReturnDTO();
        ctspReturnDTO.setId(ctsp.getId());
        ctspReturnDTO.setMa(ctsp.getMa());
        ctspReturnDTO.setSanPham(ctsp.getSanPham().getTen());
        ctspReturnDTO.setThuongHieu(ctsp.getSanPham().getThuongHieu().getTen());
        ctspReturnDTO.setMauSac(ctsp.getMauSac().getTen());
        ctspReturnDTO.setLoaiMay(ctsp.getLoaiMay().getTen());
        ctspReturnDTO.setChatLieuVo(ctsp.getChatLieuVo().getTen());
        ctspReturnDTO.setChatLieuDay(ctsp.getChatLieuDay().getTen());
        ctspReturnDTO.setChongNuoc(ctsp.getChongNuoc());
        ctspReturnDTO.setKichThuoc(ctsp.getKichThuoc());
        ctspReturnDTO.setLoaiKinh(ctsp.getLoaiKinh().getTen());
        ctspReturnDTO.setXuatXu(ctsp.getXuatXu());
        ctspReturnDTO.setBaoHanh(ctsp.getBaoHanh());
        ctspReturnDTO.setHinhDang(ctsp.getHinhDang().getTen());
        ctspReturnDTO.setSoLuong(ctsp.getSoLuong());
        ctspReturnDTO.setGia(ctsp.getGia());
        ctspReturnDTO.setGiaSauGiam(ctsp.getGiaSauGiam());
        ctspReturnDTO.setCanNang(ctsp.getCanNang());
        ctspReturnDTO.setMoTa(ctsp.getMoTa());

        return ctspReturnDTO;
    }


    public ChiTietSanPhamReturnDTO updateChiTietSanPham(String maChiTietSanPham, ChiTietSanPham chiTietSanPhamUpdate) {
        Optional<ChiTietSanPham> chiTietSanPhamOpt = chiTietSanPhamRepository.findByMa(maChiTietSanPham);

        if (chiTietSanPhamOpt.isPresent()) {
            ChiTietSanPham existingChiTietSanPham = chiTietSanPhamOpt.get();

            // Nạp thực thể SanPham từ cơ sở dữ liệu
            SanPham sanPhamOpt = sanPhamRepository.findByMa(chiTietSanPhamUpdate.getSanPham().getMa());
            if (sanPhamOpt.getId() == null) {
                throw new RuntimeException("Sản phẩm không tồn tại với mã: " + chiTietSanPhamUpdate.getSanPham().getMa());
            }
            existingChiTietSanPham.setSanPham(sanPhamOpt);

            // Nạp thực thể MauSac từ cơ sở dữ liệu
            Optional<MauSac> mauSacOpt = mauSacRepository.findById(chiTietSanPhamUpdate.getMauSac().getId());
            if (!mauSacOpt.isPresent()) {
                throw new RuntimeException("Màu sắc không tồn tại với ID: " + chiTietSanPhamUpdate.getMauSac().getId());
            }
            existingChiTietSanPham.setMauSac(mauSacOpt.get());

            // Nạp thực thể LoaiMay từ cơ sở dữ liệu
            Optional<LoaiMay> loaiMayOpt = loaiMayRepository.findById(chiTietSanPhamUpdate.getLoaiMay().getId());
            if (!loaiMayOpt.isPresent()) {
                throw new RuntimeException("Loại máy không tồn tại với ID: " + chiTietSanPhamUpdate.getLoaiMay().getId());
            }
            existingChiTietSanPham.setLoaiMay(loaiMayOpt.get());

            // Nạp thực thể ChatLieuVo từ cơ sở dữ liệu
            Optional<ChatLieuVo> chatLieuVoOpt = chatLieuVoRepository.findById(chiTietSanPhamUpdate.getChatLieuVo().getId());
            if (!chatLieuVoOpt.isPresent()) {
                throw new RuntimeException("Chất liệu vỏ không tồn tại với ID: " + chiTietSanPhamUpdate.getChatLieuVo().getId());
            }
            existingChiTietSanPham.setChatLieuVo(chatLieuVoOpt.get());

            // Nạp thực thể ChatLieuDay từ cơ sở dữ liệu
            Optional<ChatLieuDay> chatLieuDayOpt = chatLieuDayRepository.findById(chiTietSanPhamUpdate.getChatLieuDay().getId());
            if (!chatLieuDayOpt.isPresent()) {
                throw new RuntimeException("Chất liệu dây không tồn tại với ID: " + chiTietSanPhamUpdate.getChatLieuDay().getId());
            }
            existingChiTietSanPham.setChatLieuDay(chatLieuDayOpt.get());

            // Nạp thực thể LoaiKinh từ cơ sở dữ liệu
            Optional<LoaiKinh> loaiKinhOpt = loaiKinhRepository.findById(chiTietSanPhamUpdate.getLoaiKinh().getId());
            if (!loaiKinhOpt.isPresent()) {
                throw new RuntimeException("Loại kính không tồn tại với ID: " + chiTietSanPhamUpdate.getLoaiKinh().getId());
            }
            existingChiTietSanPham.setLoaiKinh(loaiKinhOpt.get());

            // Nạp thực thể HinhDang từ cơ sở dữ liệu
            Optional<HinhDang> hinhDangOpt = hinhDangRepository.findById(chiTietSanPhamUpdate.getHinhDang().getId());
            if (!hinhDangOpt.isPresent()) {
                throw new RuntimeException("Hình dáng không tồn tại với ID: " + chiTietSanPhamUpdate.getHinhDang().getId());
            }
            existingChiTietSanPham.setHinhDang(hinhDangOpt.get());

            // Cập nhật các thuộc tính khác
            existingChiTietSanPham.setChongNuoc(chiTietSanPhamUpdate.getChongNuoc());
            existingChiTietSanPham.setXuatXu(chiTietSanPhamUpdate.getXuatXu());
            existingChiTietSanPham.setBaoHanh(chiTietSanPhamUpdate.getBaoHanh());
            existingChiTietSanPham.setSoLuong(chiTietSanPhamUpdate.getSoLuong());
            existingChiTietSanPham.setGia(chiTietSanPhamUpdate.getGia());
            existingChiTietSanPham.setGiaSauGiam(chiTietSanPhamUpdate.getGiaSauGiam());
            existingChiTietSanPham.setCanNang(chiTietSanPhamUpdate.getCanNang());
            existingChiTietSanPham.setMoTa(chiTietSanPhamUpdate.getMoTa());

            // Lưu lại ChiTietSanPham sau khi cập nhật
            ChiTietSanPham updatedChiTietSanPham = chiTietSanPhamRepository.save(existingChiTietSanPham);

            // Tạo DTO trả về
            ChiTietSanPhamReturnDTO ctspReturnDTO = new ChiTietSanPhamReturnDTO();
            ctspReturnDTO.setId(updatedChiTietSanPham.getId());
            ctspReturnDTO.setMa(updatedChiTietSanPham.getMa());
            ctspReturnDTO.setSanPham(updatedChiTietSanPham.getSanPham().getTen());
            ctspReturnDTO.setThuongHieu(updatedChiTietSanPham.getSanPham().getThuongHieu().getTen());
            ctspReturnDTO.setMauSac(updatedChiTietSanPham.getMauSac().getTen());
            ctspReturnDTO.setLoaiMay(updatedChiTietSanPham.getLoaiMay().getTen());
            ctspReturnDTO.setChatLieuVo(updatedChiTietSanPham.getChatLieuVo().getTen());
            ctspReturnDTO.setChatLieuDay(updatedChiTietSanPham.getChatLieuDay().getTen());
            ctspReturnDTO.setChongNuoc(updatedChiTietSanPham.getChongNuoc());
            ctspReturnDTO.setKichThuoc(updatedChiTietSanPham.getKichThuoc());
            ctspReturnDTO.setLoaiKinh(updatedChiTietSanPham.getLoaiKinh().getTen());
            ctspReturnDTO.setXuatXu(updatedChiTietSanPham.getXuatXu());
            ctspReturnDTO.setBaoHanh(updatedChiTietSanPham.getBaoHanh());
            ctspReturnDTO.setHinhDang(updatedChiTietSanPham.getHinhDang().getTen());
            ctspReturnDTO.setSoLuong(updatedChiTietSanPham.getSoLuong());
            ctspReturnDTO.setGia(updatedChiTietSanPham.getGia());
            ctspReturnDTO.setGiaSauGiam(updatedChiTietSanPham.getGiaSauGiam());
            ctspReturnDTO.setCanNang(updatedChiTietSanPham.getCanNang());
            ctspReturnDTO.setMoTa(updatedChiTietSanPham.getMoTa());

            return ctspReturnDTO;
        } else {
            throw new RuntimeException("Chi tiết sản phẩm không tồn tại với mã: " + maChiTietSanPham);
        }
    }

    public List<ChiTietSanPhamReturnDTO> getAllChiTietSanPham() {
        List<ChiTietSanPham> chiTietSanPhams = chiTietSanPhamRepository.findAll();

        // Kiểm tra nếu danh sách rỗng
        if (chiTietSanPhams.isEmpty()) {
            return Collections.emptyList(); // Trả về danh sách rỗng
        }

        List<ChiTietSanPhamReturnDTO> result = new ArrayList<>();

        for (ChiTietSanPham chiTietSanPham : chiTietSanPhams) {
            ChiTietSanPhamReturnDTO dto = new ChiTietSanPhamReturnDTO();

            // Gán thông tin vào DTO
            dto.setId(chiTietSanPham.getId());
            dto.setMa(chiTietSanPham.getMa());
            dto.setSanPham(chiTietSanPham.getSanPham() != null ? chiTietSanPham.getSanPham().getTen() : null);
            dto.setThuongHieu(chiTietSanPham.getSanPham() != null ? chiTietSanPham.getSanPham().getThuongHieu().getTen() : null);
            dto.setMauSac(chiTietSanPham.getMauSac() != null ? chiTietSanPham.getMauSac().getTen() : null);
            dto.setLoaiMay(chiTietSanPham.getLoaiMay() != null ? chiTietSanPham.getLoaiMay().getTen() : null);
            dto.setChatLieuVo(chiTietSanPham.getChatLieuVo() != null ? chiTietSanPham.getChatLieuVo().getTen() : null);
            dto.setChatLieuDay(chiTietSanPham.getChatLieuDay() != null ? chiTietSanPham.getChatLieuDay().getTen() : null);
            dto.setChongNuoc(chiTietSanPham.getChongNuoc());
            dto.setKichThuoc(chiTietSanPham.getKichThuoc());
            dto.setLoaiKinh(chiTietSanPham.getLoaiKinh() != null ? chiTietSanPham.getLoaiKinh().getTen() : null);
            dto.setXuatXu(chiTietSanPham.getXuatXu());
            dto.setBaoHanh(chiTietSanPham.getBaoHanh());
            dto.setHinhDang(chiTietSanPham.getHinhDang() != null ? chiTietSanPham.getHinhDang().getTen() : null);
            dto.setSoLuong(chiTietSanPham.getSoLuong());
            dto.setGia(chiTietSanPham.getGia());
            dto.setGiaSauGiam(sanPhamService.tinhGiaSauGiam(chiTietSanPham.getGia(),chiTietSanPham.getKhuyenMai()));
            dto.setCanNang(chiTietSanPham.getCanNang());
            dto.setMoTa(chiTietSanPham.getMoTa());
            dto.setGioiTinh(chiTietSanPham.getSanPham().getGioiTinh().getTen());
            // Lấy danh sách hình ảnh chi tiết
            List<String> hinhAnhChiTiet = hinhAnhChiTietRepository.getHinhAnhsByIdChiTietSanPham(chiTietSanPham.getId());

            // Kiểm tra danh sách hình ảnh trước khi truy cập
            if (hinhAnhChiTiet != null && !hinhAnhChiTiet.isEmpty()) {
                dto.setHinhAnhChiTiet(hinhAnhChiTiet.get(0));
            } else {
                dto.setHinhAnhChiTiet(""); // Hoặc một giá trị mặc định nếu cần
            }

            // Thêm vào danh sách kết quả
            result.add(dto);
        }

        return result; // Trả về danh sách DTO
    }



    public ChiTietSanPhamReturnDTO getChiTietSanPhamById(Long id) {
        // Tìm đối tượng ChiTietSanPham theo ID
        Optional<ChiTietSanPham> chiTietSanPhamOpt = chiTietSanPhamRepository.findById(id);
        if (!chiTietSanPhamOpt.isPresent()) {
            throw new RuntimeException("Chi tiết sản phẩm không tồn tại với ID: " + id);
        }

        ChiTietSanPham chiTietSanPham = chiTietSanPhamOpt.get();
        ChiTietSanPhamReturnDTO dto = new ChiTietSanPhamReturnDTO();

        // Gán thông tin vào DTO
        dto.setId(chiTietSanPham.getId());
        dto.setMa(chiTietSanPham.getMa());
        dto.setSanPham(chiTietSanPham.getSanPham() != null ? chiTietSanPham.getSanPham().getTen() : null);
        dto.setThuongHieu(chiTietSanPham.getSanPham() != null ? chiTietSanPham.getSanPham().getThuongHieu().getTen() : null);
        dto.setMauSac(chiTietSanPham.getMauSac() != null ? chiTietSanPham.getMauSac().getTen() : null);
        dto.setLoaiMay(chiTietSanPham.getLoaiMay() != null ? chiTietSanPham.getLoaiMay().getTen() : null);
        dto.setChatLieuVo(chiTietSanPham.getChatLieuVo() != null ? chiTietSanPham.getChatLieuVo().getTen() : null);
        dto.setChatLieuDay(chiTietSanPham.getChatLieuDay() != null ? chiTietSanPham.getChatLieuDay().getTen() : null);
        dto.setChongNuoc(chiTietSanPham.getChongNuoc());
        dto.setKichThuoc(chiTietSanPham.getKichThuoc());
        dto.setLoaiKinh(chiTietSanPham.getLoaiKinh() != null ? chiTietSanPham.getLoaiKinh().getTen() : null);
        dto.setXuatXu(chiTietSanPham.getXuatXu());
        dto.setBaoHanh(chiTietSanPham.getBaoHanh());
        dto.setHinhDang(chiTietSanPham.getHinhDang() != null ? chiTietSanPham.getHinhDang().getTen() : null);
        dto.setSoLuong(chiTietSanPham.getSoLuong());
        dto.setGia(chiTietSanPham.getGia());
        dto.setGiaSauGiam(chiTietSanPham.getGiaSauGiam());
        dto.setCanNang(chiTietSanPham.getCanNang());
        dto.setMoTa(chiTietSanPham.getMoTa());

        // Lấy danh sách hình ảnh chi tiết
        List<String> hinhAnhChiTiet = hinhAnhChiTietRepository.getHinhAnhsByIdChiTietSanPham(chiTietSanPham.getId());

        // Kiểm tra nếu danh sách hình ảnh tồn tại và không rỗng
        if (hinhAnhChiTiet != null && !hinhAnhChiTiet.isEmpty()) {
            dto.setHinhAnhChiTiet(hinhAnhChiTiet.get(0));
        } else {
            dto.setHinhAnhChiTiet(""); // Gán null hoặc giá trị mặc định nếu không có hình ảnh
        }

        return dto; // Trả về DTO
    }

    public ChiTietSanPhamReturnListAnhDTO getChiTietSanPhamListAnhById(Long id) {
        Optional<ChiTietSanPham> chiTietSanPhamOpt = chiTietSanPhamRepository.findById(id);
        if (!chiTietSanPhamOpt.isPresent()) {
            throw new RuntimeException("Chi tiết sản phẩm không tồn tại với ID: " + id);
        }

        ChiTietSanPham chiTietSanPham = chiTietSanPhamOpt.get();
        ChiTietSanPhamReturnListAnhDTO dto = new ChiTietSanPhamReturnListAnhDTO();

        // Gán thông tin vào DTO
        dto.setId(chiTietSanPham.getId());
        dto.setMa(chiTietSanPham.getMa());
        dto.setSanPham(chiTietSanPham.getSanPham() != null ? chiTietSanPham.getSanPham().getTen() : null);
        dto.setThuongHieu(chiTietSanPham.getSanPham() != null ? chiTietSanPham.getSanPham().getThuongHieu().getTen() : null);
        dto.setMauSac(chiTietSanPham.getMauSac() != null ? chiTietSanPham.getMauSac().getTen() : null);
        dto.setLoaiMay(chiTietSanPham.getLoaiMay() != null ? chiTietSanPham.getLoaiMay().getTen() : null);
        dto.setChatLieuVo(chiTietSanPham.getChatLieuVo() != null ? chiTietSanPham.getChatLieuVo().getTen() : null);
        dto.setChatLieuDay(chiTietSanPham.getChatLieuDay() != null ? chiTietSanPham.getChatLieuDay().getTen() : null);
        dto.setChongNuoc(chiTietSanPham.getChongNuoc());
        dto.setKichThuoc(chiTietSanPham.getKichThuoc());
        dto.setLoaiKinh(chiTietSanPham.getLoaiKinh() != null ? chiTietSanPham.getLoaiKinh().getTen() : null);
        dto.setXuatXu(chiTietSanPham.getXuatXu());
        dto.setBaoHanh(chiTietSanPham.getBaoHanh());
        dto.setHinhDang(chiTietSanPham.getHinhDang() != null ? chiTietSanPham.getHinhDang().getTen() : null);
        dto.setSoLuong(chiTietSanPham.getSoLuong());
        dto.setGia(chiTietSanPham.getGia());
        dto.setGiaSauGiam(chiTietSanPham.getGiaSauGiam());
        dto.setCanNang(chiTietSanPham.getCanNang());
        dto.setMoTa(chiTietSanPham.getMoTa());

        // Lấy danh sách hình ảnh chi tiết
        List<String> hinhAnhChiTiet = hinhAnhChiTietRepository.getHinhAnhsByIdChiTietSanPham(chiTietSanPham.getId());

        // Kiểm tra nếu danh sách hình ảnh tồn tại và không rỗng
        if (hinhAnhChiTiet != null && !hinhAnhChiTiet.isEmpty()) {
            dto.setHinhAnhChiTiet(hinhAnhChiTiet);
        } else {
            dto.setHinhAnhChiTiet(Collections.emptyList()); // Gán null hoặc giá trị mặc định nếu không có hình ảnh
        }

        return dto; // Trả về DTO
    }

    public List<ChiTietSanPhamReturnDTO> getChiTietSanPhamByIdSanPham(Long idSanPham) {
        // Tìm đối tượng ChiTietSanPham theo ID sản phẩm
        List<ChiTietSanPham> chiTietSanPhamList = chiTietSanPhamRepository.findBySanPham_Id(idSanPham);
        if (chiTietSanPhamList.isEmpty()) {
            return Collections.emptyList();
        }

        // Khởi tạo danh sách DTO
        List<ChiTietSanPhamReturnDTO> dtoList = new ArrayList<>();

        // Duyệt qua danh sách chi tiết sản phẩm
        for (ChiTietSanPham chiTietSanPham : chiTietSanPhamList) {
            ChiTietSanPhamReturnDTO dto = new ChiTietSanPhamReturnDTO();

            // Gán thông tin vào DTO
            dto.setId(chiTietSanPham.getId());
            dto.setMa(chiTietSanPham.getMa());
            dto.setSanPham(chiTietSanPham.getSanPham() != null ? chiTietSanPham.getSanPham().getTen() : null);
            dto.setThuongHieu(chiTietSanPham.getSanPham() != null ? chiTietSanPham.getSanPham().getThuongHieu().getTen() : null);
            dto.setMauSac(chiTietSanPham.getMauSac() != null ? chiTietSanPham.getMauSac().getTen() : null);
            dto.setLoaiMay(chiTietSanPham.getLoaiMay() != null ? chiTietSanPham.getLoaiMay().getTen() : null);
            dto.setChatLieuVo(chiTietSanPham.getChatLieuVo() != null ? chiTietSanPham.getChatLieuVo().getTen() : null);
            dto.setChatLieuDay(chiTietSanPham.getChatLieuDay() != null ? chiTietSanPham.getChatLieuDay().getTen() : null);
            dto.setChongNuoc(chiTietSanPham.getChongNuoc());
            dto.setKichThuoc(chiTietSanPham.getKichThuoc());
            dto.setLoaiKinh(chiTietSanPham.getLoaiKinh() != null ? chiTietSanPham.getLoaiKinh().getTen() : null);
            dto.setXuatXu(chiTietSanPham.getXuatXu());
            dto.setBaoHanh(chiTietSanPham.getBaoHanh());
            dto.setHinhDang(chiTietSanPham.getHinhDang() != null ? chiTietSanPham.getHinhDang().getTen() : null);
            dto.setSoLuong(chiTietSanPham.getSoLuong());
            dto.setGia(chiTietSanPham.getGia());
            dto.setCanNang(chiTietSanPham.getCanNang());
            dto.setMoTa(chiTietSanPham.getMoTa());
            dto.setTrangThai(chiTietSanPham.getTrangThai());

            // Tính giá sau giảm
            KhuyenMai khuyenMai = chiTietSanPham.getKhuyenMai(); // Lấy đối tượng khuyến mãi
            dto.setGiaSauGiam(tinhGiaSauGiam(chiTietSanPham.getGia(), khuyenMai));

            // Lấy danh sách hình ảnh chi tiết
            List<String> hinhAnhChiTiet = hinhAnhChiTietRepository.getHinhAnhsByIdChiTietSanPham(chiTietSanPham.getId());

            // Gán hình ảnh đầu tiên hoặc null
            if (hinhAnhChiTiet != null && !hinhAnhChiTiet.isEmpty()) {
                dto.setHinhAnhChiTiet(hinhAnhChiTiet.get(0));
            } else {
                dto.setHinhAnhChiTiet("");
            }

            // Thêm DTO vào danh sách
            dtoList.add(dto);
        }

        // Trả về danh sách DTO
        return dtoList;
    }

    private BigDecimal tinhGiaSauGiam(BigDecimal giaGoc, KhuyenMai khuyenMai) {
        BigDecimal giaSauGiam = giaGoc;
        if (khuyenMai != null && "Đang diễn ra".equalsIgnoreCase(khuyenMai.getTrangThai())) {
            if ("phan tram".equalsIgnoreCase(khuyenMai.getLoaiKhuyenMai())) {
                BigDecimal phanTramGiamGia = BigDecimal.valueOf(khuyenMai.getPhanTramGiamGia());
                BigDecimal giamGia = giaGoc.multiply(phanTramGiamGia).divide(BigDecimal.valueOf(100));
                giaSauGiam = giaGoc.subtract(giamGia);
            } else if ("so tien".equalsIgnoreCase(khuyenMai.getLoaiKhuyenMai())) {
                BigDecimal soTienGiam = khuyenMai.getSoTienGiam();
                giaSauGiam = giaGoc.subtract(soTienGiam);
            }
        }

        return giaSauGiam.max(BigDecimal.ZERO);
    }


    @Transactional
    public ChiTietSanPham addChiTietSanPham(ChiTietSanPhamAddDTO dto) {
        // Kiểm tra mã chi tiết sản phẩm đã tồn tại chưa
        if (chiTietSanPhamRepository.findByMa(dto.getMa()).isPresent()) {
            throw new RuntimeException("Mã chi tiết sản phẩm đã tồn tại: " + dto.getMa());
        }

        // Tạo mới đối tượng ChiTietSanPham
        ChiTietSanPham chiTietSanPham = new ChiTietSanPham();
        chiTietSanPham.setMa(dto.getMa());
        chiTietSanPham.setGia(dto.getGia());
        chiTietSanPham.setGiaSauGiam(dto.getGiaSauGiam());

        // Thiết lập thực thể cho các trường liên kết
        chiTietSanPham.setSanPham(sanPhamRepository.findById(dto.getIdSanPham())
                .orElseThrow(() -> new RuntimeException("Sản phẩm không tồn tại!")));
        chiTietSanPham.setMauSac(mauSacRepository.findById(dto.getIdMauSac())
                .orElseThrow(() -> new RuntimeException("Màu sắc không tồn tại!")));
        chiTietSanPham.setLoaiMay(loaiMayRepository.findById(dto.getIdLoaiMay())
                .orElseThrow(() -> new RuntimeException("Loại máy không tồn tại!")));
        chiTietSanPham.setChatLieuVo(chatLieuVoRepository.findById(dto.getIdChatLieuVo())
                .orElseThrow(() -> new RuntimeException("Chất liệu vỏ không tồn tại!")));
        chiTietSanPham.setChatLieuDay(chatLieuDayRepository.findById(dto.getIdChatLieuDay())
                .orElseThrow(() -> new RuntimeException("Chất liệu dây không tồn tại!")));
        chiTietSanPham.setLoaiKinh(loaiKinhRepository.findById(dto.getIdLoaiKinh())
                .orElseThrow(() -> new RuntimeException("Loại kính không tồn tại!")));
        chiTietSanPham.setHinhDang(hinhDangRepository.findById(dto.getIdHinhDang())
                .orElseThrow(() -> new RuntimeException("Hình dạng không tồn tại!")));

        // Thiết lập các trường khác
        chiTietSanPham.setKichThuoc(dto.getKichThuoc());
        chiTietSanPham.setChongNuoc(dto.getChongNuoc());
        chiTietSanPham.setXuatXu(dto.getXuatXu());
        chiTietSanPham.setBaoHanh(dto.getBaoHanh());
        chiTietSanPham.setSoLuong(dto.getSoLuong());
        chiTietSanPham.setCanNang(dto.getCanNang());
        chiTietSanPham.setMoTa(dto.getMoTa());
        if (dto.getSoLuong() != null && dto.getSoLuong() == 0) {
            chiTietSanPham.setTrangThai("Hết hàng");
        } else {
            chiTietSanPham.setTrangThai("Còn hàng");
        }

        // Lưu chi tiết sản phẩm
        ChiTietSanPham savedChiTietSanPham = chiTietSanPhamRepository.save(chiTietSanPham);

        // Lưu hình ảnh
        if (dto.getHinhAnhUrls() != null && !dto.getHinhAnhUrls().isEmpty()) {
            List<HinhAnhChiTiet> hinhAnhChiTiets = dto.getHinhAnhUrls().stream()
                    .map(url -> {
                        HinhAnhChiTiet hinhAnh = new HinhAnhChiTiet();
                        hinhAnh.setUrlImage(url);
                        hinhAnh.setChiTietSanPham(savedChiTietSanPham); // Sử dụng biến đã lưu
                        return hinhAnh;
                    })
                    .collect(Collectors.toList());
            hinhAnhChiTietRepository.saveAll(hinhAnhChiTiets);
        }

        return savedChiTietSanPham;
    }

    @Transactional
    public ChiTietSanPham updateChiTietSanPham(Long id, ChiTietSanPhamAddDTO dto) {
        // Tìm kiếm chi tiết sản phẩm theo ID
        ChiTietSanPham chiTietSanPham = chiTietSanPhamRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Chi tiết sản phẩm không tồn tại với ID: " + id));

        // Không cho phép thay đổi mã, chỉ cập nhật các trường khác
        chiTietSanPham.setGia(dto.getGia());
        chiTietSanPham.setGiaSauGiam(dto.getGiaSauGiam());

        // Thiết lập thực thể cho các trường liên kết
        chiTietSanPham.setSanPham(sanPhamRepository.findById(dto.getIdSanPham())
                .orElseThrow(() -> new RuntimeException("Sản phẩm không tồn tại!")));
        chiTietSanPham.setMauSac(mauSacRepository.findById(dto.getIdMauSac())
                .orElseThrow(() -> new RuntimeException("Màu sắc không tồn tại!")));
        chiTietSanPham.setLoaiMay(loaiMayRepository.findById(dto.getIdLoaiMay())
                .orElseThrow(() -> new RuntimeException("Loại máy không tồn tại!")));
        chiTietSanPham.setChatLieuVo(chatLieuVoRepository.findById(dto.getIdChatLieuVo())
                .orElseThrow(() -> new RuntimeException("Chất liệu vỏ không tồn tại!")));
        chiTietSanPham.setChatLieuDay(chatLieuDayRepository.findById(dto.getIdChatLieuDay())
                .orElseThrow(() -> new RuntimeException("Chất liệu dây không tồn tại!")));
        chiTietSanPham.setLoaiKinh(loaiKinhRepository.findById(dto.getIdLoaiKinh())
                .orElseThrow(() -> new RuntimeException("Loại kính không tồn tại!")));
        chiTietSanPham.setHinhDang(hinhDangRepository.findById(dto.getIdHinhDang())
                .orElseThrow(() -> new RuntimeException("Hình dạng không tồn tại!")));

        // Thiết lập các trường khác
        chiTietSanPham.setKichThuoc(dto.getKichThuoc());
        chiTietSanPham.setChongNuoc(dto.getChongNuoc());
        chiTietSanPham.setXuatXu(dto.getXuatXu());
        chiTietSanPham.setBaoHanh(dto.getBaoHanh());
        chiTietSanPham.setSoLuong(dto.getSoLuong());
        chiTietSanPham.setCanNang(dto.getCanNang());
        chiTietSanPham.setMoTa(dto.getMoTa());

        // Cập nhật trạng thái dựa trên số lượng
        if (dto.getSoLuong() != null && dto.getSoLuong() == 0) {
            chiTietSanPham.setTrangThai("Hết hàng");
        } else {
            chiTietSanPham.setTrangThai("Còn hàng");
        }

        // Cập nhật danh sách hình ảnh
        if (dto.getHinhAnhUrls() != null) {
            // Xóa hình ảnh cũ nếu danh sách hình ảnh mới được truyền vào
            hinhAnhChiTietRepository.deleteByIdChiTietSanPham(id);

            if (!dto.getHinhAnhUrls().isEmpty()) {
                List<HinhAnhChiTiet> hinhAnhChiTiets = dto.getHinhAnhUrls().stream()
                        .map(url -> {
                            HinhAnhChiTiet hinhAnh = new HinhAnhChiTiet();
                            hinhAnh.setUrlImage(url);
                            hinhAnh.setChiTietSanPham(chiTietSanPham);
                            return hinhAnh;
                        })
                        .collect(Collectors.toList());
                hinhAnhChiTietRepository.saveAll(hinhAnhChiTiets);
            }
        }

        return chiTietSanPhamRepository.save(chiTietSanPham);
    }
    @Transactional
    public boolean updateTrangThai(Long id) {
        ChiTietSanPham chiTietSanPham = chiTietSanPhamRepository.findById(id)
                 .orElseThrow(() -> new AppException(404, "Sản phẩm không tồn tại"));
        if (chiTietSanPham.getTrangThai().equals("Còn hàng")) {
            chiTietSanPham.setTrangThai("Hết hàng");
        }else{
            chiTietSanPham.setTrangThai("Còn hàng");
        }
            return true;
    }
}
