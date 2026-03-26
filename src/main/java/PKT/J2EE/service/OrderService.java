package PKT.J2EE.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import PKT.J2EE.dto.order.CheckoutRequest;
import PKT.J2EE.exception.BadRequestException;
import PKT.J2EE.exception.ResourceNotFoundException;
import PKT.J2EE.model.Order;
import PKT.J2EE.model.Product;
import PKT.J2EE.repository.OrderRepository;
import PKT.J2EE.repository.ProductRepository;

@Service
@RequiredArgsConstructor
public class OrderService {
	private final OrderRepository orderRepository;
	private final ProductRepository productRepository;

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

		return orderRepository.save(Order.builder()
				.customerName(request.getCustomerName())
				.phone(request.getPhone())
				.address(request.getAddress())
				.items(items)
				.totalPrice(total)
				.status("PENDING")
				.build());
	}

	public List<Order> getAll() {
		return orderRepository.findAll();
	}
}

