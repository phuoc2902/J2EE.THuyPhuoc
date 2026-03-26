package PKT.J2EE.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import PKT.J2EE.dto.chat.ChatRequest;
import PKT.J2EE.dto.chat.ChatResponse;
import PKT.J2EE.dto.chat.ChatOrderRequest;
import PKT.J2EE.dto.order.CheckoutRequest;
import PKT.J2EE.model.Order;
import PKT.J2EE.service.GeminiService;
import PKT.J2EE.service.OrderService;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/chat")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ChatController {
	private final GeminiService geminiService;
	private final OrderService orderService;

	@PostMapping("/message")
	@PreAuthorize("permitAll()")
	public ResponseEntity<ChatResponse> sendMessage(@Valid @RequestBody ChatRequest request) {
		try {
			// Use provided sessionId or generate a default one
			String sessionId = request.getSessionId() != null && !request.getSessionId().isEmpty()
					? request.getSessionId()
					: "default-session";
			
			String response = geminiService.chat(request.getMessage(), sessionId);
			return ResponseEntity.ok(ChatResponse.builder()
					.response(response)
					.success(true)
					.build());
		} catch (Exception e) {
			return ResponseEntity.ok(ChatResponse.builder()
					.response("Lỗi: " + e.getMessage())
					.success(false)
					.build());
		}
	}

	@PostMapping("/create-order")
	@PreAuthorize("permitAll()")
	public ResponseEntity<ChatResponse> createOrderFromChat(@Valid @RequestBody ChatOrderRequest request) {
		try {
			// Chuyển ChatOrderRequest sang CheckoutRequest format
			List<CheckoutRequest.Item> items = new ArrayList<>();
			for (ChatOrderRequest.OrderItemDto dto : request.getItems()) {
				items.add(CheckoutRequest.Item.builder()
						.productId(dto.getProductId())
						.quantity(dto.getQuantity() != null ? dto.getQuantity() : 1)
						.build());
			}

			CheckoutRequest checkoutRequest = CheckoutRequest.builder()
					.customerName(request.getCustomerName())
					.phone(request.getPhone())
					.address(request.getAddress())
					.items(items)
					.build();

			Order order = orderService.checkout(checkoutRequest);

			return ResponseEntity.ok(ChatResponse.builder()
					.response("✅ Đơn hàng đã được tạo thành công! Mã đơn: " + order.getId())
					.success(true)
					.build());
		} catch (Exception e) {
			return ResponseEntity.ok(ChatResponse.builder()
					.response("❌ Lỗi tạo đơn hàng: " + e.getMessage())
					.success(false)
					.build());
		}
	}
}
