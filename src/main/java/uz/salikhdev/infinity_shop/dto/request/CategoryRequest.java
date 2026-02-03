package uz.salikhdev.infinity_shop.dto.request;

import lombok.Builder;

@Builder
public record CategoryRequest(
        String name,
        String imageUrl
) {
}
