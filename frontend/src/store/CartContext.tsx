import { createContext, useContext, useMemo, useCallback, useState } from 'react'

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
    const raw = sessionStorage.getItem(STORAGE_KEY)
    if (!raw) return []
    const parsed = JSON.parse(raw) as CartItem[]
    return Array.isArray(parsed) ? parsed : []
  } catch {
    return []
  }
}

export function CartProvider({ children }: { children: React.ReactNode }) {
  const [items, setItems] = useState<CartItem[]>(() => readInitialCart())

  const setAndPersist = useCallback((updater: (prev: CartItem[]) => CartItem[]) => {
    setItems((prev) => {
      const next = updater(prev)
      sessionStorage.setItem(STORAGE_KEY, JSON.stringify(next))
      return next
    })
  }, [])

  const addItem = useCallback(
    (item: CartItem) => {
      setAndPersist((prev) => {
        const existing = prev.find((x) => x.productId === item.productId)
        if (!existing) return [...prev, item]
        return prev.map((x) =>
          x.productId === item.productId ? { ...x, quantity: x.quantity + item.quantity } : x,
        )
      })
    },
    [setAndPersist],
  )

  const removeItem = useCallback(
    (productId: string) => {
      setAndPersist((prev) => prev.filter((x) => x.productId !== productId))
    },
    [setAndPersist],
  )

  const setQuantity = useCallback(
    (productId: string, quantity: number) => {
      if (quantity <= 0) return removeItem(productId)
      setAndPersist((prev) => prev.map((x) => (x.productId === productId ? { ...x, quantity } : x)))
    },
    [removeItem, setAndPersist],
  )

  const clear = useCallback(() => {
    setAndPersist(() => [])
  }, [setAndPersist])

  const value = useMemo(
    () => ({ items, addItem, removeItem, setQuantity, clear }),
    [addItem, clear, items, removeItem, setQuantity],
  )

  return <CartContext.Provider value={value}>{children}</CartContext.Provider>
}

export function useCart() {
  const ctx = useContext(CartContext)
  if (!ctx) throw new Error('useCart must be used within CartProvider')
  return ctx
}

