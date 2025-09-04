package com.seyi.weather_forecast.region.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;
import lombok.Data;

import static com.fasterxml.jackson.annotation.JsonInclude.Include.NON_NULL;

@JsonInclude(NON_NULL)
@Builder
@Data
public class RegionDto {
    private Long id;
    private String name;
    private String countryCode;
    private String regionStatus;
    private Integer latitude;
    private Integer longitude;
    private Long regionGeoId;
}
