package com.example.demo;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class AppStartupLogger implements CommandLineRunner {

    @Value("${app.name}")
    private String appName;

    @Value("${app.version}")
    private String version;

    @Value("${app.max-users}")
    private int maxUsers;

    @Override
    public void run(String... args) {
        System.out.println("🚀 Application Starting...");
        System.out.println("Name: " + appName);
        System.out.println("Version: " + version);
        System.out.println("Max Users: " + maxUsers);
    }
}
