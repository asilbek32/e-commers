package uz.ecommerce.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "addresses")
public class AddressesEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

   @ManyToOne(fetch = FetchType.LAZY)
   @JoinColumn(name = "user_id", nullable = false)
   private UsersEntity user;
   @Column(name="full_name")
   private String fullName;
   private String phone;

   private String city;
   private String district;
   private String street;
   @Column(name = "zip_code")
   private String zipcode;
   @Column(name = "is_default")
   private Boolean isDefault;
   @Column(name = "created_at")
   private LocalDateTime createdAt;


   @PrePersist
   public void prePersist() {
      createdAt = LocalDateTime.now();
   }


}
