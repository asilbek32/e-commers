package uz.ecommerce.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoginRequest {
    @Email(message = "Email format noto'g'ri")
    @NotBlank(message = "Email bo'sh bo'lmasin")
    private String email;

    @NotBlank(message = "Parol bo'sh bo'lmasin")
    private String password;
}
