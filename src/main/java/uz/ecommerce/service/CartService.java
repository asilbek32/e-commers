package uz.ecommerce.service;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import uz.ecommerce.dto.request.CartItemRequest;
import uz.ecommerce.dto.response.CartItemResponse;
import uz.ecommerce.dto.response.CartResponse;
import uz.ecommerce.entity.*;
import uz.ecommerce.exception.ResourceNotFoundException;
import uz.ecommerce.repository.CartItemRepository;
import uz.ecommerce.repository.CartRepository;
import uz.ecommerce.repository.ProductRepository;
import uz.ecommerce.repository.UserRepository;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CartService {
    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    // =============================================
    // Savatchani ko'rish
    // =============================================
    public CartResponse getCart() {
        CartEntity cart = getOrCreateCart();
        return toResponse(cart);
    }

    // =============================================
    // Mahsulot qo'shish
    // =============================================
    public CartResponse addItem(CartItemRequest request) {
        CartEntity cart = getOrCreateCart();

        ProductEntity product = productRepository.findById(request.getProductId())
                .orElseThrow(() -> new ResourceNotFoundException("Mahsulot topilmadi"));

        if (product.getStockQyt() < request.getQuantity()) {
            throw new ResourceNotFoundException("Omborda yetarli mahsulot yo'q");
        }

        CartItem cartItem = cartItemRepository
                .findByCartAndProduct(cart, product)
                .orElse(null);

        if (cartItem != null) {
            cartItem.setQuantity(cartItem.getQuantity() + request.getQuantity());

        } else {
            cartItem = new CartItem();
            cartItem.setCart(cart);
            cartItem.setProduct(product);
            cartItem.setQuantity(request.getQuantity());
        }
        cartItemRepository.save(cartItem);
        return toResponse(cart);
    }

    // =============================================
    // Miqdorni yangilash
    // =============================================
    public CartResponse updateItem(Long productId, int quantity) {
        CartEntity cart = getOrCreateCart();

        ProductEntity product = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Mahsulot topilmadi"));

        CartItem cartItem = cartItemRepository
                .findByCartAndProduct(cart, product)
                .orElseThrow(() -> new ResourceNotFoundException("Savatchada mahsulot yo'q"));

        if (quantity <= 0) {
            cartItemRepository.delete(cartItem);
        } else {
            cartItem.setQuantity(quantity);
            cartItemRepository.save(cartItem);
        }

        return toResponse(cart);
    }

    // =============================================
    // Mahsulotni o'chirish
    // =============================================
    public CartResponse removeItem(Long productId) {
        CartEntity cart = getOrCreateCart();

        ProductEntity product = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Mahsulot topilmadi"));

        CartItem cartItem = cartItemRepository
                .findByCartAndProduct(cart, product)
                .orElseThrow(() -> new ResourceNotFoundException("Savatchada mahsulot yo'q"));

        cartItemRepository.delete(cartItem);
        return toResponse(cart);
    }


    // =============================================
    // Savatchani tozalash
    // =============================================
    public void clearCart() {
        CartEntity cart = getOrCreateCart();
        cartItemRepository.deleteAll(cart.getItems());
    }

    // =============================================
    // Yordamchi metodlar
    // =============================================

    // Joriy userni olish
    private UsersEntity getCurrentUser() {
        String email = SecurityContextHolder.getContext()
                .getAuthentication().getName();
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("Foydalanuvchi topilmadi"));
    }

    // Savatchani olish yoki yaratish
    private CartEntity getOrCreateCart() {
        UsersEntity user = getCurrentUser();
        return cartRepository.findByUser(user)
                .orElseGet(() -> {
                    CartEntity newCart = new CartEntity();
                    newCart.setUser(user);
                    return cartRepository.save(newCart);
                });
    }

    // Cart -> CartResponse
    private CartResponse toResponse(CartEntity cart) {
        // Savatchani qayta yuklaymiz (yangilangan holat)
        CartEntity freshCart = cartRepository.findByIdWithItems(cart.getId())
                .orElse(cart);

        List<CartItemResponse> items = freshCart.getItems() != null
                ? freshCart.getItems().stream().map(this::toItemResponse).toList()
                : List.of();

        BigDecimal totalPrice = items.stream()
                .map(CartItemResponse::getTotalPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return CartResponse.builder()
                .cartId(freshCart.getId())
                .items(items)
                .totalItems(items.size())
                .totalPrice(totalPrice)
                .build();
    }

    // CartItem -> CartItemResponse
    private CartItemResponse toItemResponse(CartItem item) {
        ProductEntity p = item.getProduct();

        // Chegirma narxi bo'lsa shu, bo'lmasa oddiy narx
        BigDecimal activePrice = p.getDiscountPrice() != null
                ? p.getDiscountPrice()
                : p.getPrice();

        BigDecimal totalPrice = activePrice
                .multiply(BigDecimal.valueOf(item.getQuantity()));

        // Asosiy rasm
        String image = p.getImages() != null
                ? p.getImages().stream()
                .filter(ProductImagesEntity::getIsPrimary)
                .map(ProductImagesEntity::getImageUrl)
                .findFirst().orElse(null)
                : null;

        return CartItemResponse.builder()
                .id(item.getId())
                .productId(p.getId())
                .productName(p.getName())
                .productImage(image)
                .unitPrice(p.getPrice())
                .discountPrice(p.getDiscountPrice())
                .quantity(item.getQuantity())
                .totalPrice(totalPrice)
                .build();
    }
}
