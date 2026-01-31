package uz.salikhdev.infinity_shop.dto.response;

import lombok.Builder;

@Builder
public record LoginResponse(
        String token,
        Long expTime
) {
}
