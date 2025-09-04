package com.seyi.weather_forecast.common.exceptions;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.ServletException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.MessageSource;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@Slf4j
@ControllerAdvice
@RequiredArgsConstructor
public class GlobalExceptionHandler  {

    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<ErrorResponse> handleBadRequestException(BadRequestException ex) {
        log.error("Bad Request Exception: ", ex);
        var errorResponse = new ErrorResponse();
        errorResponse.setCode("400");
        errorResponse.setStatusCode(400);
        errorResponse.setMessage(ex.getMessage());
        errorResponse.setExtraMessage("BAD_REQUEST");

        return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<ErrorResponse> handleNotFoundException(NotFoundException ex) {
        log.error("Not Found Exception: ", ex);
        var errorResponse = new ErrorResponse();
        errorResponse.setCode("400");
        errorResponse.setStatusCode(400);
        errorResponse.setMessage(ex.getMessage());
        errorResponse.setExtraMessage("NOT_FOUND");

        return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(MissingServletRequestParameterException.class)
    public ResponseEntity<ErrorResponse> handleTypeMissingRequestParameterException(MissingServletRequestParameterException ex) {
        log.error("Missing Request exception: ", ex);
        var errorResponse = new ErrorResponse();
        errorResponse.setCode("1003");
        errorResponse.setStatusCode(400);
        errorResponse.setMessage(ex.getMessage());

        return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public ResponseEntity<ErrorResponse> handleTypeHttpRequestMethodNotSupportedException(HttpRequestMethodNotSupportedException ex) {
        log.error("HTTP Method not supported exception: ", ex);
        var errorResponse = new ErrorResponse();
        errorResponse.setCode("1004");
        errorResponse.setStatusCode(400);
        errorResponse.setMessage(ex.getMessage());

        return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
    }


    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleTypeMethodArgumentNotValidException(MethodArgumentNotValidException ex) {
        log.error("HTTP Method argument not valid exception: ", ex);
        var errorResponse = new ErrorResponse();
        errorResponse.setCode("1005");
        errorResponse.setStatusCode(400);
        errorResponse.setMessage("One or two required properties are needed but were not supplied");

        return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
    }
}
