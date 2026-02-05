import { request, requestWithNotify } from './request';

/** 医生列表项（与后端 DoctorDTO 一致，无 password） */
export interface DoctorFromApi {
  id: string;
  username: string;
  name: string;
  title: string;
  department: string;
  avatar: string | null;
  experience: string | null;
  specialties: string[];
  isActive: boolean;
}

/** 获取医生列表（供医生团队页展示）；失败时由统一层友好提示并抛出 */
export async function fetchDoctors(): Promise<DoctorFromApi[]> {
  const data = await requestWithNotify<DoctorFromApi[]>('/api/doctors');
  return Array.isArray(data) ? data : [];
}

/** 按用户名获取医生（用于诊室/问诊页）；不存在或失败时返回 null，不弹全局错误（业务上可视为未找到） */
export async function fetchDoctorByUsername(username: string): Promise<DoctorFromApi | null> {
  try {
    const data = await request<DoctorFromApi>(
      `/api/doctors/by-username?username=${encodeURIComponent(username)}`
    );
    return data ?? null;
  } catch {
    return null;
  }
}
