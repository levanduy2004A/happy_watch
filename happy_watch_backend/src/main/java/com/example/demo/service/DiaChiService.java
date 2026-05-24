package com.example.demo.service;

import com.example.demo.appException.AppException;
import com.example.demo.model.DiaChi;
import com.example.demo.model.HoaDon;
import com.example.demo.model.NguoiDung;
import com.example.demo.repository.DiaChiRepository;
import com.example.demo.repository.HoaDonRepository;
import com.example.demo.repository.NguoiDungRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import static com.example.demo.jwt.JwtTokenProvider.getCurrentTokenInfo;

@Service
public class DiaChiService {
    @Autowired
    private NguoiDungRepository nguoiDungRepository;

    @Autowired
    private DiaChiRepository diaChiRepository;

    @Autowired
    private HoaDonRepository hoaDonRepository;
    public List<DiaChi> getDiaChiByNguoiDungId(Long idNguoiDung) {
        return diaChiRepository.findByIdNguoiDung(idNguoiDung);
    }

    public DiaChi updateHoaDonWithNguoiDungAndGetFirstDiaChi(Long idHoaDon, Long idNguoiDung) {
        HoaDon hoaDon = hoaDonRepository.findById(idHoaDon)
                .orElseThrow(() -> new AppException(404, "Hóa đơn không tồn tại"));
        NguoiDung nguoiDung = nguoiDungRepository.findById(idNguoiDung)
                .orElseThrow(() -> new AppException(404, "Người dùng không tồn tại"));

        hoaDon.setNguoiDung(nguoiDung);
        hoaDonRepository.save(hoaDon);

        List<DiaChi> diaChis = diaChiRepository.findByIdNguoiDung(idNguoiDung);
        if (diaChis.isEmpty()) {
            DiaChi emptyDiaChi = new DiaChi();
            emptyDiaChi.setTinhThanhPho("");
            emptyDiaChi.setQuanHuyen("");
            emptyDiaChi.setXaPhuongThiTran("");
            emptyDiaChi.setDiaChiCuThe("");
            emptyDiaChi.setDienThoai("");
            return emptyDiaChi;
        }

        return diaChis.get(0);
    }


    public Optional<DiaChi> getDiaChiByNguoiDungIdAndDiaChiId(Long idNguoiDung, Long idDiaChi) {
        return diaChiRepository.findByIdNguoiDungAndIdDiaChi(idNguoiDung, idDiaChi);
    }

    @Transactional
    public DiaChi addDiaChiForNguoiDung(Long idNguoiDung, DiaChi diaChi) {
        NguoiDung nguoiDung = nguoiDungRepository.findById(idNguoiDung)
                .orElseThrow(() -> new AppException(404, "Người dùng không tồn tại với ID: " + idNguoiDung));
        diaChi.setNguoiDung(nguoiDung);
        return diaChiRepository.save(diaChi);
    }

    @Transactional
    public DiaChi addDiaChiForNguoiDungToken(DiaChi diaChi) {
        Map<String, Object> token = getCurrentTokenInfo();
        Long idNguoiDung = ((Integer) token.get("id")).longValue();

        NguoiDung nguoiDung = nguoiDungRepository.findById(idNguoiDung)
                .orElseThrow(() -> new AppException(404, "Người dùng không tồn tại với ID: " + idNguoiDung));
        diaChi.setNguoiDung(nguoiDung);

        diaChi.setMa("");

        return diaChiRepository.save(diaChi);
    }
    public boolean xoaDiaChi(Long id) {
        Optional<DiaChi> diaChiOptional = diaChiRepository.findById(id);

        if (diaChiOptional.isPresent()) {
            diaChiRepository.deleteById(id);
            return true;
        }
        return false;
    }

    @Transactional
    public DiaChi updateDiaChiForNguoiDungToken(DiaChi diaChi) {
        Map<String, Object> token = getCurrentTokenInfo();
        Long idNguoiDung = ((Integer) token.get("id")).longValue();

        NguoiDung nguoiDung = nguoiDungRepository.findById(idNguoiDung)
                .orElseThrow(() -> new AppException(404, "Người dùng không tồn tại với ID: " + idNguoiDung));
        diaChi.setTenNguoiNhan(diaChi.getTenNguoiNhan());
        diaChi.setTinhThanhPho(diaChi.getTinhThanhPho());
        diaChi.setQuanHuyen(diaChi.getQuanHuyen());
        diaChi.setXaPhuongThiTran(diaChi.getXaPhuongThiTran());
        diaChi.setDiaChiCuThe(diaChi.getDiaChiCuThe());
        diaChi.setDienThoai(diaChi.getDienThoai());
        diaChi.setNguoiDung(nguoiDung);
        diaChi.setMa("");

        return diaChiRepository.save(diaChi);
    }
}
