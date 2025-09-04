package com.seyi.weather_forecast.identity.model;

import com.seyi.weather_forecast.common.exceptions.BadRequestException;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.Arrays;

@Getter
@RequiredArgsConstructor
public enum UserStatus {
    ACTIVE("active"),
    INACTIVE("inactive"),
    DELETED("deleted");

    private final String value;

    public static UserStatus fromValue(String value) {
        return Arrays.stream(UserStatus.values())
                .filter(prv -> prv.value.equalsIgnoreCase(value))
                .findFirst()
                .orElseThrow(() -> new BadRequestException("4010", "Unknown user status: " + value));
    }
}
