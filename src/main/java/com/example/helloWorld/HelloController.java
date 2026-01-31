package com.example.helloWorld;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.time.LocalDateTime;

@RestController
public class HelloController {

    @GetMapping("/")
    public String home() {
        return "Добро пожаловать в Spring Boot! 🚀<br>" +
                "Доступные эндпоинты:<br>" +
                "- <a href='/hello'>/hello</a> - Приветствие<br>" +
                "- <a href='/health'>/health</a> - Статус приложения<br>" +
                "- <a href='/time'>/time</a> - Текущее время";
    }

    @GetMapping("/hello")
    public String hello() {
        return "Привет, мир из Spring Boot!";
    }

    @GetMapping("/health")
    public String health() {
        return "✅ Статус: OK<br>" +
                "Время: " + LocalDateTime.now() + "<br>" +
                "Java версия: " + System.getProperty("java.version");
    }

    @GetMapping("/time")
    public String currentTime() {
        return "Текущее время: " + LocalDateTime.now();
    }
}