package com.seyi.weather_forecast.weather.job;

import com.seyi.weather_forecast.weather.service.WeatherService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Component
@RequiredArgsConstructor
public class WeatherJob {
    private final WeatherService weatherService;

    @Scheduled(cron = "10 * * * * *", zone = "UTC")
    @Transactional
    public void populateWeatherReports(){
        log.info("Fetching weather reports");
        weatherService.updateAllWeatherReports();
        log.info("Updated weather reports");
    }
}
