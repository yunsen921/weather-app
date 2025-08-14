package com.example.weather;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.http.client.ClientHttpResponse;
import org.springframework.web.client.DefaultResponseErrorHandler;
import org.springframework.web.client.RestTemplate;

import java.io.IOException;

@SpringBootApplication
public class WeatherApplication {

    public static void main(String[] args) {
        SpringApplication.run(WeatherApplication.class, args);
    }

    // 添加这个方法：注册RestTemplate，供client层使用
    @Bean
    public RestTemplate restTemplate(RestTemplateBuilder builder) {
        return builder.errorHandler(new DefaultResponseErrorHandler() {
            @Override
            public void handleError(ClientHttpResponse response) throws IOException {
                // 打印出详细的错误信息，而不是直接抛出异常
                System.err.println("API Error: " + response.getStatusCode() + " " + response.getStatusText());
                // 你可以在这里记录响应体来获得更多细节
                // super.handleError(response); // 如果你还想让它抛出异常，可以取消这行注释
            }
        }).build();
    }
}
