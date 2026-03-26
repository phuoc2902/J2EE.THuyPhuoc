import { axiosInstance } from './axiosInstance'

export interface UserProfile {
  id: string
  username: string
  email: string
  phone: string
  address: string
  role: string
}

export interface UpdateProfilePayload {
  email: string
  phone: string
  address: string
}

export const getCurrentUserProfile = async (): Promise<UserProfile> => {
  const response = await axiosInstance.get('/profile')
  return response.data
}

export const updateUserProfile = async (payload: UpdateProfilePayload): Promise<UserProfile> => {
  const response = await axiosInstance.put('/profile', payload)
  return response.data
}
