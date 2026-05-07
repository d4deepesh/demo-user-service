package com.example.demo.lazyinitialization;


import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

@Service
@Lazy
public class SlowService {
    public SlowService() {
        System.out.println("SlowService initialized...");
    }

    public String work() {
        return "SlowService working!";
    }
}


