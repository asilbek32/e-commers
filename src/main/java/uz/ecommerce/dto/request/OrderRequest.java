package uz.ecommerce.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import uz.ecommerce.enums.PaymentMethod;

@Getter
@Setter
public class OrderRequest {

    @NotNull(message = "Manzil tanlansin")
    private Long addressId;

    @NotNull(message = "To'lov usuli tanlansin")
    private PaymentMethod paymentMethod;

    private String notes;
}
