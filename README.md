# 学枢 - 大学校园闲置教辅循环平台

## 项目简介
这是一个基于 Spring Boot + MySQL 的大学校园闲置教辅循环交易平台。

## 技术栈
- Java 17
- Spring Boot 3.2.5
- Spring Data JPA
- MySQL 8.0+
- Maven

## 环境准备

### 1. 安装必要软件
- **JDK 17**: 从 Oracle 或 Adoptium 下载安装
- **MySQL**: 下载并安装 MySQL 8.0+
- **IDEA**: 安装 IntelliJ IDEA 旗舰版（推荐）或社区版
- **Maven**: IDEA 自带，无需单独安装

### 2. 配置 MySQL
```sql
-- 创建数据库
CREATE DATABASE xueshu DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

-- 创建用户（可选）
CREATE USER 'xueshu'@'localhost' IDENTIFIED BY 'password';
GRANT ALL PRIVILEGES ON xueshu.* TO 'xueshu'@'localhost';
FLUSH PRIVILEGES;
```

## 项目配置

### 1. 修改数据库配置
打开 `src/main/resources/application.yml`，修改数据库密码：
```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/xueshu?useUnicode=true&characterEncoding=utf-8&useSSL=false&serverTimezone=Asia/Shanghai
    username: root
    password: 你的MySQL密码   # 改成你的密码
```

## 在 IDEA 中运行项目

### 1. 导入项目
1. 打开 IDEA
2. 选择 `File` -> `Open`
3. 选择 `xueshu-platform` 文件夹
4. 等待 Maven 依赖下载完成

### 2. 运行项目
1. 找到 `src/main/java/com/xueshu/XueshuApplication.java`
2. 右键点击文件，选择 `Run 'XueshuApplication'`
3. 或者点击文件中的绿色运行按钮

### 3. 访问项目
打开浏览器访问：`http://localhost:8080`

## 项目结构
```
xueshu-platform/
├── src/
│   ├── main/
│   │   ├── java/com/xueshu/
│   │   │   ├── XueshuApplication.java    # 启动类
│   │   │   ├── entity/                    # 实体类
│   │   │   │   ├── User.java
│   │   │   │   └── Book.java
│   │   │   ├── repository/                # 数据访问层
│   │   │   │   └── BookRepository.java
│   │   │   └── controller/                # 控制器
│   │   │       ├── BookController.java
│   │   │       └── PageController.java
│   │   └── resources/
│   │       ├── application.yml            # 配置文件
│   │       ├── schema.sql                 # 数据库初始化脚本
│   │       └── static/                    # 静态资源（HTML页面）
│   │           └── index.html
│   └── test/
└── pom.xml                                 # Maven 配置
```

## API 接口
- `GET /api/books` - 获取所有图书列表
- `GET /api/books/{id}` - 获取单本图书详情
- `POST /api/books` - 创建新图书

## 页面路由
- `/` - 首页
- `/profile` - 个人中心
- `/publish` - 发布页面
- `/messages` - 消息页面
- `/auth` - 登录注册页面

## 下一步开发建议
1. 完善用户登录注册功能
2. 实现图片上传功能
3. 添加订单管理模块
4. 实现消息通知功能
5. 添加管理员后台

## 常见问题
### Q: 启动时报错 "Communications link failure"
A: 检查 MySQL 是否启动，以及 application.yml 中的数据库配置是否正确。

### Q: Maven 依赖下载慢
A: 在 IDEA 设置中配置 Maven 镜像为阿里云镜像。

### Q: 如何打包部署？
A: 运行 `mvn clean package`，生成的 jar 包在 target 目录下，用 `java -jar xxx.jar` 运行。
