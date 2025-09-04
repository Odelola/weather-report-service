package com.seyi.weather_forecast.common.exceptions;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.springframework.http.HttpStatus;

@Getter
@Setter
@AllArgsConstructor
public class CommonException extends RuntimeException {
    private final String code;
    private final String message;
    private final HttpStatus httpStatus;
}

