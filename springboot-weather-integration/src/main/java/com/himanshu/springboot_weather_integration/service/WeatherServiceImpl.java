package com.himanshu.springboot_weather_integration.service;

import com.himanshu.springboot_weather_integration.dto.OpenWeatherResponse;
import com.himanshu.springboot_weather_integration.dto.WeatherResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class WeatherServiceImpl implements WeatherService {

    private final RestClient restClient;

    @Value("${weather.api.url}")
    private String weatherApiUrl;

    @Value("${weather.api.key}")
    private String apiKey;

    public WeatherServiceImpl(RestClient restClient) {
        this.restClient = restClient;
    }

    @Override
    public WeatherResponse getWeather(String city) {

        OpenWeatherResponse response =
                restClient.get()
                        .uri(weatherApiUrl +
                                "?q=" + city +
                                "&appid=" + apiKey +
                                "&units=metric")
                        .retrieve()
                        .body(OpenWeatherResponse.class);

        return new WeatherResponse(
                response.name(),
                response.main().temp(),
                response.main().humidity()
        );
    }
}