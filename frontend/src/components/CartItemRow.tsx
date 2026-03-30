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
    <div className="flex flex-col gap-4 rounded-xl border border-gray-200 bg-white p-3 sm:flex-row sm:items-center sm:justify-between sm:p-4">
      <div className="flex items-center gap-3">
        {product?.imageUrl ? (
          <img
            src={getFullImageUrl(product.imageUrl)}
            alt={product.name}
            className="h-16 w-16 rounded-lg object-cover sm:h-20 sm:w-20"
          />
        ) : (
          <div className="flex h-16 w-16 items-center justify-center rounded-lg bg-gray-100 text-xs text-gray-400 sm:h-20 sm:w-20">
            N/A
          </div>
        )}
        <div className="flex-1">
          <div className="text-sm font-semibold sm:text-base">{product?.name ?? item.productId}</div>
          <div className="text-xs text-gray-600 sm:text-sm">
            {product ? `${product.price?.toLocaleString()} đ` : '—'}
          </div>
        </div>
      </div>

      <div className="flex items-center justify-between border-t border-gray-100 pt-3 sm:border-none sm:pt-0">
        <div className="flex items-center gap-2">
          <button
            className="h-8 w-8 rounded-lg border border-gray-300 text-lg hover:bg-gray-50 sm:h-9 sm:w-9"
            onClick={onDecrease}
            aria-label="Giảm số lượng"
          >
            -
          </button>
          <div className="w-8 text-center font-semibold sm:w-10">{item.quantity}</div>
          <button
            className="h-8 w-8 rounded-lg border border-gray-300 text-lg hover:bg-gray-50 sm:h-9 sm:w-9"
            onClick={onIncrease}
            aria-label="Tăng số lượng"
          >
            +
          </button>
        </div>

        <button
          className="text-sm font-semibold text-red-600 hover:text-red-700"
          onClick={onRemove}
        >
          Xóa
        </button>
      </div>
    </div>
  )
}

