import { useEffect, useMemo, useState } from 'react'

import { ProductCard } from '../components/ProductCard'
import { getAllProducts, getProductsByCategory } from '../api/productsApi'
import { getAllCategories } from '../api/categoriesApi'
import type { Product, Category } from '../types'
import { useCart } from '../store/CartContext'
import { getErrorMessage } from '../api/getErrorMessage'

export function HomePage() {
  const [products, setProducts] = useState<Product[]>([])
  const [categories, setCategories] = useState<Category[]>([])
  const [selectedCategory, setSelectedCategory] = useState<string>('')
  const [loading, setLoading] = useState(false)

  const { addItem } = useCart()

  // Load categories
  useEffect(() => {
    getAllCategories()
      .then((data) => setCategories(data))
      .catch((err) => console.error(getErrorMessage(err, 'Không thể tải danh mục')))
  }, [])

  // Load products based on selected category
  useEffect(() => {
    let mounted = true
    setLoading(true)

    const promise = selectedCategory 
      ? getProductsByCategory(selectedCategory)
      : getAllProducts()

    promise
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
  }, [selectedCategory])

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
      
      {/* Category Filter */}
      <div className="flex items-center gap-2">
        <label className="font-semibold">Lọc theo danh mục:</label>
        <select
          value={selectedCategory}
          onChange={(e) => setSelectedCategory(e.target.value)}
          className="rounded-lg border border-gray-300 px-3 py-2 text-sm focus:outline-none focus:ring-2 focus:ring-purple-600"
        >
          <option value="">Tất cả danh mục</option>
          {categories.map((cat) => (
            <option key={cat.id} value={cat.id}>
              {cat.name}
            </option>
          ))}
        </select>
      </div>

      {loading ? <div className="text-sm text-gray-600">Đang tải...</div> : null}
      <div className="grid grid-cols-1 gap-4 sm:grid-cols-2 lg:grid-cols-3">{grid}</div>
    </div>
  )
}

