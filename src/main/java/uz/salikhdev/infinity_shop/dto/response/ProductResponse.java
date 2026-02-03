package uz.salikhdev.infinity_shop.dto.response;

import lombok.Builder;
import uz.salikhdev.infinity_shop.repositroy.CategoryRepository;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Builder
public record ProductResponse(
        Long id,
        String name,
        String description,
        String imageUrl,
        BigDecimal price,
        Long quantity,
        LocalDateTime createdAt,
        CategoryResponse category
) {
}
