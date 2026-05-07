package com.example.demo;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;

@Component
public class AppLogger {

    @PostConstruct
    public void init() {
        System.out.println("👉 Bean Created: AppLogger initialized");
    }

    @PreDestroy
    public void destroy() {
        System.out.println("👋 Bean Destroyed: AppLogger destroyed");
    }
}
