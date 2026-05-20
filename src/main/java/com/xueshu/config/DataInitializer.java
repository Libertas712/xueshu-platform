package com.xueshu.config;

import com.xueshu.entity.Book;
import com.xueshu.entity.User;
import com.xueshu.repository.BookRepository;
import com.xueshu.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class DataInitializer {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private BookRepository bookRepository;

    @EventListener(ApplicationReadyEvent.class)
    public void initData() {
        if (userRepository.count() == 0) {
            User user1 = new User();
            user1.setUsername("2023110294");
            user1.setPassword("123456");
            user1.setPhone("13800138001");
            user1.setNickname("陈小枢");
            user1.setStudentId("2023110294");
            user1.setSchool("XX大学");
            user1.setMajor("计算机科学与技术");
            user1.setCreditScore(98);
            userRepository.save(user1);

            User user2 = new User();
            user2.setUsername("2023110295");
            user2.setPassword("123456");
            user2.setPhone("13800138002");
            user2.setNickname("李学长");
            user2.setStudentId("2023110295");
            user2.setSchool("XX大学");
            user2.setMajor("软件工程");
            user2.setCreditScore(95);
            userRepository.save(user2);

            User user3 = new User();
            user3.setUsername("2023110296");
            user3.setPassword("123456");
            user3.setPhone("13800138003");
            user3.setNickname("王老师");
            user3.setStudentId("2023110296");
            user3.setSchool("XX大学");
            user3.setMajor("电子信息工程");
            user3.setCreditScore(100);
            userRepository.save(user3);
        }

        if (bookRepository.count() == 0) {
            Book book1 = new Book();
            book1.setSellerId(1L);
            book1.setTitle("高等数学（第七版）上册");
            book1.setAuthor("同济大学数学系");
            book1.setPublisher("高等教育出版社");
            book1.setIsbn("9787040491102");
            book1.setCategory("理学类");
            book1.setMajor("数学与应用数学");
            book1.setPrice(new BigDecimal("18.00"));
            book1.setOriginalPrice(new BigDecimal("48.00"));
            book1.setCondition("有笔记但不影响阅读");
            book1.setHasNotes(1);
            book1.setDescription("前3章有铅笔笔记，不影响阅读。老师讲课重点在第2-4章，期末考试大题出自课后习题。");
            book1.setViewCount(45);
            book1.setStatus(1);
            bookRepository.save(book1);

            Book book2 = new Book();
            book2.setSellerId(1L);
            book2.setTitle("Java 核心技术卷 I");
            book2.setAuthor("Cay S. Horstmann");
            book2.setPublisher("机械工业出版社");
            book2.setIsbn("9787111670073");
            book2.setCategory("工学类");
            book2.setMajor("计算机科学与技术");
            book2.setPrice(new BigDecimal("45.00"));
            book2.setOriginalPrice(new BigDecimal("129.00"));
            book2.setCondition("几乎全新");
            book2.setHasNotes(0);
            book2.setDescription("全新未拆封，考研复习必备。");
            book2.setViewCount(23);
            book2.setStatus(1);
            bookRepository.save(book2);

            Book book3 = new Book();
            book3.setSellerId(2L);
            book3.setTitle("数据结构与算法分析");
            book3.setAuthor("Mark Allen Weiss");
            book3.setPublisher("机械工业出版社");
            book3.setIsbn("9787111544937");
            book3.setCategory("工学类");
            book3.setMajor("计算机科学与技术");
            book3.setPrice(new BigDecimal("35.00"));
            book3.setOriginalPrice(new BigDecimal("89.00"));
            book3.setCondition("有笔记但不影响阅读");
            book3.setHasNotes(1);
            book3.setDescription("非常经典的数据结构教材，有详细的笔记标注。");
            book3.setViewCount(67);
            book3.setStatus(1);
            bookRepository.save(book3);

            Book book4 = new Book();
            book4.setSellerId(2L);
            book4.setTitle("CET-4 核心词汇速记");
            book4.setAuthor("新东方考试研究中心");
            book4.setPublisher("北京语言大学出版社");
            book4.setIsbn("9787561947892");
            book4.setCategory("文法与设计类");
            book4.setMajor("英语");
            book4.setPrice(new BigDecimal("8.00"));
            book4.setOriginalPrice(new BigDecimal("32.00"));
            book4.setCondition("有笔记但不影响阅读");
            book4.setHasNotes(1);
            book4.setDescription("英语四级备考必备，单词都有标注记忆技巧。");
            book4.setViewCount(34);
            book4.setStatus(1);
            bookRepository.save(book4);

            Book book5 = new Book();
            book5.setSellerId(3L);
            book5.setTitle("线性代数及其应用");
            book5.setAuthor("David C. Lay");
            book5.setPublisher("机械工业出版社");
            book5.setIsbn("9787111407010");
            book5.setCategory("理学类");
            book5.setMajor("数学与应用数学");
            book5.setPrice(new BigDecimal("25.00"));
            book5.setOriginalPrice(new BigDecimal("69.00"));
            book5.setCondition("几乎全新");
            book5.setHasNotes(0);
            book5.setDescription("研究生入学考试指定参考书，全新未使用。");
            book5.setViewCount(89);
            book5.setStatus(1);
            bookRepository.save(book5);

            Book book6 = new Book();
            book6.setSellerId(1L);
            book6.setTitle("计算机组成原理");
            book6.setAuthor("唐朔飞");
            book6.setPublisher("高等教育出版社");
            book6.setIsbn("9787040224628");
            book6.setCategory("工学类");
            book6.setMajor("计算机科学与技术");
            book6.setPrice(new BigDecimal("22.00"));
            book6.setOriginalPrice(new BigDecimal("59.00"));
            book6.setCondition("有笔记但不影响阅读");
            book6.setHasNotes(1);
            book6.setDescription("专业课必备教材，重点内容有标注。");
            book6.setViewCount(56);
            book6.setStatus(1);
            bookRepository.save(book6);

            Book book7 = new Book();
            book7.setSellerId(3L);
            book7.setTitle("概率论与数理统计");
            book7.setAuthor("盛骤");
            book7.setPublisher("高等教育出版社");
            book7.setIsbn("9787040238969");
            book7.setCategory("理学类");
            book7.setMajor("数学与应用数学");
            book7.setPrice(new BigDecimal("0.00"));
            book7.setOriginalPrice(new BigDecimal("58.00"));
            book7.setCondition("有笔记但不影响阅读");
            book7.setHasNotes(1);
            book7.setIsFree(1);
            book7.setDescription("免费赠送！概率论入门好书，有详细笔记。");
            book7.setViewCount(120);
            book7.setStatus(1);
            bookRepository.save(book7);

            Book book8 = new Book();
            book8.setSellerId(2L);
            book8.setTitle("操作系统概念");
            book8.setAuthor("Abraham Silberschatz");
            book8.setPublisher("高等教育出版社");
            book8.setIsbn("9787040453483");
            book8.setCategory("工学类");
            book8.setMajor("计算机科学与技术");
            book8.setPrice(new BigDecimal("38.00"));
            book8.setOriginalPrice(new BigDecimal("79.00"));
            book8.setCondition("几乎全新");
            book8.setHasNotes(0);
            book8.setDescription("经典操作系统教材，适合深入学习。");
            book8.setViewCount(78);
            book8.setStatus(1);
            bookRepository.save(book8);
        }
    }
}