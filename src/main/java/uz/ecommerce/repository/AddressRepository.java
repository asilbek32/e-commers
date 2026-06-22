package uz.ecommerce.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uz.ecommerce.entity.AddressesEntity;
import uz.ecommerce.entity.UsersEntity;

import java.util.List;
import java.util.Optional;

public interface AddressRepository extends JpaRepository<AddressesEntity, Long> {
    List<AddressesEntity> findByUser(UsersEntity user);

    Optional<AddressesEntity> findByUserAndIsDefaultTrue(UsersEntity user);
}
