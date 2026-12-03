-- 实验室设备预约系统 初始化脚本（MySQL 8.0）
-- 执行：mysql -uroot -p --default-character-set=utf8mb4 < sql/init.sql
CREATE DATABASE IF NOT EXISTS lab_reservation DEFAULT CHARSET utf8mb4;
USE lab_reservation;

DROP TABLE IF EXISTS t_reservation;
DROP TABLE IF EXISTS t_equipment;
DROP TABLE IF EXISTS t_admin;

CREATE TABLE t_admin (
    id       INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(20) NOT NULL,
    password VARCHAR(20) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

INSERT INTO t_admin(username, password) VALUES ('admin', '123456');

CREATE TABLE t_equipment (
    id       BIGINT PRIMARY KEY AUTO_INCREMENT,
    name     VARCHAR(50) NOT NULL COMMENT '设备名称',
    location VARCHAR(50) COMMENT '存放位置',
    status   VARCHAR(10) NOT NULL DEFAULT '空闲' COMMENT '空闲/已预约'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

INSERT INTO t_equipment(name, location, status) VALUES
('激光打印机', '实验楼 A 栋 201', '空闲'),
('3D 打印机',   '实验楼 A 栋 203', '已预约'),
('示波器',       '实验楼 B 栋 105', '空闲'),
('笔记本电脑',   '实验楼 A 栋 201', '已预约'),
('投影仪',       '实验楼 B 栋 301', '空闲');

CREATE TABLE t_reservation (
    id            BIGINT PRIMARY KEY AUTO_INCREMENT,
    equipment_id  BIGINT NOT NULL COMMENT '预约设备 ID',
    equipment_name VARCHAR(50) NOT NULL COMMENT '设备名称',
    user_name     VARCHAR(20) NOT NULL COMMENT '预约人',
    reserve_time  DATETIME NOT NULL COMMENT '预约使用时间',
    purpose       VARCHAR(200) DEFAULT NULL COMMENT '用途说明',
    create_time   DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    KEY idx_reserve_time (reserve_time)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

INSERT INTO t_reservation(equipment_id, equipment_name, user_name, reserve_time, purpose, create_time)
VALUES
(3, '示波器',     '柏丁龙', '2026-11-26 14:30:00', '制作竞赛样品',       '2026-11-24 17:01:47'),
(1, '激光打印机', '柏丁龙', '2026-11-27 10:00:00', '打印课程设计报告',   '2026-11-24 17:15:29'),
(2, '3D 打印机',  '柏丁龙', '2026-12-05 15:25:00', '打印设备外壳',       '2026-12-01 15:25:54'),
(4, '笔记本电脑', '李明',   '2026-12-08 17:34:00', '课堂演示',           '2026-12-01 17:35:12'),
(1, '激光打印机', '王芳',   '2026-11-20 09:10:00', '打印实验报告',       '2026-11-19 16:20:00'),
(3, '示波器',     '李明',   '2026-11-18 13:00:00', '电路信号测试',       '2026-11-17 10:05:00');
