package uz.ecommerce.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uz.ecommerce.entity.BrandEntity;

public interface BrandRepository extends JpaRepository<BrandEntity, Long> {
    boolean existsBySlug(String slug);
}
