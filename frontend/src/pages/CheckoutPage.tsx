import { useEffect, useMemo, useState } from 'react'
import { useNavigate } from 'react-router-dom'

import { checkoutOrder } from '../api/ordersApi'
import { getAllProducts } from '../api/productsApi'
import { getErrorMessage } from '../api/getErrorMessage'
import type { Product } from '../types'
import { CartItemRow } from '../components/CartItemRow'
import { useCart } from '../store/CartContext'

export function CheckoutPage() {
  const navigate = useNavigate()
  const { items, setQuantity, removeItem, clear } = useCart()

  const [products, setProducts] = useState<Product[]>([])
  const [loadingProducts, setLoadingProducts] = useState(true)

  const [customerName, setCustomerName] = useState('')
  const [phone, setPhone] = useState('')
  const [address, setAddress] = useState('')
  const [submitting, setSubmitting] = useState(false)

  useEffect(() => {
    if (items.length === 0) return
    let mounted = true
    Promise.resolve().then(() => {
      if (!mounted) return
      setLoadingProducts(true)
    })
    getAllProducts()
      .then((data) => {
        if (!mounted) return
        setProducts(data)
      })
      .catch((err) => {
        alert(getErrorMessage(err, 'Không thể tải sản phẩm'))
      })
      .finally(() => {
        if (!mounted) return
        setLoadingProducts(false)
      })
    return () => {
      mounted = false
    }
  }, [items.length])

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
        <h1 className="text-2xl font-bold">Checkout</h1>
        <div className="rounded-xl border border-gray-200 bg-white p-4">
          Giỏ hàng đang trống.
          <div className="mt-3">
            <button
              className="rounded-lg bg-purple-600 px-4 py-2 font-semibold text-white hover:bg-purple-700"
              onClick={() => navigate('/')}
            >
              Mua sản phẩm
            </button>
          </div>
        </div>
      </div>
    )
  }

  return (
    <div className="flex flex-col gap-4">
      <div className="flex items-center justify-between gap-3">
        <h1 className="text-2xl font-bold">Checkout</h1>
        <button
          className="rounded-lg border border-gray-300 bg-white px-3 py-2 text-sm font-semibold hover:bg-gray-50"
          onClick={() => navigate('/cart')}
        >
          Quay lại giỏ hàng
        </button>
      </div>

      <div className="grid grid-cols-1 gap-4 lg:grid-cols-2">
        <div className="flex flex-col gap-3">
          <div className="rounded-xl border border-gray-200 bg-white p-4">
            <div className="mb-3 text-lg font-semibold">Sản phẩm</div>
            {loadingProducts ? <div className="text-sm text-gray-600">Đang tải...</div> : null}
            <div className="flex flex-col gap-3">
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
          </div>

          <div className="rounded-xl border border-gray-200 bg-white p-4">
            <div className="flex items-center justify-between">
              <div>
                <div className="text-sm text-gray-600">Tổng cộng</div>
                <div className="text-xl font-bold">{totalPrice.toLocaleString()} đ</div>
              </div>
              <div className="text-sm text-gray-600">Trạng thái: PENDING</div>
            </div>
          </div>
        </div>

        <form
          className="flex flex-col gap-3 rounded-xl border border-gray-200 bg-white p-4"
          onSubmit={(e) => {
            e.preventDefault()
            setSubmitting(true)

            const payload = {
              customerName,
              phone,
              address,
              items: items.map((it) => ({ productId: it.productId, quantity: it.quantity })),
            }

            checkoutOrder(payload)
              .then(() => {
                clear()
                alert('Đặt hàng thành công!')
                navigate('/')
              })
              .catch((err) => {
                alert(getErrorMessage(err, 'Đặt hàng thất bại'))
              })
              .finally(() => setSubmitting(false))
          }}
        >
          <div className="text-lg font-semibold">Thông tin giao hàng</div>

          <label className="flex flex-col gap-1">
            <span className="text-sm font-semibold">Tên</span>
            <input
              className="rounded-lg border border-gray-300 px-3 py-2"
              value={customerName}
              onChange={(e) => setCustomerName(e.target.value)}
              placeholder="vd: Nguyễn Văn A"
            />
          </label>

          <label className="flex flex-col gap-1">
            <span className="text-sm font-semibold">SĐT</span>
            <input
              className="rounded-lg border border-gray-300 px-3 py-2"
              value={phone}
              onChange={(e) => setPhone(e.target.value)}
              placeholder="vd: 090xxxxxxx"
            />
          </label>

          <label className="flex flex-col gap-1">
            <span className="text-sm font-semibold">Địa chỉ</span>
            <input
              className="rounded-lg border border-gray-300 px-3 py-2"
              value={address}
              onChange={(e) => setAddress(e.target.value)}
              placeholder="vd: 123 đường ABC"
            />
          </label>

          <button
            className="rounded-lg bg-purple-600 px-4 py-2 font-semibold text-white hover:bg-purple-700 disabled:opacity-60"
            disabled={submitting}
            type="submit"
          >
            {submitting ? 'Đang đặt hàng...' : 'Đặt hàng'}
          </button>

          <div className="text-xs text-gray-500">
            Nhấn “Đặt hàng” để tạo đơn mới trên backend.
          </div>
        </form>
      </div>
    </div>
  )
}

