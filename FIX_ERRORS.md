# 错误修复说明

## 错误 1: Invalid bound statement (not found): com.ruoyi.system.mapper.SysBannerMapper.selectList

### 原因
MyBatis Plus 的 `BaseMapper` 提供了 `selectList` 等方法，但需要正确配置 MyBatis Plus 才能使用。

### 解决方案

#### 1. 已添加 MyBatis Plus 依赖 ✅
- 在 `pom.xml` 中添加了 MyBatis Plus 版本号
- 在 `ruoyi-system/pom.xml` 中添加了依赖

#### 2. 已创建 MyBatis Plus 配置类 ✅
- 创建了 `ruoyi-common/src/main/java/com/ruoyi/common/config/MybatisPlusConfig.java`
- 配置了分页插件

#### 3. 已添加 MyBatis Plus 配置 ✅
- 在 `application.yml` 中添加了 MyBatis Plus 配置

#### 4. 需要重新编译项目 ⚠️

**重要**: 请执行以下步骤：

1. **重新加载 Maven 依赖**
   - IntelliJ IDEA: 右键项目 → Maven → Reload Project
   - Eclipse: 右键项目 → Maven → Update Project

2. **清理并重新编译**
   ```bash
   mvn clean compile
   ```

3. **重启应用**
   - 停止当前运行的应用
   - 重新启动应用

#### 5. 验证配置

确保以下文件存在且配置正确：

- ✅ `ruoyi-common/src/main/java/com/ruoyi/common/config/MybatisPlusConfig.java`
- ✅ `ruoyi-admin/src/main/resources/application.yml` 中包含 `mybatis-plus` 配置
- ✅ `ruoyi-system/pom.xml` 中包含 MyBatis Plus 依赖

## 错误 2: [vue-router] Non-nested routes must include a leading slash character

### 原因
这个错误通常是因为路由配置中某个路径没有以 `/` 开头，或者是某个重定向配置有问题。

### 解决方案

这个错误通常不会影响功能，只是一个警告。如果确实需要修复，请检查：

1. **检查路由配置**
   - 确保所有路由路径都以 `/` 开头
   - 检查是否有重定向配置使用了错误的格式

2. **检查动态路由**
   - 在系统管理 → 菜单管理中，确保菜单的路由路径格式正确
   - 轮播图管理的路由应该是：`/website/banner`

3. **如果错误持续存在**
   - 这个警告通常不影响功能
   - 可以忽略，或者检查浏览器控制台的具体错误信息

## 完整配置检查清单

### 后端配置 ✅

- [x] 根 `pom.xml` 中添加了 `mybatis-plus.version`
- [x] 根 `pom.xml` 的 `dependencyManagement` 中添加了 MyBatis Plus 依赖
- [x] `ruoyi-system/pom.xml` 中添加了 MyBatis Plus 依赖
- [x] 创建了 `MybatisPlusConfig.java` 配置类
- [x] `application.yml` 中添加了 MyBatis Plus 配置
- [x] `SysBannerMapper` 继承了 `BaseMapper<SysBanner>`
- [x] `SysBannerServiceImpl` 继承了 `ServiceImpl<SysBannerMapper, SysBanner>`

### 前端配置 ✅

- [x] API 文件已创建：`src/api/website/banner.js`
- [x] 页面组件已创建：`src/views/website/banner/index.vue`
- [x] 子组件已创建：`src/views/website/banner/components/`

### 数据库配置 ⚠️

- [ ] 执行了 `sql/banner.sql` 创建表结构
- [ ] 在系统管理中配置了菜单和权限

## 如果问题仍然存在

### MyBatis Plus 问题排查

1. **检查依赖是否下载成功**
   ```bash
   mvn dependency:tree | grep mybatis-plus
   ```
   应该能看到 `mybatis-plus-boot-starter` 依赖

2. **检查 Mapper 接口是否被扫描**
   - 确保 `SysBannerMapper` 在 `com.ruoyi.**.mapper` 包路径下
   - 确保 `@MapperScan("com.ruoyi.**.mapper")` 配置正确

3. **检查日志**
   - 启动应用时查看日志，看是否有 MyBatis Plus 相关的错误
   - 检查是否有 Mapper 扫描的日志信息

4. **临时解决方案**
   如果 MyBatis Plus 配置有问题，可以临时使用传统 MyBatis 方式：
   - 创建 `SysBannerMapper.xml` 文件
   - 在 Mapper 接口中定义方法
   - 在 Service 实现中调用 Mapper 方法

### 路由问题排查

1. **检查菜单配置**
   - 登录后台管理系统
   - 进入 系统管理 → 菜单管理
   - 检查轮播图管理菜单的路由配置

2. **检查路由文件**
   - 查看 `src/router/index.js`
   - 确保没有错误的路由配置

3. **清除浏览器缓存**
   - 清除浏览器缓存和 localStorage
   - 重新登录系统

## 联系支持

如果以上步骤都无法解决问题，请提供：
1. 完整的错误日志
2. Maven 依赖树输出
3. 应用启动日志
4. 浏览器控制台的完整错误信息
