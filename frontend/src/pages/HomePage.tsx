import { useEffect, useMemo, useState } from 'react'

import { ProductCard } from '../components/ProductCard'
import { getAllProducts } from '../api/productsApi'
import type { Product } from '../types'
import { useCart } from '../store/CartContext'
import { getErrorMessage } from '../api/getErrorMessage'

export function HomePage() {
  const [products, setProducts] = useState<Product[]>([])
  const [loading, setLoading] = useState(false)

  const { addItem } = useCart()

  useEffect(() => {
    let mounted = true
    setLoading(true)
    getAllProducts()
      .then((data) => {
        if (!mounted) return
        setProducts(data)
      })
      .catch((err) => {
        alert(getErrorMessage(err, 'Không thể tải danh sách sản phẩm'))
      })
      .finally(() => {
        if (!mounted) return
        setLoading(false)
      })
    return () => {
      mounted = false
    }
  }, [])

  const grid = useMemo(() => {
    return products.map((p) => (
      <ProductCard
        key={p.id}
        product={p}
        onAddToCart={() => {
          addItem({ productId: p.id, quantity: 1 })
          alert('Đã thêm vào giỏ hàng')
        }}
      />
    ))
  }, [addItem, products])

  return (
    <div className="flex flex-col gap-4">
      <h1 className="text-2xl font-bold">Danh sách sản phẩm</h1>
      {loading ? <div className="text-sm text-gray-600">Đang tải...</div> : null}
      <div className="grid grid-cols-1 gap-4 sm:grid-cols-2 lg:grid-cols-3">{grid}</div>
    </div>
  )
}

