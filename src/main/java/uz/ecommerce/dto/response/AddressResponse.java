package uz.ecommerce.dto.response;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AddressResponse {

    private Long id;
    private String fullName;
    private String phone;
    private String city;
    private String district;
    private String street;
    private String zipCode;
    private Boolean isDefault;
}
