import type { AxiosError } from 'axios'

export function getErrorMessage(err: unknown, fallback = 'Có lỗi xảy ra') {
  const axiosErr = err as AxiosError<unknown>
  const data = axiosErr?.response?.data

  const isRecord = (value: unknown): value is Record<string, unknown> =>
    typeof value === 'object' && value !== null

  if (isRecord(data) && 'error' in data && data.error != null) return String(data.error)
  if (isRecord(data) && 'message' in data && data.message != null) return String(data.message)
  if (axiosErr?.message) return String(axiosErr.message)
  return fallback
}

