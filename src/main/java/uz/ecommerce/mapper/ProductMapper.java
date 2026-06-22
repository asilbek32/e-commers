package uz.ecommerce.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import uz.ecommerce.dto.response.AttributeValueResponse;
import uz.ecommerce.dto.response.ProductResponse;
import uz.ecommerce.entity.AttributeValueEntity;
import uz.ecommerce.entity.ProductEntity;
import uz.ecommerce.entity.ProductImagesEntity;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProductMapper {
    @Mapping(target = "stockQty", source = "stockQyt")
    @Mapping(target = "categoryId", source = "category.id")
    @Mapping(target = "categoryName", source = "category.name")
    @Mapping(target = "brandId", source = "brand.id")
    @Mapping(target = "brandName", source = "brand.name")
    @Mapping(target = "imageUrls", expression = "java(toImageUrls(product.getImages()))")
    @Mapping(target = "primaryImage", expression = "java(toPrimaryImage(product.getImages()))")
    ProductResponse toResponse(ProductEntity product);

    // List mapping
    List<ProductResponse> toResponse(List<ProductEntity> products);

    // AttributeValue -> AttributeValueResponse
    @Mapping(target = "attributeName", source = "attribute.name")
    AttributeValueResponse toAttributeValue(AttributeValueEntity product);

    // Rasmlar listini URL listga o'girish
    default List<String> toImageUrls(List<ProductImagesEntity> images) {
        if (images == null) return null;
        return images.stream()
                .map(ProductImagesEntity::getImageUrl)
                .toList();
    }

    // Asosiy rasm olish
    default String toPrimaryImage(List<ProductImagesEntity> images) {
        if (images == null) return null;
        return images.stream()
                .filter(ProductImagesEntity::getIsPrimary)
                .map(ProductImagesEntity::getImageUrl)
                .findFirst()
                .orElse(null);
    }

}
