package com.seyi.weather_forecast.weather.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class WeatherWindDetails {
    @JsonProperty("speed")
    private BigDecimal speed;
    @JsonProperty("deg")
    private BigDecimal degrees;
    @JsonProperty("gust")
    private Integer gust;
}
