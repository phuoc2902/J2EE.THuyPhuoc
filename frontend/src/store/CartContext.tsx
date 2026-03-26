import { createContext, useContext, useMemo, useState } from 'react'

export type CartItem = {
  productId: string
  quantity: number
}

type CartContextValue = {
  items: CartItem[]
  addItem: (item: CartItem) => void
  removeItem: (productId: string) => void
  setQuantity: (productId: string, quantity: number) => void
  clear: () => void
}

const CartContext = createContext<CartContextValue | undefined>(undefined)

const STORAGE_KEY = 'cart'

function readInitialCart(): CartItem[] {
  try {
    const raw = localStorage.getItem(STORAGE_KEY)
    if (!raw) return []
    const parsed = JSON.parse(raw) as CartItem[]
    return Array.isArray(parsed) ? parsed : []
  } catch {
    return []
  }
}

export function CartProvider({ children }: { children: React.ReactNode }) {
  const [items, setItems] = useState<CartItem[]>(() => readInitialCart())

  const persist = (next: CartItem[]) => {
    setItems(next)
    localStorage.setItem(STORAGE_KEY, JSON.stringify(next))
  }

  const addItem = (item: CartItem) => {
    persist(
      (() => {
        const existing = items.find((x) => x.productId === item.productId)
        if (!existing) return [...items, item]
        return items.map((x) =>
          x.productId === item.productId ? { ...x, quantity: x.quantity + item.quantity } : x,
        )
      })(),
    )
  }

  const removeItem = (productId: string) => {
    persist(items.filter((x) => x.productId !== productId))
  }

  const setQuantity = (productId: string, quantity: number) => {
    if (quantity <= 0) return removeItem(productId)
    persist(items.map((x) => (x.productId === productId ? { ...x, quantity } : x)))
  }

  const clear = () => persist([])

  const value = useMemo(
    () => ({ items, addItem, removeItem, setQuantity, clear }),
    [items],
  )

  return <CartContext.Provider value={value}>{children}</CartContext.Provider>
}

export function useCart() {
  const ctx = useContext(CartContext)
  if (!ctx) throw new Error('useCart must be used within CartProvider')
  return ctx
}

