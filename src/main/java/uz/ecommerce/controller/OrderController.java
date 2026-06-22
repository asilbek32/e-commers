package uz.ecommerce.controller;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import uz.ecommerce.dto.request.OrderRequest;
import uz.ecommerce.dto.response.OrderResponse;
import uz.ecommerce.enums.OrderStatus;
import uz.ecommerce.service.OrderService;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    // Buyurtma berish
    @PostMapping("/api/orders")
    public ResponseEntity<OrderResponse> create(
            @Valid @RequestBody OrderRequest request) {
        return ResponseEntity.ok(orderService.createOrder(request));
    }

    // Mening buyurtmalarim
    @GetMapping("/api/orders/my")
    public ResponseEntity<List<OrderResponse>> getMyOrders() {
        return ResponseEntity.ok(orderService.getMyOrders());
    }

    // Bitta buyurtma
    @GetMapping("/api/orders/{orderNumber}")
    public ResponseEntity<OrderResponse> getByOrderNumber(
            @PathVariable String orderNumber) {
        return ResponseEntity.ok(orderService.getByOrderNumber(orderNumber));
    }

    // Status o'zgartirish — faqat ADMIN
    @PutMapping("/api/admin/orders/{id}/status")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<OrderResponse> updateStatus(
            @PathVariable Long id,
            @RequestParam OrderStatus status) {
        return ResponseEntity.ok(orderService.updateStatus(id, status));
    }

    // Barcha buyurtmalar — faqat ADMIN
    @GetMapping("/api/admin/orders")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<OrderResponse>> getAll() {
        return ResponseEntity.ok(orderService.getAll());
    }
}
