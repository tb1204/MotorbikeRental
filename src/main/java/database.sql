
-- Bảng nhân viên
CREATE TABLE staffs (
                        staff_id VARCHAR(10) PRIMARY KEY,
                        fullname VARCHAR(100) NOT NULL,
                        birthday DATE NOT NULL,
                        gender ENUM('MALE', 'FEMALE') NOT NULL,
                        cccd_front VARCHAR(255),
                        cccd_back VARCHAR(255)
);

-- Bảng phương tiện
CREATE TABLE vehicles (
                          vehicle_id VARCHAR(10) PRIMARY KEY,
                          vehicle_type VARCHAR(20) NOT NULL,
                          name VARCHAR(100) NOT NULL,
                          license_plate VARCHAR(20) NOT NULL UNIQUE,
                          special_feature VARCHAR(100),
                          status ENUM('AVAILABLE', 'RENTED', 'MAINTENANCE') DEFAULT 'AVAILABLE',
                          rental_price DECIMAL(15,2),
                          image_path VARCHAR(255)
);

-- Bảng khách hàng
CREATE TABLE customers (
                           customer_id VARCHAR(10) PRIMARY KEY,
                           fullname VARCHAR(100) NOT NULL,
                           address VARCHAR(512),
                           id_cccd VARCHAR(20) UNIQUE,
                           phone VARCHAR(15),
                           bank_account VARCHAR(30),
                           bank_name VARCHAR(50),
                           cccd_front VARCHAR(255),
                           cccd_back VARCHAR(255),
                           email VARCHAR(100) NOT NULL
);

-- Bảng phiếu thuê
CREATE TABLE rental_receipts (
                                 receipt_id VARCHAR(10) PRIMARY KEY,
                                 rental_date DATE NOT NULL,
                                 customer_id VARCHAR(10) NOT NULL,
                                 vehicle_id VARCHAR(10) NOT NULL,
                                 rental_price DECIMAL(15, 0),
                                 vehicle_type VARCHAR(20),
                                 condition_note VARCHAR(1024),
                                 prepayment DECIMAL(15, 0),
                                 payment_method ENUM('CASH', 'BANKING') DEFAULT 'CASH',
                                 receive_date DATE,
                                 return_date DATE,

                                 FOREIGN KEY (customer_id) REFERENCES customers(customer_id),
                                 FOREIGN KEY (vehicle_id) REFERENCES vehicles(vehicle_id)
);

-- Bảng hóa đơn
CREATE TABLE invoices (
                          invoice_id VARCHAR(10) PRIMARY KEY,
                          invoice_date DATE NOT NULL,
                          rental_id VARCHAR(10),
                          customer_id VARCHAR(10),
                          staff_id VARCHAR(10),
                          payment_method ENUM('CASH', 'BANKING') DEFAULT 'CASH',
                          prepayment DECIMAL(15,0),
                          additional_fee DECIMAL(15,0),
                          reason VARCHAR(1024),
                          rental_price DECIMAL(15,0),


                          FOREIGN KEY (rental_id) REFERENCES rental_receipts(receipt_id),
                          FOREIGN KEY (customer_id) REFERENCES customers(customer_id),
                          FOREIGN KEY (staff_id) REFERENCES staffs(staff_id)
);

-- Bảng tài khoản đăng nhập
CREATE TABLE login_accounts (
                                staff_id VARCHAR(10) PRIMARY KEY,
                                username VARCHAR(50) NOT NULL UNIQUE,
                                password VARCHAR(100) NOT NULL,
                                role ENUM('ADMIN', 'EMPLOYEE') NOT NULL,

                                FOREIGN KEY (staff_id) REFERENCES staffs(staff_id)
);

-- Dữ liệu mẫu: Nhân viên Admin + Tài khoản admin
INSERT INTO staffs (staff_id, fullname, birthday, gender)
VALUES ('nv01', 'Admin');

INSERT INTO login_accounts (staff_id, username, password, role)
VALUES ('nv01', 'admin', 'admin@123', 'ADMIN');