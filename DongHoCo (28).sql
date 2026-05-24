CREATE DATABASE DongHoCo
GO
USE DongHoCo

-- T?o b?ng Mau_sac
CREATE TABLE mau_sac (
    Id INT PRIMARY KEY IDENTITY(1,1),
    Ma NVARCHAR(50) NOT NULL,
    Ten NVARCHAR(100) NOT NULL
);

-- T?o b?ng Loai_may
CREATE TABLE loai_may (
    Id INT PRIMARY KEY IDENTITY(1,1),
    Ma NVARCHAR(50) NOT NULL,
    Ten NVARCHAR(100) NOT NULL
);

-- T?o b?ng Chat_lieu_vo
CREATE TABLE chat_lieu_vo (
    Id INT PRIMARY KEY IDENTITY(1,1),
    Ma NVARCHAR(50) NOT NULL,
    Ten NVARCHAR(100) NOT NULL
);

-- T?o b?ng Chat_lieu_day
CREATE TABLE chat_lieu_day (
    Id INT PRIMARY KEY IDENTITY(1,1),
    Ma NVARCHAR(50) NOT NULL,
    Ten NVARCHAR(100) NOT NULL
);

-- T?o b?ng Loai_kinh
CREATE TABLE loai_kinh (
    Id INT PRIMARY KEY IDENTITY(1,1),
    Ma NVARCHAR(50) NOT NULL,
    Ten NVARCHAR(100) NOT NULL
);

-- T?o b?ng Khuyen_mai
CREATE TABLE khuyen_mai (
    Id INT PRIMARY KEY IDENTITY(1,1),
    Ma NVARCHAR(50),
    Mo_ta NVARCHAR(MAX),
    Loai_khuyen_mai NVARCHAR(100),
    Phan_tram_giam_gia FLOAT,
    So_tien_giam MONEY,
    Ngay_bat_dau DATETIME,
    Ngay_ket_thuc DATETIME,
    Dieu_kien NVARCHAR(MAX),
	trang_thai Nvarchar(50)
);

-- T?o b?ng Thuong_hieu (Brand)
CREATE TABLE thuong_hieu (
    Id INT PRIMARY KEY IDENTITY(1,1),
    Ma NVARCHAR(50),
    Ten NVARCHAR(100),
    Logo NVARCHAR(MAX)
);

CREATE TABLE hinh_dang (
    Id INT PRIMARY KEY IDENTITY(1,1),
    Ma NVARCHAR(50),
    Ten NVARCHAR(10)
);

CREATE TABLE gioi_tinh (
    Id INT PRIMARY KEY IDENTITY(1,1),
    Ma NVARCHAR(50),
    Ten NVARCHAR(10)
);

-- T?o b?ng San_pham (Product)
CREATE TABLE san_pham (
    Id INT PRIMARY KEY IDENTITY(1,1),
    Ma NVARCHAR(50),
    Ten NVARCHAR(100),
    Created_at DATETIME DEFAULT GETDATE(),
    Updated_at DATETIME DEFAULT GETDATE(),
    Id_thuong_hieu INT FOREIGN KEY REFERENCES Thuong_hieu(Id),
    Mo_ta NVARCHAR(MAX),
	trang_thai Nvarchar(50),
	Id_gioi_tinh INT FOREIGN KEY REFERENCES gioi_tinh(Id)
);
-- T?o b?ng Chi_tiet_san_pham (Product_details)
CREATE TABLE chi_tiet_san_pham (
    Id INT PRIMARY KEY IDENTITY(1,1),
    Ma NVARCHAR(50),
	Gia MONEY,
	gia_sau_giam money,
    Id_san_pham INT FOREIGN KEY REFERENCES San_pham(Id),
    Id_mau_sac INT FOREIGN KEY REFERENCES Mau_sac(Id),
    Id_loai_may INT FOREIGN KEY REFERENCES Loai_may(Id),
    Id_chat_lieu_vo INT FOREIGN KEY REFERENCES Chat_lieu_vo(Id),
    Id_chat_lieu_day INT FOREIGN KEY REFERENCES Chat_lieu_day(Id),
    Kich_thuoc NVARCHAR(50),
    Chong_nuoc NVARCHAR(50),
    Id_loai_kinh INT FOREIGN KEY REFERENCES Loai_kinh(Id),
    Xuat_xu NVARCHAR(100),
    Bao_hanh NVARCHAR(50),
	Id_hinh_dang INT FOREIGN KEY REFERENCES hinh_dang(Id),
	so_luong int,
	can_nang int,
	mo_ta nvarchar(max),
	Id_khuyen_mai INT FOREIGN KEY REFERENCES Khuyen_mai(Id),
	trang_thai Nvarchar(50)
);

