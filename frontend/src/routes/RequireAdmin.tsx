import { Navigate, Outlet } from 'react-router-dom'
import { useAuth } from '../store/AuthContext'

export function RequireAdmin() {
  const { isLoggedIn, role } = useAuth()
  if (!isLoggedIn) return <Navigate to="/login" replace />
  if (role !== 'ADMIN') return <Navigate to="/" replace />
  return <Outlet />
}

