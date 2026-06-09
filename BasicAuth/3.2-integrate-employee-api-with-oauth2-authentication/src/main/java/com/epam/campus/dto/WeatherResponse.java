package com.epam.campus.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class WeatherResponse {

    private double latitude;
    private double longitude;

    @JsonProperty("current_weather")
    private CurrentWeather currentWeather;

    @Data
    public static class CurrentWeather {
        private String time;
        private double temperature;
        @JsonProperty("windspeed")
        private double windSpeed;
        @JsonProperty("winddirection")
        private double windDirection;
    }
}

