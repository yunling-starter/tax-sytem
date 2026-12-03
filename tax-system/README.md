# 简易税务管理系统（期末大作业）

基于 Spring Boot 的税务信息管理练习项目，实现登录、纳税人管理、税种管理、纳税申报与申报查询。

## 技术栈

- Spring Boot 2.7.18（内嵌 Tomcat，端口 8080）
- MyBatis 2.3.1 + MySQL 8.0
- Thymeleaf 模板
- 登录拦截器 + 会话（`LoginInterceptor`）

## 功能

- 登录 / 注销，按角色（ADMIN、USER）区分菜单与操作权限
- 纳税人管理：列表、新增、编辑
- 税种管理：列表、新增、编辑
- 纳税申报：新增申报、按纳税人/税种/状态查询
- 个人资料查看

## 数据库

建库脚本：`sql/init.sql`（库名 `tax_system`，含测试数据）。

```bash
mysql -uroot -p < sql/init.sql
```

修改 `src/main/resources/application.yml` 中的 `spring.datasource` 地址、账号、密码后启动。

## 运行

```bash
mvn spring-boot:run
```

浏览器打开 <http://localhost:8080>。测试账号：

| 账号 | 密码 | 角色 |
| --- | --- | --- |
| admin | 123456 | ADMIN |
| zhangsan | 123456 | USER |

## Docker 部署

```bash
docker compose up -d
```

`docker-compose.yml` 会启动 MySQL 8 与应用容器，并把 `sql/` 挂载为初始化脚本。
