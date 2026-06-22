package uz.ecommerce.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RegisterRequest {
    @NotBlank(message = "Ism bo'sh bo'lmasin")
    private String fullName;
    @Email(message = "Email format noto'g'ri")
    @NotBlank(message = "Email bo'sh bo'lmasin")
    private String email;
    @NotBlank(message = "Parol bo'sh bo'lmasin")
    @Size(min = 6, message = "Parol kamida 6 ta belgi bo'lsin")
    private String password;
    private String phone;
}
