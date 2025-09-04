package com.seyi.weather_forecast.identity.controller;

import com.seyi.weather_forecast.common.dto.MessageResponse;
import com.seyi.weather_forecast.identity.dto.CreateUserRequest;
import com.seyi.weather_forecast.identity.dto.CreateWebhookRequest;
import com.seyi.weather_forecast.identity.dto.LoginUserRequest;
import com.seyi.weather_forecast.identity.dto.UserDto;
import com.seyi.weather_forecast.identity.mapper.UserMapper;
import com.seyi.weather_forecast.identity.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;

@RestController
@RequestMapping("api/v1/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;
    private final UserMapper userMapper;

    @PostMapping(value = "/register")
    public ResponseEntity<UserDto> registerUser(@RequestBody @Valid CreateUserRequest createUserRequest) {
        var registeredUser = userService.registerUser(userMapper.fromUserRequest(createUserRequest));

        return ResponseEntity.ok(userMapper.toResponse(registeredUser));
    }

    @PostMapping(value = "/login")
    public ResponseEntity<UserDto> loginUser(@RequestBody @Valid LoginUserRequest loginUserRequest) {
        var registeredUser = userService.loginUser(loginUserRequest.getEmail(), loginUserRequest.getPassword());

        return ResponseEntity.ok(userMapper.toResponse(registeredUser));
    }

    @PostMapping(value = "/webhook-url")
    public MessageResponse configureWebhookUrl(@RequestBody @Valid CreateWebhookRequest createWebhookRequest,
                                               HttpServletRequest request,
                                               HttpServletResponse response) throws IOException {
        {
            var apiKey = request.getHeader("x-api-key");
            userService.updateWebhookUrl(apiKey, createWebhookRequest.getEmail(), createWebhookRequest.getWebhookUrl(), response);

            return new MessageResponse("Webhook url successfully updated");
        }

    }

}