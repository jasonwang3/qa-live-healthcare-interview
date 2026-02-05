#!/usr/bin/env bash
# 医生列表页相关 API 的 curl 测试脚本
# 用法: ./scripts/api-test-doctors.sh [BASE_URL]
# 默认 BASE_URL=http://localhost:8080

set -e

BASE_URL="${1:-http://localhost:8080}"

echo ">>> Base URL: $BASE_URL"
echo ""

# 1. 获取医生列表（全部）
echo "--- 1. GET /api/doctors (全部医生) ---"
curl -s -w "\nHTTP %{http_code}\n" "$BASE_URL/api/doctors"
echo ""

# 2. 获取医生列表（仅在线）
echo "--- 2. GET /api/doctors?activeOnly=true (仅在线医生) ---"
curl -s -w "\nHTTP %{http_code}\n" "$BASE_URL/api/doctors?activeOnly=true"
echo ""

# 3. 按 id 获取医生
echo "--- 3. GET /api/doctors/doc001 (按 id) ---"
curl -s -w "\nHTTP %{http_code}\n" "$BASE_URL/api/doctors/doc001"
echo ""

# 4. 按用户名获取医生
echo "--- 4. GET /api/doctors/by-username?username=dr-zhang-wei (按用户名) ---"
curl -s -w "\nHTTP %{http_code}\n" "$BASE_URL/api/doctors/by-username?username=dr-zhang-wei"
echo ""

# 5. 不存在的 id（预期 404）
echo "--- 5. GET /api/doctors/notexist (不存在的 id，预期 404) ---"
curl -s -w "\nHTTP %{http_code}\n" "$BASE_URL/api/doctors/notexist"
echo ""

# 6. 缺少 username 参数（预期 400）
echo "--- 6. GET /api/doctors/by-username (缺参数，预期 400) ---"
curl -s -w "\nHTTP %{http_code}\n" "$BASE_URL/api/doctors/by-username"
echo ""

echo ">>> 测试请求已发送，请根据上述 HTTP 状态码与 JSON 内容核对结果。"
