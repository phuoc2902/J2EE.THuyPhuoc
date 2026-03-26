import type { Product } from '../types'
import type { CartItem } from '../store/CartContext'
import { getFullImageUrl } from '../api/imageUrl'

export function CartItemRow({
  product,
  item,
  onIncrease,
  onDecrease,
  onRemove,
}: {
  product: Product | undefined
  item: CartItem
  onIncrease: () => void
  onDecrease: () => void
  onRemove: () => void
}) {
  return (
    <div className="flex items-center justify-between gap-4 rounded-xl border border-gray-200 bg-white p-4">
      <div className="flex items-center gap-3">
        {product?.imageUrl ? (
          <img
            src={getFullImageUrl(product.imageUrl)}
            alt={product.name}
            className="h-16 w-16 rounded-lg object-cover"
          />
        ) : (
          <div className="flex h-16 w-16 items-center justify-center rounded-lg bg-gray-100 text-xs text-gray-400">
            N/A
          </div>
        )}
        <div>
          <div className="font-semibold">{product?.name ?? item.productId}</div>
          <div className="text-sm text-gray-600">
            {product ? `${product.price?.toLocaleString()} đ` : '—'}
          </div>
        </div>
      </div>

      <div className="flex items-center gap-3">
        <button
          className="h-9 w-9 rounded-lg border border-gray-300 text-lg hover:bg-gray-50"
          onClick={onDecrease}
          aria-label="Giảm số lượng"
        >
          -
        </button>
        <div className="w-10 text-center font-semibold">{item.quantity}</div>
        <button
          className="h-9 w-9 rounded-lg border border-gray-300 text-lg hover:bg-gray-50"
          onClick={onIncrease}
          aria-label="Tăng số lượng"
        >
          +
        </button>

        <button
          className="ml-2 text-sm font-semibold text-red-600 hover:text-red-700"
          onClick={onRemove}
        >
          Xóa
        </button>
      </div>
    </div>
  )
}

