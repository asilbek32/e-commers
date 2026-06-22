package uz.ecommerce.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import uz.ecommerce.dto.request.BrandRequest;
import uz.ecommerce.dto.response.BrandResponse;
import uz.ecommerce.entity.BrandEntity;
import uz.ecommerce.exception.ResourceAlreadyExistsException;
import uz.ecommerce.exception.ResourceNotFoundException;
import uz.ecommerce.repository.BrandRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BrandService {

    private final BrandRepository brandRepository;

    // Barcha brendlar
    public List<BrandResponse> getAll() {
        return brandRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    // Yaratish (ADMIN)
    public BrandResponse create(BrandRequest request) {
        String slug = generateSlug(request.getName());

        if (brandRepository.existsBySlug(slug)) {
            throw new ResourceAlreadyExistsException("Bu brend allaqachon mavjud");
        }

        BrandEntity brand = new BrandEntity();
        brand.setName(request.getName());
        brand.setSlug(slug);
        brand.setLogoUrl(request.getLogoUrl());

        brandRepository.save(brand);
        return toResponse(brand);
    }

    // Tahrirlash (ADMIN)
    public BrandResponse update(Long id, BrandRequest request) {
        BrandEntity brand = brandRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Brend topilmadi"));

        brand.setName(request.getName());
        brand.setSlug(generateSlug(request.getName()));
        brand.setLogoUrl(request.getLogoUrl());

        brandRepository.save(brand);
        return toResponse(brand);
    }

    // O'chirish (ADMIN)
    public void delete(Long id) {
        BrandEntity brand = brandRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Brend topilmadi"));
        brandRepository.delete(brand);
    }

    // Slug yaratish
    private String generateSlug(String name) {
        return name.toLowerCase()
                .trim()
                .replaceAll("\\s+", "-")
                .replaceAll("[^a-z0-9-]", "")
                .replaceAll("-+", "-");
    }

    // Entity -> DTO
    private BrandResponse toResponse(BrandEntity brand) {
        return BrandResponse.builder()
                .id(brand.getId())
                .name(brand.getName())
                .slug(brand.getSlug())
                .logoUrl(brand.getLogoUrl())
                .build();
    }
}