package com.himanshu.springboot_weather_integration.dto;

public record OpenWeatherResponse(
        String name,
        Main main
) {

    public record Main(
            double temp,
            int humidity
    ) {
    }
}