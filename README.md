# web-ai-code · Java Web 学习练习

跟着黑马程序员新版 JavaWeb 课程边学边敲的练习仓库，从 HTML/CSS 到 Maven、JDBC、Spring Boot、MyBatis，一个知识点一个模块。目前学到 MyBatis 的 XML 映射，每天的进度见 [`progress/javaweb.md`](progress/javaweb.md)。

## 技术栈

- **语言：** Java 17
- **构建：** Maven（`springboot-web-01` 用 Gradle）
- **框架：** Spring Boot 3.5 / 4.x、MyBatis
- **数据库：** MySQL 8，JDBC，Druid 连接池
- **工具：** Lombok、Hutool、JUnit 5
- **前端：** HTML、CSS、原生 JS（fetch）

## 目录

| 模块 | 内容 |
|---|---|
| `frontend/` | HTML/CSS 入门，仿央视新闻页面的排版与选择器练习 |
| `maven_model_1~3/` | Maven 项目结构、依赖管理；`UserService` 按身份证号算年龄和性别，配 JUnit 5 单元测试 |
| `JDBC_dome/` | 原生 JDBC 五步：注册驱动、获取连接、执行 SQL、处理结果、释放资源 |
| `demo/` | 第一个 Spring Boot 程序，`HelloController` 接收请求参数，读取请求路径、方法、请求头 |
| `springboot-web-01/` | 分层案例：Controller → Service → Dao，从文本文件读用户数据，返回 JSON，前端页面用 fetch 渲染成表格（Gradle 版） |
| `springboot-web-maven/` | 同一个案例的 Maven 版 |
| `Mybatis_dome/` | MyBatis 增删改查：先用注解写，再改成 Mapper XML 映射，用 `@SpringBootTest` 测试 |
| `study-board/` | 自己的打卡板：Spring Boot + MyBatis + MySQL，网页打卡、周目标，问 AI 接 DeepSeek 并能调用工具改进度；部署步骤见它的 README |
| `sql/` | 数据库表结构（`schema/`）和每天的建表、改表、增删改记录（`history/`） |

## 运行

1. 用 IntelliJ IDEA 打开要跑的模块（每个模块是独立项目）。
2. Spring Boot 模块运行带 `@SpringBootApplication` 的启动类，默认端口 8080。
   - `demo`：访问 `http://localhost:8080/hello?name=Tom`
   - `springboot-web-01` / `springboot-web-maven`：访问 `http://localhost:8080/user.html`
3. `Mybatis_dome` 需要 MySQL。数据库配置含密码没有提交，先建表（见 `sql/schema/db02.sql`），再新建 `Mybatis_dome/src/main/resources/application.properties`：

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/db02
spring.datasource.username=你的用户名
spring.datasource.password=你的密码
mybatis.mapper-locations=classpath:shop/guxinideng/mybatis_dome/mapper/*.xml
```

然后运行 `MybatisDomeApplicationTests` 里的测试方法。

## 学到的东西

- 三层架构为什么要分层，每层负责什么
- Spring Boot 怎么接收请求、返回 JSON
- JDBC 的流程和它为什么麻烦，MyBatis 帮我省掉了哪些代码
- MyBatis 注解写法和 XML 映射写法的区别，`#{}` 占位符
- Maven 依赖管理、JUnit 5 单元测试
- MySQL 建表、改表，常见报错码（1146 表不存在、1366 字段值不合法等）怎么排查

## 进度

- [x] HTML / CSS
- [x] Maven、JUnit
- [x] HTTP 请求与响应、Spring Boot 入门
- [x] 分层解耦（Controller / Service / Dao）
- [x] MySQL、JDBC
- [x] MyBatis 注解与 XML 增删改查
- [ ] Tlias 管理系统：部门、员工管理
- [ ] 登录认证、AOP
- [ ] Spring 原理、Maven 高级
- [ ] 前端 Vue
- [ ] Linux、Docker 部署
