# 天气预报查询系统

一个基于Spring Boot和Vue.js的天气查询应用，提供简洁美观的天气信息展示界面。

## 功能特点

- 城市天气查询
- 实时天气数据展示（温度、湿度、天气状况）
- 响应式设计，适配不同设备
- 现代化的UI交互效果
- 加载状态和错误提示

## 技术栈

### 后端
- Spring Boot 2.x
- Java 11+
- Maven

### 前端
- Vue.js 2.x
- Axios
- CSS3动画效果

## 安装运行

1. 克隆项目：
```bash
git clone https://github.com/yourusername/weather-app.git
```

2. 进入项目目录：
```bash
cd weather-app
```

3. 运行应用：
```bash
mvn spring-boot:run
```

4. 访问应用：
```
http://localhost:8080
```

## 项目结构

```
weather-app/
├── src/
│   ├── main/
│   │   ├── java/com/example/weather/
│   │   │   ├── controller/      # 控制器
│   │   │   ├── service/         # 服务层
│   │   │   ├── client/          # API客户端
│   │   │   ├── model/           # 数据模型
│   │   │   └── WeatherApplication.java # 启动类
│   │   ├── resources/
│   │   │   ├── static/          # 前端资源
│   │   │   │   ├── css/         # 样式文件
│   │   │   │   ├── js/          # JavaScript
│   │   │   │   └── index.html   # 主页面
│   │   │   └── application.properties # 配置文件
│   └── test/                    # 测试代码
├── pom.xml                      # Maven配置
└── README.md                    # 项目说明
```

## 界面截图

![天气查询界面](screenshot.png)


