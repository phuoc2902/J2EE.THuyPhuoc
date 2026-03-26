export type Product = {
  id: string
  name: string
  description?: string
  price: number
  imageUrl?: string
  category?: string
}

export type Category = {
  id: string
  name: string
}

export type OrderItem = {
  productId: string
  quantity: number
}

export type Order = {
  id: string
  customerName: string
  phone: string
  address: string
  items: OrderItem[]
  totalPrice: number
  status: string
}

export type CheckoutPayload = {
  customerName: string
  phone: string
  address: string
  items: OrderItem[]
}

export type UserRole = 'ADMIN' | 'USER'

export type UserResponse = {
  id: string
  username: string
  role: UserRole
}

