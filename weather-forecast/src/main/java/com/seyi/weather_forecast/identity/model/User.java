package com.seyi.weather_forecast.identity.model;

import lombok.Getter;
import lombok.Data;
import lombok.Builder;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@Getter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class User {
    private UUID id;
    private String userName;
    private String email;
    private String password;
    private String status;
    private String role;
    private String apiKey;
    private String webhookUrl;
}
