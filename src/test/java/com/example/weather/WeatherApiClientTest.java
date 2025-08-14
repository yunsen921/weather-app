package com.example.weather;

import com.example.weather.client.WeatherApiClient;
import com.example.weather.model.WeatherResponse;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class WeatherApiClientTest {

    @Autowired
    private WeatherApiClient weatherApiClient;

    @Test
    public void testApiCall() {
        // 测试用的城市名（北京）
        String city = "Beijing";

        // 调用修改后的API
        WeatherResponse response = weatherApiClient.getWeatherByCity(city);

        // 打印结果
        if (response != null) {
            System.out.println("城市: " + response.getCityName());
            System.out.println("温度: " + response.getMain().getTemperature() + "°C");
            System.out.println("湿度: " + response.getMain().getHumidity() + "%");
            System.out.println("天气状况: " + response.getWeather().get(0).getDescription());
        } else {
            System.out.println("API调用失败，返回null");
        }
    }
}