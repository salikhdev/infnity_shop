package uz.salikhdev.infinity_shop.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

@Builder
public record UserRegisterRequest(
        @NotNull(message = "Full name is required")
        @NotBlank(message = "Full name cannot be blank")
        @Schema(example = "Muhammadsolih Abdugafforov")
        String fullName,
        @NotNull(message = "Email is required")
        @NotBlank(message = "Email cannot be blank")
        @Schema(example = "salikhdev@gmail.com")
        String email,
        @NotNull(message = "Password is required")
        @NotBlank(message = "Password cannot be blank")
        @Schema(example = "admin123")
        String password
) {
}
