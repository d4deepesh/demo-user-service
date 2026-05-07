package com.example.demo.controller;

import com.example.demo.model.AppDetailsConfig;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RelaxedBindingController {

    private final AppDetailsConfig config;

    public RelaxedBindingController(AppDetailsConfig config) {
        this.config = config;
    }

    @GetMapping("/config")
    public AppDetailsConfig getConfigValues() {
        return config;
    }
}