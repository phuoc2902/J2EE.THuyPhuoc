package PKT.J2EE.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import PKT.J2EE.dto.order.CheckoutRequest;
import PKT.J2EE.exception.BadRequestException;
import PKT.J2EE.exception.ResourceNotFoundException;
import PKT.J2EE.model.Order;
import PKT.J2EE.model.Product;
import PKT.J2EE.repository.OrderRepository;
import PKT.J2EE.repository.ProductRepository;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderService {
	private final OrderRepository orderRepository;
	private final ProductRepository productRepository;
	private final SimpMessagingTemplate messagingTemplate;

	public Order checkout(CheckoutRequest request) {
		if (request.getItems() == null || request.getItems().isEmpty()) {
			throw new BadRequestException("Order items must not be empty");
		}

		double total = 0.0d;
		List<Order.OrderItem> items = new ArrayList<>();
		for (CheckoutRequest.Item it : request.getItems()) {
			Product product = productRepository.findById(it.getProductId())
					.orElseThrow(() -> new ResourceNotFoundException("Product not found: " + it.getProductId()));

			int qty = it.getQuantity();
			if (qty <= 0) {
				throw new BadRequestException("Quantity must be positive");
			}

			total += product.getPrice() * qty;
			items.add(Order.OrderItem.builder()
					.productId(it.getProductId())
					.quantity(qty)
					.build());
		}

		Order savedOrder = orderRepository.save(Order.builder()
				.customerName(request.getCustomerName())
				.phone(request.getPhone())
				.address(request.getAddress())
				.items(items)
				.totalPrice(total)
				.status("PENDING")
				.build());

		// Gửi thông báo WebSocket
		try {
			log.info("Sending WebSocket notification for new order: {}", savedOrder.getId());
			messagingTemplate.convertAndSend("/topic/new-order", savedOrder);
		} catch (Exception e) {
			log.error("Failed to send WebSocket notification", e);
		}

		return savedOrder;
	}

	public List<Order> getAll() {
		return orderRepository.findAll();
	}
}

