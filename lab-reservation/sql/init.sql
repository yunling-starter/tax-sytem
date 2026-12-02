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
('3D 打印机',   '实验楼 A 栋 203', '空闲'),
('示波器',       '实验楼 B 栋 105', '已预约'),
('笔记本电脑',   '实验楼 A 栋 201', '空闲');

CREATE TABLE t_reservation (
    id            BIGINT PRIMARY KEY AUTO_INCREMENT,
    equipment_id  BIGINT NOT NULL COMMENT '预约设备 ID',
    equipment_name VARCHAR(50) NOT NULL COMMENT '设备名称',
    user_name     VARCHAR(20) NOT NULL COMMENT '预约人',
    reserve_time  DATETIME NOT NULL COMMENT '预约使用时间',
    purpose       VARCHAR(200) DEFAULT NULL COMMENT '用途说明',
    create_time   DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

INSERT INTO t_reservation(equipment_id, equipment_name, user_name, reserve_time, purpose)
VALUES (3, '示波器', '柏丁龙', '2026-11-26 14:30:00', '制作竞赛样品');
