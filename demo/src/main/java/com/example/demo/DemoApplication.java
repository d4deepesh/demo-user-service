package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@EnableCaching
@SpringBootApplication
public class DemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);


    }

}

/*
What it does

@SpringBootApplication = @Configuration + @EnableAutoConfiguration + @ComponentScan.

SpringApplication.run() starts the whole Spring Boot app: builds ApplicationContext, triggers auto-config, starts embedded server, and runs bean lifecycle.

Why kept at root package
So @ComponentScan discovers controllers, services, repositories automatically.
 */