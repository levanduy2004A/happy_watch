package com.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
public class LichSuTrangThaiDTO {
    private Long id;
    private String ma;
    private String trangThaiDaLuu;
    private LocalDateTime ngayChinhSua;
    private String nguoiChinhSua;//id_nhan_vien
    private String ghiChu;

    public LichSuTrangThaiDTO(Long id, String ma, String trangThaiDaLuu, LocalDateTime  ngayChinhSua,String nguoiChinhSua, String ghiChu) {
        this.id = id;
        this.ma = ma;
        this.trangThaiDaLuu = trangThaiDaLuu;
        this.ngayChinhSua = ngayChinhSua;
        this.nguoiChinhSua = nguoiChinhSua;
        this.ghiChu = ghiChu;
    }
}

