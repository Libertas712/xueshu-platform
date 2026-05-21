-- ============================================
-- 学枢·大学校园闲置教辅循环平台 测试数据
-- ============================================

-- 1. 先插入5个测试用户
INSERT INTO users (username, password, nickname, student_id, phone, email, major, school, credit_score, status, created_at, updated_at) VALUES
('user1', '20050116', '张三', '2335060304', '13800138001', 'zhangsan@example.com', '计算机科学与技术', 'XX大学', 100, 1, NOW(), NOW()),
('user2', '123456', '李四', '2335060305', '13800138002', 'lisi@example.com', '软件工程', 'XX大学', 100, 1, NOW(), NOW()),
('user3', '123456', '王五', '2335060306', '13800138003', 'wangwu@example.com', '数据科学', 'XX大学', 100, 1, NOW(), NOW()),
('user4', '123456', '赵六', '2335060307', '13800138004', 'zhaoliu@example.com', '人工智能', 'XX大学', 100, 1, NOW(), NOW()),
('user5', '123456', '钱七', '2335060308', '13800138005', 'qianqi@example.com', '网络工程', 'XX大学', 100, 1, NOW(), NOW());

-- 2. 插入15本测试图书（每个用户3本）
-- 用户1（张三）- 数学类书籍
INSERT INTO books (seller_id, title, author, publisher, isbn, category, major, grade, description, price, original_price, book_condition, status, view_count, created_at, updated_at) VALUES
(1, '高等数学（第七版）上册', '同济大学数学系', '高等教育出版社', '9787040396638', '理学类', '数学', '大一', '全新未拆封，封面完好，纸张崭新。考研必备教材，内容完整无笔记。适合大一新生或考研复习使用。', 50.00, 108.00, '全新', 1, 156, NOW(), NOW()),
(1, '线性代数（第六版）', '同济大学数学系', '高等教育出版社', '9787040498395', '理学类', '数学', '大一', '有少量铅笔笔记，可擦拭。书角有轻微折痕但不影响使用。配有习题全解指南。', 35.00, 59.00, '九成新', 1, 89, NOW(), NOW()),
(1, '概率论与数理统计', '浙江大学盛骤', '高等教育出版社', '9787040458280', '理学类', '数学', '大二', '考研数学必备教材，重点章节有荧光笔标注。复习资料夹在书中一起送。', 40.00, 59.00, '九成新', 1, 234, NOW(), NOW());

-- 用户2（李四）- 编程类书籍
INSERT INTO books (seller_id, title, author, publisher, isbn, category, major, grade, description, price, original_price, book_condition, status, view_count, created_at, updated_at) VALUES
(2, 'Java核心技术 卷I', 'Cay S. Horstmann', '机械工业出版社', '9787111547426', '工学类', '计算机科学与技术', '大二', '经典Java入门书籍，内容全面系统。有重点笔记标注，代码示例完整。', 60.00, 139.00, '八成新', 1, 187, NOW(), NOW()),
(2, '数据结构与算法分析', 'Mark Allen Weiss', '机械工业出版社', '9787111558235', '工学类', '计算机科学与技术', '大二', '算法入门经典教材，面试必备。附赠课后习题答案。', 45.00, 89.00, '八成新', 1, 145, NOW(), NOW()),
(2, 'Python编程：从入门到实践', 'Eric Matthes', '人民邮电出版社', '9787115422859', '工学类', '软件工程', '大一', 'Python入门神书，案例丰富实用。配有源代码光盘。', 55.00, 109.00, '九成新', 1, 298, NOW(), NOW());

