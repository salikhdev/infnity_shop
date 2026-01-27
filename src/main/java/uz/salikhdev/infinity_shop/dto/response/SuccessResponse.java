package uz.salikhdev.infinity_shop.dto.response;

import lombok.Builder;
import org.springframework.http.ResponseEntity;

@Builder
public record SuccessResponse(
        int code,
        String message
) {

    public static ResponseEntity<SuccessResponse> ok(String message) {
        return ResponseEntity
                .status(200)
                .body(
                        SuccessResponse.builder()
                                .code(200)
                                .message(message)
                                .build()
                );
    }


    public static ResponseEntity<SuccessResponse> created(String message) {
        return ResponseEntity
                .status(201)
                .body(
                        SuccessResponse.builder()
                                .code(201)
                                .message(message)
                                .build()
                );
    }

}
