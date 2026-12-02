# 实验室设备预约系统（lab-reservation）

JavaEE8 课程实验项目：基于 Servlet + JSP + JDBC 的实验室设备预约管理系统，部署在
Tomcat 9 上，使用 MySQL 8 持久化数据。

## 一、技术栈

| 层次 | 技术 |
| --- | --- |
| Web 容器 | Apache Tomcat 9.0.122 |
| 运行环境 | JDK 8（Temurin 1.8.0_504） |
| Web 规范 | JavaEE 8（`javax.servlet.*`、`javax.servlet.jsp.*`） |
| 视图 | JSP + JSTL 1.2 + EL |
| 数据访问 | JDBC（PreparedStatement）+ MySQL Connector/J 8.0.33 |
| 数据库 | MySQL 8.0.46（`lab_reservation`） |
| 构建 | Maven 3.9.16，打包为 war |

> 本项目坚持 JavaEE8 基线：依赖 `javax.servlet-api 4.0.1`（provided），
> 不使用 `jakarta.*`，不部署到 Tomcat 10+。

## 二、功能

1. 登录与注销：账号密码校验，登录后写入 `HttpSession`，注销时 `invalidate()`。
2. 登录拦截：`LoginFilter` 统一 UTF-8 编码并拦截未登录访问。
3. 设备列表：展示设备编号、名称、存放位置与状态（空闲 / 已预约）。
4. 新增预约：校验设备存在且空闲、预约时间晚于当前时间，预约与设备状态在同一事务内提交。
5. 预约记录：按预约时间倒序展示；仅未开始的预约可取消。
6. 取消预约：事务内删除记录并把设备状态恢复为“空闲”，失败回滚。
7. 健康检查：`GET /health` 返回服务与数据库状态 JSON，供部署验证使用。
8. 统一错误页：404 / 500 跳转到 `error.jsp`。

## 三、目录结构

```
lab-reservation/
├─ pom.xml
├─ sql/init.sql                     建库、建表与演示数据
├─ src/main/java/com/example/
│  ├─ dao/        EquipmentDao、ReservationDao（PreparedStatement + try-with-resources）
│  ├─ service/    ReservationService（业务校验 + 事务边界）
│  ├─ servlet/    Login/Logout/Equipment/Reservation/ReservationAdd/Cancel/Health/Hello
│  ├─ filter/     LoginFilter（编码 + 登录校验）
│  ├─ model/      Equipment、Reservation
│  └─ util/       DBUtil（读取 db.properties，支持环境变量覆盖）
├─ src/main/resources/db.properties
└─ src/main/webapp/
   ├─ login.jsp  equipment.jsp  reservation.jsp  add.jsp  error.jsp
   ├─ static/style.css
   └─ WEB-INF/web.xml
```

## 四、快速启动

```bash
# 1. 初始化数据库（会重建 lab_reservation 库）
mysql -uroot -p < sql/init.sql

# 2. 打包（JDK8）
mvn clean package

# 3. 部署到 Tomcat9
cp target/lab-reservation.war "$CATALINA_HOME/webapps/"

# 4. 启动 Tomcat 后访问
#    http://localhost:8081/lab-reservation/
```

默认账号：`admin / 123456`。详细步骤、配置项与故障排查见 [DEPLOY.md](DEPLOY.md)。

## 五、验证

```bash
curl http://localhost:8081/lab-reservation/health
# {"status":"ok","service":"lab-reservation","db":"up","time":"..."}
```
