import { useEffect, useRef } from 'react'
import { Client } from '@stomp/stompjs'
import SockJS from 'sockjs-client'
import { API_BASE_URL } from '../api/axiosInstance'
import { useAuth } from '../store/AuthContext'

const TING_SOUND_URL = 'https://assets.mixkit.co/active_storage/sfx/2358/2358-preview.mp3'

export function NotificationListener() {
  const { role } = useAuth()
  const audioRef = useRef<HTMLAudioElement | null>(null)

  useEffect(() => {
    // Only listen for notifications if the user is an ADMIN
    if (role !== 'ADMIN') return

    try {
      // Initialize audio
      audioRef.current = new Audio(TING_SOUND_URL)

      // Get WS URL from API_BASE_URL (replace /api with /ws)
      const baseUrl = API_BASE_URL || 'http://localhost:8080/api'
      const wsUrl = baseUrl.replace(/\/api$/, '/ws')
      
      console.log('Connecting to WebSocket for Admin at:', wsUrl)

      const client = new Client({
        webSocketFactory: () => new SockJS(wsUrl),
        debug: (str) => console.log('STOMP: ' + str),
        onConnect: () => {
          console.log('Admin connected to WebSocket successfully')
          client.subscribe('/topic/new-order', (message) => {
            console.log('New order received by Admin:', message.body)
            
            // Play sound
            if (audioRef.current) {
              audioRef.current.play().catch(err => console.error('Error playing sound:', err))
            }

            // Show browser notification if permission granted
            if (window.Notification) {
              if (Notification.permission === 'granted') {
                new Notification('Phuoc-Store: Đơn hàng mới!', {
                  body: 'Bạn vừa nhận được một đơn hàng mới. Kiểm tra ngay!',
                  icon: '/favicon.svg'
                })
              } else if (Notification.permission !== 'denied') {
                Notification.requestPermission()
              }
            }
            
            // Custom toast or alert
            alert('🔔 ADMIN: CÓ ĐƠN HÀNG MỚI! (Ting ting)')
          })
        },
        onStompError: (frame) => {
          console.error('Broker reported error: ' + frame.headers['message'])
          console.error('Additional details: ' + frame.body)
        },
        onWebSocketError: (event) => {
          console.error('WebSocket error:', event)
        }
      })

      client.activate()

      return () => {
        if (client.active) {
          client.deactivate()
        }
      }
    } catch (err) {
      console.error('Failed to initialize NotificationListener:', err)
    }
  }, [role])

  return null
}
