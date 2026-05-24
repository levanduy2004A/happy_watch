package com.example.demo.controller;

import com.example.demo.model.*;
import com.example.demo.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/combobox")
public class ComboboxController {
    @Autowired
    private ThuongHieuRepository thuongHieuRepository;

    @Autowired
    private MauSacRepository mauSacRepository;

    @Autowired
    private HinhDangRepository hinhDangRepository;

    @Autowired
    private LoaiMayRepository loaiMayRepository;

    @Autowired
    private ChatLieuVoRepository chatLieuVoRepository;

    @Autowired
    private ChatLieuDayRepository chatLieuDayRepository;

    @Autowired
    private LoaiKinhRepository loaiKinhRepository;

    @GetMapping("/thuong-hieu")
    public ResponseEntity<List<String>> getAllThuongHieu() {
        List<String> thuongHieuNames = thuongHieuRepository.findAll()
                .stream()
                .map(ThuongHieu::getTen)
                .collect(Collectors.toList());
        return ResponseEntity.ok(thuongHieuNames);
    }

    // API lấy danh sách màu sắc
    @GetMapping("/mau-sac")
    public ResponseEntity<List<String>> getAllMauSac() {
        List<String> mauSacNames = mauSacRepository.findAll()
                .stream()
                .map(MauSac::getTen)
                .collect(Collectors.toList());
        return ResponseEntity.ok(mauSacNames);
    }

    // API lấy danh sách hình dáng
    @GetMapping("/hinh-dang")
    public ResponseEntity<List<String>> getAllHinhDang() {
        List<String> hinhDangNames = hinhDangRepository.findAll()
                .stream()
                .map(HinhDang::getTen)
                .collect(Collectors.toList());
        return ResponseEntity.ok(hinhDangNames);
    }

    // API lấy danh sách loại máy
    @GetMapping("/loai-may")
    public ResponseEntity<List<String>> getAllLoaiMay() {
        List<String> loaiMayNames = loaiMayRepository.findAll()
                .stream()
                .map(LoaiMay::getTen)
                .collect(Collectors.toList());
        return ResponseEntity.ok(loaiMayNames);
    }

    // API lấy danh sách chất liệu vỏ
    @GetMapping("/chat-lieu-vo")
    public ResponseEntity<List<String>> getAllChatLieuVo() {
        List<String> chatLieuVoNames = chatLieuVoRepository.findAll()
                .stream()
                .map(ChatLieuVo::getTen)
                .collect(Collectors.toList());
        return ResponseEntity.ok(chatLieuVoNames);
    }

    // API lấy danh sách chất liệu dây
    @GetMapping("/chat-lieu-day")
    public ResponseEntity<List<String>> getAllChatLieuDay() {
        List<String> chatLieuDayNames = chatLieuDayRepository.findAll()
                .stream()
                .map(ChatLieuDay::getTen)
                .collect(Collectors.toList());
        return ResponseEntity.ok(chatLieuDayNames);
    }

    // API lấy danh sách loại kính
    @GetMapping("/loai-kinh")
    public ResponseEntity<List<String>> getAllLoaiKinh() {
        List<String> loaiKinhNames = loaiKinhRepository.findAll()
                .stream()
                .map(LoaiKinh::getTen)
                .collect(Collectors.toList());
        return ResponseEntity.ok(loaiKinhNames);
    }
}
