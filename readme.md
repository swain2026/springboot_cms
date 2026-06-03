# Spring Boot CMS 内容管理系统

## 项目简介

这是一个基于 Spring Boot 3.5 的 CMS（内容管理系统）后端接口项目，采用主流的企业级技术栈，提供完整的用户权限管理和内容管理功能。

## 技术栈

| 技术 | 版本 | 说明 |
|------|------|------|
| Spring Boot | 3.5.0 | 核心框架 |
| Spring Security | 6.x | 安全认证框架 |
| MyBatis Plus | 3.5.7 | ORM 框架 |
| MySQL | 8.0+ | 关系型数据库 |
| Redis | 6.0+ | 缓存数据库 |
| JWT | 0.12.6 | Token 认证 |
| Lombok | - | 简化代码 |

## 项目结构

```
springboot_cms/
├── src/main/java/com/cms/
│   ├── CmsApplication.java              # 启动类
│   ├── common/                          # 通用类
│   │   ├── PageQuery.java               # 分页查询参数
│   │   ├── PageResult.java              # 分页返回结果
│   │   └── Result.java                  # 统一响应结果
│   ├── config/                          # 配置类
│   │   ├── JwtConfig.java               # JWT 配置
│   │   ├── MybatisPlusConfig.java       # MyBatis Plus 配置
│   │   ├── MyMetaObjectHandler.java     # 自动填充处理器
│   │   ├── RedisConfig.java             # Redis 配置
│   │   └── SecurityConfig.java          # Spring Security 配置
│   ├── controller/                      # 控制层
│   │   ├── AuthController.java          # 认证接口
│   │   ├── CmsCategoryController.java   # 内容分类接口
│   │   ├── CmsContentController.java    # 内容管理接口
│   │   ├── SysMenuController.java       # 菜单管理接口
│   │   ├── SysRoleController.java       # 角色管理接口
│   │   └── SysUserController.java       # 用户管理接口
│   ├── dto/                             # 数据传输对象
│   │   └── LoginDTO.java                # 登录参数
│   ├── entity/                          # 实体类
│   │   ├── BaseEntity.java              # 基础实体
│   │   ├── CmsCategory.java             # 内容分类实体
│   │   ├── CmsContent.java              # 内容实体
│   │   ├── SysMenu.java                 # 菜单实体
│   │   ├── SysRole.java                 # 角色实体
│   │   └── SysUser.java                 # 用户实体
│   ├── exception/                       # 异常处理
│   │   └── GlobalExceptionHandler.java  # 全局异常处理器
│   ├── mapper/                          # 数据访问层
│   │   ├── CmsCategoryMapper.java
│   │   ├── CmsContentMapper.java
│   │   ├── SysMenuMapper.java
│   │   ├── SysRoleMapper.java
│   │   └── SysUserMapper.java
│   ├── security/                        # 安全模块
│   │   └── JwtAuthenticationFilter.java # JWT 认证过滤器
│   ├── service/                         # 业务逻辑层
│   │   ├── AuthService.java
│   │   ├── CmsCategoryService.java
│   │   ├── CmsContentService.java
│   │   ├── SysMenuService.java
│   │   ├── SysRoleService.java
│   │   └── SysUserService.java
│   ├── utils/                           # 工具类
│   │   └── JwtUtils.java                # JWT 工具类
│   └── vo/                              # 视图对象
│       └── LoginVO.java                 # 登录返回对象
├── src/main/resources/
│   ├── application.yml                  # 应用配置
│   └── sql/
│       └── cms_db.sql                   # 数据库脚本
└── pom.xml                              # Maven 配置
```

## 快速开始

### 环境要求

- JDK 17+
- Maven 3.6+
- MySQL 8.0+
- Redis 6.0+

### 数据库配置

1. 创建数据库并执行初始化脚本：

```bash
mysql -u root -p < src/main/resources/sql/cms_db.sql
```

2. 修改 `application.yml` 中的数据库连接信息：

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/cms_db?useUnicode=true&characterEncoding=utf8&serverTimezone=Asia/Shanghai&useSSL=false
    username: root
    password: your_password
