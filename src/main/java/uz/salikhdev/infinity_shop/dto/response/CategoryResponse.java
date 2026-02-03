package uz.salikhdev.infinity_shop.dto.response;


import lombok.Builder;

@Builder
public record CategoryResponse(
        Long id,
        String name,
        String imageUrl,
        Integer orderIndex
) {
}
