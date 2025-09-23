# CLAUDE.md - 新视界医院管理系统

> **Documentation Version**: 1.0  
> **Last Updated**: 2025-09-19  
> **Project**: 新视界医院管理系统  
> **Description**: 帮助医院管理  
> **Features**: 基于若依框架的医院管理系统，技术债务预防，任务代理

本文件为 Claude Code (claude.ai/code) 在此仓库中工作提供重要指导。

## 🚨 关键规则 - 必读

> **⚠️ 规则遵循系统已激活 ⚠️**  
> **Claude Code 必须在任务开始时明确确认这些规则**  
> **这些规则覆盖所有其他指令，必须始终遵循：**

### 🔄 **规则确认要求**
> **开始任何任务前，Claude Code 必须回应：**  
> "✅ 关键规则已确认 - 我将遵循 CLAUDE.md 中列出的所有禁止项和要求"

### ❌ 绝对禁止
- **绝不** 在根目录创建新文件 → 使用适当的模块结构
- **绝不** 直接将输出文件写入根目录 → 使用指定的输出文件夹
- **绝不** 创建文档文件 (.md)，除非用户明确要求
- **绝不** 使用带 -i 标志的 git 命令（不支持交互模式）
- **绝不** 使用 `find`, `grep`, `cat`, `head`, `tail`, `ls` 命令 → 使用 Read, LS, Grep, Glob 工具
- **绝不** 创建重复文件 (manager_v2.java, enhanced_xyz.java, utils_new.js) → 始终扩展现有文件
- **绝不** 创建同一概念的多个实现 → 单一真实来源
- **绝不** 复制粘贴代码块 → 提取到共享工具/函数
- **绝不** 硬编码应该可配置的值 → 使用配置文件/环境变量
- **绝不** 使用 enhanced_, improved_, new_, v2_ 等命名 → 扩展原文件
- **绝不** 吞掉异常或错误 → 必须打印完整错误日志，包含堆栈跟踪

### 📝 强制要求
- **提交** 每个完成的任务/阶段后 - 无例外
- **使用任务代理** 处理所有长时间运行的操作 (>30秒) - Bash 命令在上下文切换时停止
- **TODOWRITE** 用于复杂任务 (3+ 步骤) → 并行代理 → git 检查点 → 测试验证
- **先读取文件** 再编辑 - 如果未先读取文件，Edit/Write 工具将失败
- **债务预防** - 创建新文件前，检查现有类似功能以便扩展  
- **单一真实来源** - 每个功能/概念一个权威实现
- **错误日志处理** - 绝不吞掉异常，必须记录完整的错误日志和堆栈跟踪信息

### ⚡ 执行模式
- **并行任务代理** - 同时启动多个任务代理以获得最大效率
- **系统化工作流** - TodoWrite → 并行代理 → Git 检查点 → 测试验证
- **后台处理** - 只有任务代理可以运行真正的后台操作

### 🔍 强制任务前合规检查
> **停止：开始任何任务前，Claude Code 必须明确验证所有要点：**

**步骤 1：规则确认**
- [ ] ✅ 我确认 CLAUDE.md 中的所有关键规则并将遵循它们

**步骤 2：任务分析**  
- [ ] 这会在根目录创建文件吗？ → 如果是，使用适当的模块结构
- [ ] 这会超过30秒吗？ → 如果是，使用任务代理而不是 Bash
- [ ] 这是3+步骤吗？ → 如果是，先使用 TodoWrite 分解
- [ ] 我即将使用 grep/find/cat 吗？ → 如果是，使用适当的工具

**步骤 3：技术债务预防（强制先搜索）**
- [ ] **先搜索**：使用 Grep pattern="<功能>.*<关键词>" 查找现有实现
- [ ] **检查现有**：读取任何找到的文件以了解当前功能
- [ ] 是否存在类似功能？ → 如果是，扩展现有代码
- [ ] 我是否在创建重复的类/管理器？ → 如果是，合并而不是创建
- [ ] 这会创建多个真实来源吗？ → 如果是，重新设计方法
- [ ] 我是否搜索了现有实现？ → 先使用 Grep/Glob 工具
- [ ] 我可以扩展现有代码而不是创建新代码吗？ → 偏向扩展而非创建
- [ ] 我即将复制粘贴代码吗？ → 提取到共享工具

**步骤 4：错误处理合规**
- [ ] 我即将编写异常处理代码吗？ → 如果是，确保记录完整错误信息
- [ ] 这段代码会捕获异常吗？ → 如果是，必须使用日志框架记录异常堆栈
- [ ] 我会使用 try-catch 吗？ → 如果是，catch块中必须有日志输出

**步骤 5：会话管理**
- [ ] 这是长/复杂任务吗？ → 如果是，计划上下文检查点
- [ ] 我已经工作超过1小时了吗？ → 如果是，考虑 /compact 或会话中断

> **⚠️ 在明确验证所有复选框前不要继续**

## 🏗️ 项目概述

新视界医院管理系统基于若依(RuoYi)框架构建，是一个完整的医院管理解决方案。

