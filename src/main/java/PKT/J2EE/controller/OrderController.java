package PKT.J2EE.controller;

import java.util.List;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;
import PKT.J2EE.dto.order.CheckoutRequest;
import PKT.J2EE.model.Order;
import PKT.J2EE.service.OrderService;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class OrderController {
	private final OrderService orderService;

	@PostMapping("/orders/checkout")
	public ResponseEntity<Order> checkout(@Valid @RequestBody CheckoutRequest request) {
		return ResponseEntity.ok(orderService.checkout(request));
	}

	@GetMapping("/admin/orders")
	public ResponseEntity<List<Order>> getAllAdmin() {
		return ResponseEntity.ok(orderService.getAll());
	}
}

