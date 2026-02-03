package uz.salikhdev.infinity_shop.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Builder;

import java.math.BigDecimal;

@Builder
public record ProductCreateRequest(
        @NotNull(message = "Name must not be null")
        @NotBlank(message = "Name must not be blank")
        String name,
        @NotNull(message = "Price must not be null")
        @Positive(message = "Price must be positive")
        BigDecimal price,
        @NotNull(message = "Description must not be null")
        @NotBlank(message = "Description must not be blank")
        String description,
        @NotNull(message = "Quantity must not be null")
        @Positive(message = "Quantity must be positive")
        Long quantity,
        @NotNull(message = "Image URL must not be null")
        @NotBlank(message = "Image URL must not be blank")
        String imageUrl,
        @NotNull(message = "Category ID must not be null")
        @Positive
        Long categoryId
) {
}
