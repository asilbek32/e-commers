package uz.ecommerce.controller;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import uz.ecommerce.dto.request.CartItemRequest;
import uz.ecommerce.dto.response.CartResponse;
import uz.ecommerce.service.CartService;

@RestController
@RequiredArgsConstructor
public class CartController {

    private final CartService cartService;

    // Savatchani ko'rish
    @GetMapping("/api/cart")
    public ResponseEntity<CartResponse> getCart() {
        return ResponseEntity.ok(cartService.getCart());
    }

    // Mahsulot qo'shish
    @PostMapping("/api/cart/add")
    public ResponseEntity<CartResponse> addItem(
            @Valid @RequestBody CartItemRequest request) {
        return ResponseEntity.ok(cartService.addItem(request));
    }

    // Miqdorni yangilash
    @PutMapping("/api/cart/update/{productId}")
    public ResponseEntity<CartResponse> updateItem(
            @PathVariable Long productId,
            @RequestParam int quantity) {
        return ResponseEntity.ok(cartService.updateItem(productId, quantity));
    }

    // Mahsulotni o'chirish
    @DeleteMapping("/api/cart/remove/{productId}")
    public ResponseEntity<CartResponse> removeItem(
            @PathVariable Long productId) {
        return ResponseEntity.ok(cartService.removeItem(productId));
    }

    // Savatchani tozalash
    @DeleteMapping("/api/cart/clear")
    public ResponseEntity<Void> clearCart() {
        cartService.clearCart();
        return ResponseEntity.noContent().build();
    }
}
