import { axiosInstance } from './axiosInstance'

export interface Category {
  id: string
  name: string
}

export const getAllCategories = async (): Promise<Category[]> => {
  const response = await axiosInstance.get('/categories')
  return response.data
}

export const createCategory = async (name: string): Promise<Category> => {
  const response = await axiosInstance.post('/admin/categories', { name })
  return response.data
}
