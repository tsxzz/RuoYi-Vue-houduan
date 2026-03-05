# Knife4j 依赖下载问题解决方案

## 🔧 已完成的修复

✅ 已将 Knife4j 版本从 `4.4.0` 降级到 `3.0.3`（更稳定，兼容 Spring Boot 2.5）  
✅ 已添加 Maven 中央仓库作为备用仓库

## 📋 解决方案

### 方案 1：强制更新 Maven 依赖（推荐）

在项目根目录执行：

```bash
mvn clean install -U
```

`-U` 参数会强制更新所有依赖，包括从远程仓库重新下载。

### 方案 2：在 IDE 中强制更新

**IntelliJ IDEA:**
1. 右键点击项目根目录
2. 选择 `Maven` → `Reload Project`
3. 或者：`File` → `Settings` → `Build, Execution, Deployment` → `Build Tools` → `Maven` → `Repositories`
4. 右键点击仓库 → `Update`

**Eclipse:**
1. 右键点击项目
2. 选择 `Maven` → `Update Project...`
3. 勾选 `Force Update of Snapshots/Releases`
4. 点击 `OK`

### 方案 3：清理本地 Maven 缓存

如果依赖下载失败，可以清理本地缓存：

**Windows:**
```bash
# 删除本地 Maven 仓库中的 Knife4j 缓存
rmdir /s /q "%USERPROFILE%\.m2\repository\com\github\xiaoymin\knife4j-spring-boot-starter"
```

**Linux/Mac:**
```bash
rm -rf ~/.m2/repository/com/github/xiaoymin/knife4j-spring-boot-starter
```

然后重新执行 `mvn clean install -U`

### 方案 4：手动下载依赖

如果以上方法都不行，可以：

1. 访问 Maven 中央仓库：
   ```
   https://repo1.maven.org/maven2/com/github/xiaoymin/knife4j-spring-boot-starter/3.0.3/
   ```

2. 下载 JAR 文件到本地 Maven 仓库

## 📝 版本说明

- **Knife4j 3.0.3** - 稳定版本，兼容 Spring Boot 2.5.x
- **Knife4j 4.4.0** - 较新版本，但可能在部分 Maven 仓库中不可用

## ✅ 验证

执行以下命令验证依赖是否下载成功：

```bash
mvn dependency:tree | grep knife4j
```

应该能看到：
```
[INFO] +- com.github.xiaoymin:knife4j-spring-boot-starter:jar:3.0.3:compile
```

## 🚀 启动后访问

启动应用后，访问：
```
http://localhost:8080/doc.html
```

## ⚠️ 注意事项

1. **网络问题**：如果使用公司网络，可能需要配置代理
2. **Maven 设置**：检查 `~/.m2/settings.xml` 中的镜像配置
3. **IDE 缓存**：如果 IDE 中还是报错，尝试重启 IDE

## 🔍 如果仍然失败

如果以上方法都不行，可以尝试：

1. **检查网络连接**：确保可以访问 Maven 仓库
2. **使用 VPN**：如果网络受限，可能需要 VPN
3. **使用其他镜像**：修改 Maven 配置使用其他镜像源
