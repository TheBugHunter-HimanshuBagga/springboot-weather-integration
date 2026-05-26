package com.himanshu.springboot_weather_integration.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class RestClientConfig {
    @Bean // Tells Spring to create and manage the returned object.
    public RestClient restClient(){
        return RestClient.create();
    }
}
