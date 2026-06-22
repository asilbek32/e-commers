package uz.ecommerce.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CartItemRequest {
    @NotNull(message = "Mahsulot tanlansin")
    private Long productId;

    @Min(value = 1, message = "Miqdor kamida 1 bo'lsin")
    private int quantity = 1;
}
