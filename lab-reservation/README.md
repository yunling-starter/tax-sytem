# 实验室设备预约系统

## 1. 项目题目
基于 Servlet/JSP/JDBC 的实验室设备预约管理系统。

## 2. 主要功能
- 管理员登录 / 登出（登录拦截器保护设备、预约页面）
- 设备列表查看（名称、存放位置、状态）
- 预约记录查看
- 新增设备预约（选择设备、填写预约人、使用时间、用途）

## 3. 业务实体
| 实体 | 说明 | 主要字段 |
| --- | --- | --- |
| 管理员 Admin | 后台登录账号 | id、username、password |
| 设备 Equipment | 可预约的实验设备 | id、name、location、status（空闲/已预约） |
| 预约 Reservation | 一条设备预约记录 | id、equipmentId、equipmentName、userName、reserveTime、purpose、createTime |

## 4. 技术栈
- 后端：Java 8、Servlet、JSP、JDBC
- 数据库：MySQL 8
- 服务器：Tomcat 9
- 构建工具：Maven（打包为 war）
- 包结构：com.example（servlet / filter / service / dao / model / util）

## 5. 目录结构
```
lab-reservation/
├── pom.xml
├── sql/
│   └── init.sql                  # 建库建表与初始数据
├── src/main/java/com/example/
│   ├── servlet/                  # 登录、登出、设备、预约、新增预约、健康检查、示例
│   ├── filter/                   # 登录拦截器
│   ├── service/  dao/  model/  util/
│   └── webapp/
│       ├── login.jsp  equipment.jsp  reservation.jsp  add.jsp
│       └── WEB-INF/web.xml
└── screenshots/                  # 运行截图
```

## 6. 默认测试账号
- 用户名：`admin`
- 密码：`123456`
