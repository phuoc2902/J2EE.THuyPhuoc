import { axiosInstance } from './axiosInstance'
import type { UserResponse } from '../types'

export const getAllUsers = async (): Promise<UserResponse[]> => {
  const response = await axiosInstance.get('/admin/users')
  return response.data
}

export const updateUserRole = async (userId: string, role: string): Promise<UserResponse> => {
  const response = await axiosInstance.put(`/admin/users/${userId}/role`, { role })
  return response.data
}

export const deleteUser = async (userId: string): Promise<void> => {
  await axiosInstance.delete(`/admin/users/${userId}`)
}
