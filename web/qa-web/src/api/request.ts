import { getApiBaseUrl } from './config';

/** 后端统一返回格式（与 qa-service-user ApiResponse 一致） */
export interface ApiResponse<T> {
  code: number;
  message: string;
  data: T | null;
}

/** 请求业务错误或 HTTP 错误时抛出，便于统一处理与友好提示 */
export class ApiError extends Error {
  constructor(
    message: string,
    public readonly code?: number,
    public readonly httpStatus?: number
  ) {
    super(message);
    this.name = 'ApiError';
  }
}

/** 用户可见的友好错误文案（可根据 code 映射） */
function toFriendlyMessage(code: number | undefined, message: string, httpStatus?: number): string {
  if (message && message.trim()) return message.trim();
  if (code !== undefined) {
    const known: Record<number, string> = {
      40001: '请求参数有误，请检查后重试',
      40401: '请求的资源不存在',
      50001: '服务暂时不可用，请稍后重试',
      50002: '数据服务异常，请稍后重试',
    };
    if (known[code]) return known[code];
  }
  if (httpStatus === 404) return '请求的接口不存在';
  if (httpStatus && httpStatus >= 500) return '服务暂时不可用，请稍后重试';
  if (httpStatus && httpStatus >= 400) return '请求失败，请稍后重试';
  return '网络异常，请检查网络后重试';
}

type ErrorNotifier = (friendlyMessage: string) => void;

let errorNotifier: ErrorNotifier = (msg) => {
  console.error('[API]', msg);
};

/** 设置全局错误提醒函数（建议在 main.ts 中设为 message.error） */
export function setApiErrorNotifier(fn: ErrorNotifier): void {
  errorNotifier = fn;
}

/** 调用当前错误提醒（供统一请求层在捕获错误后调用） */
export function notifyApiError(friendlyMessage: string): void {
  errorNotifier(friendlyMessage);
}

/**
 * 统一请求：拼接 baseURL、解析统一返回体、处理错误。
 * 成功时返回 data，失败时抛出 ApiError。
 */
export async function request<T>(path: string): Promise<T> {
  const base = getApiBaseUrl();
  const url = base ? `${base}${path}` : path;

  let res: Response;
  try {
    res = await fetch(url, {
      headers: { Accept: 'application/json' },
    });
  } catch (e) {
    const msg = e instanceof Error ? e.message : '网络异常';
    throw new ApiError(toFriendlyMessage(undefined, msg), undefined, undefined);
  }

  let json: ApiResponse<T>;
  try {
    json = (await res.json()) as ApiResponse<T>;
  } catch {
    throw new ApiError(
      toFriendlyMessage(undefined, '', res.status),
      undefined,
      res.status
    );
  }

  if (!res.ok) {
    const friendly = toFriendlyMessage(json.code, json.message, res.status);
    throw new ApiError(friendly, json.code, res.status);
  }

  if (json.code !== 0) {
    const friendly = toFriendlyMessage(json.code, json.message, res.status);
    throw new ApiError(friendly, json.code, res.status);
  }

  return json.data as T;
}

/**
 * 统一请求并在失败时自动以友好方式提醒用户（调用 setApiErrorNotifier 注册的函数）。
 * 仍会抛出 ApiError，调用方可根据需要做后续处理（如重试、跳转）。
 */
export async function requestWithNotify<T>(path: string): Promise<T> {
  try {
    return await request<T>(path);
  } catch (e) {
    const friendly = e instanceof ApiError ? e.message : (e instanceof Error ? e.message : '请求失败');
    notifyApiError(friendly);
    throw e;
  }
}
