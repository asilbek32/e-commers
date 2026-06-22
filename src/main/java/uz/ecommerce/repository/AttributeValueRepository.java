package uz.ecommerce.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uz.ecommerce.entity.AttributeValueEntity;

public interface AttributeValueRepository extends JpaRepository<AttributeValueEntity,Long> {
}
