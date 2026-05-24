package com.example.demo.service;

import com.example.demo.appException.AppException;
import com.example.demo.model.CustomUserDetail;
import com.example.demo.model.NguoiDung;
import com.example.demo.repository.NguoiDungRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Map;

import static com.example.demo.jwt.JwtTokenProvider.getCurrentTokenInfo;

@Service
public class NguoiDungService implements UserDetailsService {
    @Autowired
    private NguoiDungRepository ndr;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        NguoiDung user = ndr.findByUsername(username);
        System.out.println(user + "===aaaaaaaaaaa===");
        if (user == null) {
            throw new UsernameNotFoundException(username);
        }
        return new CustomUserDetail(user);

    }

    public NguoiDung getNguoiDungById() {
        Map<String,Object> token = getCurrentTokenInfo();
        Long idNguoiDung = ((Integer) token.get("id")).longValue();
        return ndr.findById(idNguoiDung)
                .orElseThrow(() -> new EntityNotFoundException("Không tìm thấy người dùng với ID: " + idNguoiDung));
    }
}
