package uz.ecommerce.service;


import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import uz.ecommerce.dto.request.CategoryRequest;
import uz.ecommerce.dto.response.CategoryResponse;
import uz.ecommerce.entity.CategoriesEntity;
import uz.ecommerce.exception.ResourceAlreadyExistsException;
import uz.ecommerce.exception.ResourceNotFoundException;
import uz.ecommerce.repository.CategoryRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryRepository categoryRepository;

    // Barcha kategoriyalar (daraxt shaklida)
    public List<CategoryResponse> getAll() {
        // Faqat parent kategoriyalarni olamiz (parentId = null)
        List<CategoriesEntity> parents = categoryRepository.findByParentIsNull();
        return parents.stream()
                .map(this::toResponse)
                .toList();
    }

    // Slug bo'yicha bitta kategoriya
    public CategoryResponse getBySlug(String slug) {
        CategoriesEntity category = categoryRepository.findBySlug(slug)
                .orElseThrow(() -> new ResourceNotFoundException("Kategoriya topilmadi: " + slug));
        return toResponse(category);
    }

    // Yaratish (ADMIN)
    public CategoryResponse create(CategoryRequest request) {
        String slug = generateSlug(request.getName());

        if (categoryRepository.existsBySlug(slug)) {
            throw new ResourceAlreadyExistsException("Bu kategoriya allaqachon mavjud");
        }

        CategoriesEntity category = new CategoriesEntity();
        category.setName(request.getName());
        category.setSlug(slug);
        category.setDescription(request.getDescription());
        category.setImageUrl(request.getImageUrl());

        // Parent kategoriya
        if (request.getParentId() != null) {
            CategoriesEntity parent = categoryRepository.findById(request.getParentId())
                    .orElseThrow(() -> new ResourceNotFoundException("Parent kategoriya topilmadi"));
            category.setParent(parent);
        }

        categoryRepository.save(category);
        return toResponse(category);
    }

    // Tahrirlash (ADMIN)
    public CategoryResponse update(Long id, CategoryRequest request) {
        CategoriesEntity category = categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Kategoriya topilmadi"));

        category.setName(request.getName());
        category.setSlug(generateSlug(request.getName()));
        category.setDescription(request.getDescription());
        category.setImageUrl(request.getImageUrl());

        if (request.getParentId() != null) {
            CategoriesEntity parent = categoryRepository.findById(request.getParentId())
                    .orElseThrow(() -> new ResourceNotFoundException("Parent kategoriya topilmadi"));
            category.setParent(parent);
        } else {
            category.setParent(null);
        }

        categoryRepository.save(category);
        return toResponse(category);
    }

    // O'chirish (ADMIN)
    public void delete(Long id) {
        CategoriesEntity category = categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Kategoriya topilmadi"));
        categoryRepository.delete(category);
    }

    // Slug yaratish — "Kiyim va aksessuarlar" → "kiyim-va-aksessuarlar"
    private String generateSlug(String name) {
        return name.toLowerCase()
                .trim()
                .replaceAll("\\s+", "-")
                .replaceAll("[^a-z0-9-]", "")
                .replaceAll("-+", "-");
    }

    // Entity -> DTO
    private CategoryResponse toResponse(CategoriesEntity category) {
        return CategoryResponse.builder()
                .id(category.getId())
                .name(category.getName())
                .slug(category.getSlug())
                .description(category.getDescription())
                .imageUrl(category.getImageUrl())
                .parentId(category.getParent() != null ? category.getParent().getId() : null)
                .children(category.getChildren() != null
                        ? category.getChildren().stream().map(this::toResponse).toList()
                        : List.of())
                .build();
    }
}