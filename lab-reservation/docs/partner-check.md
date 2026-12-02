# 配对部署交接单（请搭档按此执行）

项目：实验室设备预约系统（lab-reservation）
仓库：https://github.com/yunling-starter/tax-sytem （进入 `lab-reservation` 子目录）
我的环境（供对照）：Windows 11 / JDK 1.8.0_504 / Tomcat 9.0.122（端口 8081）/ MySQL 8.0.46（端口 3306）

## 一、环境前提

| 组件 | 要求 |
| --- | --- |
| JDK | 8（不要用 17/21 编译后再跑，可能出现 UnsupportedClassVersionError） |
| Maven | 3.8+ |
| Tomcat | 9.x（不要用 Tomcat 10+，`javax.*` 不兼容） |
| MySQL | 8.x，记住 root 口令 |

## 二、四条命令

```bash
git clone https://github.com/yunling-starter/tax-sytem.git
cd tax-sytem/lab-reservation

# 1) 按你的 MySQL 口令修改连接配置（两个值都要改）
#    src/main/resources/db.properties
#    jdbc.url=jdbc:mysql://localhost:3306/lab_reservation?...
#    jdbc.user=root
#    jdbc.password=你的口令

# 2) 初始化数据库（会重建 lab_reservation 库）
mysql -uroot -p --default-character-set=utf8mb4 < sql/init.sql

# 3) 打包（需要 JAVA_HOME 指向 JDK8）
mvn -B clean package -DskipTests

# 4) 部署并启动（把 WAR 复制到你的 Tomcat webapps，启动 Tomcat）
cp target/lab-reservation.war "$CATALINA_HOME/webapps/"
"$CATALINA_HOME/bin/catalina.sh" run     # Windows 用 catalina.bat run
```

访问：

- 登录页：http://localhost:8080/lab-reservation/ （Tomcat 端口按你自己的改）
- 健康检查：http://localhost:8080/lab-reservation/health
  期望：`{"status":"ok","service":"lab-reservation","db":"up","time":"..."}`
- 账号：`admin / 123456`

## 三、验证清单（请逐条打勾）

- [ ] `/health` 返回 `db":"up"`（若为 503，先查 db.properties 的口令与库名）
- [ ] 登录成功，进入设备列表，能看到 5 台设备（2 台已预约、3 台空闲）
- [ ] 选一台空闲设备新增预约，预约记录出现新行，该设备变为“已预约”
- [ ] 取消这条未开始的预约，记录消失，设备恢复“空闲”
- [ ] 直接访问 `/lab-reservation/equipment`（未登录）会跳回登录页

## 四、请回传的三张截图

1. 浏览器地址栏可见 `/health` 的 JSON 结果；
2. 登录后的设备列表页（能看到 5 台设备）；
3. 新增预约成功后的预约记录页（能看到新记录）。

另外请一并告知：你的 JDK、Tomcat、MySQL 版本，以及部署中卡住过的地方（这会影响我实验七的“部署决策说明”）。

## 五、常见问题

| 现象 | 处理 |
| --- | --- |
| 404 | 确认上下文路径是 `/lab-reservation`，WAR 是否已解压到 webapps |
| 500 / 数据库连接失败 | 看 Tomcat 控制台的 `Communications link failure`，核对端口与口令 |
| 中文乱码 | 导入脚本加 `--default-character-set=utf8mb4`；控制台执行 `chcp 65001` |
| 端口被占用 | 改 Tomcat `conf/server.xml` 的 Connector port，或先停掉占用进程 |
