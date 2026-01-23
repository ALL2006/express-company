-- 创建数据库
CREATE DATABASE IF NOT EXISTS delivery_system DEFAULT CHARACTER SET utf8mb4;

USE delivery_system;

-- 用户表
DROP TABLE IF EXISTS sys_user;
CREATE TABLE sys_user (
    id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(50) NOT NULL,
    nickname VARCHAR(50)
);

-- 快递公司表
DROP TABLE IF EXISTS sys_company;
CREATE TABLE sys_company (
    id INT PRIMARY KEY AUTO_INCREMENT,
    company_name VARCHAR(50) NOT NULL
);

-- 快递表
DROP TABLE IF EXISTS sys_delivery;
CREATE TABLE sys_delivery (
    id INT PRIMARY KEY AUTO_INCREMENT,
    delivery_name VARCHAR(100) NOT NULL,
    user_id INT NOT NULL,
    company_id INT NOT NULL,
    phone VARCHAR(20),
    address VARCHAR(200),
    send_time DATETIME,
    state INT DEFAULT 0 COMMENT '0-未签收, 1-已签收',
    FOREIGN KEY (user_id) REFERENCES sys_user(id),
    FOREIGN KEY (company_id) REFERENCES sys_company(id)
);

-- 插入测试用户 (密码: 123456 的 MD5)
INSERT INTO sys_user (username, password, nickname) VALUES
('admin', 'e10adc3949ba59abbe56e057f20f883e', '管理员'),
('test01', 'e10adc3949ba59abbe56e057f20f883e', '测试用户01'),
('test02', 'e10adc3949ba59abbe56e057f20f883e', '测试用户02');

-- 插入快递公司
INSERT INTO sys_company (company_name) VALUES
('申通快递'),
('圆通快递'),
('韵达快递');

-- 插入测试快递数据
INSERT INTO sys_delivery (delivery_name, user_id, company_id, phone, address, send_time, state) VALUES
('张三的包裹', 1, 1, '13800138001', '北京市朝阳区', '2025-01-20 10:30:00', 1),
('李四的文件', 1, 2, '13800138002', '上海市浦东新区', '2025-01-21 14:20:00', 0),
('王五的快递', 2, 3, '13800138003', '广州市天河区', '2025-01-22 09:15:00', 1);
