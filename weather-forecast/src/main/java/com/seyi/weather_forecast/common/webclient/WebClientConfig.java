package com.seyi.weather_forecast.common.webclient;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {

    @Value("${open.weather.base-url}")
    private String openWeatherBaseUrl;

    @Bean("webClient")
    public WebClient webClient(){
        return WebClient.builder()
                .baseUrl(openWeatherBaseUrl)
                .build();
    }

    @Bean("customWebClient")
    public WebClient customWebClient(){
        return WebClient.builder()
                .build();
    }
}
