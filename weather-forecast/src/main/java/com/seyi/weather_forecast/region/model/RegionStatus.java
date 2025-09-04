package com.seyi.weather_forecast.region.model;

import com.seyi.weather_forecast.common.exceptions.BadRequestException;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.Arrays;

@Getter
@RequiredArgsConstructor
public enum RegionStatus {
    ACTIVE("active"), INACTIVE("inactive");

    private final String value;

    public static RegionStatus fromValue(String value) {
        return Arrays.stream(RegionStatus.values())
                .filter(prv -> prv.value.equalsIgnoreCase(value))
                .findFirst()
                .orElseThrow(() -> new BadRequestException("4009", "Unknown region status: " + value));
    }
}
