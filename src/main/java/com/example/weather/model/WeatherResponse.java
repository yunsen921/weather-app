package com.example.weather.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

public class WeatherResponse {
    // 对应API返回的"main"字段（包含温度、湿度等）
    @JsonProperty("main")
    private MainData main;

    // 对应API返回的"weather"数组（包含天气状况、图标等）
    @JsonProperty("weather")
    private List<WeatherDetail> weather;

    // 对应API返回的"name"字段（城市名）
    @JsonProperty("name")
    private String cityName;

    // 自动生成getter和setter（必须有，否则Jackson无法解析JSON）
    public MainData getMain() {
        return main;
    }

    public void setMain(MainData main) {
        this.main = main;
    }

    public List<WeatherDetail> getWeather() {
        return weather;
    }

    public void setWeather(List<WeatherDetail> weather) {
        this.weather = weather;
    }

    public String getCityName() {
        return cityName;
    }

    public void setCityName(String cityName) {
        this.cityName = cityName;
    }

    // 内部类：映射API返回的"main"字段内容（温度、湿度）
    public static class MainData {
        @JsonProperty("temp") // 对应"temp"字段（温度，单位：摄氏度，后续会配置）
        private double temperature;

        @JsonProperty("humidity") // 对应"humidity"字段（湿度，百分比）
        private int humidity;

        // getter和setter
        public double getTemperature() {
            return temperature;
        }

        public void setTemperature(double temperature) {
            this.temperature = temperature;
        }

        public int getHumidity() {
            return humidity;
        }

        public void setHumidity(int humidity) {
            this.humidity = humidity;
        }
    }

    // 内部类：映射API返回的"weather"数组中的元素（天气状况、图标）
    public static class WeatherDetail {
        @JsonProperty("description") // 天气状况描述（如"clear sky"）
        private String description;

        @JsonProperty("icon") // 天气图标代码（如"01d"）
        private String icon;

        // getter和setter
        public String getDescription() {
            return description;
        }

        public void setDescription(String description) {
            this.description = description;
        }

        public String getIcon() {
            return icon;
        }

        public void setIcon(String icon) {
            this.icon = icon;
        }
    }
}