package com.seyi.weather_forecast.identity.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.seyi.weather_forecast.common.exceptions.BadRequestException;
import com.seyi.weather_forecast.common.exceptions.NotFoundException;
import com.seyi.weather_forecast.identity.entity.UserEntity;
import com.seyi.weather_forecast.identity.mapper.UserMapper;
import com.seyi.weather_forecast.identity.model.User;
import com.seyi.weather_forecast.identity.model.UserStatus;
import com.seyi.weather_forecast.identity.repository.UserRepository;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.*;

@Service
@Slf4j
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final ObjectMapper objectMapper;

    private BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder(12);


    public User registerUser(User user) {

        var registerUserEntity = userMapper.toUserEntity(user);

        var email = user.getEmail().trim().toLowerCase();

        if(emailExists(email)){
            throw new BadRequestException("4002", "User with this email already exists");
        }

        var password = user.getPassword();
        registerUserEntity.setEmail(hash(email));
        registerUserEntity.setEmailHash(hash(email));
        registerUserEntity.setPassword(passwordEncoder.encode(password));

        registerUserEntity.setApiKey(UUID.randomUUID().toString().replace("-", ""));
        registerUserEntity.setRole("USER");
        registerUserEntity.setStatus(UserStatus.ACTIVE.getValue());
        registerUserEntity.setWebhookUrl(null);
        var saved = userRepository.save(registerUserEntity);
        var savedUser = userMapper.fromUserEntity(saved);

        savedUser.setEmail(email);
        return savedUser;

    }

    public User loginUser(String email, String password) {
            if (email == null || email.trim().isEmpty()) {
                throw new BadRequestException("4003", "Email cannot be empty");
            }
            if (password == null || password.trim().isEmpty()) {
                throw new BadRequestException("4004", "Password cannot be empty");
            }

            var emailString = email.trim().toLowerCase();

            String emailHash = hash(emailString);

            Optional<UserEntity> userOptional = userRepository.findByEmailHash(emailHash);

            if (userOptional.isEmpty()) {
                throw new BadRequestException("4005", "Invalid email or password");
            }

            UserEntity userEntity = userOptional.get();

            if (!UserStatus.ACTIVE.getValue().equals(userEntity.getStatus())) {
                throw new BadRequestException("4006", "Account is not active");
            }

            if (!passwordEncoder.matches(password, userEntity.getPassword())) {
                throw new BadRequestException("4007", "Password is incorrect");
            }

            log.info("User logged in for email hash: {}", userEntity.getEmail());

            User user = userMapper.fromUserEntity(userEntity);

            user.setEmail(emailString);

            return user;

    }

    public void updateWebhookUrl(String apiKey, String email, String webhookUrl, HttpServletResponse response) throws IOException {

        var user = userRepository.findByEmailHashAndApiKey(hash(email), apiKey).orElseThrow(() -> new NotFoundException("5000", "User not found"));
        user.setWebhookUrl(webhookUrl);
        userRepository.save(user);
    }

    public Optional<User> getByUsername(String username) {
        return userRepository.findByUserName(username).map(userMapper::fromUserEntity);
    }

    private Optional<UserEntity> findByEmail(String email) {
        String normalizedEmail = email.trim().toLowerCase();
        List<UserEntity> allUsers = userRepository.findAll();

        return allUsers.stream()
                .filter(user -> passwordEncoder.matches(normalizedEmail, user.getEmail()))
                .findFirst();
    }

        private boolean emailExists(String email) {
            String emailHash = hash(email);

            return userRepository.existsByEmailHash(emailHash);
        }

    private String hash(String email) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(email.getBytes(StandardCharsets.UTF_8));
            return Base64.getEncoder().encodeToString(hash);
        } catch (Exception e) {
            log.error("Error hashing email for lookup", e);
            throw new RuntimeException("Error processing email", e);
        }
    }
}
