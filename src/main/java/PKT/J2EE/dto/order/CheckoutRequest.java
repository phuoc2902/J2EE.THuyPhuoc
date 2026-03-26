package PKT.J2EE.dto.order;

import java.util.List;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.validation.constraints.Positive;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CheckoutRequest {
	@NotBlank
	private String customerName;

	@NotBlank
	private String phone;

	@NotBlank
	private String address;

	@NotNull
	@Valid
	private List<Item> items;

	@Data
	@NoArgsConstructor
	@AllArgsConstructor
	@Builder
	public static class Item {
		@NotBlank
		private String productId;

		@Positive
		private Integer quantity;
	}
}

