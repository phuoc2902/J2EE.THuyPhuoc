package PKT.J2EE.dto.chat;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class ChatOrderRequest {
    @NotBlank(message = "Customer name is required")
    private String customerName;

    @NotBlank(message = "Phone is required")
    private String phone;

    @NotBlank(message = "Address is required")
    private String address;

    @NotEmpty(message = "Order items must not be empty")
    private List<OrderItemDto> items;

    @Data
    @Builder
    public static class OrderItemDto {
        @NotBlank(message = "Product ID is required")
        private String productId;

        private Integer quantity;
    }
}
