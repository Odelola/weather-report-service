package com.seyi.weather_forecast.identity.security.filter;

import com.seyi.weather_forecast.common.exceptions.BadRequestException;
import com.seyi.weather_forecast.identity.repository.UserRepository;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.fasterxml.jackson.databind.ObjectMapper;


import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class ApiKeySecurityFilter extends OncePerRequestFilter {

    public static final String API_KEY_PREFIX = "x-api-key";
    private final UserRepository userRepository;
    private final ObjectMapper objectMapper;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {


        var requestUri = request.getRequestURI();

        // Ignore user login and register endpoints urls
        if (requestUri.startsWith("/api/v1/users/login") || requestUri.startsWith("/api/v1/users/register") || requestUri.startsWith("/swagger-ui/index.html")) {
            filterChain.doFilter(request, response);
            return;
        }

        String authHeaderApiKey = request.getHeader(API_KEY_PREFIX);  // getKeyFromToken(request);

        if (StringUtils.isBlank(authHeaderApiKey)) {
            handleRequestWithoutKey(response, "Missing User API key");
            return;
        }

        var user = userRepository.findByApiKey(authHeaderApiKey);

        if (user == null || user.isEmpty()) {
            handleRequestWithoutKey(response, "User API Key does not exist");
            return;
        }

        Authentication authentication = new UsernamePasswordAuthenticationToken(
                user.get().getEmail(),
                null,
                List.of(new SimpleGrantedAuthority("USER"))
        );

        SecurityContextHolder.getContext().setAuthentication(authentication);

        // Simulating merchantId in other words for the user currently logged in
        request.setAttribute("currentUser", user);

        filterChain.doFilter(request, response);
    }

    private void handleRequestWithoutKey(HttpServletResponse response, String message) throws IOException {
        HashMap<String, Object> errorResponse = new HashMap<>();
        errorResponse.put("error", message);
        errorResponse.put("timestamp", System.currentTimeMillis());

        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        response.setContentType("application/json");
        response.getWriter().write(objectMapper.writeValueAsString(errorResponse));
    }


    private static String getKeyFromToken(HttpServletRequest request) {
        return Optional.ofNullable(request.getHeader(API_KEY_PREFIX))
                .filter(apiKey -> apiKey.startsWith(API_KEY_PREFIX))
                .map(apiKey -> apiKey.substring(API_KEY_PREFIX.length()))
                .orElse(null);
    }
}
