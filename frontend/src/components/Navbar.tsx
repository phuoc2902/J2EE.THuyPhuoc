import { Link, useNavigate } from 'react-router-dom'

import { useAuth } from '../store/AuthContext'

export function Navbar() {
  const navigate = useNavigate()
  const { isLoggedIn, logout, role } = useAuth()

  return (
    <header className="sticky top-0 z-10 border-b border-gray-200 bg-white/90 backdrop-blur">
      <div className="mx-auto flex max-w-5xl items-center justify-between gap-3 p-4">
        <div className="flex items-center gap-3">
          <Link to="/" className="text-lg font-bold text-purple-700">
            PKT-Store
          </Link>
          <nav className="hidden gap-4 sm:flex">
            {role === 'ADMIN' ? (
              <>
                <Link to="/admin/products" className="text-sm font-semibold text-gray-700 hover:text-purple-700">
                  Sản phẩm
                </Link>
                <Link to="/admin/orders" className="text-sm font-semibold text-gray-700 hover:text-purple-700">
                  Đơn hàng
                </Link>
                <Link to="/admin/users" className="text-sm font-semibold text-gray-700 hover:text-purple-700">
                  Users
                </Link>
              </>
            ) : (
              <>
                <Link to="/" className="text-sm font-semibold text-gray-700 hover:text-purple-700">
                  Sản phẩm
                </Link>
                {isLoggedIn ? (
                  <>
                    <Link to="/cart" className="text-sm font-semibold text-gray-700 hover:text-purple-700">
                      Giỏ hàng
                    </Link>
                    <Link to="/checkout" className="text-sm font-semibold text-gray-700 hover:text-purple-700">
                      Checkout
                    </Link>
                  </>
                ) : null}
              </>
            )}
          </nav>
        </div>

        <div className="flex items-center gap-3">
          {isLoggedIn ? (
            <>
              <Link to="/profile" className="rounded-lg border border-gray-300 bg-white px-3 py-2 text-sm font-semibold hover:bg-gray-50">
                Tài khoản
              </Link>
              <button
                className="rounded-lg bg-purple-600 px-3 py-2 text-sm font-semibold text-white hover:bg-purple-700"
                onClick={() => {
                  logout()
                  alert('Đã đăng xuất')
                  navigate('/')
                }}
              >
                Logout
              </button>
            </>
          ) : (
            <div className="flex gap-2">
              <Link
                to="/login"
                className="rounded-lg border border-gray-300 bg-white px-3 py-2 text-sm font-semibold hover:bg-gray-50"
              >
                Login
              </Link>
              <Link
                to="/register"
                className="rounded-lg bg-purple-600 px-3 py-2 text-sm font-semibold text-white hover:bg-purple-700"
              >
                Register
              </Link>
            </div>
          )}
        </div>
      </div>
    </header>
  )
}

