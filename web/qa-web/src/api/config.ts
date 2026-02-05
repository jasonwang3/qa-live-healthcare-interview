/**
 * 后端 API 基础地址，通过环境变量配置。
 * Vite 仅暴露以 VITE_ 开头的变量到客户端。
 */
export function getApiBaseUrl(): string {
  const url = import.meta.env.VITE_API_BASE_URL;
  if (url === undefined || url === '') {
    return ''; // 同源
  }
  return String(url).replace(/\/$/, ''); // 去掉末尾斜杠
}
