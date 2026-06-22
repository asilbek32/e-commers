package uz.ecommerce.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uz.ecommerce.entity.Order;
import uz.ecommerce.entity.UsersEntity;

import java.util.List;
import java.util.Optional;

public interface OrderRepository extends JpaRepository<Order, Long> {

    Optional<Order> findByOrderNumber(String orderNumber);

    List<Order> findByUserOrderByCreatedAtDesc(UsersEntity user);

    List<Order> findAllByOrderByCreatedAtDesc();
}