-- T?o b?ng Hinh_anh (Image)
CREATE TABLE hinh_anh (
    Id INT PRIMARY KEY IDENTITY(1,1),
    Url_image NVARCHAR(MAX),
    Id_san_pham INT FOREIGN KEY REFERENCES San_pham(Id)
);

CREATE TABLE hinh_anh_chi_tiet (
    Id INT PRIMARY KEY IDENTITY(1,1),
    Url_image NVARCHAR(MAX),
    Id_chi_tiet_san_pham INT FOREIGN KEY REFERENCES chi_tiet_San_pham(Id)
);

-- T?o b?ng Vai_tro (Role)
CREATE TABLE vai_tro (
    Id INT PRIMARY KEY IDENTITY(1,1),
    Ten_vai_tro NVARCHAR(100)
);

-- T?o b?ng Nguoi_dung (User)
CREATE TABLE nguoi_dung (
    Id INT PRIMARY KEY IDENTITY(1,1),
    Ma NVARCHAR(50),
    Avatar NVARCHAR(MAX),
    Ten NVARCHAR(100),
	Dien_thoai nvarchar(10),
    Username NVARCHAR(100) ,
    Password NVARCHAR(100) ,
	Id_vai_tro INT FOREIGN KEY REFERENCES vai_tro(Id),
	gioi_tinh Nvarchar(50) not null,
	email nvarchar(50),
	trang_thai bit
);

-- T?o b?ng Dia_chi
CREATE TABLE dia_chi (
    Id INT PRIMARY KEY IDENTITY(1,1),
    Ma NVARCHAR(50) NOT NULL,
	ten_nguoi_nhan nvarchar(50),
    tinh_thanh_pho Nvarchar(50),
	quan_huyen Nvarchar(50),
	xa_phuong_thi_tran Nvarchar(50),
	dia_chi_cu_the NVARCHAR(Max),
	Dien_thoai NVARCHAR(15),
	Id_nguoi_dung INT FOREIGN KEY REFERENCES nguoi_dung(Id)
);

-- T?o b?ng Gio_hang (Cart)
CREATE TABLE gio_hang (
    Id INT PRIMARY KEY IDENTITY(1,1),
    Ma NVARCHAR(50),
    Tong_gia MONEY,
    Id_nguoi_dung INT FOREIGN KEY REFERENCES Nguoi_dung(Id),
    Tong_so_luong INT
);

-- T?o b?ng Chi_tiet_gio_hang (Cart_details)
CREATE TABLE chi_tiet_gio_hang (
    Id INT PRIMARY KEY IDENTITY(1,1),
    Id_san_pham_chi_tiet INT FOREIGN KEY REFERENCES Chi_tiet_san_pham(Id),
    Id_gio_hang INT FOREIGN KEY REFERENCES Gio_hang(Id),
    So_luong INT,
    Gia_tung_san_pham MONEY
);

CREATE TABLE thanh_toan (
    Id INT PRIMARY KEY IDENTITY(1,1),
    Ma NVARCHAR(50),
    Phuong_thuc NVARCHAR(50),
    so_tien money,
	ma_giao_dich nvarchar(50),
	ngay_thanh_toan datetime,
	id_nhan_vien INT FOREIGN KEY REFERENCES Nguoi_dung(Id)
);
create table khuyen_mai_hoa_don(
    Id INT PRIMARY KEY IDENTITY(1,1),
    Ma NVARCHAR(50),
    Ten NVARCHAR(100),
    Loai_khuyen_mai NVARCHAR(100),
    Phan_tram_giam_gia FLOAT,
    So_tien_giam MONEY,
    Ngay_bat_dau DATETIME,
    Ngay_ket_thuc DATETIME,
    So_luong INT,
    Dieu_kien NVARCHAR(MAX),
	khuyen_mai_tu_gia money,
	trang_thai nvarchar(100),
   Loai_ap_dung NVARCHAR(50)
)

