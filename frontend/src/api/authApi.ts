import { axiosInstance } from './axiosInstance'
import type { UserResponse } from '../types'

// Note: file này chỉ để gom API auth. Các DTO request dùng kiểu local thay vì phụ thuộc backend.

export async function login(username: string, password: string) {
  const res = await axiosInstance.post('/auth/login', { username, password })
  return res.data as { token: string }
}

export async function register(username: string, password: string) {
  const res = await axiosInstance.post('/auth/register', { username, password })
  return res.data as UserResponse
}

