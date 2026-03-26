import { useState, useRef, useEffect } from 'react'
import { sendChatMessage, createChatOrder } from '../api/chatApi'

interface Message {
  id: string
  type: 'user' | 'ai'
  text: string
  timestamp: Date
}

export function ChatBot() {
  const [isOpen, setIsOpen] = useState(false)
  const [messages, setMessages] = useState<Message[]>([])
  const [inputValue, setInputValue] = useState('')
  const [isLoading, setIsLoading] = useState(false)
  const [isSubmittingOrder, setIsSubmittingOrder] = useState(false)
  const [showOrderForm, setShowOrderForm] = useState(false)
  const [orderForm, setOrderForm] = useState({
    customerName: '',
    phone: '',
    address: '',
    productId: '',
    quantity: 1,
  })
  const messagesEndRef = useRef<HTMLDivElement>(null)

  const scrollToBottom = () => {
    messagesEndRef.current?.scrollIntoView({ behavior: 'smooth' })
  }

  useEffect(() => {
    scrollToBottom()
  }, [messages])

  const handleOrderFormChange = (e: React.ChangeEvent<HTMLInputElement>) => {
    const { name, value } = e.target
    setOrderForm((prev) => ({
      ...prev,
      [name]: name === 'quantity' ? parseInt(value) || 1 : value,
    }))
  }

  const handleSubmitOrderForm = async (e: React.FormEvent) => {
    e.preventDefault()
    setIsSubmittingOrder(true)
    try {
      const result = await createChatOrder({
        customerName: orderForm.customerName,
        phone: orderForm.phone,
        address: orderForm.address,
        items: [
          {
            productId: orderForm.productId,
            quantity: orderForm.quantity,
          },
        ],
      })

      const confirmMessage: Message = {
        id: Date.now().toString(),
        type: 'ai',
        text: result.response,
        timestamp: new Date(),
      }
      setMessages((prev) => [...prev, confirmMessage])
      setShowOrderForm(false)
      setOrderForm({
        customerName: '',
        phone: '',
        address: '',
        productId: '',
        quantity: 1,
      })
    } catch (error) {
      alert('Lỗi tạo đơn hàng: ' + (error as Error).message)
    } finally {
      setIsSubmittingOrder(false)
    }
  }

  const handleSend = async () => {
    if (!inputValue.trim()) return

    const userMessage: Message = {
      id: Date.now().toString(),
      type: 'user',
      text: inputValue,
      timestamp: new Date(),
    }

    setMessages((prev) => [...prev, userMessage])
    setInputValue('')
    setIsLoading(true)

    try {
      const response = await sendChatMessage(inputValue)

      const aiMessage: Message = {
        id: (Date.now() + 1).toString(),
        type: 'ai',
        text: response.response,
        timestamp: new Date(),
      }
      setMessages((prev) => [...prev, aiMessage])
    } catch (error) {
      const errorMessage: Message = {
        id: (Date.now() + 1).toString(),
        type: 'ai',
        text: 'Xin lỗi, tôi không thể trả lời lúc này. Vui lòng thử lại sau.',
        timestamp: new Date(),
      }
      setMessages((prev) => [...prev, errorMessage])
    } finally {
      setIsLoading(false)
    }
  }

  const handleKeyPress = (e: React.KeyboardEvent) => {
    if (e.key === 'Enter' && !e.shiftKey) {
      e.preventDefault()
      handleSend()
    }
  }

  return (
    <>
      {/* Floating Button */}
      {!isOpen && (
        <button
          onClick={() => setIsOpen(true)}
          className="fixed bottom-6 right-6 z-40 flex h-14 w-14 items-center justify-center rounded-full bg-purple-600 shadow-lg transition-all hover:bg-purple-700 hover:scale-110"
          title="Tư vấn sản phẩm với AI"
        >
          <svg
            className="h-6 w-6 text-white"
            fill="none"
            stroke="currentColor"
            viewBox="0 0 24 24"
          >
            <path
              strokeLinecap="round"
              strokeLinejoin="round"
              strokeWidth={2}
              d="M8 12h.01M12 12h.01M16 12h.01M21 12c0 4.418-4.03 8-9 8a9.863 9.863 0 01-4.255-.949L3 20l1.395-3.72C3.512 15.042 3 13.574 3 12c0-4.418 4.03-8 9-8s9 3.582 9 8z"
            />
          </svg>
        </button>
      )}

      {/* Chat Window */}
      {isOpen && (
        <div className="fixed bottom-6 right-6 z-50 flex h-[600px] w-[600px] flex-col rounded-lg bg-white shadow-2xl">
          {/* Header */}
          <div className="flex items-center justify-between bg-purple-600 px-5 py-4 text-white rounded-t-lg">
            <div className="flex items-center gap-2">
              <div className="h-3 w-3 rounded-full bg-green-400"></div>
              <span className="font-semibold text-lg">PKT AI Advisor</span>
            </div>
            <button
              onClick={() => setIsOpen(false)}
              className="hover:bg-purple-700 rounded p-1 transition"
            >
              <svg
                className="h-6 w-6"
                fill="none"
                stroke="currentColor"
                viewBox="0 0 24 24"
              >
                <path
                  strokeLinecap="round"
                  strokeLinejoin="round"
                  strokeWidth={2}
                  d="M6 18L18 6M6 6l12 12"
                />
              </svg>
            </button>
          </div>

          {/* Messages */}
          <div className="flex-1 overflow-y-auto bg-gray-50 p-5 space-y-4">
            {messages.length === 0 && (
              <div className="flex h-full items-center justify-center text-center">
                <div className="text-sm text-gray-500">
                  <p className="mb-3 text-2xl font-semibold text-gray-700">Xin chào! 👋</p>
                  <p className="text-base">Tôi là trợ lý AI của PKT Store.</p>
                  <p className="text-base">Hãy hỏi tôi về sản phẩm của chúng tôi!</p>
                </div>
              </div>
            )}

            {messages.map((msg) => (
              <div key={msg.id}>
                {/* Normal Message */}
                <div className={`flex ${msg.type === 'user' ? 'justify-end' : 'justify-start'}`}>
                  <div
                    className={`max-w-md rounded-lg px-4 py-3 text-base ${
                      msg.type === 'user'
                        ? 'bg-purple-600 text-white'
                        : 'bg-white text-gray-800 border border-gray-200'
                    }`}
                  >
                    <p className="whitespace-pre-wrap break-words">{msg.text}</p>
                  </div>
                </div>
              </div>
            ))}

            {isLoading && (
              <div className="flex justify-start">
                <div className="rounded-lg bg-white px-4 py-3 text-base border border-gray-200">
                  <div className="flex gap-1">
                    <div className="h-3 w-3 animate-bounce rounded-full bg-purple-600"></div>
                    <div
                      className="h-3 w-3 animate-bounce rounded-full bg-purple-600"
                      style={{ animationDelay: '0.1s' }}
                    ></div>
                    <div
                      className="h-3 w-3 animate-bounce rounded-full bg-purple-600"
                      style={{ animationDelay: '0.2s' }}
                    ></div>
                  </div>
                </div>
              </div>
            )}

            <div ref={messagesEndRef} />
          </div>

          {/* Input */}
          <div className="border-t border-gray-200 bg-white p-4 rounded-b-lg">
            <div className="flex gap-2">
              <input
                type="text"
                value={inputValue}
                onChange={(e) => setInputValue(e.target.value)}
                onKeyPress={handleKeyPress}
                placeholder="Nhập câu hỏi..."
                className="flex-1 rounded-lg border border-gray-300 px-4 py-3 text-base focus:outline-none focus:ring-2 focus:ring-purple-600"
                disabled={isLoading}
              />
              <button
                onClick={handleSend}
                disabled={isLoading || !inputValue.trim()}
                className="rounded-lg bg-purple-600 px-5 py-3 text-base font-semibold text-white hover:bg-purple-700 disabled:opacity-50 transition"
              >
                <svg
                  className="h-5 w-5"
                  fill="currentColor"
                  viewBox="0 0 24 24"
                >
                  <path d="M16.691 6.61L3.099 11.009c-1.083.36-1.083 1.622 0 1.982l13.592 4.399 5.418-12.39zm-.708 6.489h-8.98c-.553 0-1 .447-1 1s.447 1 1 1h8.98c.553 0 1-.447 1-1s-.447-1-1-1z" />
                </svg>
              </button>
            </div>
          </div>
        </div>
      )}

      {/* Order Form Modal */}
      {showOrderForm && (
        <div className="fixed inset-0 z-50 flex items-center justify-center bg-black bg-opacity-50">
          <div className="w-96 rounded-lg bg-white p-6 shadow-lg">
            <h2 className="mb-4 text-xl font-bold text-gray-800">Đặt hàng</h2>
            
            <form onSubmit={handleSubmitOrderForm} className="space-y-3">
              <input
                type="text"
                name="customerName"
                placeholder="Tên khách hàng"
                value={orderForm.customerName}
                onChange={handleOrderFormChange}
                className="w-full rounded border border-gray-300 px-3 py-2 text-sm focus:outline-none focus:ring-2 focus:ring-purple-600"
                required
              />
              <input
                type="tel"
                name="phone"
                placeholder="Số điện thoại"
                value={orderForm.phone}
                onChange={handleOrderFormChange}
                className="w-full rounded border border-gray-300 px-3 py-2 text-sm focus:outline-none focus:ring-2 focus:ring-purple-600"
                required
              />
              <input
                type="text"
                name="address"
                placeholder="Địa chỉ giao hàng"
                value={orderForm.address}
                onChange={handleOrderFormChange}
                className="w-full rounded border border-gray-300 px-3 py-2 text-sm focus:outline-none focus:ring-2 focus:ring-purple-600"
                required
              />
              <input
                type="text"
                name="productId"
                placeholder="Mã sản phẩm (Product ID)"
                value={orderForm.productId}
                onChange={handleOrderFormChange}
                className="w-full rounded border border-gray-300 px-3 py-2 text-sm focus:outline-none focus:ring-2 focus:ring-purple-600"
                required
              />
              <div className="flex gap-2">
                <label className="text-sm text-gray-700 flex items-center">Số lượng:</label>
                <input
                  type="number"
                  name="quantity"
                  min="1"
                  value={orderForm.quantity}
                  onChange={handleOrderFormChange}
                  className="w-20 rounded border border-gray-300 px-3 py-2 text-sm focus:outline-none focus:ring-2 focus:ring-purple-600"
                  required
                />
              </div>

              <div className="mt-6 flex gap-2">
                <button
                  type="button"
                  onClick={() => setShowOrderForm(false)}
                  className="flex-1 rounded-lg border border-gray-300 px-4 py-2 text-sm font-semibold text-gray-700 hover:bg-gray-50 transition"
                >
                  Hủy
                </button>
                <button
                  type="submit"
                  disabled={isSubmittingOrder}
                  className="flex-1 rounded-lg bg-green-600 px-4 py-2 text-sm font-semibold text-white hover:bg-green-700 disabled:opacity-50 transition"
                >
                  {isSubmittingOrder ? 'Đang xử lý...' : 'Xác nhận'}
                </button>
              </div>
            </form>
          </div>
        </div>
      )}

    </>
  )
}