CREATE TABLE khuyen_mai_nguoi_dung (
    Id INT PRIMARY KEY IDENTITY(1,1),
    Id_khuyen_mai INT FOREIGN KEY REFERENCES khuyen_mai_hoa_don(Id),
    Id_nguoi_dung INT FOREIGN KEY REFERENCES nguoi_dung(Id)
);
-- T?o b?ng Hoa_don (Invoice)
CREATE TABLE hoa_don (
    Id INT PRIMARY KEY IDENTITY(1,1),
    Ma NVARCHAR(50),
    Id_nguoi_dung INT FOREIGN KEY REFERENCES Nguoi_dung(Id),
    Ten_nguoi_nhan NVARCHAR(100),
    Gia MONEY,
    tinh_thanh_pho Nvarchar(max),
	quan_huyen Nvarchar(max),
	xa_phuong_thi_tran Nvarchar(max),
	dia_chi_cu_the NVARCHAR(Max),
	Dien_thoai NVARCHAR(max),
	Email Nvarchar(max),
    Ngay_tao DATETIME DEFAULT GETDATE(),
	tong_can_nang int,
	phi_ship money,
    Trang_thai NVARCHAR(50),
	loai_hoa_don nvarchar(50),
	hien_thi int,
	id_thanh_toan INT FOREIGN KEY REFERENCES thanh_toan(Id),
	id_nhan_vien INT FOREIGN KEY REFERENCES nguoi_dung(Id),
	id_khuyen_mai_hoa_don INT FOREIGN KEY REFERENCES khuyen_mai_hoa_don(Id)
);

CREATE TABLE lich_su_trang_thai (
    Id INT PRIMARY KEY IDENTITY(1,1),
    Ma NVARCHAR(50),
    trang_thai_da_luu NVARCHAR(50),
	ngay_chinh_sua DATETIME,
    ghi_chu Nvarchar(255),
	Id_hoa_don INT FOREIGN KEY REFERENCES Hoa_don(Id),
	Id_nhan_vien INT FOREIGN KEY REFERENCES nguoi_dung(Id)
);
-- T?o b?ng Chi_tiet_hoa_don (Invoice_details)
CREATE TABLE chi_tiet_hoa_don (
    Id INT PRIMARY KEY IDENTITY(1,1),
    Id_hoa_don INT FOREIGN KEY REFERENCES Hoa_don(Id),
    Id_chi_tiet_san_pham INT FOREIGN KEY REFERENCES Chi_tiet_san_pham(Id),
    So_luong INT,
	can_nang Int,
    Gia_tung_san_pham MONEY
);


CREATE TABLE tra_hang (
    Id INT PRIMARY KEY IDENTITY(1,1),
    ma_tra_hang NVARCHAR(50),
    id_hoa_don INT FOREIGN KEY REFERENCES hoa_don(Id),
	ngay_tra_hang DateTime,
    id_nguoi_dung INT FOREIGN KEY REFERENCES Nguoi_dung(Id),
	id_nhan_vien INT FOREIGN KEY REFERENCES Nguoi_dung(Id),
	ghi_chu NVARCHAR(255),
	tong_gia_tri_hoan money,
	trang_thai nvarchar(50)
);

CREATE TABLE chi_tiet_tra_hang (
    Id INT PRIMARY KEY IDENTITY(1,1),
    id_tra_hang INT FOREIGN KEY REFERENCES tra_hang(Id),
    id_chi_tiet_san_pham INT FOREIGN KEY REFERENCES chi_tiet_san_pham(Id),
	so_luong_tra int,
	ghi_chu NVARCHAR(255),
	gia_tri_hoan money
);

-- Insert dữ liệu vào bảng Mau_sac
INSERT INTO mau_sac (Ma, Ten) VALUES 
('MS01', N'Đỏ'), 
('MS02', N'Xanh'), 
('MS03', N'Đen');


