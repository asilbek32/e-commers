package uz.ecommerce.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uz.ecommerce.entity.Review;

public interface ReviewRepository extends JpaRepository<Review, Long> {
}
