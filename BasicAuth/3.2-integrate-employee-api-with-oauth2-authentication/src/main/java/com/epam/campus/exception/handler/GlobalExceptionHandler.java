package com.epam.campus.exception.handler;

import com.epam.campus.exception.DuplicateResourceException;
import com.epam.campus.exception.ResourceNotFoundException;
import com.epam.campus.exception.WeatherBadRequestException;
import com.epam.campus.exception.WeatherServiceUnavailableException;
import jakarta.validation.ConstraintViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.List;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorResponse handleNotFound(ResourceNotFoundException ex) {
        return new ErrorResponse(LocalDateTime.now(), List.of(ex.getMessage()), 404);
    }

    @ExceptionHandler(DuplicateResourceException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ErrorResponse handleDuplicate(DuplicateResourceException ex) {
        return new ErrorResponse(LocalDateTime.now(), List.of(ex.getMessage()), 409);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorResponse handleValidationErrors(MethodArgumentNotValidException ex) {
        List<String> errors = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(err -> err.getField() + ": " + err.getDefaultMessage())
                .toList();
        return new ErrorResponse(LocalDateTime.now(), errors, 400);
    }

    @ExceptionHandler(ConstraintViolationException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorResponse handleConstraintViolation(ConstraintViolationException ex) {
        List<String> errors = ex.getConstraintViolations()
                .stream()
                .map(err -> err.getPropertyPath() + ": " + err.getMessage())
                .toList();
        return new ErrorResponse(LocalDateTime.now(), errors, 400);
    }

    @ExceptionHandler(WeatherBadRequestException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorResponse handleBadRequest(WeatherBadRequestException ex) {
        return new ErrorResponse(LocalDateTime.now(), List.of(ex.getMessage()), 400);
    }

    @ExceptionHandler(WeatherServiceUnavailableException.class)
    public ErrorResponse handleUnavailable(WeatherServiceUnavailableException ex) {
        return new ErrorResponse(LocalDateTime.now(), List.of(ex.getMessage()), 503);
    }

    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ErrorResponse handleGeneric(Exception ex) {
        return new ErrorResponse(LocalDateTime.now(), List.of(ex.getMessage()), 500);
    }
}

