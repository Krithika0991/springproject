package com.example.demo.config;

import com.example.demo.service.LoggerService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    public LoggerService loggerService() {
        return new LoggerService();
    }
    }
