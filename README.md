# MinIO 分片断点续传上传

基于 Spring Boot + MinIO + Vue 的大文件分片上传示例：前端计算文件 MD5，按分片直传 MinIO 预签名 URL，支持断点续传、上传进度和秒传检查；后端负责初始化分片任务、记录上传状态、合并分片并保存文件信息。

## 功能特性

- 分片上传：前端按固定大小切分文件，使用预签名 URL 直传 MinIO，不经过应用服务器转发文件数据。
- 断点续传：Redis 保存上传任务，MinIO 查询已上传分片；重复上传时只补传缺失分片。
- 秒传检查：提交文件 MD5 查询数据库，已成功上传的文件直接返回文件信息。
- 单文件与多分片自动分流，支持图片、文档、视频、音频等文件类型分桶。
- 上传完成后合并分片，生成访问地址并写入 MySQL。
- 截图上传接口：`POST /upload/multipart/uploadScreenshot`。

## 目录结构

```text
Minio分片断点上传进度条/
├── MinioUploadFile/                  # Spring Boot 2.6.13 后端（Java 8）
│   ├── pom.xml
│   └── src/main/
│       ├── java/com/wusuowei/miniouploadfile/
│       │   ├── controller/FileMinioController.java   # 上传接口
│       │   ├── service/impl/UploadServiceImpl.java   # 秒传 / 分片 / 合并逻辑
│       │   ├── utils/MinioUtils.java                # MinIO SDK 封装
│       │   └── config/                              # MinIO、Redis、跨域配置
│       └── resources/
│           ├── application.yml                      # 数据源、Redis、MinIO 配置
│           └── minio_upload_file.sql                # 建表脚本
├── vue/                              # Vue 2 + Element UI 客户端（完整上传页面）
│   ├── src/views/FileView.vue                       # 上传、进度、分片状态页面
│   ├── src/api/upload.js                            # 后端 API 封装
│   └── src/utils/{FileUtil.js,request.js}
└── upload/                           # Vue 3 + Vite + Element Plus 初始工程
    ├── src/api/upload.js
    ├── src/utils/{FileUtil.js,request.js}
    └── vite.config.js
```

> 说明：`vue/` 是包含主要上传交互的 Vue 2 页面；`upload/` 是较新的 Vue 3 工程骨架，其 `src/api` 和 `src/utils` 提供了同一套接口封装，页面仍在开发中。

## 技术栈

| 模块 | 技术 |
| --- | --- |
| 后端 | Spring Boot 2.6.13、Java 8、MyBatis-Plus 3.5.2、MinIO Java SDK 8.3.1、MySQL 8、Redis |
| 客户端一 | Vue 2、Vue Router 3、Vuex、Element UI、axios、spark-md5、ffmpeg |
| 客户端二 | Vue 3、Vite、Element Plus、Pinia、axios、spark-md5、ffmpeg |

## 环境准备

1. JDK 8+、Maven 3.x、Node.js（建议 16+）、MySQL 8、Redis。
2. 启动 MinIO，例如本地开发环境：

   ```bash
   minio server /data --console-address ":9001"
   ```

3. 创建 MySQL 数据库并导入建表脚本：

   ```bash
   mysql -u root -p -e "CREATE DATABASE IF NOT EXISTS minio_upload_file DEFAULT CHARACTER SET utf8mb4;"
   mysql -u root -p minio_upload_file < "Minio分片断点上传进度条/MinioUploadFile/src/main/resources/minio_upload_file.sql"
   ```

4. 按实际环境编辑 `MinioUploadFile/src/main/resources/application.yml`：

   - `spring.datasource`：MySQL 地址、库名、账号密码。
   - `spring.redis`：Redis 地址、端口、密码。
   - `minio.endpoint`、`accesskey`、`secretkey`：MinIO 服务地址和凭据；公网部署时 endpoint 必须是浏览器可访问的地址，且预签名返回的主机地址需与其一致。
   - `minio.expiry`：分片对象有效期，单位天。
   - `minio.breakpoint-time`：断点续传任务在 Redis 中的有效时间，单位天。

   文件中的数据库密码及 MinIO 凭据仅为本地开发示例，请勿在生产环境直接使用。

## 启动项目

### 后端

```bash
cd "Minio分片断点上传进度条/MinioUploadFile"
mvn spring-boot:run
```

默认端口为 `9090`。

### Vue 2 客户端

```bash
cd "Minio分片断点上传进度条/vue"
npm install
npm run serve
```

页面中的 API 请求前缀由 `src/utils/request.js` 控制；如后端不在同源或其他地址，请相应修改 `baseURL`。

### Vue 3 客户端

```bash
cd "Minio分片断点上传进度条/upload"
npm install
npm run dev
```

该工程默认请求 `http://localhost:9090`（见 `upload/src/utils/request.js`），Vite 开发服务器默认端口为 `80`；如端口冲突，可在 `vite.config.js` 中修改。

## 上传流程

1. 前端通过 `spark-md5` 计算整个文件的 MD5，并以约 10 MB 的大小切分文件。
2. 调用 `GET /upload/multipart/check?md5=...` 查询文件是否已上传，以及是否有未完成的上传任务。
3. 调用 `POST /upload/multipart/init` 初始化任务：
   - 只有一个分片时返回单文件上传地址。
   - 多个分片时创建 MinIO multipart upload，返回各分片的预签名上传 URL 和 `uploadId`。
4. 前端通过 `PUT <预签名URL>` 并发直传尚未上传的分片，并跟踪每个分片的进度。
5. 调用 `POST /upload/multipart/merge` 合并分片；后端写入 MySQL 文件记录并删除 Redis 任务。

## 接口一览

| 方法 | 路径 | 说明 |
| --- | --- | --- |
| GET | `/upload/multipart/check?md5={md5}` | 检查文件是否已上传或存在断点任务 |
| POST | `/upload/multipart/init` | 初始化上传，返回预签名 URL / uploadId |
| POST | `/upload/multipart/merge` | 合并分片并保存文件记录 |
| GET | `/upload/getUploadingFile/{fileMD5}` | 查询 Redis 中未完成上传及其分片 |
| POST | `/upload/multipart/uploadScreenshot` | 表单方式上传截图（`photos`，并传 `buckName`） |
| POST | `/upload/createBucket` | 创建存储桶（调试用，生产环境建议禁用或加鉴权） |
