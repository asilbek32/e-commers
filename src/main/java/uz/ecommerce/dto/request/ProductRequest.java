package uz.ecommerce.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
public class ProductRequest {
    @NotBlank(message = "Mahsulot nomi bo'sh bo'lmasin")
    private String name;

    private String description;
    private String shortDesc;

    @NotNull(message = "Narx bo'sh bo'lmasin")
    @Min(value = 0, message = "Narx manfiy bo'lmasin")
    private BigDecimal price;

    private BigDecimal discountPrice;

    @NotNull(message = "Kategoriya tanlansin")
    private Long categoryId;

    private Long brandId;

    @Min(value = 0, message = "Miqdor manfiy bo'lmasin")
    private Integer stockQty;

    private String sku;
    private Boolean isFeatured = false;

    private List<String> imageUrls;
    private List<Long> attributeValueIds;
}
