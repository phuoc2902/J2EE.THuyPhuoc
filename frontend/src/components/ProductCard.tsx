import type { Product } from '../types'
import { getFullImageUrl } from '../api/imageUrl'

export function ProductCard({ product, onAddToCart }: { product: Product; onAddToCart: () => void }) {
  return (
    <div className="flex flex-col gap-2 rounded-xl border border-gray-200 bg-white p-2 sm:gap-3 sm:p-4 shadow-sm">
      {product.imageUrl ? (
        <img
          src={getFullImageUrl(product.imageUrl)}
          alt={product.name}
          className="h-32 w-full rounded-lg object-cover sm:h-40"
        />
      ) : (
        <div className="flex h-32 w-full items-center justify-center rounded-lg bg-gray-100 text-gray-400 sm:h-40">
          No Image
        </div>
      )}

      <div className="flex flex-col gap-1">
        <div className="text-sm font-semibold sm:text-lg line-clamp-2">{product.name}</div>
        {product.description ? (
          <div className="hidden text-xs text-gray-600 sm:block sm:text-sm line-clamp-2">
            {product.description}
          </div>
        ) : null}
        <div className="text-sm font-bold text-purple-700 sm:text-base sm:text-gray-900">
          {product.price?.toLocaleString()} đ
        </div>
      </div>

      <button
        className="mt-auto rounded-lg bg-purple-600 px-2 py-2 text-xs font-semibold text-white hover:bg-purple-700 sm:px-3 sm:text-sm"
        onClick={onAddToCart}
      >
        Thêm giỏ hàng
      </button>
    </div>
  )
}

