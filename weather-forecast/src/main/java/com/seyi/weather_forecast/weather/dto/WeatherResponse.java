package com.seyi.weather_forecast.weather.dto;


import com.seyi.weather_forecast.weather.model.WeatherCoordinate;
import com.seyi.weather_forecast.weather.model.WeatherWindDetails;
import lombok.Data;

@Data
public class WeatherResponse {
    private Long id;
    private WeatherCoordinate coordinate;
    private WeatherWindDetails wind;
    private Integer visibility;
    private Integer latitude;
    private Integer longitude;
    private String region;
    private Integer timeZone;
    private Integer cod;
}
