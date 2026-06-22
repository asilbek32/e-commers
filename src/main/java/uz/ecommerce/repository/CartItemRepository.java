package uz.ecommerce.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uz.ecommerce.entity.CartEntity;
import uz.ecommerce.entity.CartItem;
import uz.ecommerce.entity.ProductEntity;

import java.util.Optional;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {
    Optional<CartItem> findByCartAndProduct(CartEntity cart, ProductEntity product);

}
