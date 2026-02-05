-- 医生表：与前端 Doctors 页面及 doctor-user-list 数据结构一致
-- 执行前请先创建数据库，例如: CREATE DATABASE IF NOT EXISTS qa_user DEFAULT CHARACTER SET utf8mb4;

DROP TABLE IF EXISTS doctor;

CREATE TABLE doctor (
    id          VARCHAR(32)  NOT NULL COMMENT '医生主键',
    username    VARCHAR(64)  NOT NULL COMMENT '登录用户名',
    password    VARCHAR(128) NOT NULL COMMENT '登录密码',
    name        VARCHAR(64)  NOT NULL COMMENT '医生姓名',
    title       VARCHAR(64)  NOT NULL COMMENT '职称',
    department  VARCHAR(64)  NOT NULL COMMENT '科室',
    avatar      VARCHAR(512) DEFAULT NULL COMMENT '头像 URL',
    experience  VARCHAR(128) DEFAULT NULL COMMENT '经验描述',
    specialties JSON        DEFAULT NULL COMMENT '擅长领域列表',
    is_active   TINYINT(1)   NOT NULL DEFAULT 1 COMMENT '是否在线 0否 1是',
    PRIMARY KEY (id),
    UNIQUE KEY uk_username (username)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='医生表';
