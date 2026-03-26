package PKT.J2EE.model;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Document(collection = "orders")
public class Order {
	@Id
	private String id;

	private String customerName;

	private String phone;

	private String address;

	private List<OrderItem> items;

	private Double totalPrice;

	/**
	 * Expected values: PENDING, COMPLETED
	 */
	private String status;

	@Data
	@NoArgsConstructor
	@AllArgsConstructor
	@Builder
	public static class OrderItem {
		private String productId;
		private Integer quantity;
	}
}

