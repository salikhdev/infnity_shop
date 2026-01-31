package uz.salikhdev.infinity_shop.config.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;
import tools.jackson.databind.ObjectMapper;
import uz.salikhdev.infinity_shop.dto.response.ErrorResponse;
import uz.salikhdev.infinity_shop.entity.User;
import uz.salikhdev.infinity_shop.repositroy.UserRepository;
import uz.salikhdev.infinity_shop.service.JwtService;

import java.io.IOException;
import java.util.Optional;

@Configuration
@RequiredArgsConstructor
public class JwtFilter extends OncePerRequestFilter {

    private final ObjectMapper objectMapper;
    private final UserRepository userRepository;
    private final JwtService jwtService;
    private static final String AUTHORIZATION = "Authorization";
    private static final String BEARER_PREFIX = "Bearer ";


    @Override
    protected void doFilterInternal(
            @NonNull HttpServletRequest request,
            @NonNull HttpServletResponse response,
            @NonNull FilterChain filterChain) throws IOException {

        try {

            String token = extractToken(request);

            if (!StringUtils.hasText(token)) {
                ErrorResponse.writeToResponse(response, HttpStatus.UNAUTHORIZED, "Authorization token is required", objectMapper);
                return;
            }

            String email = jwtService.extractUsername(token);

            Optional<User> optUser = userRepository.findByEmail(email);

            if (optUser.isEmpty()) {
                ErrorResponse.writeToResponse(response, HttpStatus.UNAUTHORIZED, "User not found", objectMapper);
                return;
            }

            User userDetails = optUser.get();

            if (jwtService.isTokenValid(token, userDetails)) {

                UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(
                        userDetails,
                        null,
                        userDetails.getAuthorities()
                );

                authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                SecurityContextHolder.getContext().setAuthentication(authToken);
            }

            filterChain.doFilter(request, response);


        } catch (Exception e) {
            ErrorResponse.writeToResponse(response, HttpStatus.UNAUTHORIZED, e.getMessage(), objectMapper);
        }


    }

    private String extractToken(@NonNull HttpServletRequest request) {
        String bearerToken = request.getHeader(AUTHORIZATION);
        if (bearerToken != null && bearerToken.startsWith(BEARER_PREFIX)) {
            return bearerToken.substring(BEARER_PREFIX.length());
        }
        return null;
    }

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) {
        return request.getServletPath().startsWith("/docs")
                || request.getServletPath().startsWith("/v3/api-docs")
                || request.getServletPath().startsWith("/swagger-ui")
                || request.getServletPath().equals("/swagger-ui.html")
                || request.getServletPath().equals("/api/users/register")
                || request.getServletPath().equals("/api/users/verify-code")
                || request.getServletPath().equals("/api/users/login");
    }
}
