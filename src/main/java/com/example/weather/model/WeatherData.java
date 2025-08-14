package com.example.weather.model;

public class WeatherData {
    private String city; // 城市名
    private double temperature; // 温度（摄氏度）
    private int humidity; // 湿度（百分比）
    private String description; // 天气状况（如"晴朗"）
    private String iconUrl; // 天气图标完整URL

    // 空构造函数（Jackson序列化需要）
    public WeatherData() {}

    // getter和setter（必须有，否则前端无法获取数据）
    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getIconUrl() {
        return iconUrl;
    }

    public void setIconUrl(String iconUrl) {
        this.iconUrl = iconUrl;
    }
}