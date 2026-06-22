package uz.ecommerce.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CategoryRequest {

    @NotBlank(message = "Kategoriya nomi bo'sh bo'lmasin")
    private String name;

    private String description;
    private String imageUrl;
    private Long parentId; // sub-category uchun, majburiy emas
}
