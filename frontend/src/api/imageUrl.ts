import { BACKEND_URL } from './axiosInstance'

export const getFullImageUrl = (imageUrl?: string) => {
  if (!imageUrl) return ''
  if (imageUrl.startsWith('http')) return imageUrl
  // If the URL is relative (starts with /images/), prepend the backend base URL
  const separator = imageUrl.startsWith('/') ? '' : '/'
  return `${BACKEND_URL}${separator}${imageUrl}`
}
