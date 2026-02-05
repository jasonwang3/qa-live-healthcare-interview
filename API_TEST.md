# 医生列表页 API 测试说明

本文档说明如何使用 curl 对 **医生列表页** 所用到的 qa-service-user 接口进行测试。

## 前置条件

1. **MySQL 已启动**（例如执行 `./start-docker.sh` 或 `docker compose up -d`）
2. **qa-service-user 服务已启动**（默认端口 8080）
   ```bash
   cd server/qa-service-user && ./mvnw spring-boot:run
   ```

## 测试脚本

项目提供 Shell 脚本，通过 curl 调用医生相关 API：

| 文件 | 说明 |
|------|------|
| `scripts/api-test-doctors.sh` | 医生列表、按 id/用户名查询及错误场景的 curl 测试 |

### 执行方式

在项目根目录执行：

```bash
# 使用默认地址 http://localhost:8080
./scripts/api-test-doctors.sh

# 指定服务地址（例如端口或远程主机）
./scripts/api-test-doctors.sh http://localhost:8080
./scripts/api-test-doctors.sh http://127.0.0.1:9090
```

首次使用前请赋予执行权限：

```bash
chmod +x scripts/api-test-doctors.sh
```

## 覆盖的 API 与预期

| 序号 | 请求 | 说明 | 预期 HTTP 状态 |
|------|------|------|----------------|
| 1 | `GET /api/doctors` | 获取全部医生列表（供医生页展示） | 200 |
| 2 | `GET /api/doctors?activeOnly=true` | 仅获取在线医生 | 200 |
| 3 | `GET /api/doctors/doc001` | 按 id 获取单个医生 | 200 |
| 4 | `GET /api/doctors/by-username?username=dr-zhang-wei` | 按用户名获取医生 | 200 |
| 5 | `GET /api/doctors/notexist` | 不存在的 id | 404 |
| 6 | `GET /api/doctors/by-username` | 缺少必填参数 username | 400 |

## 响应格式

- **成功**：HTTP 200，响应体为 `{ "code": 0, "message": "success", "data": ... }`，医生列表在 `data` 中。
- **业务失败**：HTTP 4xx/5xx，响应体为 `{ "code": 错误码, "message": "说明", "data": null }`。

错误码含义见 [docs/api.md](docs/api.md)。

## 单条 curl 示例（手工验证）

```bash
# 医生列表
curl -s http://localhost:8080/api/doctors

# 仅在线医生
curl -s "http://localhost:8080/api/doctors?activeOnly=true"

# 按 id
curl -s http://localhost:8080/api/doctors/doc001

# 按用户名
curl -s "http://localhost:8080/api/doctors/by-username?username=dr-zhang-wei"
```

如需查看 HTTP 状态码，可加 `-w "\nHTTP %{http_code}\n"`：

```bash
curl -s -w "\nHTTP %{http_code}\n" http://localhost:8080/api/doctors
```
