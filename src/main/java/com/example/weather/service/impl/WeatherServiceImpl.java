package com.example.weather.service.impl;

import com.example.weather.client.WeatherApiClient;
import com.example.weather.model.WeatherData;
import com.example.weather.model.WeatherResponse;
import com.example.weather.service.WeatherService;
import org.springframework.stereotype.Service;

@Service // 标记为业务层组件，让Spring管理
public class WeatherServiceImpl implements WeatherService {

    // 注入client层的对象（用于调用API获取原始数据）
    private final WeatherApiClient weatherApiClient;

    // 构造函数注入（Spring自动传入WeatherApiClient实例）
    public WeatherServiceImpl(WeatherApiClient weatherApiClient) {
        this.weatherApiClient = weatherApiClient;
    }

    @Override
    public WeatherData getWeatherByCity(String city) {
        // 1. 调用client层，获取API返回的原始数据
        WeatherResponse response = weatherApiClient.getWeatherByCity(city);

        // 2. 将原始数据转换为前端需要的WeatherData格式
        WeatherData weatherData = new WeatherData();
        // 设置城市名（从原始数据中获取）
        weatherData.setCity(response.getCityName());
        // 设置温度（原始数据中已经是摄氏度，直接取）
        weatherData.setTemperature(response.getMain().getTemperature());
        // 设置湿度
        weatherData.setHumidity(response.getMain().getHumidity());
        // 设置天气状况（取weather数组的第一个元素的描述）
        weatherData.setDescription(response.getWeather().get(0).getDescription());
        // 设置天气图标URL（OpenWeatherMap的图标URL格式是固定的）
        String iconCode = response.getWeather().get(0).getIcon();
        weatherData.setIconUrl("https://openweathermap.org/img/wn/" + iconCode + "@2x.png");

        // 3. 返回转换后的数据
        return weatherData;
    }
}