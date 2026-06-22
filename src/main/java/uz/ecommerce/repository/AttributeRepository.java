package uz.ecommerce.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uz.ecommerce.entity.AttributeEntity;

public interface AttributeRepository extends JpaRepository<AttributeEntity,Long> {
}
