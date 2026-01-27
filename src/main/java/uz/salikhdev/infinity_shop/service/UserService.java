package uz.salikhdev.infinity_shop.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import uz.salikhdev.infinity_shop.dto.request.UserRegisterRequest;
import uz.salikhdev.infinity_shop.entity.User;
import uz.salikhdev.infinity_shop.repositroy.UserRepository;

import java.math.BigDecimal;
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

    private void sendAndSaveCode(String email) {
        long code = random.nextInt(1000, 9999);

        redisService.saveVerificationCode(email, code);
        senderService.sendVerificationCode(email, code);
    }

}
