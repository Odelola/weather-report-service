package com.seyi.weather_forecast.weather.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class WeatherCoordinate {
    @JsonProperty("lon")
    private BigDecimal longitude;
    @JsonProperty("lat")
    private BigDecimal latitude;

}