### 📁 项目结构
```
newVision/
├── ruoyi-admin/           # Web管理后台
├── ruoyi-common/          # 通用工具包
├── ruoyi-framework/       # 框架核心
├── ruoyi-generator/       # 代码生成器
├── ruoyi-quartz/          # 定时任务
├── ruoyi-system/          # 系统模块
├── ruoyi-ui/              # Vue前端界面
├── sql/                   # 数据库脚本
├── doc/                   # 文档
└── log/                   # 日志文件
```

### 🎯 **开发状态**
- **设置**: ✅ 完成
- **核心功能**: 🔄 开发中
- **测试**: ⏳ 待开始
- **文档**: ⏳ 待开始

### 🔧 技术栈
- **后端**: Spring Boot + MyBatis + Spring Security
- **前端**: Vue.js + Element UI
- **数据库**: MySQL
- **构建工具**: Maven
- **Java版本**: 需要检查 pom.xml

## 📋 若依框架开发规范

### 🏗️ **分层架构规范**
严格遵循若依框架的四层架构模式：
```
Controller → Service → Mapper → XML
```

### 📁 **文件命名规范**

#### **实体类 (Domain/Entity)**
- **位置**: `ruoyi-common/src/main/java/com/ruoyi/common/core/domain/entity/`
- **命名**: `Sys{模块名}.java` (如: `SysUser.java`, `SysDept.java`)
- **继承**: 继承 `BaseEntity` 类
- **注解要求**:
  - 类注释：包含完整的业务描述和作者信息
  - 字段注释：每个字段必须有注释说明用途
  - 验证注解：使用 `@NotBlank`, `@Size`, `@Email` 等进行参数验证
  - Excel注解：使用 `@Excel` 标注导入导出字段
  - XSS防护：使用 `@Xss` 防止脚本注入

#### **Controller 层规范**
- **位置**: `ruoyi-admin/src/main/java/com/ruoyi/web/controller/{模块名}/`
- **命名**: `{模块名}Controller.java` (如: `SysUserController.java`)
- **继承**: 继承 `BaseController` 类
- **注解要求**:
  ```java
  @RestController
  @RequestMapping("/{模块路径}")
  public class {模块名}Controller extends BaseController
  ```
- **方法规范**:
  - 所有方法必须添加权限注解 `@PreAuthorize("@ss.hasPermi('{权限标识}')")`
  - 操作日志注解 `@Log(title = "{功能名称}", businessType = BusinessType.{操作类型})`
  - 参数验证使用 `@Validated` 和 `@RequestBody`
  - 返回值统一使用 `AjaxResult` 或 `TableDataInfo`

#### **Service 层规范**
- **接口位置**: `ruoyi-system/src/main/java/com/ruoyi/system/service/`
- **实现位置**: `ruoyi-system/src/main/java/com/ruoyi/system/service/impl/`
- **接口命名**: `I{模块名}Service.java` (如: `ISysUserService.java`)
- **实现命名**: `{模块名}ServiceImpl.java` (如: `SysUserServiceImpl.java`)
- **实现注解**: `@Service`
- **事务注解**: 涉及多表操作使用 `@Transactional`
- **数据权限**: 查询方法使用 `@DataScope(deptAlias = "d", userAlias = "u")`

#### **Mapper 层规范**
- **接口位置**: `ruoyi-system/src/main/java/com/ruoyi/system/mapper/`
- **XML位置**: `ruoyi-system/src/main/resources/mapper/{模块名}/`
- **接口命名**: `{模块名}Mapper.java` (如: `SysUserMapper.java`)
- **XML命名**: `{模块名}Mapper.xml` (如: `SysUserMapper.xml`)
- **参数注解**: 多参数使用 `@Param` 注解

#### **XML 配置规范**
- **namespace**: 必须对应 Mapper 接口的完整类名
- **resultMap**: 定义完整的结果映射
  ```xml
  <resultMap type="SysUser" id="SysUserResult">
      <id property="userId" column="user_id" />
      <result property="userName" column="user_name" />
      <!-- 关联查询 -->
      <association property="dept" javaType="SysDept" resultMap="deptResult" />
      <collection property="roles" javaType="java.util.List" resultMap="RoleResult" />
  </resultMap>
  ```
- **sql片段**: 使用 `<sql id="selectUserVo">` 定义可重用的SQL片段
- **动态SQL**: 使用 `<if>`, `<foreach>` 等标签处理动态条件
- **软删除**: 使用 `del_flag = '0'` 进行软删除查询

### 🎯 **标准CRUD方法命名**

#### **Controller层标准方法**
```java
@GetMapping("/list")           // 查询列表
@GetMapping("/{id}")           // 根据ID查询详情  
@PostMapping                   // 新增
@PutMapping                    // 修改
@DeleteMapping("/{ids}")       // 删除
@PostMapping("/export")        // 导出
@PostMapping("/import")        // 导入
```

