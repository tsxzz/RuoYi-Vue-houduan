# 轮播图管理功能配置说明

## 📋 功能说明

已完成轮播图管理功能的开发，包括：
- ✅ 数据库表结构
- ✅ 后端实体类（使用 MyBatis Plus）
- ✅ Mapper 接口（继承 BaseMapper）
- ✅ Service 接口和实现类
- ✅ Controller 控制器
- ✅ 前端 API 接口
- ✅ 前端页面（Vue 3 Composition API）

## 🔧 配置步骤

### 1. 添加 MyBatis Plus 依赖

由于项目原本使用的是 MyBatis，需要添加 MyBatis Plus 依赖。

在 `ruoyi-system/pom.xml` 中添加以下依赖：

```xml
<!-- MyBatis Plus -->
<dependency>
    <groupId>com.baomidou</groupId>
    <artifactId>mybatis-plus-boot-starter</artifactId>
    <version>3.5.3.1</version>
</dependency>
```

在根目录 `pom.xml` 的 `<properties>` 中添加版本号：

```xml
<mybatis-plus.version>3.5.3.1</mybatis-plus.version>
```

### 2. 配置 MyBatis Plus

在 `ruoyi-admin/src/main/resources/application.yml` 中添加 MyBatis Plus 配置：

```yaml
# MyBatis Plus配置
mybatis-plus:
  # 搜索指定包别名
  type-aliases-package: com.ruoyi.**.domain
  # 配置mapper的扫描，找到所有的mapper.xml映射文件
  mapper-locations: classpath*:mapper/**/*Mapper.xml
  # 加载全局的配置文件
  configuration:
    # 使用jdbc的getGeneratedKeys获取数据库自增主键值
    use-generated-keys: true
    # 使用列别名替换列名 默认:true
    use-column-label: true
    # 开启驼峰命名转换
    map-underscore-to-camel-case: true
  global-config:
    # 数据库相关配置
    db-config:
      # 主键类型 AUTO:"数据库ID自增" INPUT:"用户输入ID" ID_WORKER:"全局唯一ID (数字类型唯一ID)" UUID:"全局唯一ID UUID"
      id-type: AUTO
      # 字段策略 IGNORED:"忽略判断" NOT_NULL:"非 NULL 判断") NOT_EMPTY:"非空判断"
      field-strategy: NOT_EMPTY
      # 逻辑删除字段
      logic-delete-field: delFlag
      # 逻辑删除值
      logic-delete-value: 2
      # 逻辑未删除值
      logic-not-delete-value: 0
```

### 3. 创建 MyBatis Plus 配置类

在 `ruoyi-common` 模块中创建配置类 `MybatisPlusConfig.java`：

```java
package com.ruoyi.common.config;

import com.baomidou.mybatisplus.annotation.DbType;
import com.baomidou.mybatisplus.extension.plugins.MybatisPlusInterceptor;
import com.baomidou.mybatisplus.extension.plugins.inner.PaginationInnerInterceptor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * MyBatis Plus 配置类
 */
@Configuration
public class MybatisPlusConfig {
    
    /**
     * 分页插件
     */
    @Bean
    public MybatisPlusInterceptor mybatisPlusInterceptor() {
        MybatisPlusInterceptor interceptor = new MybatisPlusInterceptor();
        interceptor.addInnerInterceptor(new PaginationInnerInterceptor(DbType.MYSQL));
        return interceptor;
    }
}
```

### 4. 执行数据库脚本

执行 `sql/banner.sql` 文件创建轮播图表：

```sql
-- 在数据库中执行 banner.sql 文件
```

### 5. 配置菜单权限

在系统管理 -> 菜单管理中，添加轮播图管理菜单：

- **菜单名称**: 轮播图管理
- **路由地址**: /website/banner
- **组件路径**: website/banner/index
- **权限标识**: system:banner:list
- **菜单类型**: 菜单
- **显示顺序**: 根据实际情况设置

### 6. 配置权限标识

在系统管理 -> 角色管理中，为相应角色分配以下权限：

- `system:banner:list` - 查询轮播图列表
- `system:banner:query` - 查询轮播图详情
- `system:banner:add` - 新增轮播图
- `system:banner:edit` - 修改轮播图
- `system:banner:remove` - 删除轮播图

## 📁 文件结构

### 后端文件

```
RuoYi-Vue/
├── sql/
│   └── banner.sql                    # 数据库表结构
├── ruoyi-system/
│   └── src/main/java/com/ruoyi/system/
│       ├── domain/
│       │   └── SysBanner.java        # 实体类
│       ├── mapper/
│       │   └── SysBannerMapper.java  # Mapper接口
│       └── service/
│           ├── ISysBannerService.java           # Service接口
│           └── impl/
│               └── SysBannerServiceImpl.java    # Service实现
└── ruoyi-admin/
    └── src/main/java/com/ruoyi/web/controller/system/
        └── SysBannerController.java   # Controller控制器
```

### 前端文件

```
ruoyi-ui/
└── src/
    ├── api/
    │   └── website/
    │       └── banner.js              # API接口
    └── views/
        └── website/
            └── banner/
                └── index.vue          # 页面组件（Vue 3 Composition API）
```

## 🎯 功能特性

1. **列表查询**: 支持按标题和状态筛选，支持分页
2. **新增轮播图**: 支持上传图片、设置跳转链接、排序等
3. **修改轮播图**: 支持修改所有字段
4. **删除轮播图**: 支持单个和批量删除
5. **图片预览**: 列表页支持图片预览
6. **排序功能**: 支持按排序号排序显示

## 💡 使用说明

### Vue 3 Composition API 特性

前端页面使用了 Vue 2.7 的 Composition API（`<script setup>` 语法），主要特性：

- 使用 `ref` 和 `reactive` 创建响应式数据
- 使用 `onMounted` 生命周期钩子
- 代码更简洁，逻辑更清晰
- 完全兼容 Vue 2.7，无需额外配置

### MyBatis Plus 特性

后端使用了 MyBatis Plus，主要特性：

- Mapper 接口继承 `BaseMapper`，自动提供基础 CRUD 方法
- Service 实现类继承 `ServiceImpl`，简化开发
- 使用 `LambdaQueryWrapper` 进行类型安全的查询
- 无需编写 XML 映射文件

## ⚠️ 注意事项

1. **MyBatis Plus 与 MyBatis 共存**: 项目中原有的 MyBatis 配置保持不变，MyBatis Plus 可以与其共存
2. **分页插件**: MyBatis Plus 的分页插件与 PageHelper 可能冲突，建议统一使用 MyBatis Plus 的分页
3. **图片上传**: 图片上传功能需要配置文件上传路径，确保 `imageUrl` 字段存储正确的图片路径
4. **权限控制**: 确保已正确配置菜单和权限，否则可能无法访问页面

## 🔍 测试建议

1. 测试新增功能：添加一条轮播图数据
2. 测试查询功能：按标题和状态筛选
3. 测试修改功能：修改轮播图信息
4. 测试删除功能：单个和批量删除
5. 测试图片预览：点击图片查看预览效果

## 📝 后续优化建议

1. 添加图片上传组件，支持直接上传图片
2. 添加拖拽排序功能
3. 添加轮播图预览功能
4. 支持多语言（中英文）标题和描述
5. 添加轮播图有效期设置
