package com.example.demo.service;

import com.example.demo.appException.AppException;
import com.example.demo.configure.WebSecurityConfig;
import com.example.demo.dto.NguoiDungRegisterDTO;
import com.example.demo.dto.tokenDTO;
import com.example.demo.jwt.JwtTokenProvider;
import com.example.demo.model.CustomUserDetail;
import com.example.demo.model.NguoiDung;
import com.example.demo.repository.NguoiDungRepository;
import com.example.demo.ultil.NguoiDungUltil;
import com.example.demo.ultil.hashPassword;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.Map;

@Service
public class UserService {
    @Autowired
    private NguoiDungRepository ndr;
    @Autowired
    private NguoiDungUltil ndu;
    @Autowired
    private JwtTokenProvider jwt;
    @Autowired
    private hashPassword hashPassword;

    public tokenDTO registerUser(Map<String, Object> nguoiDungData) {
        NguoiDungRegisterDTO nguoiDungRegisterDTO = new NguoiDungRegisterDTO(
                (String) nguoiDungData.get("ten"),
                (String) nguoiDungData.get("username"),
                (String) nguoiDungData.get("password"),
                (String) nguoiDungData.get("gioiTinh")
        );
        if (Arrays.asList((String) nguoiDungData.get("ten"),
                (String) nguoiDungData.get("username"),
                (String) nguoiDungData.get("password")).stream().anyMatch(item -> item == null)) {
            throw new AppException(400, "Thông tin người dùng không hợp lệ");
        }
        if (nguoiDungRegisterDTO != null) {
            if (ndu.checkTrungMatKhau(nguoiDungRegisterDTO.getPassword(), (String) nguoiDungData.get("confirm_password"))) {
                if (ndu.checkNguoiDungDaDangKy(nguoiDungRegisterDTO.getUsername())) {
                    NguoiDung nd = new NguoiDung(nguoiDungRegisterDTO);
                    nd.setPassword(hashPassword.passwordEncoder().encode(nd.getPassword()));
                    NguoiDung nguoiDungDangKi = ndr.save(nd);
                    String access_token = jwt.generateToken(new CustomUserDetail(nguoiDungDangKi));
                    return new tokenDTO(access_token);
                } else {
                    throw new AppException(409, "Người dùng đã tồn tại");
                }
            } else {
                throw new AppException(401, "Lỗi mật khẩu");
            }
        }

        throw new AppException(400, "Thông tin người dùng không hợp lệ");
    }

    public tokenDTO loginUser(Map<String, Object> nguoiDungData) {
        if (Arrays.asList((String) nguoiDungData.get("username"),
                (String) nguoiDungData.get("password")).stream().anyMatch(item -> item == null)) {
            throw new AppException(400, "Thông tin người dùng không hợp lệ");
        }
        NguoiDung nguoiDung = ndr.findByUsername((String) nguoiDungData.get("username"));
        if (nguoiDung != null) {
            // So sánh mật khẩu đã nhập với mật khẩu đã lưu trong cơ sở dữ liệu
            if (hashPassword.passwordEncoder().matches((String) nguoiDungData.get("password"), nguoiDung.getPassword())) {
                // Tạo access_token nếu mật khẩu khớp
                String access_token = jwt.loginGenarateToken(new CustomUserDetail(nguoiDung));
                return new tokenDTO(access_token);
            } else {
                // Ném ngoại lệ nếu mật khẩu không khớp
                throw new AppException(401, "Sai mật khẩu");
            }
        }else {
            throw new AppException(404, "Người dùng không tồn tại");
        }
    }

    public void changePassword(Map<String, Object> passwordData) {
        String token = JwtTokenProvider.getTokenFromRequest();
        Integer id = (int) JwtTokenProvider.getTokenInfo(token).get("id");
        NguoiDung user = ndr.findById((long)id).orElse(null);
        String pwd = (String) passwordData.get("password");
        String newPwd = (String) passwordData.get("newPassword");
        if(user != null){
            if(hashPassword.passwordEncoder().matches(pwd, user.getPassword())){
                user.setPassword(hashPassword.passwordEncoder().encode(newPwd));
                ndr.save(user);
            }else {
                throw new AppException(401, "Sai mật khẩu");
            }
    }
}

}
