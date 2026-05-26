package com.himanshu.springboot_weather_integration.dto;

public record WeatherResponse(
        String city,
        double temperature,
        int humidity
) {
}

/*
OpenWeather API
        ↓
{
  "name":"Delhi",
  "main":{
      "temp":34.5,
      "humidity":65
  }
}
        ↓
 OpenWeatherResponse
        ↓
  WeatherResponse
        ↓
{
  "city":"Delhi",
  "temperature":34.5,
  "humidity":65
}
        ↓
      Client
 */