package uz.ecommerce.dto.response;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AttributeValueResponse {
    Long id;
    private String attributeName;
    private String value;
}
