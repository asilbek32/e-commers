package uz.ecommerce.dto.response;

import lombok.*;
import uz.ecommerce.enums.OrderStatus;
import uz.ecommerce.enums.PaymentMethod;
import uz.ecommerce.enums.PaymentStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderResponse {
    private Long id;
    private String orderNumber;
    private OrderStatus status;
    private PaymentMethod paymentMethod;
    private PaymentStatus paymentStatus;

    // Narxlar
    private BigDecimal totalPrice;
    private BigDecimal deliveryFee;
    private BigDecimal finalPrice;

    // Manzil
    private String deliveryAddress;

    // Mahsulotlar
    private List<OrderItemResponse> items;

    private String notes;
    private LocalDateTime createdAt;
}
