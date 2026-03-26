import { axiosInstance } from './axiosInstance'
import type { CheckoutPayload, Order } from '../types'

export async function checkoutOrder(payload: CheckoutPayload): Promise<Order> {
  const res = await axiosInstance.post('/orders/checkout', payload)
  return res.data as Order
}

export async function getAllOrdersAdmin(): Promise<Order[]> {
  const res = await axiosInstance.get('/admin/orders')
  return res.data as Order[]
}

