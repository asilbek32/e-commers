package uz.ecommerce.dto.request;


import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AddressRequest {

    @NotBlank(message = "Ism bo'sh bo'lmasin")
    private String fullName;

    @NotBlank(message = "Telefon bo'sh bo'lmasin")
    private String phone;

    @NotBlank(message = "Shahar bo'sh bo'lmasin")
    private String city;

    private String district;

    @NotBlank(message = "Ko'cha bo'sh bo'lmasin")
    private String street;

    private String zipCode;
    private Boolean isDefault = false;
}
