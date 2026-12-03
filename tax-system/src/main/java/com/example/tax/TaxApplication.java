package com.example.tax;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 简易税务管理Web系统 启动类
 * 运行后访问: http://localhost:8080
 */
@SpringBootApplication
@MapperScan("com.example.tax.mapper")
public class TaxApplication {
    public static void main(String[] args) {
        SpringApplication.run(TaxApplication.class, args);
        System.out.println("========================================================");
        System.out.println("  简易税务管理Web系统 启动成功!");
        System.out.println("  访问地址: http://localhost:8080");
        System.out.println("  默认管理员: admin / 123456");
        System.out.println("========================================================");
    }
}