```

### Redis 配置

修改 `application.yml` 中的 Redis 连接信息：

```yaml
spring:
  data:
    redis:
      host: localhost
      port: 6379
      password: your_password
```

### 启动项目

```bash
mvn spring-boot:run
```

或者打包后运行：

```bash
mvn clean package
java -jar target/springboot-cms-1.0.0.jar
```

### 默认账号

| 用户名 | 密码 | 角色 |
|--------|------|------|
| admin | 123456 | 超级管理员 |

## API 接口文档

### 统一响应格式

```json
{
  "code": 200,
  "message": "操作成功",
  "data": {}
}
```

### 认证接口

#### 1. 用户登录

- **接口地址**: `POST /api/auth/login`
- **请求参数**:

```json
{
  "username": "admin",
  "password": "123456"
}
```

- **响应示例**:

```json
{
  "code": 200,
  "message": "操作成功",
  "data": {
    "token": "eyJhbGciOiJIUzM4NCJ9...",
    "userId": 1,
    "username": "admin",
    "nickname": "管理员"
  }
}
```

#### 2. 用户登出

- **接口地址**: `POST /api/auth/logout`
- **请求头**: `Authorization: Bearer {token}`

### 用户管理接口

#### 1. 分页查询用户

- **接口地址**: `GET /api/system/user/page`
- **请求参数**:
  - `pageNum`: 页码（默认 1）
  - `pageSize`: 每页条数（默认 10）
  - `keyword`: 搜索关键词（用户名/昵称）

#### 2. 获取用户详情

- **接口地址**: `GET /api/system/user/{id}`

#### 3. 新增用户

- **接口地址**: `POST /api/system/user`
- **请求参数**:

```json
{
  "username": "test",
  "password": "123456",
  "nickname": "测试用户",
  "email": "test@example.com",
  "status": 1
}
```

#### 4. 更新用户

- **接口地址**: `PUT /api/system/user`

#### 5. 删除用户

- **接口地址**: `DELETE /api/system/user/{id}`

### 角色管理接口

#### 1. 分页查询角色

- **接口地址**: `GET /api/system/role/page`

#### 2. 获取所有角色列表

- **接口地址**: `GET /api/system/role/list`

#### 3. 新增角色

- **接口地址**: `POST /api/system/role`

```json
{
  "name": "编辑",
  "code": "EDITOR",
  "description": "内容编辑",
  "status": 1
}
```

### 菜单管理接口

#### 1. 获取菜单树

- **接口地址**: `GET /api/system/menu/tree`

#### 2. 新增菜单

- **接口地址**: `POST /api/system/menu`

```json
{
  "parentId": 0,
  "name": "系统管理",
  "path": "/system",
  "component": "Layout",
  "icon": "system",
  "type": 1,
  "sort": 1,
  "status": 1
}
```

### 内容分类接口

#### 1. 获取分类树

- **接口地址**: `GET /api/content/category/tree`

#### 2. 获取分类列表

- **接口地址**: `GET /api/content/category/list`

#### 3. 新增分类

- **接口地址**: `POST /api/content/category`

```json
{
  "parentId": 0,
  "name": "技术文章",
  "description": "技术相关文章",
  "sort": 1,
  "status": 1
}
```

### 内容管理接口

#### 1. 分页查询内容

- **接口地址**: `GET /api/content/page`
- **请求参数**:
  - `pageNum`: 页码
  - `pageSize`: 每页条数
  - `keyword`: 标题关键词
  - `categoryId`: 分类 ID

#### 2. 获取内容详情

- **接口地址**: `GET /api/content/{id}`

#### 3. 新增内容

- **接口地址**: `POST /api/content`

```json
{
  "categoryId": 1,
  "title": "Spring Boot 入门教程",
  "summary": "本文介绍 Spring Boot 的基础使用...",
  "content": "<p>完整的文章内容...</p>",
  "coverImage": "https://example.com/cover.jpg",
  "author": "admin",
  "isTop": 0,
  "isHot": 0,
  "status": 1
}
```

#### 4. 更新内容

- **接口地址**: `PUT /api/content`

#### 5. 删除内容

- **接口地址**: `DELETE /api/content/{id}`

## 核心功能特性

### 1. 用户权限管理

- **RBAC 权限模型**: 用户-角色-菜单三级权限控制
- **JWT 认证**: 无状态 Token 认证机制
- **密码加密**: BCrypt 密码加密存储
- **Token 过期**: 支持 Token 自动过期

### 2. 系统管理

- **用户管理**: 用户增删改查、状态管理
- **角色管理**: 角色增删改查、角色编码
- **菜单管理**: 树形菜单、权限标识管理

### 3. 内容管理

- **分类管理**: 无限级分类树
- **内容管理**: 富文本内容、封面图、摘要
- **内容属性**: 置顶、热门、浏览量统计
- **状态管理**: 草稿、已发布、下架

## 数据库设计

### 核心数据表

| 表名 | 说明 |
|------|------|
| sys_user | 用户表 |
| sys_role | 角色表 |
| sys_user_role | 用户角色关联表 |
| sys_menu | 菜单表 |
| sys_role_menu | 角色菜单关联表 |
| cms_category | 内容分类表 |
| cms_content | 内容表 |

### 数据库 ER 关系

```
sys_user (1) ---> (N) sys_user_role <--- (N) sys_role
                                      |
                                      v
