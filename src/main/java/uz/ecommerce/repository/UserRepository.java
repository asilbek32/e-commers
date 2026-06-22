package uz.ecommerce.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uz.ecommerce.entity.UsersEntity;

import java.util.Optional;

public interface UserRepository extends JpaRepository<UsersEntity, Long> {
    Optional<UsersEntity> findByEmail(String email);

    boolean existsByEmail(String email);
}
