package uz.salikhdev.infinity_shop.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

@Builder
public record UserRegisterRequest(
        @NotNull(message = "Full name is required")
        @NotBlank(message = "Full name cannot be blank")
        @JsonProperty("full_name")
        String fullName,
        @JsonProperty("email")
        @NotNull(message = "Email is required")
        @NotBlank(message = "Email cannot be blank")
        String email,
        @JsonProperty("password")
        @NotNull(message = "Password is required")
        @NotBlank(message = "Password cannot be blank")
        String password
) {
}
