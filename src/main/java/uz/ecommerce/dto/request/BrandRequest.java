package uz.ecommerce.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BrandRequest {

    @NotBlank(message = "Brend nomi bo'sh bo'lmasin")
    private String name;

    private String logoUrl;
}
