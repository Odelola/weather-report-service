package com.seyi.weather_forecast.region.model;

import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class Region {
    private String name;
    private String countryCode;
    private String regionStatus;
    private Integer latitude;
    private Integer longitude;
    private Long regionGeoId;
}
