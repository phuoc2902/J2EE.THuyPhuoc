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
  const [keyword, setKeyword] = useState('')
  const [sort, setSort] = useState<'price-asc' | 'price-desc' | ''>('')
  const [page, setPage] = useState(1)
  const [loading, setLoading] = useState(true)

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

    const promise = selectedCategory 
      ? getProductsByCategory(selectedCategory)
      : getAllProducts()

    promise
      .then((data) => {
        if (!mounted) return
        setProducts(data)
        setPage(1)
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

  const filteredProducts = useMemo(() => {
    const normalizedKeyword = keyword.trim().toLowerCase()
    const byKeyword = normalizedKeyword
      ? products.filter((p) => p.name.toLowerCase().includes(normalizedKeyword))
      : products

    const sorted = [...byKeyword]
    if (sort === 'price-asc') sorted.sort((a, b) => a.price - b.price)
    if (sort === 'price-desc') sorted.sort((a, b) => b.price - a.price)
    return sorted
  }, [keyword, products, sort])

  const pageSize = 5
  const totalPages = Math.max(1, Math.ceil(filteredProducts.length / pageSize))
  const currentPage = Math.min(page, totalPages)
  const pageProducts = useMemo(() => {
    const start = (currentPage - 1) * pageSize
    return filteredProducts.slice(start, start + pageSize)
  }, [currentPage, filteredProducts])

  const grid = useMemo(() => {
    return pageProducts.map((p) => (
      <ProductCard
        key={p.id}
        product={p}
        onAddToCart={() => {
          addItem({ productId: p.id, quantity: 1 })
          alert('Đã thêm vào giỏ hàng')
        }}
      />
    ))
  }, [addItem, pageProducts])

  return (
    <div className="flex flex-col gap-4">
      <h1 className="text-2xl font-bold">Danh sách sản phẩm</h1>
      
      {/* Category Filter */}
      <div className="flex flex-col gap-3 sm:flex-row sm:flex-wrap sm:items-center">
        <label className="text-sm font-semibold sm:text-base">Lọc theo danh mục:</label>
        <select
          value={selectedCategory}
          onChange={(e) => {
            setLoading(true)
            setSelectedCategory(e.target.value)
          }}
          className="w-full rounded-lg border border-gray-300 px-3 py-2 text-sm focus:outline-none focus:ring-2 focus:ring-purple-600 sm:w-auto"
        >
          <option value="">Tất cả danh mục</option>
          {categories.map((cat) => (
            <option key={cat.id} value={cat.id}>
              {cat.name}
            </option>
          ))}
        </select>

        <label className="text-sm font-semibold sm:text-base">Tìm theo tên:</label>
        <input
          value={keyword}
          onChange={(e) => {
            setKeyword(e.target.value)
            setPage(1)
          }}
          className="w-full rounded-lg border border-gray-300 px-3 py-2 text-sm focus:outline-none focus:ring-2 focus:ring-purple-600 sm:w-[260px]"
          placeholder="Nhập keyword..."
        />

        <label className="text-sm font-semibold sm:text-base">Sắp xếp:</label>
        <select
          value={sort}
          onChange={(e) => {
            setSort(e.target.value as 'price-asc' | 'price-desc' | '')
            setPage(1)
          }}
          className="w-full rounded-lg border border-gray-300 px-3 py-2 text-sm focus:outline-none focus:ring-2 focus:ring-purple-600 sm:w-auto"
        >
          <option value="">Mặc định</option>
          <option value="price-asc">Giá tăng dần</option>
          <option value="price-desc">Giá giảm dần</option>
        </select>
      </div>

      {loading ? <div className="text-sm text-gray-600">Đang tải...</div> : null}
      <div className="grid grid-cols-2 gap-3 sm:gap-4 lg:grid-cols-3">{grid}</div>

      <div className="flex items-center justify-center gap-2">
        <button
          className="rounded-lg border border-gray-300 bg-white px-3 py-2 text-sm font-semibold disabled:opacity-50"
          onClick={() => setPage((p) => Math.max(1, p - 1))}
          disabled={currentPage <= 1}
        >
          Previous
        </button>
        <div className="text-sm font-semibold text-gray-700">
          Trang {currentPage} / {totalPages}
        </div>
        <button
          className="rounded-lg border border-gray-300 bg-white px-3 py-2 text-sm font-semibold disabled:opacity-50"
          onClick={() => setPage((p) => Math.min(totalPages, p + 1))}
          disabled={currentPage >= totalPages}
        >
          Next
        </button>
      </div>
    </div>
  )
}

