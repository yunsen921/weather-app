package com.example.weather.controller;

import com.example.weather.model.WeatherData;
import com.example.weather.service.WeatherService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController // 标记为REST接口控制器
@RequestMapping("/api/weather") // 统一请求路径前缀
@CrossOrigin(origins = "*") // 允许跨域请求（前端和后端域名不同时需要）
public class WeatherController {

    // 注入service层对象
    private final WeatherService weatherService;

    // 构造函数注入
    public WeatherController(WeatherService weatherService) {
        this.weatherService = weatherService;
    }

    // 处理GET请求，接收城市名参数
    @GetMapping
    public ResponseEntity<WeatherData> getWeather(
            @RequestParam String city // 从请求参数中获取城市名，如：/api/weather?city=Beijing
    ) {
        // 1. 校验参数：如果城市名为空，返回400错误
        if (city == null || city.trim().isEmpty()) {
            return ResponseEntity.badRequest().build();
        }

        try {
            // 2. 调用service层获取天气数据
            WeatherData weatherData = weatherService.getWeatherByCity(city);
            // 3. 返回200成功 + 数据
            return ResponseEntity.ok(weatherData);
        } catch (Exception e) {
            // 4. 如果发生异常（如城市不存在），返回404错误
            return ResponseEntity.notFound().build();
        }
    }
}