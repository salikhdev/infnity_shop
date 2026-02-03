package uz.salikhdev.infinity_shop.dto.request;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

@Builder
public record VerifyCodeRequest(
        @NotNull(message = "Email is required")
        @NotBlank(message = "Email cannot be blank")
        String email,
        @NotNull(message = "Code is required")
        @Min(1000)
        @Max(9999)
        Long code
) {
}
