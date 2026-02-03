package uz.salikhdev.infinity_shop.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import uz.salikhdev.infinity_shop.dto.request.UserLoginRequest;
import uz.salikhdev.infinity_shop.dto.request.UserRegisterRequest;
import uz.salikhdev.infinity_shop.dto.response.LoginResponse;
import uz.salikhdev.infinity_shop.entity.user.User;
import uz.salikhdev.infinity_shop.exceptions.AlreadyException;
import uz.salikhdev.infinity_shop.exceptions.BadCredentials;
import uz.salikhdev.infinity_shop.exceptions.NotFoundException;
import uz.salikhdev.infinity_shop.repositroy.UserRepository;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Random;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final RedisService redisService;
    private final SenderService senderService;
    private final JwtService jwtService;
    private final Random random;

    public void registerUser(UserRegisterRequest request) {

        if (request.password().length() < 6) {
            throw new RuntimeException("Password must be at least 6 characters long");
        }

        Optional<User> userOpt = userRepository.findByEmail(request.email());

        if (userOpt.isPresent()) {
            User user = userOpt.get();
            if (user.getStatus().equals(User.Status.UNVERIFIED)) {
                sendAndSaveCode(request.email());
                return;
            } else {
                throw new RuntimeException("User with email " + request.email() + " already exists");
            }
        }

        User newUser = User.builder()
                .email(request.email())
                .fullName(request.fullName())
                .password(passwordEncoder.encode(request.password()))
                .status(User.Status.UNVERIFIED)
                .balance(BigDecimal.ZERO)
                .role(User.Role.USER)
                .build();

        sendAndSaveCode(request.email());

        userRepository.save(newUser);
    }

    public void verifyCode(String email, Long code) {
        String savedCode = redisService.getVerificationCode(email);
        if (savedCode == null || !savedCode.equals(code.toString())) {
            throw new BadCredentials("Invalid verification code");
        }

        redisService.deleteVerificationCode(email);

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new NotFoundException("User with email " + email + " not found"));

        user.setStatus(User.Status.ACTIVE);
        userRepository.save(user);
    }

    public void resendVerifyCode(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new NotFoundException("User with email " + email + " not found"));

        if (user.getStatus().equals(User.Status.ACTIVE)) {
            throw new AlreadyException("User is already active");
        }

        String code = redisService.getVerificationCode(email);
        if (code != null) {
            throw new AlreadyException("Verification code 3 times already sent. Please wait.");
        }

        sendAndSaveCode(email);
    }

    public LoginResponse loginUser(UserLoginRequest request) {

        User user = userRepository.findByEmail(request.email())
                .orElseThrow(() -> new NotFoundException("User with email " + request.email() + " not found"));

        if (!passwordEncoder.matches(request.password(), user.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

        if (!user.getStatus().equals(User.Status.ACTIVE)) {
            throw new RuntimeException("User is not active");
        }

        Map<String, Object> claims = new HashMap<>();
        claims.put("role", user.getRole().name());
        claims.put("id", user.getId().toString());

        String token = jwtService.generateToken(claims, user);
        long expTime = jwtService.getExpirationTime();

        return LoginResponse.builder()
                .token(token)
                .expTime(expTime)
                .build();
    }

    // ======== PRIVATE METHODS ========

    private void sendAndSaveCode(String email) {
        long code = random.nextInt(1000, 9999);

        redisService.saveVerificationCode(email, code);
        senderService.sendVerificationCode(email, code);
    }

}
