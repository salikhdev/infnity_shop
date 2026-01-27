package uz.salikhdev.infinity_shop.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import uz.salikhdev.infinity_shop.dto.request.UserRegisterRequest;
import uz.salikhdev.infinity_shop.dto.response.SuccessResponse;
import uz.salikhdev.infinity_shop.service.UserService;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
@Tag(name = "User API")
public class UserController {

    private final UserService userService;

    @PostMapping("/register")
    public ResponseEntity<SuccessResponse> register(@RequestBody UserRegisterRequest request) {
        userService.registerUser(request);
        return SuccessResponse.created("User registered successfully");
    }

}
