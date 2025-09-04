package com.seyi.weather_forecast.identity.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
@NoArgsConstructor
public class LoginUserRequest {
    @NotNull(message = "Email cannot be null")
    @Email(message = "Email must be valid.")
    private String email;
    @NotNull(message = "Password cannot be null")
    @NotBlank(message = "Password is required.")
    private String password;
}
