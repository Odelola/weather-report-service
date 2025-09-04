package com.seyi.weather_forecast.weather.controller;

import com.seyi.weather_forecast.common.exceptions.NotFoundException;
import com.seyi.weather_forecast.identity.repository.UserRepository;
import com.seyi.weather_forecast.region.repository.RegionRepository;
import com.seyi.weather_forecast.weather.dto.WeatherResponse;
import com.seyi.weather_forecast.weather.mapper.WeatherMapper;
import com.seyi.weather_forecast.weather.model.Weather;
import com.seyi.weather_forecast.weather.service.WeatherService;
import com.seyi.weather_forecast.weather.service.WebhookService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@Slf4j
@RequiredArgsConstructor
@RequestMapping("api/v1/weather")
public class WeatherController {
    private final WeatherService weatherService;
    private final WeatherMapper weatherMapper;
    private final RegionRepository regionRepository;
    private final WebhookService webhookService;
    private final UserRepository userRepository;

    @GetMapping
    private ResponseEntity<List<WeatherResponse>> getWeatherForRegions() {

        List<Weather> allWeatherReports = weatherService.getWeatherForRegions();

        return ResponseEntity.ok(allWeatherReports.stream().map(weatherMapper::fromWeatherModel).collect(Collectors.toList()));

    }

    @GetMapping("/search/name/{name}")
    private ResponseEntity<WeatherResponse> getWeatherByRegionName(
            @PathVariable("name") String name,
            HttpServletRequest request
    ) {

        var region = regionRepository.findByName(name);

        if (region.isEmpty() || region == null) {
            throw new NotFoundException("5001", "Region does not exist");
        }
        WeatherResponse allWeatherReports = weatherService.getWeatherByRegionName(region.get());

        String apiKey = request.getHeader("x-api-key");

        var user = userRepository.findByApiKey(apiKey).orElseThrow(() -> new NotFoundException("5000", "User not found"));

        // Send webhook if user has one configured
        if (user != null && user.getWebhookUrl() != null && StringUtils.isNotBlank(user.getWebhookUrl())) {
            webhookService.sendWeatherWebhook(user.getWebhookUrl(), allWeatherReports);
            log.info("Webhook triggered for user: {} to URL: {}", user.getEmail(), user.getWebhookUrl());
        }

        return ResponseEntity.ok(allWeatherReports);
    }

    @GetMapping("/search/time-range")
    private ResponseEntity<List<WeatherResponse>> getWeatherByTimeStamp(
            @RequestParam("regionId") Long regionId,
            @RequestParam("startDate") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate
    ) {

        var region = regionRepository.findById(regionId);

        if (region.isEmpty() || region == null) {
            throw new NotFoundException("5001", "Region does not exist");
        }

        var startDateTimeStamp = Timestamp.valueOf(startDate);
        List<WeatherResponse> allWeatherReports = weatherService.getWeatherByTimeRange(region.get(), startDateTimeStamp);

        return ResponseEntity.ok(allWeatherReports);
//        return ResponseEntity.ok(allWeatherReports.stream().map(weatherMapper::fromWeatherModel).collect(Collectors.toList()));

    }
}
