package com.example.demo.controller;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
public class Resilience4jController {

    private final RestTemplate restTemplate;

    public Resilience4jController(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @GetMapping("/circuit-breaker")
    @CircuitBreaker(
            name = "CircuitBreakerDemoService",
            fallbackMethod = "getErrorCircuit"
    )
    public String home() {
        System.out.println("Inside circuit breaker");
        return restTemplate.getForObject(
                "http://localhost:8081/test",
                String.class
        );
    }

    // Fallback method
    public String getErrorCircuit(Throwable throwable) {
        return "Circuit Breaker Fallback Response";
    }

    @GetMapping("/retry-demo")
    @Retry(name = "retryApiDemo", fallbackMethod = "fallbackAfterRetry")
    public String retryApi() {
        System.out.println("inside retry demo");
        String response = restTemplate.getForObject(
                "http://localhost:8081/testRetry", String.class);
        return response;
    }

    public String fallbackAfterRetry(Throwable t) {
        System.out.println("Fallback called due to: " + t.getClass().getSimpleName());
        return "Retry fallback response";
    }
}

