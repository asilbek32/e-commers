package uz.ecommerce.service;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import uz.ecommerce.dto.request.AddressRequest;
import uz.ecommerce.dto.response.AddressResponse;
import uz.ecommerce.entity.AddressesEntity;
import uz.ecommerce.entity.UsersEntity;
import uz.ecommerce.exception.ResourceNotFoundException;
import uz.ecommerce.repository.AddressRepository;
import uz.ecommerce.repository.UserRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AddressService {

    private final AddressRepository addressRepository;
    private final UserRepository userRepository;

    // Barcha manzillar
    public List<AddressResponse> getAll() {
        UsersEntity user = getCurrentUser();
        return addressRepository.findByUser(user)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    // Manzil yaratish
    public AddressResponse create(AddressRequest request) {
        UsersEntity user = getCurrentUser();

        // isDefault = true bo'lsa, oldingi default ni o'chirish
        if (Boolean.TRUE.equals(request.getIsDefault())) {
            addressRepository.findByUserAndIsDefaultTrue(user)
                    .ifPresent(a -> {
                        a.setIsDefault(false);
                        addressRepository.save(a);
                    });
        }

        AddressesEntity address = new AddressesEntity();
        address.setUser(user);
        address.setFullName(request.getFullName());
        address.setPhone(request.getPhone());
        address.setCity(request.getCity());
        address.setDistrict(request.getDistrict());
        address.setStreet(request.getStreet());
        address.setZipcode(request.getZipCode());
        address.setIsDefault(Boolean.TRUE.equals(request.getIsDefault()));

        addressRepository.save(address);
        return toResponse(address);
    }

    // Manzil o'chirish
    public void delete(Long id) {
        AddressesEntity address = addressRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Manzil topilmadi"));
        addressRepository.delete(address);
    }

    // Joriy userni olish
    private UsersEntity getCurrentUser() {
        String email = SecurityContextHolder.getContext()
                .getAuthentication().getName();
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("Foydalanuvchi topilmadi"));
    }

    // Entity -> DTO
    private AddressResponse toResponse(AddressesEntity address) {
        return AddressResponse.builder()
                .id(address.getId())
                .fullName(address.getFullName())
                .phone(address.getPhone())
                .city(address.getCity())
                .district(address.getDistrict())
                .street(address.getStreet())
                .zipCode(address.getZipcode())
                .isDefault(address.getIsDefault())
                .build();
    }
}
