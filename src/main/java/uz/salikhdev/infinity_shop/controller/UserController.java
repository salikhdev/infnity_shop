package uz.salikhdev.infinity_shop.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import uz.salikhdev.infinity_shop.dto.request.UserLoginRequest;
import uz.salikhdev.infinity_shop.dto.request.UserRegisterRequest;
import uz.salikhdev.infinity_shop.dto.request.VerifyCodeRequest;
import uz.salikhdev.infinity_shop.dto.response.SuccessResponse;
import uz.salikhdev.infinity_shop.service.UserService;

import java.util.Map;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
@Tag(name = "User API")
public class UserController {

    private final UserService userService;

    @PostMapping("/auth/register")
    public ResponseEntity<SuccessResponse> register(@RequestBody UserRegisterRequest request) {
        userService.registerUser(request);
        return SuccessResponse.created("User registered successfully");
    }

    @PostMapping("/auth/login")
    public ResponseEntity<?> login(@RequestBody UserLoginRequest request) {
        return ResponseEntity.ok(userService.loginUser(request));
    }

    @PostMapping("/auth/verify")
    public ResponseEntity<SuccessResponse> verify(@RequestBody VerifyCodeRequest request) {
        userService.verifyCode(request.email(), request.code());
        return SuccessResponse.ok("User verified successfully");
    }

    @PostMapping("/auth/verify-resend-code")
    public ResponseEntity<SuccessResponse> resendCode(@RequestBody String email) {
        userService.resendVerifyCode(email);
        return SuccessResponse.ok("Verification code resent successfully");
    }

    @GetMapping("/profile")
    public ResponseEntity<?> getProfile() {
        return ResponseEntity.ok(Map.of("profile", "data"));
    }

}
