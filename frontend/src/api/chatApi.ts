import { axiosInstance } from './axiosInstance'

export interface ChatRequest {
  message: string
}

export interface ChatResponse {
  response: string
  success: boolean
}

export interface ChatOrderRequest {
  customerName: string
  phone: string
  address: string
  items: Array<{
    productId: string
    quantity: number
  }>
}

export async function sendChatMessage(message: string): Promise<ChatResponse> {
  const res = await axiosInstance.post('/chat/message', {
    message,
  } as ChatRequest)
  return res.data as ChatResponse
}

export async function createChatOrder(order: ChatOrderRequest): Promise<ChatResponse> {
  const res = await axiosInstance.post('/chat/create-order', order)
  return res.data as ChatResponse
}
