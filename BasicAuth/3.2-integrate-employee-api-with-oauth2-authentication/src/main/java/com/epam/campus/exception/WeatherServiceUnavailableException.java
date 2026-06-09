package com.epam.campus.exception;

public class WeatherServiceUnavailableException extends RuntimeException {
    public WeatherServiceUnavailableException(String msg) {
        super(msg);
    }
}

