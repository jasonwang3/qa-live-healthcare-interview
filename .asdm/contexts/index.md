---
name: QA Live Healthcare - 工作空间索引
description: 专业在线医疗问诊平台的工作空间总览与导航
type: index
---

# QA Live Healthcare - 工作空间索引

## 项目概述

QA Live Healthcare 是一个**专业在线医疗问诊平台**，支持患者身份验证、浏览医生、提交医疗问题、查看医生回复等功能。当前为**骨架/原型阶段**，所有数据存储在前端静态 JSON 文件中，后端服务仅有最小化实现。本项目为面试/编码测试项目，候选人需使用 AI 辅助编码完成指定功能。

## 技术栈

| 层级 | 技术 | 版本 |
|------|------|------|
| **后端** | Java + Spring Boot | 17 / 3.5.7 |
| **前端** | Vue 3 + TypeScript + Vite | 3.5.10 / 5.5.3 / 5.4.8 |
| **UI 框架** | Ant Design Vue | 4.2.6 |
| **路由** | Vue Router | 4.6.3 |
| **日期处理** | dayjs | 1.11.19 |
| **构建工具** | Maven (后端) / npm (前端) | - |
| **数据库** | MySQL (待集成) | - |

## 项目结构

```
qa-live-healthcare-interview/
├── README.md                          # 面试要求文档
├── _TRAINING_ASSETS/                  # 参考资源压缩包
│   ├── qa-service-question.zip
│   └── qa-service-user.zip
├── server/                            # 后端微服务
│   ├── qa-service-user/               # 用户服务 (端口 8080)
│   │   └── src/main/java/com/leansofx/qaserviceuser/
│   │       ├── QaServiceUserApplication.java
│   │       ├── config/CorsConfig.java
│   │       └── controller/TestController.java
│   ├── qa-service-question/           # 问题服务 (端口 8081)
│   │   └── src/main/java/com/leansofx/qaservicequestion/
│   │       └── QaServiceQuestionApplication.java
│   └── qa-service-statistic/          # 统计服务 (空，仅 .gitkeep)
├── web/                               # 前端 SPA
│   └── qa-web/
│       ├── src/
│       │   ├── main.ts                # 应用入口
│       │   ├── App.vue                # 根布局组件
│       │   ├── router/index.ts        # 路由定义
│       │   ├── store/index.ts         # 响应式状态管理
│       │   ├── views/                 # 页面组件
│       │   │   ├── Home.vue           # 首页
│       │   │   ├── Consultation.vue   # 患者问诊
│       │   │   ├── DoctorLogin.vue    # 医生登录
│       │   │   ├── DoctorRoom.vue     # 医生诊室
│       │   │   ├── Doctors.vue        # 医生列表
│       │   │   └── About.vue          # 关于我们
│       │   ├── components/            # 共享组件
│       │   │   ├── AppHeader.vue      # 顶部导航栏
│       │   │   └── AppFooter.vue      # 页脚
│       │   └── data/                  # 静态 JSON 数据
│       │       ├── doctor-user-list.json
│       │       ├── patient-user.json
│       │       └── question-list.json
│       ├── package.json
│       ├── vite.config.ts
│       └── tsconfig.json
├── .asdm/                             # ASDM 工具集
└── .codebuddy/                        # CodeBuddy 配置
```

## 微服务架构

```mermaid
graph TB
    subgraph Frontend ["前端 (Vue 3 + Ant Design Vue)"]
        Web["qa-web<br/>端口: Vite Dev Server"]
    end

    subgraph Backend ["后端微服务 (Spring Boot 3.5.7)"]
        UserService["qa-service-user<br/>端口: 8080<br/>用户管理服务"]
        QuestionService["qa-service-question<br/>端口: 8081<br/>问题服务"]
        StatisticService["qa-service-statistic<br/>统计服务 (未实现)"]
    end

    subgraph Infrastructure ["基础设施 (待集成)"]
        MySQL["MySQL 数据库"]
        PhpMyAdmin["phpMyAdmin"]
    end

    Web -->|HTTP API| UserService
    Web -->|HTTP API| QuestionService
    Web -.->|HTTP API| StatisticService
    UserService -->|JDBC| MySQL
    PhpMyAdmin -->|管理| MySQL
```

## 业务上下文

### 核心用户角色

