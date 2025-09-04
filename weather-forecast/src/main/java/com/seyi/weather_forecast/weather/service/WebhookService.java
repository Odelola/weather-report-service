package com.seyi.weather_forecast.weather.service;

import com.seyi.weather_forecast.weather.dto.WeatherResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.concurrent.CompletableFuture;

@Service
@Slf4j
@RequiredArgsConstructor
public class WebhookService {

    private final WebClient customWebClient;

        public void sendWeatherWebhook(String webhookUrl, WeatherResponse weatherResponse) {
            // Send webhook asynchronously to avoid blocking the main response
            CompletableFuture.runAsync(() -> {
                try {
                    sendWebhookRequest(webhookUrl, weatherResponse);
                } catch (Exception e) {
                    log.error("Failed to send webhook for user: {} to URL: {}", webhookUrl, e);
                }
            });
        }

        private void sendWebhookRequest(String webhookUrl, WeatherResponse weatherData) {
            log.info("Sending webhook of weather reports to {} for user", webhookUrl);

            try {
                customWebClient
                        .post()
                        .uri(webhookUrl)
                        .header(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
                        .header(HttpHeaders.USER_AGENT, "WeatherForecast-Webhook/1.0")
                        .body(Mono.just(weatherData), WeatherResponse.class)
                        .retrieve();

            log.info("Successfully sent webhook of weather reports to {} for user", webhookUrl);
            } catch (Exception e) {
                log.error("Failed to send webhook for user to URL: {}", webhookUrl, e);
            }
        }
    }
