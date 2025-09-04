package com.seyi.weather_forecast.common.exceptions;

import lombok.Getter;
import lombok.Setter;
import org.springframework.http.HttpStatus;

@Getter
@Setter
public class BadRequestException extends CommonException {
    public BadRequestException(String code, String message, HttpStatus httpStatus) {
        super(code, message, httpStatus);
    }

    public BadRequestException(String code, String message) {
        this(code, message, HttpStatus.BAD_REQUEST);
    }

    public BadRequestException(String message) {
        this("400", message);
    }
}
