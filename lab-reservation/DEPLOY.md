# 部署说明（DEPLOY）

## 1. 环境版本
| 软件 | 版本 |
| --- | --- |
| JDK | 1.8.0_504 |
| Maven | 3.9.16 |
| MySQL | 8.x |
| Tomcat | 9.0.122 |

## 2. 构建命令
在项目根目录（含 pom.xml，即本文件所在目录）执行：
```
mvn clean package
```
构建完成后在 `target/` 目录生成 `lab-reservation.war`。

## 3. 数据库初始化
1. 启动 MySQL 服务；
2. 执行 `sql/init.sql`（可在 Navicat / 命令行 `source` 导入）；
3. 脚本会自动创建数据库 `lab_reservation`、三张表并写入初始账号与设备数据。

## 4. 数据库配置
数据库连接信息外置在 `src/main/resources/db.properties`：
- `jdbc.url`：数据库连接地址
- `jdbc.username`：数据库用户名
- `jdbc.password`：数据库口令

部署时如需修改连接信息，调整该配置文件即可，无需改动源码。

## 5. 部署到 Tomcat
1. 把 `target/lab-reservation.war` 复制到 Tomcat 的 `webapps/` 目录；
2. 启动 Tomcat（`bin/startup.bat`），等待自动解压；
3. 上下文路径即 WAR 名 `lab-reservation`。

## 6. 访问地址
- 登录页：http://localhost:8081/lab-reservation
- 默认账号：`admin` / `123456`
- 健康检查：http://localhost:8081/lab-reservation/health
