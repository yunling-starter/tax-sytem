# 部署文档（DEPLOY）

本文档描述如何在一台干净的机器上构建并运行“实验室设备预约系统”。
按顺序执行即可复现，命令均在本机实际验证过。

## 一、环境前提

| 组件 | 版本 | 说明 |
| --- | --- | --- |
| JDK | 1.8.0_504 | 必须使用 JDK 8，保证与 Tomcat 9 的 JavaEE8 基线一致 |
| Maven | 3.9.16 | 构建 war |
| Tomcat | 9.0.122 | 不能使用 Tomcat 10+（Jakarta 命名空间不兼容） |
| MySQL | 8.0.46 | 数据库 `lab_reservation` |
| 端口 | 8081 | Tomcat 的 HTTP 端口 |

环境变量示例（Windows PowerShell）：

```powershell
$env:JAVA_HOME = "C:\Program Files\Eclipse Adoptium\jdk-8.0.504.1-hotspot"
$env:Path = "$env:JAVA_HOME\bin;D:\software\apache-maven-3.9.16\bin;$env:Path"
```

## 二、初始化数据库

数据库连接信息在 `src/main/resources/db.properties`：

```properties
jdbc.url=jdbc:mysql://localhost:3306/lab_reservation?useUnicode=true&characterEncoding=UTF-8&serverTimezone=Asia/Shanghai&useSSL=false&allowPublicKeyRetrieval=true
jdbc.user=root
jdbc.password=root123456
```

执行建库脚本（会重建库、表与演示数据）：

```bash
mysql -uroot -proot123456 --default-character-set=utf8mb4 < sql/init.sql
```

脚本内容：创建 `lab_reservation` 库、`t_admin` / `t_equipment` / `t_reservation` 三张表，
写入管理员 `admin / 123456`、5 台设备与 6 条预约记录。

如不希望把口令写进配置文件，可用环境变量覆盖（优先级高于 db.properties）：

```
LAB_DB_URL / LAB_DB_USER / LAB_DB_PASSWORD
```

## 三、构建

```bash
mvn clean package
```

产物：`target/lab-reservation.war`（约 4.1 MB，已内置 JSTL 与 MySQL 驱动）。

> 若 Maven 默认仓库不可写，可用 `-s` 指定自定义 settings.xml 与本地仓库目录。

## 四、部署到 Tomcat 9

```powershell
$tomcat = "C:\Program Files\Apache Software Foundation\Tomcat 9.0"
Remove-Item "$tomcat\webapps\lab-reservation" -Recurse -Force -ErrorAction SilentlyContinue
Remove-Item "$tomcat\webapps\lab-reservation.war" -Force -ErrorAction SilentlyContinue
Copy-Item target\lab-reservation.war "$tomcat\webapps\"
```

启动 Tomcat（前台运行，便于观察日志）：

```powershell
$env:JAVA_HOME = "C:\Program Files\Eclipse Adoptium\jdk-8.0.504.1-hotspot"
& "$tomcat\bin\catalina.bat" run
```

看到 `服务器启动` 即表示部署成功，WAR 部署日志中会显示
`webapps\lab-reservation.war 的部署已在 [...] 毫秒内完成`。

## 五、验证

1. 健康检查：

```bash
curl http://localhost:8081/lab-reservation/health
# {"status":"ok","service":"lab-reservation","db":"up","time":"2026-12-02 22:18:17"}
```

2. 登录页：`http://localhost:8081/lab-reservation/login.jsp`
3. 使用 `admin / 123456` 登录，进入设备列表，新增预约后设备状态应变为“已预约”。
4. 在“预约记录”取消一条未开始的预约，设备状态应恢复为“空闲”。

## 六、公网访问（可选）

本机没有固定公网 IP 时，可用 Cloudflare 临时隧道把 8081 暴露为一个 HTTPS 地址：

```powershell
cloudflared tunnel --url http://localhost:8081
```

命令输出中的 `https://xxxx.trycloudflare.com` 即公网地址，访问路径为
`https://xxxx.trycloudflare.com/lab-reservation/`。注意：临时隧道地址随进程结束失效，
仅用于实验演示，不作为生产部署方案。

## 七、常见问题

| 现象 | 原因 | 处理 |
| --- | --- | --- |
| 页面 404，日志提示 `ClassNotFoundException: javax.servlet.*` | 误用了 Tomcat 10+ 或引入了 jakarta 包 | 切换到 Tomcat 9，依赖保持 `javax.servlet-api` |
| `/health` 返回 503 | 数据库未启动或口令错误 | 检查 MySQL80 服务、db.properties 或环境变量 |
| 页面中文乱码 | JSP/响应编码不一致 | 过滤器已统一 UTF-8；确认数据库连接串带 `characterEncoding=UTF-8` |
| 启动报 8081 被占用 | 已有 Tomcat 实例 | `netstat -ano | findstr :8081` 找到进程后停止 |
| 部署后仍是旧页面 | webapps 下残留展开目录 | 删除 `webapps/lab-reservation` 目录与 war 后重新复制 |
| 预约提示“该设备已被预约” | 设备状态未随取消回滚 | 检查取消流程事务是否提交成功，或执行 `sql/init.sql` 重置数据 |
