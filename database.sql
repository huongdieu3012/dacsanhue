-- Chay trong phpMyAdmin (XAMPP) de tao database + 8 san pham giong ban Hue Vi
CREATE DATABASE IF NOT EXISTS dac_san_hue CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE dac_san_hue;
CREATE TABLE IF NOT EXISTS products(
 id INT AUTO_INCREMENT PRIMARY KEY, name VARCHAR(255), category VARCHAR(255),
 price BIGINT, description VARCHAR(1000), emoji VARCHAR(50), stock INT);
CREATE TABLE IF NOT EXISTS don_hang(
 id INT AUTO_INCREMENT PRIMARY KEY, customer_name VARCHAR(255), phone VARCHAR(30),
 address VARCHAR(500), total BIGINT, created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP);
DELETE FROM products;
INSERT INTO products(id,name,category,price,description,emoji,stock) VALUES
(1,'Mè Xửng Huế','Quà Huế',35000,'Dẻo thơm vị mè, đậu phộng, đặc sản lâu đời của cố đô.','🍬',100),
(2,'Bánh Bột Lọc Huế','Bánh Huế',45000,'Bánh trong veo, nhân tôm thịt, chấm nước mắm cay ngọt.','🥟',80),
(3,'Tôm Chua Huế','Mắm & Chua',120000,'Tôm chua chua cay, ăn với thịt luộc và rau sống.','🦐',50),
(4,'Mắm Ruốc Huế','Mắm & Chua',65000,'Mắm ruốc đậm đà, nấu bún bò hoặc chấm xoài xanh.','🫙',70),
(5,'Bánh Bèo Huế','Bánh Huế',40000,'Bánh bèo chén mềm mịn, tôm cháy và mỡ hành thơm lừng.','🍽️',60),
(6,'Chè Huế Thập Cẩm','Chè & Trà',35000,'Chè thập cẩm ngọt thanh, đủ vị đậu, sen và thạch.','🍧',70),
(7,'Trà Cung Đình Huế','Chè & Trà',150000,'Trà thảo dược thanh mát theo phong vị cung đình.','🍵',40),
(8,'Hạt Sen Huế','Quà Huế',180000,'Hạt sen bở thơm, nấu chè hoặc hầm gà đều ngon.','🌰',45);
