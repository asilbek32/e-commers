package uz.ecommerce.service;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import uz.ecommerce.dto.request.OrderRequest;
import uz.ecommerce.dto.response.OrderItemResponse;
import uz.ecommerce.dto.response.OrderResponse;
import uz.ecommerce.entity.*;
import uz.ecommerce.enums.OrderStatus;
import uz.ecommerce.enums.PaymentStatus;
import uz.ecommerce.exception.ResourceNotFoundException;
import uz.ecommerce.repository.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;
    private final AddressRepository addressRepository;
    private final UserRepository userRepository;

    // =============================================
    // Buyurtma berish
    // =============================================

    @Transactional
    public OrderResponse createOrder(OrderRequest request) {
        UsersEntity user = getCurrentUser();

        //1. Savatchani olish
        CartEntity cart = cartRepository.findByUser(user)
                .orElseThrow(() -> new ResourceNotFoundException("Savatcha bo'sh"));

        if (cart.getItems() == null || cart.getItems().isEmpty()) {
            throw new ResourceNotFoundException("Savatcha bo'sh");
        }

        // 2. Manzil olish
        AddressesEntity addresses = addressRepository.findById(request.getAddressId())
                .orElseThrow(() -> new ResourceNotFoundException("Manzil topilmadi"));

        // 3. Narxlarni hisoblash
        BigDecimal totalPrice = cart.getItems().stream()
                .map(item -> {
                    BigDecimal activePrice = item.getProduct().getDiscountPrice() != null
                            ? item.getProduct().getDiscountPrice()
                            : item.getProduct().getPrice();
                    return activePrice.multiply(BigDecimal.valueOf(item.getQuantity()));
                })
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal deliveryFee = BigDecimal.valueOf(15000);
        BigDecimal finalPrice = totalPrice.add(deliveryFee);

        // 4. Order yaratish
        Order order = new Order();
        order.setUser(user);
        order.setAddress(addresses);
        order.setOrderNumber(generatorOrderNumber());
        order.setStatus(OrderStatus.PENDING);
        order.setPaymentMethod(request.getPaymentMethod());
        order.setPaymentStatus(PaymentStatus.UNPAID);
        order.setTotalPrice(totalPrice);
        order.setDeliveryFee(deliveryFee);
        order.setFinalPrice(finalPrice);
        order.setNotes(request.getNotes());
        orderRepository.save(order);

        // 5. Cart itemlarni Order itemlarga ko'chirish
        List<OrderItem> orderItems = cart.getItems().stream()
                .map(cartItem -> {
                    ProductEntity p = cartItem.getProduct();

                    // Stok kamaytirish
                    if (p.getStockQyt() < cartItem.getQuantity()) {
                        throw new ResourceNotFoundException(
                                p.getName() + " mahsulotidan yetarli stock yo'q"
                        );
                    }
                    p.setStockQyt(p.getStockQyt() - cartItem.getQuantity());

                    BigDecimal activePrice = p.getDiscountPrice() != null
                            ? p.getDiscountPrice()
                            : p.getPrice();

                    // Asosiy rasm
                    String image = p.getImages() != null
                            ? p.getImages().stream()
                            .filter(ProductImagesEntity::getIsPrimary)
                            .map(ProductImagesEntity::getImageUrl)
                            .findFirst().orElse(null)
                            : null;

                    OrderItem orderItem = new OrderItem();
                    orderItem.setOrder(order);
                    orderItem.setProduct(p);
                    orderItem.setProductName(p.getName());
                    orderItem.setProductImage(image);
                    orderItem.setUnitPrice(activePrice);
                    orderItem.setQuantity(cartItem.getQuantity());
                    orderItem.setTotalPrice(
                            activePrice.multiply(BigDecimal.valueOf(cartItem.getQuantity())));
                    return orderItem;

                }).collect(Collectors.toCollection(ArrayList::new));

        order.setItems(orderItems);
        orderRepository.save(order);

        // 6. Savatchani tozalash
        List<Long> itemIds = cart.getItems().stream()
                .map(CartItem::getId)
                .toList();
        cartItemRepository.deleteAllByIdInBatch(itemIds);

        return toResponse(order);
    }

    // =============================================
    // Mening buyurtmalarim
    // =============================================
    public List<OrderResponse> getMyOrders() {
        UsersEntity user = getCurrentUser();
        return orderRepository.findByUserOrderByCreatedAtDesc(user)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    // =============================================
    // Bitta buyurtma
    // =============================================
    public OrderResponse getByOrderNumber(String orderNumber) {
        UsersEntity user = getCurrentUser();
        Order order = orderRepository.findByOrderNumber(orderNumber)
                .orElseThrow(() -> new ResourceNotFoundException("Order number not found"));

        // Faqat o'z buyurtmasini ko'ra olsin
        if (!order.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("Ruxsat yo'q");
        }
        return toResponse(order);
    }

    // =============================================
    // Status o'zgartirish (ADMIN)
    // =============================================
    public OrderResponse updateStatus(Long id, OrderStatus status) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Buyurtma topilmadi"));
        order.setStatus(status);
        orderRepository.save(order);
        return toResponse(order);
    }

    // =============================================
    // Barcha buyurtmalar (ADMIN)
    // =============================================
    public List<OrderResponse> getAll() {
        return orderRepository.findAllByOrderByCreatedAtDesc()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    // =============================================
    // Yordamchi metodlar
    // =============================================

    private UsersEntity getCurrentUser() {
        String email = SecurityContextHolder.getContext()
                .getAuthentication().getName();
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

    }

    // Order number yaratish: ORD-20240513-0001
    private String generatorOrderNumber() {
        String date = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyyMMdd"));

        int random = new Random().nextInt(9000) + 1000;
        return "ORD-" + date + "-" + random;
    }

    // Order = OrderResponse
    private OrderResponse toResponse(Order order) {
        List<OrderItemResponse> items = order.getItems() != null
                ? order.getItems().stream().map(this::toItemResponse).toList()
                : List.of();

        String deliveryAddress = order.getAddress() != null
                ? order.getAddress().getCity() + ", " +
                order.getAddress().getStreet()
                : null;


        return OrderResponse.builder()
                .id(order.getId())
                .orderNumber(order.getOrderNumber())
                .status(order.getStatus())
                .paymentMethod(order.getPaymentMethod())
                .paymentStatus(order.getPaymentStatus())
                .totalPrice(order.getTotalPrice())
                .deliveryFee(order.getDeliveryFee())
                .finalPrice(order.getFinalPrice())
                .deliveryAddress(deliveryAddress)
                .items(items)
                .notes(order.getNotes())
                .createdAt(order.getCreatedAt())
                .build();
    }

    // OrderItem -> OrderItemResponse
    private OrderItemResponse toItemResponse(OrderItem item) {
        return OrderItemResponse.builder()
                .id(item.getId())
                .productId(item.getProduct().getId())
                .productName(item.getProductName())
                .productImage(item.getProductImage())
                .unitPrice(item.getUnitPrice())
                .quantity(item.getQuantity())
                .totalPrice(item.getTotalPrice())
                .build();

    }
}
