import { axiosInstance } from './axiosInstance'

export interface ChatRequest {
  message: string
}

export interface ChatResponse {
  response: string
  success: boolean
}

export async function sendChatMessage(message: string): Promise<ChatResponse> {
  const res = await axiosInstance.post('/chat/message', {
    message,
  } as ChatRequest)
  return res.data as ChatResponse
}
