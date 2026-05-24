package com.example.demo.service;

import com.example.demo.dto.NguoiDungDTO;
import com.example.demo.model.NguoiDung;
import com.example.demo.repository.NguoiDungRepository;
import com.example.demo.repository.VaiTroRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class KhachHangService {
    @Autowired
    private NguoiDungRepository nguoiDungRepository;
    @Autowired
    private VaiTroRepository vaiTroRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;

    public List<NguoiDungDTO> getAllCustomersWithPhone() {
        List<NguoiDungDTO> nguoiDungDTOs = nguoiDungRepository.findAllKhachHangWithPhone();
        return nguoiDungDTOs;
    }

    public List<NguoiDung> getAllCustomers() {
        return nguoiDungRepository.findAll().stream().filter(kh -> kh.getVaiTro().getId() == 3).toList();
    }

    public Optional<NguoiDung> getCustomerById(Long id) {
        return nguoiDungRepository.findById(id);
    }

    public NguoiDung addCustomer(NguoiDung nguoiDung) {
        String encryptPassword = passwordEncoder.encode(nguoiDung.getPassword());
        NguoiDung newCustomer = new NguoiDung();
        newCustomer.setMa(nguoiDung.getMa());
        newCustomer.setTen(nguoiDung.getTen());
        newCustomer.setAvatar(nguoiDung.getAvatar());
        newCustomer.setUsername(nguoiDung.getUsername());
        newCustomer.setDienThoai(nguoiDung.getDienThoai());
        newCustomer.setPassword(encryptPassword);
        newCustomer.setGioiTinh(nguoiDung.getGioiTinh());
        newCustomer.setTrangThai(nguoiDung.isTrangThai());
        newCustomer.setEmail(nguoiDung.getEmail());
        newCustomer.setVaiTro(vaiTroRepository.findById(3L).get());
        return nguoiDungRepository.save(newCustomer);
    }

    public Optional<NguoiDung> updateCustomer(Long id, NguoiDung nguoiDung) {
        return nguoiDungRepository.findById(id).map(existingCustomer -> {
            existingCustomer.setMa(nguoiDung.getMa());
            existingCustomer.setTen(nguoiDung.getTen());
            existingCustomer.setAvatar(nguoiDung.getAvatar());
            existingCustomer.setDienThoai(nguoiDung.getDienThoai());
            // Kiểm tra mật khẩu trước khi mã hóa
            if (nguoiDung.getPassword() != null && !nguoiDung.getPassword().isEmpty()) {
                String encryptPassword = passwordEncoder.encode(nguoiDung.getPassword());
                existingCustomer.setPassword(encryptPassword);
            }
            existingCustomer.setGioiTinh(nguoiDung.getGioiTinh());
            existingCustomer.setTrangThai(nguoiDung.isTrangThai());
            existingCustomer.setEmail(nguoiDung.getEmail());
            return nguoiDungRepository.save(existingCustomer);
        });
    }


    public Optional<NguoiDung> deleteCustomer(Long id) {
        return nguoiDungRepository.findById(id).map(customer -> {
            nguoiDungRepository.delete(customer);
            return customer;
        });
    }
}
