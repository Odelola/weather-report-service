package com.seyi.weather_forecast.common.webclient;

import com.seyi.weather_forecast.weather.model.Weather;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.sql.Timestamp;

@Service
public class WebClientService {

    @Value("${open.weather.api-key}")
    public String openWeatherApiKey;

    @Qualifier("webClient")
    WebClient webClient;

    public WebClientService(WebClient webClient) {
        this.webClient = webClient;
    }

    public Weather getWeatherData(Long id) {
        var API_KEY_LAST_PARAM = "&apikey=" + openWeatherApiKey;
        var requestUrl = "weather" + "?id=" + id.intValue() + API_KEY_LAST_PARAM;
        return webClient.get()
                .uri(requestUrl)
                .retrieve()
                .bodyToMono(Weather.class)
                .block();
    }

    public Weather getWeatherDataByTimeStamp(Integer latitude, Integer longitude, Timestamp startTimestamp) {
        var API_KEY_LAST_PARAM = "&apikey=" + openWeatherApiKey;
        var requestUrl = "onecall/timemachine" + "?lat=" + latitude + "&lon=" + longitude + "&dt=" + startTimestamp + API_KEY_LAST_PARAM;
        return webClient.get()
                .uri(requestUrl)
                .retrieve()
                .bodyToMono(Weather.class)
                .block();
    }
}
