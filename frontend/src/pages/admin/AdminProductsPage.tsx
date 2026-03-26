import { useEffect, useMemo, useState } from 'react'

import {
  createProductAdmin,
  deleteProductAdmin,
  getAllProducts,
  updateProductAdmin,
} from '../../api/productsApi'
import { getAllCategories, createCategory } from '../../api/categoriesApi'
import { uploadImage } from '../../api/uploadApi'
import { getErrorMessage } from '../../api/getErrorMessage'
import { getFullImageUrl } from '../../api/imageUrl'
import type { Product, Category } from '../../types'

export function AdminProductsPage() {
  const [products, setProducts] = useState<Product[]>([])
  const [categories, setCategories] = useState<Category[]>([])
  const [loading, setLoading] = useState(false)
  const [categoriesLoading, setCategoriesLoading] = useState(false)
  const [uploading, setUploading] = useState(false)
  const [showNewCategoryInput, setShowNewCategoryInput] = useState(false)
  const [newCategoryName, setNewCategoryName] = useState('')
  const [imagePreview, setImagePreview] = useState<string>('')

  const [editingId, setEditingId] = useState<string | null>(null)
  const [name, setName] = useState('')
  const [description, setDescription] = useState('')
  const [price, setPrice] = useState<string>('')
  const [imageUrl, setImageUrl] = useState('')
  const [category, setCategory] = useState('')

  const refresh = () => {
    setLoading(true)
    getAllProducts()
      .then((data) => setProducts(data))
      .catch((err) => alert(getErrorMessage(err, 'Không thể tải sản phẩm')))
      .finally(() => setLoading(false))
  }

  const refreshCategories = () => {
    setCategoriesLoading(true)
    getAllCategories()
      .then((data) => setCategories(data))
      .catch((err) => alert(getErrorMessage(err, 'Không thể tải danh mục')))
      .finally(() => setCategoriesLoading(false))
  }

  const handleAddNewCategory = async () => {
    if (!newCategoryName.trim()) {
      alert('Tên danh mục không được rỗng')
      return
    }

    try {
      const newCategory = await createCategory(newCategoryName.trim())
      setCategories([...categories, newCategory])
      setCategory(newCategory.id)
      setNewCategoryName('')
      setShowNewCategoryInput(false)
      alert('Tạo danh mục thành công')
    } catch (err) {
      alert(getErrorMessage(err, 'Tạo danh mục thất bại'))
    }
  }

  const handleImageUpload = async (e: React.ChangeEvent<HTMLInputElement>) => {
    const file = e.target.files?.[0]
    if (!file) return

    // Validate file type
    if (!file.type.startsWith('image/')) {
      alert('Vui lòng chọn file ảnh')
      return
    }

    // Show preview
    const reader = new FileReader()
    reader.onload = (event) => {
      setImagePreview(event.target?.result as string)
    }
    reader.readAsDataURL(file)

    // Upload file
    try {
      setUploading(true)
      const url = await uploadImage(file)
      setImageUrl(url)
      alert('Tải ảnh lên thành công')
    } catch (err) {
      alert(getErrorMessage(err, 'Tải ảnh lên thất bại'))
      setImagePreview('')
    } finally {
      setUploading(false)
    }
  }

  useEffect(() => {
    refresh()
    refreshCategories()
    // eslint-disable-next-line react-hooks/exhaustive-deps
  }, [])

  const formPrice = useMemo(() => {
    const num = Number(price)
    return Number.isFinite(num) ? num : undefined
  }, [price])

  const startEdit = (p: Product) => {
    setEditingId(p.id)
    setName(p.name)
    setDescription(p.description ?? '')
    setPrice(String(p.price))
    setImageUrl(p.imageUrl ?? '')
    setImagePreview(p.imageUrl ?? '')
    setCategory(p.category ?? '')
  }

  const resetForm = () => {
    setEditingId(null)
    setName('')
    setDescription('')
    setPrice('')
    setImageUrl('')
    setImagePreview('')
    setCategory('')
  }

  const submit = async () => {
    if (!name.trim()) return alert('Tên sản phẩm không được rỗng')
    if (formPrice == null || formPrice <= 0) return alert('Giá phải là số dương')

    const payload = {
      name: name.trim(),
      description: description.trim() || undefined,
      price: formPrice,
      imageUrl: imageUrl || undefined,
      category: category || undefined,
    }

    try {
      if (editingId) {
        await updateProductAdmin(editingId, payload)
        alert('Cập nhật sản phẩm thành công')
      } else {
        await createProductAdmin(payload)
        alert('Thêm sản phẩm thành công')
      }
      resetForm()
      refresh()
    } catch (err) {
      alert(getErrorMessage(err, 'Thao tác sản phẩm thất bại'))
    }
  }

  return (
    <div className="flex flex-col gap-4">
      <div>
        <h1 className="text-2xl font-bold">Admin - Quản lý sản phẩm</h1>
        <div className="text-sm text-gray-600">CRUD sản phẩm</div>
      </div>

      <div className="grid grid-cols-1 gap-4 lg:grid-cols-2">
        <div className="rounded-xl border border-gray-200 bg-white p-4">
          <div className="mb-3 text-lg font-semibold">{editingId ? 'Sửa sản phẩm' : 'Thêm sản phẩm'}</div>

          <div className="flex flex-col gap-3">
            <label className="flex flex-col gap-1">
              <span className="text-sm font-semibold">Tên</span>
              <input className="rounded-lg border border-gray-300 px-3 py-2" value={name} onChange={(e) => setName(e.target.value)} />
            </label>

            <label className="flex flex-col gap-1">
              <span className="text-sm font-semibold">Mô tả</span>
              <textarea
                className="min-h-20 rounded-lg border border-gray-300 px-3 py-2"
                value={description}
                onChange={(e) => setDescription(e.target.value)}
              />
            </label>

            <label className="flex flex-col gap-1">
              <span className="text-sm font-semibold">Giá</span>
              <input
                type="number"
                step="0.01"
                className="rounded-lg border border-gray-300 px-3 py-2"
                value={price}
                onChange={(e) => setPrice(e.target.value)}
              />
            </label>

            <label className="flex flex-col gap-1">
              <span className="text-sm font-semibold">Ảnh sản phẩm</span>
              <input
                type="file"
                accept="image/*"
                onChange={handleImageUpload}
                disabled={uploading}
                className="rounded-lg border border-gray-300 px-3 py-2"
              />
              {uploading && <span className="text-sm text-blue-600">Đang tải ảnh lên...</span>}
              {imagePreview && (
                <div className="mt-2">
                  <img src={getFullImageUrl(imagePreview)} alt="Preview" className="h-32 w-32 rounded-lg object-cover" />
                </div>
              )}
            </label>

            <label className="flex flex-col gap-1">
              <span className="text-sm font-semibold">Image URL (nếu có)</span>
              <input className="rounded-lg border border-gray-300 px-3 py-2" value={imageUrl} onChange={(e) => setImageUrl(e.target.value)} />
            </label>

            <label className="flex flex-col gap-1">
              <span className="text-sm font-semibold">Danh mục</span>
              <div className="flex flex-col gap-2">
                <select
                  value={category}
                  onChange={(e) => {
                    const value = e.target.value
                    if (value === '__new__') {
                      setShowNewCategoryInput(true)
                      setCategory('')
                    } else {
                      setCategory(value)
                      setShowNewCategoryInput(false)
                    }
                  }}
                  className="rounded-lg border border-gray-300 px-3 py-2"
                  disabled={categoriesLoading}
                >
                  <option value="">-- Chọn danh mục --</option>
                  {categories.map((cat) => (
                    <option key={cat.id} value={cat.id}>
                      {cat.name}
                    </option>
                  ))}
                  <option value="__new__">+ Tạo danh mục mới</option>
                </select>
                
                {showNewCategoryInput && (
                  <div className="flex gap-2">
                    <input
                      type="text"
                      placeholder="Tên danh mục mới"
                      value={newCategoryName}
                      onChange={(e) => setNewCategoryName(e.target.value)}
                      className="flex-1 rounded-lg border border-gray-300 px-3 py-2"
                    />
                    <button
                      onClick={handleAddNewCategory}
                      className="rounded-lg bg-green-600 px-3 py-2 font-semibold text-white hover:bg-green-700"
                    >
                      Thêm
                    </button>
                    <button
                      onClick={() => {
                        setShowNewCategoryInput(false)
                        setNewCategoryName('')
                      }}
                      className="rounded-lg bg-gray-400 px-3 py-2 font-semibold text-white hover:bg-gray-500"
                    >
                      Hủy
                    </button>
                  </div>
                )}
              </div>
            </label>

            <div className="flex gap-2">
              <button
                className="rounded-lg bg-purple-600 px-4 py-2 font-semibold text-white hover:bg-purple-700"
                onClick={() => submit()}
              >
                {editingId ? 'Lưu thay đổi' : 'Thêm'}
              </button>
              {editingId ? (
                <button className="rounded-lg border border-gray-300 px-4 py-2 font-semibold hover:bg-gray-50" onClick={resetForm}>
                  Hủy
                </button>
              ) : null}
            </div>
          </div>
        </div>

        <div className="rounded-xl border border-gray-200 bg-white p-4">
          <div className="mb-3 text-lg font-semibold">Danh sách sản phẩm</div>
          {loading ? <div className="text-sm text-gray-600">Đang tải...</div> : null}

          <div className="overflow-auto">
            <table className="w-full text-left text-sm">
              <thead>
                <tr className="border-b border-gray-200">
                  <th className="py-2 pr-3">Tên</th>
                  <th className="py-2 pr-3">Giá</th>
                  <th className="py-2 pr-3">Thao tác</th>
                </tr>
              </thead>
              <tbody>
                {products.map((p) => (
                  <tr key={p.id} className="border-b border-gray-100">
                    <td className="py-2 pr-3 font-semibold">{p.name}</td>
                    <td className="py-2 pr-3">{p.price?.toLocaleString()} đ</td>
                    <td className="py-2 pr-3">
                      <div className="flex gap-2">
                        <button
                          className="rounded-lg border border-gray-300 px-3 py-1 font-semibold hover:bg-gray-50"
                          onClick={() => startEdit(p)}
                        >
                          Sửa
                        </button>
                        <button
                          className="rounded-lg border border-red-300 px-3 py-1 font-semibold text-red-600 hover:bg-red-50"
                          onClick={() => {
                            if (!confirm(`Xóa sản phẩm "${p.name}"?`)) return
                            deleteProductAdmin(p.id)
                              .then(() => {
                                alert('Đã xóa sản phẩm')
                                refresh()
                              })
                              .catch((err) => alert(getErrorMessage(err, 'Xóa thất bại')))
                          }}
                        >
                          Xóa
                        </button>
                      </div>
                    </td>
                  </tr>
                ))}
                {products.length === 0 && !loading ? (
                  <tr>
                    <td colSpan={3} className="py-4 text-gray-600">
                      Chưa có sản phẩm.
                    </td>
                  </tr>
                ) : null}
              </tbody>
            </table>
          </div>
        </div>
      </div>
    </div>
  )
}

