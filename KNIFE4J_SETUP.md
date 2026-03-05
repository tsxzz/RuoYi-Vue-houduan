# Knife4j 接口文档配置说明

## 📋 已完成配置

✅ 已添加 Knife4j 依赖  
✅ 已配置资源路径  
✅ 已配置安全权限  
✅ 已在轮播图 Controller 中添加 Swagger 注解  
✅ 已添加 Knife4j 配置

## 🚀 访问接口文档

启动应用后，访问以下地址：

### Knife4j 文档地址（推荐）
```
http://localhost:8080/doc.html
```

### Swagger 原版文档地址
```
http://localhost:8080/swagger-ui/index.html
```

## 📝 已添加的 Swagger 注解

在 `SysBannerController` 中已添加以下注解：

- `@Api(tags = "轮播图管理")` - 控制器标签
- `@ApiOperation("查询轮播图列表")` - 接口描述
- `@ApiParam("轮播图ID")` - 参数描述

## 🔧 配置说明

### 1. 依赖配置

已在以下文件中添加 Knife4j 依赖：
- `pom.xml` - 添加版本号管理
- `ruoyi-admin/pom.xml` - 添加实际依赖

### 2. 资源路径配置

已在 `ResourcesConfig.java` 中添加：
```java
registry.addResourceHandler("doc.html")
    .addResourceLocations("classpath:/META-INF/resources/");
registry.addResourceHandler("/webjars/**")
    .addResourceLocations("classpath:/META-INF/resources/webjars/");
```

### 3. 安全配置

已在 `SecurityConfig.java` 中添加：
```java
.antMatchers("/doc.html", "/v3/api-docs/**").permitAll()
```

### 4. 应用配置

已在 `application.yml` 中添加：
```yaml
knife4j:
  enable: true
  production: false
  enable-document-manage: true
```

## 📖 使用说明

### 访问接口文档

1. **启动应用**
   ```bash
   mvn spring-boot:run
   # 或
   java -jar ruoyi-admin.jar
   ```

2. **打开浏览器访问**
   ```
   http://localhost:8080/doc.html
   ```

3. **查看接口**
   - 在左侧菜单中找到 "轮播图管理"
   - 展开可以看到所有接口
   - 点击接口可以查看详细信息

### 测试接口

1. **设置 Token**（如果需要）
   - 点击右上角的 "Authorize" 按钮
   - 输入 Token（格式：Bearer your-token）
   - 点击 "Authorize" 确认

2. **测试接口**
   - 点击接口展开
   - 点击 "Try it out" 按钮
   - 填写参数
   - 点击 "Execute" 执行
   - 查看响应结果

## 🎯 Knife4j 特性

相比 Swagger UI，Knife4j 提供以下增强功能：

1. **更美观的界面** - 现代化的 UI 设计
2. **接口搜索** - 快速搜索接口
3. **离线文档** - 支持导出离线文档
4. **接口分组** - 更好的接口分组管理
5. **参数校验** - 更详细的参数说明
6. **响应示例** - 更清晰的响应示例

## ⚠️ 注意事项

1. **生产环境**：建议将 `knife4j.production` 设置为 `true` 来屏蔽文档
2. **权限控制**：接口文档默认允许匿名访问，如需权限控制，可以修改 `SecurityConfig`
3. **接口扫描**：当前配置扫描所有带有 `@ApiOperation` 注解的接口

## 📚 更多 Swagger 注解

如果需要更详细的接口文档，可以使用以下注解：

```java
@ApiModel("轮播图实体")
public class SysBanner {
    @ApiModelProperty("轮播图ID")
    private Long bannerId;
    
    @ApiModelProperty(value = "标题", required = true, example = "欢迎访问")
    private String title;
}

@ApiOperation(value = "查询轮播图列表", notes = "支持按标题和状态筛选")
@ApiImplicitParams({
    @ApiImplicitParam(name = "title", value = "标题", paramType = "query"),
    @ApiImplicitParam(name = "status", value = "状态", paramType = "query")
})
```

## 🔍 验证配置

启动应用后，检查以下内容：

1. ✅ 访问 `http://localhost:8080/doc.html` 可以打开文档
2. ✅ 可以看到 "轮播图管理" 分组
3. ✅ 可以看到所有轮播图相关的接口
4. ✅ 接口可以正常测试

## 📝 后续优化

如果需要，可以：
1. 为其他 Controller 添加 Swagger 注解
2. 添加更详细的接口描述和参数说明
3. 配置接口分组和排序
4. 添加响应示例
