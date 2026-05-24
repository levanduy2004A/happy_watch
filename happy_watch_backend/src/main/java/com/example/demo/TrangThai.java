package com.example.demo;
public enum TrangThai {
    DANG_CHO("Pending Payment", "Đang chờ xác nhận",1),
    DA_XAC_NHAN("Confirmed", "Đã xác nhận",2),
    CHO_GIAO_HANG("Awaiting Shipment", "Chờ giao hàng",3),
    DANG_GIAO_HANG("In Transit", "Đang giao hàng",4),
    DA_GIAO("Delivered", "Đã giao",5),
    DA_THANH_TOAN("Paid", "Đã thanh toán",6),
    HOAN_THANH("Completed", "Hoàn thành",7),
    DA_HOAN("Returned", "Đã Hoàn Trả Hàng",9),
    DA_HUY ("Cancelled", "Đã Hủy",10);
    private final String description;
    private final String moTa;
    private final Integer thuTu;

    TrangThai(String description, String moTa, Integer thuTu) {
        this.description = description;
        this.moTa = moTa;
        this.thuTu = thuTu;
    }
    public String getDescription() {
        return description;
    }

    public String getMoTa() {
        return moTa;
    }
    public Integer getThuTu() {
        return thuTu;
    }
    public static TrangThai fromDescription(String description) {
        for (TrangThai trangThai : TrangThai.values()) {
            if (trangThai.getDescription().equalsIgnoreCase(description) || trangThai.getMoTa().equalsIgnoreCase(description)) {
                return trangThai;
            }
        }
        throw new IllegalArgumentException("Trạng thái không hợp lệ: " + description);
    }
    public static TrangThai fromMoTa(String moTa) {
        for (TrangThai trangThai : TrangThai.values()) {
            if (trangThai.getMoTa().equalsIgnoreCase(moTa)) {
                return trangThai;
            }
        }
        throw new IllegalArgumentException("Mô tả không hợp lệ: " + moTa);
    }
}

