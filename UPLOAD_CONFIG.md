# 文件上传配置说明

## 📁 目录结构

项目现在使用**相对路径**来存储上传的文件，所有上传的文件都会保存在项目运行目录下的 `upload` 文件夹中。

```
RuoYi-Vue/
├── upload/              # 上传文件根目录（自动创建）
│   ├── upload/         # 普通文件上传目录
│   ├── avatar/         # 头像上传目录
│   ├── import/         # 导入文件目录
│   └── download/       # 下载文件目录
└── ...
```

## ⚙️ 配置说明

### 1. application.yml 配置

```yaml
ruoyi:
  # 使用相对路径，相对于项目运行目录
  profile: ./upload
```

**优势：**
- ✅ Windows 和 Linux 都支持
- ✅ 部署时会在项目目录下自动创建 upload 文件夹
- ✅ 不需要手动配置绝对路径
- ✅ 便于项目迁移和部署

### 2. 路径解析

`RuoYiConfig.getProfile()` 会自动将相对路径转换为绝对路径：
- 相对路径：`./upload` → 绝对路径：`G:\data\论文项目\外贸钢材网站\RuoYi-Vue\upload`
- 如果目录不存在，会自动创建

### 3. 文件访问路径

上传的文件可以通过以下 URL 访问：
- `/profile/upload/2026/03/05/xxx.jpg` - 普通上传文件
- `/profile/avatar/xxx.jpg` - 头像文件
- `/profile/import/xxx.xlsx` - 导入文件
- `/profile/download/xxx.zip` - 下载文件

## 🚀 部署说明

### 开发环境
1. 启动项目后，`upload` 目录会在项目根目录下自动创建
2. 上传的文件会保存在 `RuoYi-Vue/upload/` 目录下

### 生产环境
1. 将项目部署到服务器后，`upload` 目录会在项目运行目录下自动创建
2. 确保应用有创建和写入目录的权限
3. 建议将 `upload` 目录添加到 `.gitignore`（如果使用 Git）

## 📝 注意事项

1. **权限问题**：确保应用有创建和写入 `upload` 目录的权限
2. **磁盘空间**：定期清理 `upload` 目录中的旧文件
3. **备份**：生产环境建议定期备份 `upload` 目录
4. **安全**：上传的文件会通过 `/profile/**` 路径访问，已配置安全策略

## 🔧 修改的文件

1. `ruoyi-admin/src/main/resources/application.yml` - 修改上传路径配置
2. `ruoyi-common/src/main/java/com/ruoyi/common/config/RuoYiConfig.java` - 支持相对路径
3. `ruoyi-common/src/main/java/com/ruoyi/common/utils/file/FileUploadUtils.java` - 优化路径处理
4. `ruoyi-admin/src/main/java/com/ruoyi/web/controller/common/CommonController.java` - 改进错误处理

## ✅ 测试步骤

1. 重启后端服务
2. 检查 `upload` 目录是否在项目根目录下创建
3. 尝试上传一张图片
4. 检查图片是否保存在 `upload/upload/2026/03/05/` 目录下
5. 访问图片 URL：`http://localhost:8080/profile/upload/2026/03/05/xxx.jpg`

## 🐛 常见问题

### Q: 上传失败，提示权限错误
A: 检查应用是否有创建和写入目录的权限。Windows 上可能需要管理员权限。

### Q: 上传的文件找不到
A: 检查 `upload` 目录是否在项目运行目录下创建，路径是否正确。

### Q: 部署到服务器后上传失败
A: 确保应用有创建和写入目录的权限，检查磁盘空间是否充足。
