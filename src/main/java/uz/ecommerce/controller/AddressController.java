package uz.ecommerce.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import uz.ecommerce.dto.request.AddressRequest;
import uz.ecommerce.dto.response.AddressResponse;
import uz.ecommerce.service.AddressService;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class AddressController {

    private final AddressService addressService;

    // Barcha manzillar
    @GetMapping("/api/addresses")
    public ResponseEntity<List<AddressResponse>> getAll() {
        return ResponseEntity.ok(addressService.getAll());
    }

    // Manzil yaratish
    @PostMapping("/api/addresses")
    public ResponseEntity<AddressResponse> create(
            @Valid @RequestBody AddressRequest request) {
        return ResponseEntity.ok(addressService.create(request));
    }

    // Manzil o'chirish
    @DeleteMapping("/api/addresses/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        addressService.delete(id);
        return ResponseEntity.noContent().build();
    }
}