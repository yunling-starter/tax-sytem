# Java EE 企业级开发实验（八次）

课程：Java EE 企业级开发实验
姓名：柏丁龙　学号：24110741097　班级：24 软工 2 班

## 内容

| 目录 | 说明 |
| --- | --- |
| `reports/` | 八份实验报告（docx），按实验一至实验八命名 |
| `screenshots/` | 报告中引用的截图原件，文件名与报告插图一致 |
| `lab-reservation/` | 实验项目：实验室设备预约系统（JavaEE8 + Tomcat 9） |

## 报告清单

1. 环境搭建与 Servlet 基础
2. JSP/Servlet MVC 与 JDBC CRUD
3. Session、Filter、JSTL 与分层重构
4. AI 辅助入门与正式选题
5. 核心业务流程与首次外部部署
6. 配对部署搭档项目
7. 双向部署确认与个人项目加固
8. GitHub 最终提交与课程总结

## 实验项目

`lab-reservation/` 是八次实验逐步完善出来的项目：设备列表、新增预约、取消预约、登录与会话、过滤器、健康检查，数据库为 MySQL 的 `lab_reservation`。

快速运行：

```bash
cd lab-reservation
mysql -uroot -p < sql/init.sql
mvn clean package
cp target/lab-reservation.war "$CATALINA_HOME/webapps/"
```

详细步骤（环境前提、配置外置、故障排查）见 [lab-reservation/DEPLOY.md](lab-reservation/DEPLOY.md)。

## 课程基线

JavaEE8（`javax.servlet.*`）/ Tomcat 9.0.122 / JDK 8 / MySQL 8.0 / Maven 3.9。不使用 `jakarta.*`，不使用 Tomcat 10 及以上版本。
