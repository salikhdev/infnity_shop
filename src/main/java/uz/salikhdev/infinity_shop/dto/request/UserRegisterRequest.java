package uz.salikhdev.infinity_shop.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

@Builder
public record UserRegisterRequest(
        @NotNull(message = "Full name is required")
        @NotBlank(message = "Full name cannot be blank")
        String fullName,
        @NotNull(message = "Email is required")
        @NotBlank(message = "Email cannot be blank")
        String email,
        @NotNull(message = "Password is required")
        @NotBlank(message = "Password cannot be blank")
        String password
) {
}
