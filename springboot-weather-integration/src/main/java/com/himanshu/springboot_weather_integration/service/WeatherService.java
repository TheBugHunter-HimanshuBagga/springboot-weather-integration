package com.himanshu.springboot_weather_integration.service;

import com.himanshu.springboot_weather_integration.dto.WeatherResponse;

public interface WeatherService {
    WeatherResponse getWeather(String city);
}
