package com.seyi.weather_forecast.identity.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.NonNull;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreateWebhookRequest {
    @NonNull
    @NotBlank(message =  "WebhookUrl should not be blank")
    private String webhookUrl;
    @NonNull
    @Email(message = "Email must be valid")
    private String email;
}
