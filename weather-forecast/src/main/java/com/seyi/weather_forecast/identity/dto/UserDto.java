package com.seyi.weather_forecast.identity.dto;

import lombok.Data;

@Data
public class UserDto {
    private String userName;
    private String email;
    private String password;
    private String status;
    private String apiKey;
    private String webhookUrl;

}
