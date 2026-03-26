import { useEffect, useState } from 'react'
import { getCurrentUserProfile, updateUserProfile } from '../api/profileApi'
import { getErrorMessage } from '../api/getErrorMessage'
import type { UserProfile } from '../api/profileApi'

export function UserProfilePage() {
  const [profile, setProfile] = useState<UserProfile | null>(null)
  const [loading, setLoading] = useState(true)
  const [editing, setEditing] = useState(false)
  const [formData, setFormData] = useState({
    email: '',
    phone: '',
    address: '',
  })

  useEffect(() => {
    fetchProfile()
  }, [])

  const fetchProfile = async () => {
    try {
      setLoading(true)
      const data = await getCurrentUserProfile()
      setProfile(data)
      setFormData({
        email: data.email || '',
        phone: data.phone || '',
        address: data.address || '',
      })
    } catch (err) {
      alert(getErrorMessage(err, 'Không thể tải thông tin tài khoản'))
    } finally {
      setLoading(false)
    }
  }

  const handleSave = async () => {
    try {
      const updated = await updateUserProfile(formData)
      setProfile(updated)
      setEditing(false)
      alert('Cập nhật thông tin thành công')
    } catch (err) {
      alert(getErrorMessage(err, 'Cập nhật thông tin thất bại'))
    }
  }

  if (loading) {
    return (
      <div className="mx-auto max-w-5xl p-4">
        <div className="text-center text-gray-600">Đang tải...</div>
      </div>
    )
  }

  if (!profile) {
    return (
      <div className="mx-auto max-w-5xl p-4">
        <div className="text-center text-gray-600">Không tìm thấy thông tin</div>
      </div>
    )
  }

  return (
    <div className="mx-auto max-w-5xl p-4">
      <div className="rounded-xl border border-gray-200 bg-white p-6">
        <h1 className="mb-6 text-2xl font-bold">Thông tin cá nhân</h1>

        <div className="grid grid-cols-1 gap-6 lg:grid-cols-2">
          {/* Left column - Display info */}
          <div className="flex flex-col gap-4">
            <div>
              <label className="text-sm font-semibold text-gray-600">Tên người dùng</label>
              <div className="mt-1 rounded-lg bg-gray-50 px-3 py-2 text-gray-900">{profile.username}</div>
            </div>

            <div>
              <label className="text-sm font-semibold text-gray-600">Vai trò</label>
              <div className="mt-1">
                <span className="inline-block rounded-lg bg-blue-100 px-3 py-1 text-sm font-semibold text-blue-700">
                  {profile.role === 'ADMIN' ? 'Quản trị viên' : 'Người dùng'}
                </span>
              </div>
            </div>

            <div>
              <label className="text-sm font-semibold text-gray-600">Email</label>
              <div className="mt-1 rounded-lg bg-gray-50 px-3 py-2 text-gray-900">{profile.email || '(chưa cập nhật)'}</div>
            </div>

            <div>
              <label className="text-sm font-semibold text-gray-600">Số điện thoại</label>
              <div className="mt-1 rounded-lg bg-gray-50 px-3 py-2 text-gray-900">{profile.phone || '(chưa cập nhật)'}</div>
            </div>

            <div>
              <label className="text-sm font-semibold text-gray-600">Địa chỉ</label>
              <div className="mt-1 rounded-lg bg-gray-50 px-3 py-2 text-gray-900">{profile.address || '(chưa cập nhật)'}</div>
            </div>
          </div>

          {/* Right column - Edit form */}
          <div className="flex flex-col gap-4">
            <h2 className="text-lg font-semibold">Cập nhật thông tin</h2>

            <label className="flex flex-col gap-1">
              <span className="text-sm font-semibold">Email</span>
              <input
                type="email"
                disabled={!editing}
                value={formData.email}
                onChange={(e) => setFormData({ ...formData, email: e.target.value })}
                className="rounded-lg border border-gray-300 px-3 py-2 disabled:bg-gray-50"
              />
            </label>

            <label className="flex flex-col gap-1">
              <span className="text-sm font-semibold">Số điện thoại</span>
              <input
                type="tel"
                disabled={!editing}
                value={formData.phone}
                onChange={(e) => setFormData({ ...formData, phone: e.target.value })}
                className="rounded-lg border border-gray-300 px-3 py-2 disabled:bg-gray-50"
              />
            </label>

            <label className="flex flex-col gap-1">
              <span className="text-sm font-semibold">Địa chỉ</span>
              <textarea
                disabled={!editing}
                value={formData.address}
                onChange={(e) => setFormData({ ...formData, address: e.target.value })}
                className="min-h-24 rounded-lg border border-gray-300 px-3 py-2 disabled:bg-gray-50"
              />
            </label>

            <div className="flex gap-2 pt-2">
              {!editing ? (
                <button
                  onClick={() => setEditing(true)}
                  className="rounded-lg bg-blue-600 px-4 py-2 font-semibold text-white hover:bg-blue-700"
                >
                  Chỉnh sửa
                </button>
              ) : (
                <>
                  <button
                    onClick={handleSave}
                    className="rounded-lg bg-green-600 px-4 py-2 font-semibold text-white hover:bg-green-700"
                  >
                    Lưu
                  </button>
                  <button
                    onClick={() => {
                      setEditing(false)
                      setFormData({
                        email: profile.email || '',
                        phone: profile.phone || '',
                        address: profile.address || '',
                      })
                    }}
                    className="rounded-lg border border-gray-300 px-4 py-2 font-semibold hover:bg-gray-50"
                  >
                    Hủy
                  </button>
                </>
              )}
            </div>
          </div>
        </div>
      </div>
    </div>
  )
}
