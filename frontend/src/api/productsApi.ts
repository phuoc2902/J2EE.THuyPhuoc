import { axiosInstance } from './axiosInstance'
import type { Product } from '../types'

export async function getAllProducts(): Promise<Product[]> {
  const res = await axiosInstance.get('/products')
  return res.data as Product[]
}

export async function getProductById(id: string): Promise<Product> {
  const res = await axiosInstance.get(`/products/${id}`)
  return res.data as Product
}

export type ProductRequest = {
  name: string
  description?: string
  price: number
  imageUrl?: string
}

export async function createProductAdmin(payload: ProductRequest): Promise<Product> {
  const res = await axiosInstance.post('/admin/products', payload)
  return res.data as Product
}

export async function updateProductAdmin(id: string, payload: ProductRequest): Promise<Product> {
  const res = await axiosInstance.put(`/admin/products/${id}`, payload)
  return res.data as Product
}

export async function deleteProductAdmin(id: string): Promise<void> {
  await axiosInstance.delete(`/admin/products/${id}`)
}

export async function getProductsByCategory(categoryId: string): Promise<Product[]> {
  const res = await axiosInstance.get(`/products/category/${categoryId}`)
  return res.data as Product[]
}

