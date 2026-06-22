package uz.ecommerce.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uz.ecommerce.entity.CategoriesEntity;

import java.util.List;
import java.util.Optional;

public interface CategoryRepository extends JpaRepository<CategoriesEntity, Long> {
    List<CategoriesEntity> findByParentIsNull();
    Optional<CategoriesEntity> findBySlug(String slug);
    boolean existsBySlug(String slug);
}
