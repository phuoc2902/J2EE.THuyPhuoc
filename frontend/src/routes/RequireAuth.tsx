import { Navigate, Outlet } from 'react-router-dom'
import { useAuth } from '../store/AuthContext'

export function RequireAuth() {
  const { isLoggedIn } = useAuth()
  if (!isLoggedIn) return <Navigate to="/login" replace />
  return <Outlet />
}

