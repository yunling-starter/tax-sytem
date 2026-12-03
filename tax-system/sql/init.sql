-- ============================================
-- 简易税务管理Web系统 数据库初始化脚本
-- MySQL 8.0+
-- ============================================

DROP DATABASE IF EXISTS tax_system;
CREATE DATABASE tax_system DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE tax_system;

-- ---------- 用户表 ----------
DROP TABLE IF EXISTS sys_user;
CREATE TABLE sys_user (
  id          BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键',
  username    VARCHAR(50)  NOT NULL UNIQUE COMMENT '登录账号',
  password    VARCHAR(100) NOT NULL COMMENT '密码(明文存储,教学用)',
  real_name   VARCHAR(50)  NOT NULL COMMENT '真实姓名',
  role        VARCHAR(20)  NOT NULL DEFAULT 'USER' COMMENT '角色: ADMIN-管理员, USER-操作员',
  status      TINYINT      NOT NULL DEFAULT 1 COMMENT '状态: 1启用 0禁用',
  create_time  DATETIME     DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='系统用户表';

-- ---------- 纳税人信息表 ----------
DROP TABLE IF EXISTS taxpayer;
CREATE TABLE taxpayer (
  id            BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键',
  taxpayer_name VARCHAR(100) NOT NULL COMMENT '纳税人名称(企业名)',
  tax_no        VARCHAR(30)  NOT NULL UNIQUE COMMENT '统一社会信用代码/税号',
  industry      VARCHAR(50)  COMMENT '所属行业',
  legal_person  VARCHAR(50)  COMMENT '法定代表人',
  phone         VARCHAR(20)  COMMENT '联系电话',
  address       VARCHAR(200) COMMENT '经营地址',
  remark        VARCHAR(500) COMMENT '备注',
  create_time   DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '录入时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='纳税人信息表';

-- ---------- 税务申报表 ----------
DROP TABLE IF EXISTS tax_declare;
CREATE TABLE tax_declare (
  id            BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键',
  taxpayer_id   BIGINT       NOT NULL COMMENT '纳税人ID',
  declare_type  VARCHAR(30)  NOT NULL COMMENT '税种: 增值税/企业所得税/个人所得税/印花税',
  period        VARCHAR(10)  NOT NULL COMMENT '税款所属期,如2026-09',
  should_tax    DECIMAL(12,2) NOT NULL DEFAULT 0 COMMENT '应纳税额',
  paid_tax      DECIMAL(12,2) NOT NULL DEFAULT 0 COMMENT '已缴税额',
  status        VARCHAR(20)  NOT NULL DEFAULT '待申报' COMMENT '状态: 待申报/已申报/已缴纳',
  operator      VARCHAR(50)  COMMENT '录入人账号',
  remark        VARCHAR(500) COMMENT '备注',
  create_time   DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '录入时间',
  FOREIGN KEY (taxpayer_id) REFERENCES taxpayer(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='税务申报表';

-- ---------- 初始化数据 ----------
-- 默认管理员: admin / 123456
-- 默认操作员:  zhangsan / 123456
INSERT INTO sys_user(username,password,real_name,role) VALUES
('admin','123456','系统管理员','ADMIN'),
('zhangsan','123456','张三','USER');

-- 测试纳税人
INSERT INTO taxpayer(taxpayer_name,tax_no,industry,legal_person,phone,address,remark) VALUES
('昆明示例科技有限公司','91530100MA6K12345X','软件和信息技术服务业','李四','0871-66668888','云南省昆明市五华区学府路1号','一般纳税人'),
('云南商贸有限公司','91530100MA6K67890Y','批发零售业','王五','0871-66669999','云南省昆明市盘龙区北京路100号','小规模纳税人');

-- 测试申报记录
INSERT INTO tax_declare(taxpayer_id,declare_type,period,should_tax,paid_tax,status,operator,remark) VALUES
(1,'增值税','2026-09',12500.00,12500.00,'已缴纳','zhangsan','9月增值税已结清'),
(1,'企业所得税','2026-Q3',30000.00,0.00,'待申报','admin','Q3季度预缴'),
(2,'增值税','2026-09',2300.00,0.00,'已申报','zhangsan','小规模纳税人季报');