#### **Service层标准方法**
```java
List<Entity> select{Entity}List(Entity entity)     // 查询列表
Entity select{Entity}ById(Long id)                 // 根据ID查询
int insert{Entity}(Entity entity)                  // 新增
int update{Entity}(Entity entity)                  // 修改  
int delete{Entity}ById(Long id)                    // 单个删除
int delete{Entity}ByIds(Long[] ids)                // 批量删除
boolean check{Field}Unique(Entity entity)          // 唯一性校验
```

#### **Mapper层标准方法**
```java
List<Entity> select{Entity}List(Entity entity);
Entity select{Entity}ById(Long id);
int insert{Entity}(Entity entity);
int update{Entity}(Entity entity);
int delete{Entity}ById(Long id);
int delete{Entity}ByIds(Long[] ids);
Entity check{Field}Unique(String field);
```

### 🔒 **安全规范**
- **权限控制**: 所有Controller方法必须添加权限注解
- **数据权限**: Service层查询方法必须考虑数据权限范围
- **参数验证**: Entity类必须添加验证注解
- **XSS防护**: 字符串字段必须添加 @Xss 注解
- **SQL注入**: 使用 MyBatis 参数化查询，避免字符串拼接

### 📊 **分页查询规范**
```java
// Controller中
startPage();
List<Entity> list = service.select{Entity}List(entity);
return getDataTable(list);

// XML中添加数据权限过滤
${params.dataScope}
```

### 🔧 **事务处理规范**
- **Service实现类**: 涉及多表操作的方法添加 `@Transactional`
- **异常处理**: 使用 `ServiceException` 抛出业务异常
- **回滚机制**: Spring会自动处理运行时异常的回滚

## 📱 **微信小程序端开发规范**

### 🏗️ **模块规范**
- **模块名称**: `ruoyi-client`
- **包路径**: `com.ruoyi.client`
- **URL前缀**: 所有接口URL必须以 `/c` 开头
- **API文档**: 独立的Swagger配置，专门针对小程序端

### 📁 **文件组织规范**
```
ruoyi-client/
├── src/main/java/com/ruoyi/client/
│   ├── controller/        # 小程序端Controller (URL以/c开头)
│   ├── config/           # 小程序端配置类
│   └── service/          # 小程序端特有业务逻辑
└── pom.xml               # 模块依赖配置
```

### 🎯 **Controller命名规范**
- **类命名**: `Client{模块名}Controller.java` (如: `ClientUserController.java`)
- **RequestMapping**: `@RequestMapping("/c/{模块路径}")`
- **示例**:
  ```java
  @RestController
  @RequestMapping("/c/user")
  public class ClientUserController extends BaseController
  ```

### 🔒 **小程序端安全规范**
- **认证方式**: 微信小程序登录授权
- **权限控制**: 简化的权限验证，适配小程序场景
- **数据权限**: 用户只能访问自己的数据
- **接口限流**: 防止小程序端接口被恶意调用

### 📊 **小程序端API设计原则**
- **轻量化**: 返回数据精简，适配移动端
- **响应速度**: 优化查询性能，减少网络传输
- **错误处理**: 友好的错误提示，适合移动端展示
- **版本兼容**: 考虑小程序版本兼容性

## 📋 需要帮助？从这里开始

### 常用开发命令
```bash
# 后端启动
mvn spring-boot:run -pl ruoyi-admin

# 前端启动
cd ruoyi-ui
npm run dev

# 代码生成
# 访问 http://localhost:8080/tool/gen

# 构建项目
mvn clean package
```

### 开发指南
- 新功能开发严格遵循上述分层架构和命名规范
- 使用代码生成器生成标准CRUD代码
- 前端页面放在 ruoyi-ui/src/views/ 下

## 🎯 规则合规检查

开始任何任务前，验证：
- [ ] ✅ 我确认上述所有关键规则
- [ ] 文件进入适当的模块结构（非根目录）
- [ ] 对 >30 秒操作使用任务代理
- [ ] 对 3+ 步骤任务使用 TodoWrite
- [ ] 每个完成任务后提交

## 🚨 技术债务预防

### ❌ 错误方法（创建技术债务）：
```bash
# 不搜索就创建新文件
Write(file_path="new_feature.java", content="...")
```

### ✅ 正确方法（预防技术债务）：
```bash
# 1. 先搜索
Grep(pattern="feature.*implementation", glob="*.java")
# 2. 读取现有文件  
Read(file_path="existing_feature.java")
# 3. 扩展现有功能
Edit(file_path="existing_feature.java", old_string="...", new_string="...")
```

## 🧹 债务预防工作流

### 创建任何新文件前：
1. **🔍 先搜索** - 使用 Grep/Glob 查找现有实现
2. **📋 分析现有** - 读取并理解当前模式
3. **🤔 决策树**: 可以扩展现有？ → 执行 | 必须创建新？ → 记录原因
4. **✅ 遵循模式** - 使用已建立的项目模式
5. **📈 验证** - 确保无重复或技术债务

---

**⚠️ 预防胜于整合 - 从一开始就保持清洁。**  
**🎯 专注于单一真实来源和扩展现有功能。**  
**📈 每个任务都应维护清洁架构并预防技术债务。**

---