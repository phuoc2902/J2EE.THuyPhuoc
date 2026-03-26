import { createContext, useContext, useMemo, useState } from 'react'
import { parseJwt } from '../auth/jwt'

export type Role = 'ADMIN' | 'USER' | null

type AuthState = {
  token: string | null
  isLoggedIn: boolean
  role: Role
}

type AuthContextValue = AuthState & {
  setToken: (token: string | null) => void
  logout: () => void
  hydrateFromStorage: () => void
}

const AuthContext = createContext<AuthContextValue | undefined>(undefined)

function deriveRole(token: string | null): Role {
  if (!token) return null
  const payload = parseJwt(token)
  const role = payload?.role
  if (role === 'ADMIN' || role === 'USER') return role
  return null
}

export function AuthProvider({ children }: { children: React.ReactNode }) {
  const [token, _setToken] = useState<string | null>(() => localStorage.getItem('token'))

  const role = useMemo(() => deriveRole(token), [token])
  const isLoggedIn = !!token

  const setToken = (newToken: string | null) => {
    _setToken(newToken)
    if (newToken) localStorage.setItem('token', newToken)
    else localStorage.removeItem('token')
  }

  const logout = () => setToken(null)

  const hydrateFromStorage = () => {
    _setToken(localStorage.getItem('token'))
  }

  const value: AuthContextValue = {
    token,
    isLoggedIn,
    role,
    setToken,
    logout,
    hydrateFromStorage,
  }

  return <AuthContext.Provider value={value}>{children}</AuthContext.Provider>
}

export function useAuth() {
  const ctx = useContext(AuthContext)
  if (!ctx) throw new Error('useAuth must be used within AuthProvider')
  return ctx
}

