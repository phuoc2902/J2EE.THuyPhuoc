import { useEffect, useState } from 'react'

import { getAllOrdersAdmin } from '../../api/ordersApi'
import { getErrorMessage } from '../../api/getErrorMessage'
import type { Order } from '../../types'

export function AdminOrdersPage() {
  const [orders, setOrders] = useState<Order[]>([])
  const [loading, setLoading] = useState(false)

  useEffect(() => {
    setLoading(true)
    getAllOrdersAdmin()
      .then((data) => setOrders(data))
      .catch((err) => alert(getErrorMessage(err, 'Không thể tải đơn hàng')))
      .finally(() => setLoading(false))
  }, [])

  return (
    <div className="flex flex-col gap-4">
      <div>
        <h1 className="text-2xl font-bold">Admin - Đơn hàng</h1>
        <div className="text-sm text-gray-600">Danh sách đơn hàng của khách</div>
      </div>

      <div className="rounded-xl border border-gray-200 bg-white p-4">
        {loading ? <div className="text-sm text-gray-600">Đang tải...</div> : null}

        <div className="overflow-auto">
          <table className="w-full text-left text-sm">
            <thead>
              <tr className="border-b border-gray-200">
                <th className="py-2 pr-3">Khách</th>
                <th className="py-2 pr-3">SĐT</th>
                <th className="py-2 pr-3">Địa chỉ</th>
                <th className="py-2 pr-3">Tổng</th>
                <th className="py-2 pr-3">Trạng thái</th>
              </tr>
            </thead>
            <tbody>
              {orders.map((o) => (
                <tr key={o.id} className="border-b border-gray-100 align-top">
                  <td className="py-3 pr-3 font-semibold">{o.customerName}</td>
                  <td className="py-3 pr-3">{o.phone}</td>
                  <td className="py-3 pr-3">
                    <div className="max-w-[220px] truncate">{o.address}</div>
                    <div className="mt-1 text-xs text-gray-600">
                      {o.items?.length ?? 0} sản phẩm
                    </div>
                  </td>
                  <td className="py-3 pr-3 font-semibold">{o.totalPrice?.toLocaleString()} đ</td>
                  <td className="py-3 pr-3">
                    <span className="rounded-lg bg-gray-100 px-2 py-1 text-xs font-semibold">
                      {o.status}
                    </span>
                  </td>
                </tr>
              ))}
              {orders.length === 0 && !loading ? (
                <tr>
                  <td colSpan={5} className="py-4 text-gray-600">
                    Chưa có đơn hàng.
                  </td>
                </tr>
              ) : null}
            </tbody>
          </table>
        </div>
      </div>
    </div>
  )
}