-- 用户3（王五）- AI/机器学习类书籍
INSERT INTO books (seller_id, title, author, publisher, isbn, category, major, grade, description, price, original_price, book_condition, status, view_count, created_at, updated_at) VALUES
(3, '机器学习（西瓜书）', '周志华', '清华大学出版社', '9787302425593', '工学类', '人工智能', '大三', '机器学习入门经典教材，公式推导详细。有学习笔记和重点标记。', 70.00, 89.00, '九成新', 1, 267, NOW(), NOW()),
(3, '深度学习（花书）', 'Ian Goodfellow', '人民邮电出版社', '9787115461476', '工学类', '人工智能', '大三', '深度学习圣经，内容深入全面。书脊有轻微磨损，不影响阅读。', 80.00, 128.00, '八成新', 1, 189, NOW(), NOW()),
(3, '统计学导论', '茆诗松', '高等教育出版社', '9787040463453', '理学类', '统计学', '大二', '统计学入门教材，配有习题解答。适合考研复习使用。', 45.00, 69.00, '九成新', 1, 123, NOW(), NOW());

-- 用户4（赵六）- 系统/网络类书籍
INSERT INTO books (seller_id, title, author, publisher, isbn, category, major, grade, description, price, original_price, book_condition, status, view_count, created_at, updated_at) VALUES
(4, '计算机网络：自顶向下方法', 'James F. Kurose', '机械工业出版社', '9787111553833', '工学类', '网络工程', '大三', '计算机网络经典教材，用全新的自顶向下方法讲解。配有课后习题答案。', 55.00, 89.00, '九成新', 1, 178, NOW(), NOW()),
(4, '操作系统概念', 'Abraham Silberschatz', '机械工业出版社', '9787111523667', '工学类', '软件工程', '大三', '操作系统经典教材，涵盖所有核心概念。重点章节有笔记。', 65.00, 99.00, '八成新', 1, 156, NOW(), NOW()),
(4, '数据库系统概念', 'Abraham Silberschatz', '机械工业出版社', '9787111517372', '工学类', '计算机科学与技术', '大三', '数据库系统经典教材，理论实践相结合。有实验指导手册赠送。', 55.00, 79.00, '八成新', 1, 134, NOW(), NOW());

-- 用户5（钱七）- 经管法类书籍
INSERT INTO books (seller_id, title, author, publisher, isbn, category, major, grade, description, price, original_price, book_condition, status, view_count, created_at, updated_at) VALUES
(5, '经济学原理（微观经济学）', '曼昆', '北京大学出版社', '9787301256905', '经济学类', '经济学', '大二', '经济学入门经典教材，案例丰富有趣。配有学习指导手册。', 40.00, 69.00, '九成新', 1, 198, NOW(), NOW()),
(5, '管理学原理', '斯蒂芬·罗宾斯', '中国人民大学出版社', '9787300234600', '管理学类', '工商管理', '大二', '管理学经典教材，内容系统全面。附赠思维导图和学习笔记。', 50.00, 79.00, '八成新', 1, 145, NOW(), NOW()),
(5, '民法总论', '王利明', '中国人民大学出版社', '9787300274125', '法学类', '法学', '大一', '法学入门教材，民法学基础。适合法学生打基础使用。', 30.00, 49.00, '九成新', 1, 112, NOW(), NOW());

-- 3. 验证数据
SELECT '用户总数' as 类型, COUNT(*) as 数量 FROM users
UNION ALL
SELECT '图书总数' as 类型, COUNT(*) as 数量 FROM books
UNION ALL
SELECT '用户1图书数' as 类型, COUNT(*) as 数量 FROM books WHERE seller_id = 1
UNION ALL
SELECT '用户2图书数' as 类型, COUNT(*) as 数量 FROM books WHERE seller_id = 2
UNION ALL
SELECT '用户3图书数' as 类型, COUNT(*) as 数量 FROM books WHERE seller_id = 3
UNION ALL
SELECT '用户4图书数' as 类型, COUNT(*) as 数量 FROM books WHERE seller_id = 4
UNION ALL
SELECT '用户5图书数' as 类型, COUNT(*) as 数量 FROM books WHERE seller_id = 5;
