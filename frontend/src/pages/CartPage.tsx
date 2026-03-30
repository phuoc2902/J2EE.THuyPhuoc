import { useEffect, useMemo, useState } from 'react'
import { useNavigate } from 'react-router-dom'

import { getAllProducts } from '../api/productsApi'
import { getErrorMessage } from '../api/getErrorMessage'
import { CartItemRow } from '../components/CartItemRow'
import { useCart } from '../store/CartContext'
import type { Product } from '../types'

export function CartPage() {
  const navigate = useNavigate()
  const { items, removeItem, setQuantity, clear } = useCart()

  const [products, setProducts] = useState<Product[]>([])
  const [loading, setLoading] = useState(true)

  useEffect(() => {
    let mounted = true
    getAllProducts()
      .then((data) => {
        if (!mounted) return
        setProducts(data)
      })
      .catch((err) => {
        alert(getErrorMessage(err, 'Không thể tải sản phẩm cho giỏ hàng'))
      })
      .finally(() => {
        if (!mounted) return
        setLoading(false)
      })
    return () => {
      mounted = false
    }
  }, [])

  const productMap = useMemo(() => new Map(products.map((p) => [p.id, p])), [products])

  const totalPrice = useMemo(() => {
    let total = 0
    for (const it of items) {
      const p = productMap.get(it.productId)
      if (!p) continue
      total += p.price * it.quantity
    }
    return total
  }, [items, productMap])

  if (items.length === 0) {
    return (
      <div className="flex flex-col gap-3">
        <h1 className="text-2xl font-bold">Giỏ hàng</h1>
        <div className="rounded-xl border border-gray-200 bg-white p-4">
          Giỏ hàng đang trống.
          <div className="mt-3">
            <button
              className="rounded-lg bg-purple-600 px-4 py-2 font-semibold text-white hover:bg-purple-700"
              onClick={() => navigate('/')}
            >
              Về trang chủ
            </button>
          </div>
        </div>
      </div>
    )
  }

  return (
    <div className="flex flex-col gap-4">
      <div className="flex items-center justify-between gap-3">
        <h1 className="text-2xl font-bold">Giỏ hàng</h1>
        <div className="flex items-center gap-2">
          <button
            className="rounded-lg border border-gray-300 bg-white px-3 py-2 text-sm font-semibold hover:bg-gray-50"
            onClick={() => {
              clear()
              alert('Đã xóa giỏ hàng')
            }}
          >
            Xóa giỏ
          </button>
        </div>
      </div>

      <div className="flex flex-col gap-3">
        {loading ? <div className="text-sm text-gray-600">Đang tải...</div> : null}
        {items.map((it) => (
          <CartItemRow
            key={it.productId}
            product={productMap.get(it.productId)}
            item={it}
            onIncrease={() => setQuantity(it.productId, it.quantity + 1)}
            onDecrease={() => setQuantity(it.productId, it.quantity - 1)}
            onRemove={() => removeItem(it.productId)}
          />
        ))}
      </div>

      <div className="flex flex-col items-center justify-between gap-4 rounded-xl border border-gray-200 bg-white p-4 sm:flex-row">
        <div className="text-center sm:text-left">
          <div className="text-sm text-gray-600">Tổng cộng:</div>
          <div className="text-xl font-bold text-purple-700 sm:text-2xl">
            {totalPrice.toLocaleString()} đ
          </div>
        </div>
        <button
          className="w-full rounded-lg bg-purple-600 px-8 py-3 font-bold text-white hover:bg-purple-700 sm:w-auto"
          onClick={() => navigate('/checkout')}
        >
          Tiếp tục thanh toán
        </button>
      </div>
    </div>
  )
}