sys_menu (1) ---> (N) sys_role_menu <--- (1) sys_role

cms_category (1) ---> (N) cms_content
```

## 配置说明

### JWT 配置

```yaml
jwt:
  secret: cms-secret-key-2024-springboot-jwt-token  # 密钥
  expiration: 86400000                               # 过期时间（24小时，毫秒）
  header: Authorization                              # 请求头名称
  prefix: Bearer                                     # Token 前缀
```

### MyBatis Plus 配置

- 自动驼峰命名转换
- 逻辑删除（deleted 字段）
- 分页插件
- 自动填充创建时间、更新时间

## 开发规范

### 代码规范

1. **命名规范**:
   - 类名: 大驼峰（PascalCase）
   - 方法名/变量名: 小驼峰（camelCase）
   - 常量: 全大写 + 下划线（SNAKE_CASE）

2. **分层规范**:
   - Controller: 参数校验、调用 Service、返回结果
   - Service: 业务逻辑处理
   - Mapper: 数据库操作
   - Entity: 数据库实体
   - DTO: 数据传输对象（入参）
   - VO: 视图对象（出参）

### API 规范

1. **RESTful 风格**:
   - GET: 查询
   - POST: 新增
   - PUT: 更新
   - DELETE: 删除

2. **统一响应**:
   - 成功: `code = 200`
   - 失败: `code != 200`，`message` 为错误信息

## 部署说明

### Docker 部署

创建 `Dockerfile`:

```dockerfile
FROM openjdk:17-jdk-slim
VOLUME /tmp
COPY target/springboot-cms-1.0.0.jar app.jar
ENTRYPOINT ["java", "-jar", "/app.jar"]
```

构建并运行:

```bash
docker build -t springboot-cms .
docker run -d -p 8080:8080 --name cms springboot-cms
```

### Nginx 反向代理

```nginx
server {
    listen 80;
    server_name your-domain.com;

    location /api/ {
        proxy_pass http://localhost:8080/api/;
        proxy_set_header Host $host;
        proxy_set_header X-Real-IP $remote_addr;
    }
}
```

## 常见问题

### 1. 启动报错：数据库连接失败

检查 MySQL 服务是否启动，配置文件中的用户名密码是否正确。

### 2. Token 认证失败

检查请求头格式是否正确：`Authorization: Bearer {token}`

### 3. 跨域问题

项目已配置全局 CORS，支持所有来源。如需限制，修改 `SecurityConfig.java` 中的配置。

## 许可证

MIT License

## 联系方式

如有问题或建议，请提交 Issue 或 Pull Request。
