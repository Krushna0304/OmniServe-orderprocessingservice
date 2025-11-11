package com.omniserve.commondblib.event;

import com.omniserve.commondblib.state.OrderState;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Builder
@NoArgsConstructor
@Data
@AllArgsConstructor
public class OrderRequestEvent {

    @NotBlank(message = "Order ID is required.")
    private String orderId;

    @NotBlank(message = "User ID is required.")
    private String userId;

    @NotBlank(message = "Item ID is required.")
    private String itemId;

    @NotNull(message = "Order quantity is required.")
    @Positive(message = "Order quantity must be greater than zero.")
    private Long orderQuantity;

    @NotNull(message = "Order state is required.")
    private OrderState orderState;

    @NotNull(message = "Timestamp is required.")
    private LocalDateTime timestamp;
}