| 角色 | 描述 | 功能 |
|------|------|------|
| **患者** | 通过姓名+生日验证身份 | 浏览医生、提交问题、查看回复 |
| **医生** | 通过用户名+密码登录 | 查看待响应问题、文字回复、标记已解答 |

### 核心业务流程

```mermaid
sequenceDiagram
    participant P as 患者
    participant W as 前端应用
    participant S as 后端服务

    P->>W: 身份验证 (姓名+生日)
    W->>W: 查找/创建患者记录
    P->>W: 选择医生
    P->>W: 提交医疗问题
    W->>S: 保存问题 (待实现)

    Note over W: 医生端

    participant D as 医生
    D->>W: 登录 (用户名+密码)
    W->>W: 验证医生身份
    D->>W: 查看待响应问题
    D->>W: 文字回复/标记已解答
    W->>S: 保存回复 (待实现)
```

## 数据模型概览

| 实体 | 数量 | 当前存储 | 关键字段 |
|------|------|----------|----------|
| **Doctor** | 5 | 前端 JSON | id, username, password, name, title, department, specialties, isActive |
| **Patient** | 5 | 前端 JSON | id, name, birthday, phone, gender |
| **Question** | 7 | 前端 JSON | id, patientId, doctorId, question, status, answer |

> 详细数据模型见 [data-models.md](data-models.md)

## API 概览

### qa-service-user (端口 8080)

| 方法 | 端点 | 描述 | 状态 |
|------|------|------|------|
| GET | `/api/test/cors` | CORS 测试 | 已实现 |
| POST | `/api/test/cors` | CORS POST 测试 | 已实现 |
| GET | `/actuator/health` | 健康检查 | 已实现 |
| GET | `/actuator/info` | 应用信息 | 已实现 |

### qa-service-question (端口 8081)

| 方法 | 端点 | 描述 | 状态 |
|------|------|------|------|
| - | - | 无业务 API | 未实现 |

> 详细 API 定义见 [api.md](api.md)

## 开发指南

### 启动命令

```bash
# 后端 - qa-service-user
cd server/qa-service-user && ./mvnw spring-boot:run

# 后端 - qa-service-question
cd server/qa-service-question && ./mvnw spring-boot:run

# 前端
cd web/qa-web && npm install && npm run dev
```

### 前端路由

| 路径 | 页面 | 描述 |
|------|------|------|
| `/` | Home | 首页 - 统计数据、在线诊室 |
| `/consultation` | Consultation | 患者身份验证与问诊 |
| `/consultation/:doctorUsername` | ConsultationRoom | 指定医生的问诊 |
| `/doctors` | Doctors | 医生列表 |
| `/doctor/login` | DoctorLogin | 医生登录 |
| `/doctor/room/:username` | DoctorRoom | 医生诊室 |
| `/about` | About | 关于我们 |

### 测试账号

| 角色 | 用户名 | 密码 |
|------|--------|------|
| 医生 | dr-zhang-wei | 123456 |
| 医生 | dr-li-na | 123456 |
| 医生 | dr-wang-qiang | 123456 |
| 医生 | dr-chen-jie | 123456 |

## 面试要求摘要

1. **中英文切换** - 首页添加语言切换下拉菜单，语言资源文件保存在 `web/qa-web/src/locales/`
2. **MySQL 数据迁移** - 医生数据迁移到 MySQL，创建 docker-compose.yml (MySQL + phpMyAdmin)，在 qa-service-user 中创建医生列表 API
3. **前后端联调** - 前端 Doctors.vue 对接后端 API
4. **API 测试** - curl 测试脚本 + API_TEST.md
5. **API 文档** - /docs/api.md 文档

## 上下文文件导航

| 文件 | 描述 | 状态 |
|------|------|------|
| [index.md](index.md) | 工作空间索引与导航 | 已生成 |
| [standard-project-structure.md](standard-project-structure.md) | 标准项目结构 | 待生成 |
| [standard-coding-style.md](standard-coding-style.md) | 标准编码风格 | 待生成 |
| [data-models.md](data-models.md) | 数据模型与关系 | 待生成 |
| [deployment.md](deployment.md) | 部署配置 | 待生成 |
| [api.md](api.md) | API 定义与文档 | 待生成 |
| [architecture.md](architecture.md) | 架构概览 | 待生成 |
