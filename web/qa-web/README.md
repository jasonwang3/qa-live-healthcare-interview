# Vue 3 + TypeScript + Vite

This template should help get you started developing with Vue 3 and TypeScript in Vite. The template uses Vue 3 `<script setup>` SFCs, check out the [script setup docs](https://v3.vuejs.org/api/sfc-script-setup.html#sfc-script-setup) to learn more.

Learn more about the recommended Project Setup and IDE Support in the [Vue Docs TypeScript Guide](https://vuejs.org/guide/typescript/overview.html#project-setup).

## 后端 API 地址配置

医生列表等接口的后端地址通过环境变量 **`VITE_API_BASE_URL`** 配置：

- **开发**：复制 `.env.example` 为 `.env.development`，默认 `http://localhost:8080`（与 qa-service-user 一致）。
- **生产**：在 `.env.production` 中设置，例如 `/api`（同源代理）或完整域名。

配置后需重启 dev server。构建时会将当前 env 的变量打入前端。