-- Insert dữ liệu vào bảng Loai_may
INSERT INTO loai_may (Ma, Ten) VALUES 
('LM01', N'Automatic'), 
('LM02', N'Quartz'), 
('LM03', N'Chronograph');


INSERT INTO chat_lieu_vo (Ma, Ten) VALUES 
('CLV01', N'Thép không gỉ'), 
('CLV02', N'Nhôm'), 
('CLV03', N'Nhựa');

INSERT INTO chat_lieu_day (Ma, Ten) VALUES 
('CLD01', N'Da'), 
('CLD02', N'Thép'), 
('CLD03', N'Vải');


INSERT INTO loai_kinh (Ma, Ten) VALUES 
('LK01', N'Kính sapphire'), 
('LK02', N'Kính khoáng'), 
('LK03', N'Kính nhựa');

INSERT INTO khuyen_mai (Ma, Mo_ta, Loai_khuyen_mai, Phan_tram_giam_gia, So_tien_giam, Ngay_bat_dau, Ngay_ket_thuc, Dieu_kien, trang_thai) VALUES 
('KM01', N'Giảm giá 10%', N'phan tram', 10, NULL, '2024-01-01', '2024-12-31', N'Áp dụng cho tất cả sản phẩm', N'Đang diễn ra'),
('KM02', N'Giảm 100,000 VND', N'so tien', NULL, 100000, '2024-02-01', '2024-06-30', N'', N'Đang diễn ra'),
('KM03', N'Giảm giá mùa hè', N'phan tram', 15, NULL, '2024-05-01', '2024-08-31', N'Áp dụng cho sản phẩm chọn lọc', N'Đang diễn ra');

INSERT INTO thuong_hieu (Ma, Ten, Logo) VALUES 
('TH01', N'Rolex', 'logo1.png'), 
('TH02', N'Casio', 'logo2.png'), 
('TH03', N'Seiko', 'logo3.png');

INSERT INTO hinh_dang (Ma, Ten) VALUES 
('HD01', N'Tròn'), 
('HD02', N'Vuông'), 
('HD03', N'Chữ nhật');

INSERT INTO gioi_tinh (Ma, Ten) VALUES 
('GT01', N'Nam'), 
('GT02', N'Nữ'), 
('GT03', N'Unisex');



INSERT INTO vai_tro (Ten_vai_tro)
VALUES 
(N'Admin'),
(N'Nhân viên'),
(N'Khách hàng'),
(N'Khách lẻ');

-- Insert vào bảng nguoi_dung
INSERT INTO nguoi_dung (Ma, Avatar, Ten, Dien_thoai, Username, Password, Id_vai_tro, gioi_tinh, email, trang_thai) 
VALUES 
('ND01', 'avatar1.jpg', N'Khách lẻ', '', 'khachle', '123456', 4, N'All', 'nguyenvana@gmail.com', 1),
('ND02', 'avatar1.jpg', N'Lê Văn Duy', '0901234567', 'duy1', '123456', 3, N'Nam', 'Duy@gmail.com', 1),
('ND03', 'avatar1.jpg', N'Thịnh', '0914445678', 'Thinh1', '123456', 3, N'Nam', 'Duy@gmail.com', 1),
('ND04', 'avatar1.jpg', N'Trung', '0912345679', 'trung', '123456', 3, N'Nam', 'Trung@gmail.com', 1),
('ND05', 'avatar1.jpg', N'Đức', '0912345682', 'duc', '123456', 3, N'Nam', 'Duc@gmail.com', 1); 
-- Insert vào bảng dia_chi cho khách lẻ
INSERT INTO dia_chi (Ma, tinh_thanh_pho, quan_huyen, xa_phuong_thi_tran, dia_chi_cu_the, Dien_thoai, Id_nguoi_dung)
VALUES 
('DC01', '', '', '', N'Tại cửa hàng', '', 1);

-- Insert địa chỉ thật cho các người dùng khác (ND02 đến ND05)
INSERT INTO dia_chi (Ma, ten_nguoi_nhan, tinh_thanh_pho, quan_huyen, xa_phuong_thi_tran, dia_chi_cu_the, Dien_thoai, Id_nguoi_dung)
VALUES
-- Địa chỉ cho ND02
('DC02', N'Lê Văn Duy', N'Hà Nội', N'Quận Cầu Giấy', N'Phường Dịch Vọng', N'123 Đường ABC', '0901234567', 2),
('DC03', N'Lê Văn Duy', N'Hà Nội', N'Huyện Thường Tín', N'Xã Vân Tảo', N'45 Đường XYZ', '0901234567', 2),

