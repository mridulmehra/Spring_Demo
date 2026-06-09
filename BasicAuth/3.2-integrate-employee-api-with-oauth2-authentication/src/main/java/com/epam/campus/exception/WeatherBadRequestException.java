package com.epam.campus.exception;

public class WeatherBadRequestException extends RuntimeException {
    public WeatherBadRequestException(String msg) {
        super(msg);
    }
}

