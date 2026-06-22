package uz.ecommerce.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uz.ecommerce.entity.ProductImagesEntity;

public interface ProductImageRepository extends JpaRepository<ProductImagesEntity, Long> {
}
