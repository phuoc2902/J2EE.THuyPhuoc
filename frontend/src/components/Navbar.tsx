import { useState } from 'react'
import { Link, useNavigate } from 'react-router-dom'

import { useAuth } from '../store/AuthContext'

export function Navbar() {
  const navigate = useNavigate()
  const { isLoggedIn, logout, role } = useAuth()
  const [isMenuOpen, setIsMenuOpen] = useState(false)

  const toggleMenu = () => setIsMenuOpen(!isMenuOpen)
  const closeMenu = () => setIsMenuOpen(false)

  const handleLogout = () => {
    logout()
    alert('Đã đăng xuất')
    closeMenu()
    navigate('/')
  }

  return (
    <header className="sticky top-0 z-20 border-b border-gray-200 bg-white/90 backdrop-blur">
      <div className="mx-auto flex max-w-5xl items-center justify-between gap-3 p-4">
        <div className="flex items-center gap-3">
          <Link to="/" className="text-lg font-bold text-purple-700" onClick={closeMenu}>
            Phuoc-Store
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

        <div className="flex items-center gap-2 sm:gap-3">
          <div className="hidden items-center gap-3 sm:flex">
            {isLoggedIn ? (
              <>
                <Link to="/profile" className="rounded-lg border border-gray-300 bg-white px-3 py-2 text-sm font-semibold hover:bg-gray-50">
                  Tài khoản
                </Link>
                <button
                  className="rounded-lg bg-purple-600 px-3 py-2 text-sm font-semibold text-white hover:bg-purple-700"
                  onClick={handleLogout}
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

          {/* Mobile Menu Button */}
          <button 
            className="flex h-10 w-10 items-center justify-center rounded-lg border border-gray-200 hover:bg-gray-50 sm:hidden"
            onClick={toggleMenu}
            aria-label="Toggle menu"
          >
            <svg xmlns="http://www.w3.org/2000/svg" className="h-6 w-6" fill="none" viewBox="0 0 24 24" stroke="currentColor">
              {isMenuOpen ? (
                <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M6 18L18 6M6 6l12 12" />
              ) : (
                <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M4 6h16M4 12h16M4 18h16" />
              )}
            </svg>
          </button>
        </div>
      </div>

      {/* Mobile Navigation Dropdown */}
      {isMenuOpen && (
        <div className="border-t border-gray-100 bg-white p-4 shadow-lg sm:hidden">
          <nav className="flex flex-col gap-4">
            {role === 'ADMIN' ? (
              <>
                <Link to="/admin/products" className="font-semibold text-gray-700" onClick={closeMenu}>Sản phẩm (Admin)</Link>
                <Link to="/admin/orders" className="font-semibold text-gray-700" onClick={closeMenu}>Đơn hàng (Admin)</Link>
                <Link to="/admin/users" className="font-semibold text-gray-700" onClick={closeMenu}>Users (Admin)</Link>
              </>
            ) : (
              <>
                <Link to="/" className="font-semibold text-gray-700" onClick={closeMenu}>Sản phẩm</Link>
                {isLoggedIn && (
                  <>
                    <Link to="/cart" className="font-semibold text-gray-700" onClick={closeMenu}>Giỏ hàng</Link>
                    <Link to="/checkout" className="font-semibold text-gray-700" onClick={closeMenu}>Checkout</Link>
                  </>
                )}
              </>
            )}
            <hr className="border-gray-100" />
            {isLoggedIn ? (
              <>
                <Link to="/profile" className="font-semibold text-gray-700" onClick={closeMenu}>Tài khoản cá nhân</Link>
                <button
                  className="w-full rounded-lg bg-purple-600 py-3 font-semibold text-white hover:bg-purple-700"
                  onClick={handleLogout}
                >
                  Logout
                </button>
              </>
            ) : (
              <div className="flex flex-col gap-2">
                <Link
                  to="/login"
                  className="flex justify-center rounded-lg border border-gray-300 py-3 font-semibold text-gray-700 hover:bg-gray-50"
                  onClick={closeMenu}
                >
                  Login
                </Link>
                <Link
                  to="/register"
                  className="flex justify-center rounded-lg bg-purple-600 py-3 font-semibold text-white hover:bg-purple-700"
                  onClick={closeMenu}
                >
                  Register
                </Link>
              </div>
            )}
          </nav>
        </div>
      )}
    </header>
  )
}

