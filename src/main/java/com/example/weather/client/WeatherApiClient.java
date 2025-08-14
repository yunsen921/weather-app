package com.example.weather.client;

import com.example.weather.model.WeatherResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class WeatherApiClient {

    @Value("${weather.api.key}")
    private String apiKey;

    @Value("${weather.api.url}")
    private String apiUrl;

    private final RestTemplate restTemplate;

    public WeatherApiClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    // 使用城市名查询天气（免费API）
    public WeatherResponse getWeatherByCity(String city) {
        String requestUrl = String.format(
                "%s?q=%s&appid=%s&units=metric",
                apiUrl, city, apiKey
        );
        return restTemplate.getForObject(requestUrl, WeatherResponse.class);
    }
}