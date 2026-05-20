package com.xueshu;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class XueshuApplication {
    public static void main(String[] args) {
        SpringApplication.run(XueshuApplication.class, args);
        System.out.println("========================================");
        System.out.println("  学枢平台启动成功！");
        System.out.println("  访问地址: http://localhost:8080");
        System.out.println("========================================");
    }
}
