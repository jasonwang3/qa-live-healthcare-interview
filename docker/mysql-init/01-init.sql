-- Docker MySQL 首次启动时执行，创建医生表并导入初始数据
-- 依赖 docker-compose 中 MYSQL_DATABASE=qa_user 已创建
-- 文件请保存为 UTF-8 编码

-- 会话与库统一为 utf8mb4，保证中文正确写入
SET NAMES 'utf8mb4';
ALTER DATABASE qa_user CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

-- 显式创建 qa_user@'%' 并使用 mysql_native_password，避免 MySQL 8 默认 caching_sha2_password 导致 phpMyAdmin 连接被拒
DROP USER IF EXISTS 'qa_user'@'%';
CREATE USER 'qa_user'@'%' IDENTIFIED WITH mysql_native_password BY 'qa_user_pwd';
GRANT ALL PRIVILEGES ON qa_user.* TO 'qa_user'@'%';
FLUSH PRIVILEGES;

USE qa_user;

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

INSERT INTO doctor (id, username, password, name, title, department, avatar, experience, specialties, is_active) VALUES
('doc001', 'dr-zhang-wei', '123456', '张伟医生', '主任医师', '心内科',
 'https://images.pexels.com/photos/5215024/pexels-photo-5215024.jpeg?auto=compress&cs=tinysrgb&w=400',
 '15年临床经验', '["高血压","冠心病","心律失常"]', 1),
('doc002', 'dr-li-na', '123456', '李娜医生', '副主任医师', '儿科',
 'https://images.pexels.com/photos/5327585/pexels-photo-5327585.jpeg?auto=compress&cs=tinysrgb&w=400',
 '10年临床经验', '["儿童感冒","儿童发育","疫苗接种"]', 1),
('doc003', 'dr-wang-qiang', '123456', '王强医生', '主治医师', '骨科',
 'https://images.pexels.com/photos/5452293/pexels-photo-5452293.jpeg?auto=compress&cs=tinysrgb&w=400',
 '8年临床经验', '["骨折","关节炎","运动损伤"]', 1),
('doc004', 'dr-liu-min', '123456', '刘敏医生', '主任医师', '妇产科',
 'https://images.pexels.com/photos/5452201/pexels-photo-5452201.jpeg?auto=compress&cs=tinysrgb&w=400',
 '18年临床经验', '["孕期保健","妇科炎症","产后恢复"]', 0),
('doc005', 'dr-chen-jie', '123456', '陈杰医生', '副主任医师', '消化内科',
 'https://images.pexels.com/photos/5215024/pexels-photo-5215024.jpeg?auto=compress&cs=tinysrgb&w=400',
 '12年临床经验', '["胃炎","肠道疾病","肝病"]', 1);
