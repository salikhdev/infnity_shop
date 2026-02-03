package uz.salikhdev.infinity_shop.service;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import uz.salikhdev.infinity_shop.entity.user.User;
import uz.salikhdev.infinity_shop.repositroy.UserRepository;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class AutoFillService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @PostConstruct
    private void init() {
        if (!userRepository.existsByEmail("salikhdev@gmail.com")) {
            User admin = User.builder()
                    .email("salikhdev@gmail.com")
                    .fullName("Muhammadsolih Abdug'afforov")
                    .password(passwordEncoder.encode("admin123"))
                    .role(User.Role.ADMIN)
                    .balance(new BigDecimal("0.0"))
                    .status(User.Status.ACTIVE)
                    .build();

            userRepository.save(admin);
        }
    }
}
