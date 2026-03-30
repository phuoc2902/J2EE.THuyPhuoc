import { useEffect, useState } from 'react'
import { axiosInstance } from '../../api/axiosInstance'
import { getErrorMessage } from '../../api/getErrorMessage'
import { deleteUser, updateUserRole } from '../../api/usersApi'
import type { UserResponse } from '../../types'

export function AdminUsersPage() {
  const [users, setUsers] = useState<UserResponse[]>([])
  const [loading, setLoading] = useState(false)
  const [editingUserId, setEditingUserId] = useState<string | null>(null)
  const [selectedRole, setSelectedRole] = useState<string>('')

  const fetchUsers = () => {
    setLoading(true)
    axiosInstance
      .get('/admin/users')
      .then((res) => setUsers(res.data as UserResponse[]))
      .catch((err) => alert(getErrorMessage(err, 'Không thể tải user')))
      .finally(() => setLoading(false))
  }
  
  useEffect(() => {
    let mounted = true
    Promise.resolve().then(() => {
      if (!mounted) return
      fetchUsers()
    })
    return () => {
      mounted = false
    }
  }, [])

  const handleEditRole = (user: UserResponse) => {
    setEditingUserId(user.id)
    setSelectedRole(user.role)
  }

  const handleSaveRole = async () => {
    if (!editingUserId) return
    try {
      await updateUserRole(editingUserId, selectedRole)
      alert('Cập nhật role thành công')
      setEditingUserId(null)
      fetchUsers()
    } catch (err) {
      alert(getErrorMessage(err, 'Không thể cập nhật role'))
    }
  }

  const handleDeleteUser = async (userId: string) => {
    if (!confirm('Bạn chắc chắn muốn xóa user này?')) return
    try {
      await deleteUser(userId)
      alert('Xóa user thành công')
      fetchUsers()
    } catch (err) {
      alert(getErrorMessage(err, 'Không thể xóa user'))
    }
  }

  return (
    <div className="flex flex-col gap-4">
      <div>
        <h1 className="text-2xl font-bold">Admin - Users</h1>
        <div className="text-sm text-gray-600">Danh sách người dùng</div>
      </div>

      <div className="rounded-xl border border-gray-200 bg-white p-4">
        {loading ? <div className="text-sm text-gray-600">Đang tải...</div> : null}
        <div className="overflow-auto">
          <table className="w-full text-left text-sm">
            <thead>
              <tr className="border-b border-gray-200">
                <th className="py-2 pr-3">Username</th>
                <th className="py-2 pr-3">Role</th>
                <th className="py-2 pr-3">Hành động</th>
              </tr>
            </thead>
            <tbody>
              {users.map((u) => (
                <tr key={u.id} className="border-b border-gray-100">
                  <td className="py-3 pr-3 font-semibold">{u.username}</td>
                  <td className="py-3 pr-3">
                    {editingUserId === u.id ? (
                      <select
                        value={selectedRole}
                        onChange={(e) => setSelectedRole(e.target.value)}
                        className="rounded border border-gray-300 px-2 py-1"
                      >
                        <option value="USER">USER</option>
                        <option value="ADMIN">ADMIN</option>
                      </select>
                    ) : (
                      <span className="rounded-lg bg-gray-100 px-2 py-1 text-xs font-semibold">
                        {u.role}
                      </span>
                    )}
                  </td>
                  <td className="py-3 pr-3 flex gap-2">
                    {editingUserId === u.id ? (
                      <>
                        <button
                          onClick={handleSaveRole}
                          className="rounded bg-green-500 px-3 py-1 text-white text-xs hover:bg-green-600"
                        >
                          Lưu
                        </button>
                        <button
                          onClick={() => setEditingUserId(null)}
                          className="rounded bg-gray-400 px-3 py-1 text-white text-xs hover:bg-gray-500"
                        >
                          Hủy
                        </button>
                      </>
                    ) : (
                      <>
                        <button
                          onClick={() => handleEditRole(u)}
                          className="rounded bg-blue-500 px-3 py-1 text-white text-xs hover:bg-blue-600"
                        >
                          Sửa Role
                        </button>
                        <button
                          onClick={() => handleDeleteUser(u.id)}
                          className="rounded bg-red-500 px-3 py-1 text-white text-xs hover:bg-red-600"
                        >
                          Xóa
                        </button>
                      </>
                    )}
                  </td>
                </tr>
              ))}
              {users.length === 0 && !loading ? (
                <tr>
                  <td colSpan={3} className="py-4 text-gray-600">
                    Chưa có dữ liệu.
                  </td>
                </tr>
              ) : null}
            </tbody>
          </table>
        </div>
      </div>
    </div>
  )
}

