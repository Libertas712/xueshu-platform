package com.xueshu.config;

import com.xueshu.entity.Book;
import com.xueshu.entity.User;
import com.xueshu.repository.BookRepository;
import com.xueshu.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private BookRepository bookRepository;

    @Override
    public void run(String... args) throws Exception {
        if (userRepository.count() == 0) {
            createTestUsers();
        }
        
        if (bookRepository.count() == 0) {
            createTestBooks();
        }
    }

    private void createTestUsers() {
        List<User> users = Arrays.asList(
            createUser("user1", "2335060304", "20050116", "张三", "计算机科学与技术", "13800138001", "zhangsan@example.com"),
            createUser("user2", "2335060305", "123456", "李四", "软件工程", "13800138002", "lisi@example.com"),
            createUser("user3", "2335060306", "123456", "王五", "数据科学", "13800138003", "wangwu@example.com"),
            createUser("user4", "2335060307", "123456", "赵六", "人工智能", "13800138004", "zhaoliu@example.com"),
            createUser("user5", "2335060308", "123456", "钱七", "网络工程", "13800138005", "qianqi@example.com")
        );
        userRepository.saveAll(users);
        System.out.println("测试用户创建完成");
    }

    private User createUser(String username, String studentId, String password, String nickname, String major, String phone, String email) {
        User user = new User();
        user.setUsername(username);
        user.setStudentId(studentId);
        user.setPassword(password);
        user.setNickname(nickname);
        user.setMajor(major);
        user.setPhone(phone);
        user.setEmail(email);
        return user;
    }

    private void createTestBooks() {
        List<Long> userIds = userRepository.findAll().stream()
            .map(User::getId)
            .toList();
        
        if (userIds.isEmpty()) return;

        List<Book> books = Arrays.asList(
            createBook(userIds.get(0), "高等数学（第七版）上册", "同济大学", "高等教育出版社", "9787040396638", "理学类", "数学", "大一", "全新未拆封，考研必备", new BigDecimal("50.00"), new BigDecimal("108.00"), "九成新"),
            createBook(userIds.get(0), "线性代数（第六版）", "同济大学", "高等教育出版社", "9787040498395", "理学类", "数学", "大一", "有少量笔记", new BigDecimal("35.00"), new BigDecimal("59.00"), "八成新"),
            createBook(userIds.get(1), "Java核心技术 卷I", "Cay S. Horstmann", "机械工业出版社", "9787111547426", "工学类", "计算机科学与技术", "大二", "经典Java入门书籍", new BigDecimal("60.00"), new BigDecimal("139.00"), "九成新"),
            createBook(userIds.get(1), "数据结构与算法分析", "Mark Allen Weiss", "机械工业出版社", "9787111558235", "工学类", "计算机科学与技术", "大二", "算法入门经典", new BigDecimal("45.00"), new BigDecimal("89.00"), "八成新"),
            createBook(userIds.get(2), "机器学习", "周志华", "清华大学出版社", "9787302425593", "工学类", "人工智能", "大三", "西瓜书，机器学习入门", new BigDecimal("70.00"), new BigDecimal("89.00"), "九成新"),
            createBook(userIds.get(2), "深度学习", "Ian Goodfellow", "人民邮电出版社", "9787115461476", "工学类", "人工智能", "大三", "花书，深度学习圣经", new BigDecimal("80.00"), new BigDecimal("128.00"), "八成新"),
            createBook(userIds.get(3), "计算机网络：自顶向下方法", "James F. Kurose", "机械工业出版社", "9787111553833", "工学类", "网络工程", "大三", "计算机网络经典教材", new BigDecimal("55.00"), new BigDecimal("89.00"), "九成新"),
            createBook(userIds.get(3), "操作系统概念", "Abraham Silberschatz", " Wiley", "9787111523667", "工学类", "软件工程", "大三", "操作系统经典教材", new BigDecimal("65.00"), new BigDecimal("99.00"), "八成新"),
            createBook(userIds.get(4), "经济学原理", "曼昆", "北京大学出版社", "9787301256905", "经济学类", "经济学", "大二", "经济学入门经典", new BigDecimal("40.00"), new BigDecimal("69.00"), "九成新"),
            createBook(userIds.get(4), "管理学原理", "罗宾斯", "中国人民大学出版社", "9787300234600", "管理学类", "工商管理", "大二", "管理学经典教材", new BigDecimal("50.00"), new BigDecimal("79.00"), "八成新"),
            createBook(userIds.get(0), "概率论与数理统计", "浙江大学", "高等教育出版社", "9787040458280", "理学类", "数学", "大二", "考研数学必备", new BigDecimal("40.00"), new BigDecimal("59.00"), "九成新"),
            createBook(userIds.get(1), "设计模式：可复用面向对象软件的基础", "Erich Gamma", "机械工业出版社", "9787111075547", "工学类", "软件工程", "大三", "设计模式经典", new BigDecimal("35.00"), new BigDecimal("55.00"), "八成新"),
            createBook(userIds.get(2), "统计学导论", "茆诗松", "高等教育出版社", "9787040463453", "理学类", "统计学", "大二", "统计学入门", new BigDecimal("45.00"), new BigDecimal("69.00"), "九成新"),
            createBook(userIds.get(3), "数据库系统概念", "Abraham Silberschatz", "机械工业出版社", "9787111517372", "工学类", "计算机科学与技术", "大三", "数据库经典教材", new BigDecimal("55.00"), new BigDecimal("79.00"), "八成新"),
            createBook(userIds.get(4), "法学导论", "卓泽渊", "法律出版社", "9787519706785", "法学类", "法学", "大一", "法学入门教材", new BigDecimal("30.00"), new BigDecimal("49.00"), "九成新")
        );
        
        bookRepository.saveAll(books);
        System.out.println("测试图书创建完成");
    }

    private Book createBook(Long sellerId, String title, String author, String publisher, String isbn,
                           String category, String major, String grade, String description,
                           BigDecimal price, BigDecimal originalPrice, String condition) {
        Book book = new Book();
        book.setSellerId(sellerId);
        book.setTitle(title);
        book.setAuthor(author);
        book.setPublisher(publisher);
        book.setIsbn(isbn);
        book.setCategory(category);
        book.setMajor(major);
        book.setGrade(grade);
        book.setDescription(description);
        book.setPrice(price);
        book.setOriginalPrice(originalPrice);
        book.setCondition(condition);
        book.setStatus(1);
        book.setViewCount((int) (Math.random() * 100));
        return book;
    }
}
