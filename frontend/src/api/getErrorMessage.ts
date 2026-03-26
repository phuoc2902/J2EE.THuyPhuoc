import type { AxiosError } from 'axios'

export function getErrorMessage(err: unknown, fallback = 'Có lỗi xảy ra') {
  const anyErr = err as AxiosError<any>
  const data = anyErr?.response?.data as any
  if (data?.error) return String(data.error)
  if (data?.message) return String(data.message)
  if (anyErr?.message) return String(anyErr.message)
  return fallback
}

