# 智能学生辅助管理系统 (Student Management System)

基于 **Spring Boot 3 + Vue 3 + Element Plus** 的全栈企业级管理系统。

## 技术栈

| 层级 | 技术 |
|---|---|
| 后端框架 | Spring Boot 3.2 |
| 持久层 | MyBatis + PageHelper |
| 数据库 | MySQL |
| 认证授权 | JWT Token |
| 文件存储 | 阿里云 OSS |
| 前端框架 | Vue 3 + Vite |
| UI 组件库 | Element Plus |
| 路由 | Vue Router |

## 功能模块

- **班级管理** - 班级信息的增删改查、分页查询
- **学员管理** - 学员信息管理、违纪记录统计
- **部门管理** - 组织架构的部门管理
- **员工管理** - 员工信息 CRUD、多条件搜索、工作经历管理
- **登录认证** - JWT Token 鉴权、拦截器
- **文件上传** - 支持本地和阿里云 OSS 上传
- **操作日志** - AOP 切面自动记录用户操作
- **数据统计** - 学员/员工/日志的可视化统计报表
- **全局异常处理** - 统一异常拦截与响应

## 项目结构

```
├── backend/                     # SpringBoot 后端
│   ├── src/main/java/com/tlias/
│   │   ├── controller/         # 控制器层
│   │   ├── service/            # 业务逻辑层
│   │   ├── mapper/             # 数据访问层
│   │   ├── pojo/               # 实体类
│   │   ├── filter/             # 过滤器
│   │   ├── interceptor/        # 拦截器
│   │   ├── aop/                # AOP 切面
│   │   ├── config/             # 配置类
│   │   ├── exception/          # 异常处理
│   │   └── utils/              # 工具类
│   ├── aliyun-oss-spring-boot-autoconfigure/  # OSS 自动配置
│   └── tlias-utils/            # 通用工具模块
├── frontend/                   # Vue 3 前端
│   ├── src/
│   │   ├── api/                # API 接口封装
│   │   ├── router/             # 路由配置
│   │   ├── utils/              # 工具函数(请求拦截器)
│   │   └── views/              # 页面组件
│   └── vite.config.js
└── README.md
```

## 启动方式

### 后端
```bash
# 1. 创建数据库
CREATE DATABASE student_management;

# 2. 修改 application.yml 中的数据库连接信息

# 3. 启动后端
cd backend
mvn spring-boot:run
```

### 前端
```bash
cd frontend
npm install
npm run dev
```

## 环境要求

- JDK 17+
- Maven 3.6+
- Node.js 16+
- MySQL 8.0+
