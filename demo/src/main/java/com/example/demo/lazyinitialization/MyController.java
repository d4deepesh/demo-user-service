package com.example.demo.lazyinitialization;

import org.springframework.context.annotation.Lazy;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MyController {
    private final SlowService slowService;

    public MyController(@Lazy SlowService slowService) {
        this.slowService = slowService;
    }

    @GetMapping("/lazy")
    public String callSlow(){
        return slowService.work();
    }
}
