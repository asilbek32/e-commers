package uz.ecommerce.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uz.ecommerce.entity.Wishlist;

public interface WishlistRepository extends JpaRepository<Wishlist,Long> {
}
