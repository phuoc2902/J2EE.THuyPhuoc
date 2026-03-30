import { Route, Routes } from 'react-router-dom'
import { RequireAdmin } from './routes/RequireAdmin'
import { RequireAuth } from './routes/RequireAuth'

import { Navbar } from './components/Navbar'
import { NotificationListener } from './components/NotificationListener'

import { HomePage } from './pages/HomePage'
import { LoginPage } from './pages/LoginPage'
import { RegisterPage } from './pages/RegisterPage'
import { CartPage } from './pages/CartPage'
import { CheckoutPage } from './pages/CheckoutPage'
import { UserProfilePage } from './pages/UserProfilePage'
import { AdminProductsPage } from './pages/admin/AdminProductsPage'
import { AdminOrdersPage } from './pages/admin/AdminOrdersPage'
import { AdminUsersPage } from './pages/admin/AdminUsersPage'

export default function App() {
  return (
    <div className="min-h-dvh bg-gray-50 text-gray-900">
      <NotificationListener />
      <Navbar />
      <div className="mx-auto max-w-5xl p-6">
        <Routes>
          <Route path="/" element={<HomePage />} />
          <Route path="/login" element={<LoginPage />} />
          <Route path="/register" element={<RegisterPage />} />
          <Route path="/cart" element={<CartPage />} />

          <Route element={<RequireAuth />}>
            <Route path="/profile" element={<UserProfilePage />} />
            <Route path="/checkout" element={<CheckoutPage />} />
          </Route>

          <Route element={<RequireAdmin />}>
            <Route path="/admin/products" element={<AdminProductsPage />} />
            <Route path="/admin/orders" element={<AdminOrdersPage />} />
            <Route path="/admin/users" element={<AdminUsersPage />} />
          </Route>
        </Routes>
      </div>
    </div>
  )
}
