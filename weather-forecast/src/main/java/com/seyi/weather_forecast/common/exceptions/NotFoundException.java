package com.seyi.weather_forecast.common.exceptions;

import lombok.Getter;
import lombok.Setter;
import org.springframework.http.HttpStatus;

@Getter
@Setter
public class NotFoundException extends CommonException {
    public NotFoundException(String code, String message, HttpStatus httpStatus) {
        super(code, message, httpStatus);
    }

    public NotFoundException(String code, String message) {
        this(code, message, HttpStatus.NOT_FOUND);
    }

    public NotFoundException(String message) {
        this("500", message);
    }
}
