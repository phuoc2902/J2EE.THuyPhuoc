import { useState } from 'react'
import { useNavigate } from 'react-router-dom'

import { login, register } from '../api/authApi'
import { useAuth } from '../store/AuthContext'
import { getErrorMessage } from '../api/getErrorMessage'
import { parseJwt } from '../auth/jwt'

export function RegisterPage() {
  const navigate = useNavigate()
  const { setToken } = useAuth()

  const [username, setUsername] = useState('')
  const [password, setPassword] = useState('')
  const [loading, setLoading] = useState(false)

  return (
    <div className="mx-auto flex max-w-md flex-col gap-4">
      <h1 className="text-2xl font-bold">Đăng ký</h1>

      <form
        className="flex flex-col gap-3 rounded-xl border border-gray-200 bg-white p-4 shadow-sm"
        onSubmit={(e) => {
          e.preventDefault()
          setLoading(true)
          register(username, password)
            .then(() => {
              // Auto-login sau khi register
              return login(username, password)
            })
            .then((data) => {
              setToken(data.token)
              const payload = parseJwt(data.token)
              const role = payload?.role
              if (role === 'ADMIN') navigate('/admin/products')
              else navigate('/')
            })
            .catch((err) => {
              alert(getErrorMessage(err, 'Đăng ký thất bại'))
            })
            .finally(() => setLoading(false))
        }}
      >
        <label className="flex flex-col gap-1">
          <span className="text-sm font-semibold">Username</span>
          <input
            className="rounded-lg border border-gray-300 px-3 py-2"
            value={username}
            onChange={(e) => setUsername(e.target.value)}
            placeholder="vd: user123"
          />
        </label>

        <label className="flex flex-col gap-1">
          <span className="text-sm font-semibold">Password</span>
          <input
            type="password"
            className="rounded-lg border border-gray-300 px-3 py-2"
            value={password}
            onChange={(e) => setPassword(e.target.value)}
            placeholder="ít nhất 6 ký tự"
          />
        </label>

        <button
          className="rounded-lg bg-purple-600 px-4 py-2 font-semibold text-white hover:bg-purple-700 disabled:opacity-60"
          disabled={loading}
          type="submit"
        >
          {loading ? 'Đang đăng ký...' : 'Đăng ký'}
        </button>

        <div className="text-sm text-gray-600">
          Đã có tài khoản?{' '}
          <button className="font-semibold text-purple-700 hover:underline" type="button" onClick={() => navigate('/login')}>
            Đăng nhập
          </button>
        </div>
      </form>
    </div>
  )
}

