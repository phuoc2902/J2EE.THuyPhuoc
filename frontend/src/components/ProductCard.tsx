import type { Product } from '../types'
import { getFullImageUrl } from '../api/imageUrl'

export function ProductCard({ product, onAddToCart }: { product: Product; onAddToCart: () => void }) {
  return (
    <div className="flex flex-col gap-3 rounded-xl border border-gray-200 bg-white p-4 shadow-sm">
      {product.imageUrl ? (
        <img
          src={getFullImageUrl(product.imageUrl)}
          alt={product.name}
          className="h-40 w-full rounded-lg object-cover"
        />
      ) : (
        <div className="flex h-40 items-center justify-center rounded-lg bg-gray-100 text-gray-400">
          No Image
        </div>
      )}

      <div className="flex flex-col gap-1">
        <div className="text-lg font-semibold">{product.name}</div>
        {product.description ? <div className="text-sm text-gray-600">{product.description}</div> : null}
        <div className="text-base font-bold text-gray-900">{product.price?.toLocaleString()} đ</div>
      </div>

      <button
        className="mt-auto rounded-lg bg-purple-600 px-3 py-2 text-sm font-semibold text-white hover:bg-purple-700"
        onClick={onAddToCart}
      >
        Thêm vào giỏ hàng
      </button>
    </div>
  )
}

