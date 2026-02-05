# qa-service-user API 说明

## 统一返回格式与错误码

所有接口均采用统一封装格式，便于前端统一解析与错误处理。

### 成功响应格式

```json
{
  "code": 0,
  "message": "success",
  "data": { ... }
}
```

- `code`: 业务/状态码，`0` 表示成功
- `message`: 提示信息
- `data`: 业务数据，可为对象或数组，无数据时为 `null`

### 错误响应格式

```json
{
  "code": 40001,
  "message": "Bad request or invalid parameters",
  "data": null
}
```

### 错误码与 HTTP 状态定义

| 错误码 | HTTP 状态 | 说明 |
|--------|-----------|------|
| 0 | 200 OK | 成功 |
| 40001 | 400 Bad Request | 请求参数错误或缺失 |
| 40401 | 404 Not Found | 资源不存在 |
| 50001 | 500 Internal Server Error | 服务内部错误 |
| 50002 | 500 Internal Server Error | 数据访问异常 |

后端定义位置：`com.leansofx.qaserviceuser.common.response.ApiResponseCode`。

---

## 医生相关 API

基础路径：`/api/doctors`（服务默认端口 8080）。

### 1. 获取医生列表（供前端医生页使用）

- **URL**: `GET /api/doctors`
- **可选参数**: `activeOnly`（boolean，默认 `false`），为 `true` 时仅返回在线医生
- **成功**: HTTP 200，`data` 为医生数组

**示例**: `GET http://localhost:8080/api/doctors`

**响应示例**:

```json
{
  "code": 0,
  "message": "success",
  "data": [
    {
      "id": "doc001",
      "username": "dr-zhang-wei",
      "name": "张伟医生",
      "title": "主任医师",
      "department": "心内科",
      "avatar": "https://...",
      "experience": "15年临床经验",
      "specialties": ["高血压", "冠心病", "心律失常"],
      "isActive": true
    }
  ]
}
```

说明：接口不返回 `password` 字段。

### 2. 按 ID 获取医生

- **URL**: `GET /api/doctors/{id}`
- **成功**: HTTP 200，`data` 为单个医生对象
- **失败**: 不存在时 HTTP 404，`code` 40401

### 3. 按用户名获取医生

- **URL**: `GET /api/doctors/by-username?username={username}`
- **必填参数**: `username`
- **成功**: HTTP 200，`data` 为单个医生对象
- **失败**: 不存在时 HTTP 404，`code` 40401

---

## 测试用 API

### CORS 测试

- **URL**: `GET /api/test/cors`、`POST /api/test/cors`
- **说明**: 用于验证跨域与统一返回格式，返回结构同上（`data` 内含 message、timestamp、service 等）。

---

## 测试执行说明

上述 qa-service-user 所有 API 的测试执行方式（前置条件、curl 脚本、预期结果）见项目根目录 **[API_TEST.md](../API_TEST.md)**。  
测试脚本路径：`scripts/api-test-doctors.sh`，在项目根目录执行 `./scripts/api-test-doctors.sh [BASE_URL]` 即可批量验证医生相关接口及 CORS 测试接口。
