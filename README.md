# tax-sytem

本仓库分两部分，内容互不依赖：

| 目录 | 内容 | 技术栈 |
| --- | --- | --- |
| `tax-system/` | 期末大作业：简易税务管理系统 | Spring Boot 2.7.18 + MyBatis + Thymeleaf + MySQL 8 |
| `javaee-labs/` | 《Java EE 企业级开发实验》八次实验：报告、源码、截图 | JavaEE8（Servlet/JSP/JSTL）+ Tomcat 9 + JDBC + MySQL 8 |

两部分独立部署：税务系统用 Spring Boot 内嵌容器，默认 8080；实验项目打成 WAR 部署到独立 Tomcat 9，端口 8081，互不占用。

## 目录结构

```
.
├── tax-system/                 # 期末大作业
│   ├── src/main/java/com/example/tax/
│   ├── src/main/resources/
│   ├── sql/init.sql
│   ├── Dockerfile
│   └── docker-compose.yml
└── javaee-labs/                # Java EE 八次实验
    ├── reports/                # 八份实验报告（docx）
    ├── screenshots/            # 报告引用的实拍截图
    └── lab-reservation/        # 实验室设备预约系统源码
```

## 快速入口

- 税务系统说明：[tax-system/README.md](tax-system/README.md)
- 实验报告与源码说明：[javaee-labs/README.md](javaee-labs/README.md)

## 课程基线（仅实验部分）

JavaEE8（`javax.servlet.*`）/ Tomcat 9.0.122 / JDK 8 / MySQL 8.0 / Maven 3.9；实验代码不使用 `jakarta.*`，不使用 Tomcat 10 及以上版本。
