package com.omniserve.commondblib.event;

import com.omniserve.commondblib.entity.OrderRequest;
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
public class ShipmentRequestEvent {

        @NotBlank(message = "Shipment ID is required.")
        private String shipmentId;

        @NotBlank(message = "Order ID is required.")
        private String orderId;

        @NotNull(message = "Pickup longitude is required.")
        @DecimalMin(value = "-180.0", message = "Pickup longitude must be >= -180.")
        @DecimalMax(value = "180.0", message = "Pickup longitude must be <= 180.")
        private Double pickupLongitude;

        @NotNull(message = "Pickup latitude is required.")
        @DecimalMin(value = "-90.0", message = "Pickup latitude must be >= -90.")
        @DecimalMax(value = "90.0", message = "Pickup latitude must be <= 90.")
        private Double pickupLatitude;

        @NotNull(message = "Drop longitude is required.")
        @DecimalMin(value = "-180.0", message = "Drop longitude must be >= -180.")
        @DecimalMax(value = "180.0", message = "Drop longitude must be <= 180.")
        private Double dropLongitude;

        @NotNull(message = "Drop latitude is required.")
        @DecimalMin(value = "-90.0", message = "Drop latitude must be >= -90.")
        @DecimalMax(value = "90.0", message = "Drop latitude must be <= 90.")
        private Double dropLatitude;

        @NotNull(message = "Set Order State.")
        private OrderState orderState;

        @NotBlank(message = "User ID is required.")
        private String userId;

        @NotNull(message = "Timestamp is required.")
        private LocalDateTime timestamp;
}
