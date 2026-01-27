package uz.salikhdev.infinity_shop.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class SenderService {

    @Value("${sender.is_enable}")
    private Boolean isEnabled;

    private final JavaMailSender mailSender;

    public void sendVerificationCode(String email, Long code) {
        if (!isEnabled) {
            log.warn("Sender service is disabled. Skipping sending verification code to {} , Code: {}", email, code);
            return;
        }

        String title = "Verification Code";
        String body = "Your verification code is: " + code;

        sendEmail(email, title, body);
    }


    private void sendEmail(String to, String subject, String text) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(to);
        message.setSubject(subject);
        message.setText(text);
        mailSender.send(message);
    }
}
