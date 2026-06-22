package uz.ecommerce.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import uz.ecommerce.dto.request.ProductRequest;
import uz.ecommerce.dto.response.ProductResponse;
import uz.ecommerce.entity.BrandEntity;
import uz.ecommerce.entity.CategoriesEntity;
import uz.ecommerce.entity.ProductEntity;
import uz.ecommerce.entity.ProductImagesEntity;
import uz.ecommerce.exception.ResourceNotFoundException;
import uz.ecommerce.mapper.ProductMapper;
import uz.ecommerce.mapper.ProductSpec;
import uz.ecommerce.repository.BrandRepository;
import uz.ecommerce.repository.CategoryRepository;
import uz.ecommerce.repository.ProductRepository;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final BrandRepository brandRepository;
    private final ProductMapper productMapper;

    // =============================================
    // Barcha mahsulotlar — filter, qidiruv, pagination
    // =============================================

    public Page<ProductResponse> getAll(String search,
                                        String categorySlug,
                                        String brandSlug,
                                        BigDecimal minPrice,
                                        BigDecimal maxPrice,
                                        Boolean featured,
                                        String sort,
                                        int page,
                                        int size) {
        // Specification — shartlarni birlashtirish
        Specification<ProductEntity> spec = Specification
                .where(ProductSpec.isActive())
                .and(ProductSpec.hasSearch(search))
                .and(ProductSpec.hasCategorySlug(categorySlug))
                .and(ProductSpec.hasBrandSlug(brandSlug))
                .and(ProductSpec.hasMinPrice(minPrice))
                .and(ProductSpec.hasMaxPrice(maxPrice));

        if (Boolean.TRUE.equals(featured)) {
            spec = spec.and(ProductSpec.isFeatured());
        }

        // Sort
        Sort sorting = switch (sort != null ? sort : "") {
            case "price_asc" -> Sort.by("price").ascending();
            case "price_desc" -> Sort.by("price").descending();
            case "newest" -> Sort.by("createdAt").descending();
            case "rating" -> Sort.by("ratingAvg").descending();
            default -> Sort.by("createdAt").descending();
        };
        Pageable pageable = PageRequest.of(page, size, sorting);

        return productRepository.findAll(spec, pageable)
                .map(productMapper::toResponse);

    }

    // =============================================
    // Bitta mahsulot — slug bo'yicha
    // =============================================

    public ProductResponse getBySlug(String slug) {
        ProductEntity product = productRepository.findBySlug(slug)
                .orElseThrow(() -> new ResourceNotFoundException("Mahsulot topilmadi: " + slug));
        return productMapper.toResponse(product);
    }

    // =============================================
    // Yaratish (ADMIN)
    // =============================================
    @Transactional
    public ProductResponse create(ProductRequest productRequest) {
        String slug = generateSlug(productRequest.getName());

        if (productRepository.existsBySlug(slug)) {
            throw new RuntimeException("Bu mahsulot allaqachon mavjud");
        }

        ProductEntity entity = new ProductEntity();
        fillProduct(entity, productRequest, slug);
        productRepository.save(entity); // ✅ save dan keyin rasmlar ham saqlanadi (cascade)
        return productMapper.toResponse(entity);
    }

    // =============================================
    // Tahrirlash (ADMIN)
    // =============================================
    public ProductResponse update(Long id, ProductRequest request) {
        ProductEntity product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Mahsulot topilmadi"));

        fillProduct(product, request, generateSlug(request.getName()));
        productRepository.save(product);

        return productMapper.toResponse(product);
    }

    public void delete(Long id) {
        ProductEntity product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Mahsulot topilmadi"));
        productRepository.delete(product);
    }

    // =============================================
    // Yordamchi metodlar
    // =============================================
    private void fillProduct(ProductEntity product, ProductRequest productRequest, String slug) {
        product.setName(productRequest.getName());
        product.setSlug(slug);
        product.setDescription(productRequest.getDescription());
        product.setShortDesc(productRequest.getShortDesc());
        product.setPrice(productRequest.getPrice());
        product.setDiscountPrice(productRequest.getDiscountPrice());
        product.setStockQyt(productRequest.getStockQty());
        product.setSku(productRequest.getSku());
        product.setIsFeatured(productRequest.getIsFeatured());

        // Kategoriya
        CategoriesEntity category = categoryRepository.findById(productRequest.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Kategoriya topilmadi"));
        product.setCategory(category);

        // Brend (majburiy emas)
        if (productRequest.getBrandId() != null) {
            BrandEntity brand = brandRepository.findById(productRequest.getBrandId())
                    .orElseThrow(() -> new ResourceNotFoundException("Brend topilmadi"));
            product.setBrand(brand);
        }

        // Rasmlar
        if (productRequest.getImageUrls() != null && !productRequest.getImageUrls().isEmpty()) {
            List<String> urls = productRequest.getImageUrls();

            product.getImages().clear(); // orphanRemoval ishga tushadi

            for (int i = 0; i < urls.size(); i++) {
                ProductImagesEntity img = new ProductImagesEntity();
                img.setImageUrl(urls.get(i));
                img.setProduct(product);          // ✅ product reference
                img.setIsPrimary(i == 0);
                product.getImages().add(img);     // ✅ setImages emas, add
            }
        }
    }

    // Slug yaratish
    private String generateSlug(String name) {
        return name.toLowerCase()
                .trim()
                .replaceAll("\\s+", "-")
                .replaceAll("[^a-z0-9-]", "")
                .replaceAll("-+", "-");
    }
}
