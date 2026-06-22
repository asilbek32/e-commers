package uz.ecommerce.dto.response;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductResponse {
    private Long id;
    private String name;
    private String slug;
    private String description;
    private String shortDesc;
    private BigDecimal price;
    private BigDecimal discountPrice;
    private Integer stockQty;
    private String sku;
    private Boolean isFeatured;
    private Boolean isActive;
    private Double ratingAvg;
    private Integer ratingCount;

    private Long categoryId;
    private String categoryName;
    private Long brandId;
    private String brandName;

    private List<String> imageUrls;
    private String primaryImage;

    private List<AttributeValueResponse>  attributeValues;

    private LocalDateTime createdAt;

}
