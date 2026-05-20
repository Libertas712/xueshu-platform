-- 创建数据库
CREATE DATABASE IF NOT EXISTS xueshu DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE xueshu;

-- 用户表（如果JPA没有自动创建，可以手动执行）
CREATE TABLE IF NOT EXISTS users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    phone VARCHAR(20),
    email VARCHAR(100),
    nickname VARCHAR(50),
    avatar VARCHAR(255),
    student_id VARCHAR(20),
    school VARCHAR(100),
    major VARCHAR(100),
    credit_score INT DEFAULT 100,
    status TINYINT DEFAULT 1,
    created_at DATETIME,
    updated_at DATETIME
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 图书表
CREATE TABLE IF NOT EXISTS books (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    seller_id BIGINT NOT NULL,
    title VARCHAR(200) NOT NULL,
    author VARCHAR(100),
    publisher VARCHAR(100),
    isbn VARCHAR(50),
    category VARCHAR(100),
    major VARCHAR(100),
    grade VARCHAR(50),
    description TEXT,
    cover_image VARCHAR(500),
    images TEXT,
    price DECIMAL(10,2) NOT NULL,
    original_price DECIMAL(10,2),
    `condition` VARCHAR(20),
    has_notes TINYINT DEFAULT 0,
    is_free TINYINT DEFAULT 0,
    view_count INT DEFAULT 0,
    status TINYINT DEFAULT 1,
    created_at DATETIME,
    updated_at DATETIME
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 插入测试数据
INSERT INTO users (username, password, nickname, student_id, school, major) VALUES
('testuser', '123456', '测试用户', '2024001', '某某大学', '软件工程');

INSERT INTO books (seller_id, title, author, publisher, category, major, grade, price, original_price, `condition`, has_notes, description) VALUES
(1, '高等数学（第七版）上册', '同济大学数学系', '高等教育出版社', '工学类', '计算机科学', '大一基础', 15.00, 48.00, '95新', 1, '高数教材，有少量笔记'),
(1, 'C++ Primer 中文版', '李普曼', '电子工业出版社', '工学类', '软件工程', '大二专业', 45.00, 128.00, '全新', 0, '经典C++教程');