-- Địa chỉ cho ND03
('DC04', N'Thịnh', N'Cần Thơ', N'Huyện Cờ Đỏ', N'Xã Trung An', N'10A Nguyễn Huệ', '0914445678', 3),
('DC05', N'Thịnh', N'Vĩnh Phúc', N'Huyện Yên Lạc', N'Xã Văn Tiến', N'18C Đường Lý Chính Thắng', '0914445678', 3),

-- Địa chỉ cho ND04
('DC06', N'Trung', N'Đà Nẵng', N'Huyện Hòa Vang', N'Xã Hòa Sơn', N'25 Nguyễn Văn Linh', '0912345679', 4),
('DC07', N'Trung', N'Đà Nẵng', N'Quận Cẩm Lệ', N'Phường Hòa An', N'80 Lê Duẩn', '0912345679', 4),

-- Địa chỉ cho ND05
('DC08', N'Đức', N'Hà Nội', N'Huyện Thạch Thất', N'Xã Tân Xã', N'32 Võ Văn Kiệt', '0912345682', 5),
('DC09', N'Đức', N'Hà Nội', N'Huyện Ba Vì', N'Xã Yên Bài', N'15 Trần Quang Khải', '0912345682', 5);

-- Insert dữ liệu vào bảng Thanh_toan

INSERT INTO khuyen_mai_hoa_don (Ma, Ten, Loai_khuyen_mai, Phan_tram_giam_gia, So_tien_giam, Ngay_bat_dau, Ngay_ket_thuc, So_luong, Dieu_kien, khuyen_mai_tu_gia, trang_thai,Loai_ap_dung)
VALUES 
('KMHD01', N'Giảm giá 10% HĐ', N'phan tram', 10, NULL, '2024-01-01', '2024-01-31', 100, N'Áp dụng cho đơn hàng trên 50.000', 50000, N'Đang diễn ra',N'TOAN_BO'),
('KMHD02', N'Giảm 100k HĐ', N'so tien', NULL, 100000, '2024-02-01', '2024-02-28', 50, N'Áp dụng cho đơn hàng trên 300.000', 300000, N'Đang diễn ra',N'TOAN_BO');


ALTER TABLE mau_sac
ALTER COLUMN Ma nvarchar(200) NULL;

ALTER TABLE hinh_dang
ALTER COLUMN ten nvarchar(200) NULL;

ALTER TABLE loai_may
ALTER COLUMN Ma nvarchar(200) NULL;

ALTER TABLE chat_lieu_vo
ALTER COLUMN Ma nvarchar(200) NULL;

ALTER TABLE chat_lieu_day
ALTER COLUMN Ma nvarchar(200) NULL;

ALTER TABLE loai_kinh
ALTER COLUMN Ma nvarchar(200) NULL;
select * from lich_su_trang_thai
SELECT * FROM chat_lieu_day
SELECT * FROM chat_lieu_vo
SELECT * FROM gio_hang
SELECT * FROM chi_tiet_gio_hang
SELECT * FROM lich_su_trang_thai
SELECT * FROM hoa_don
SELECT * FROM chi_tiet_hoa_don 
SELECT * FROM thanh_toan
SELECT * FROM hinh_anh_chi_tiet
SELECT * FROM san_pham
SELECT * FROM chi_tiet_san_pham 
SELECT * FROM khuyen_mai
SELECT * FROM nguoi_dung
SELECT * FROM hinh_anh
SELECT * FROM khuyen_mai_hoa_don
SELECT * FROM loai_kinh
SELECT * FROM loai_may
SELECT * FROM mau_sac
SELECT * FROM dia_chi
SELECT * FROM thuong_hieu
SELECT * FROM vai_tro
SELECT * FROM hinh_dang
SELECT * FROM hoa_don 
SELECT * FROM chi_tiet_hoa_don 
SELECT * FROM tra_hang 
SELECT * FROM chi_tiet_tra_hang