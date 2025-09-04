package com.seyi.weather_forecast.weather.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.Column;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Weather {
    @JsonProperty("id")
    private Long id;

    @JsonProperty("coord")
    private WeatherCoordinate coordinate;

    private WeatherWindDetails wind;

    private Integer visibility;

    private Integer dt;
    private Integer latitude;

    private Integer longitude;

    @JsonProperty("name")
    private String region;

    @JsonProperty("timezone")
    private Integer timeZone;
    private Integer cod;
}
