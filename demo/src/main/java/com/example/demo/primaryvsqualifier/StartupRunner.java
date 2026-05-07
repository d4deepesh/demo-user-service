package com.example.demo.primaryvsqualifier;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/**
 * Runs once the Spring Boot application context is fully initialized.
 * Triggers the posting logic to demonstrate DI and strategy selection.
 */
@Component
public class StartupRunner implements CommandLineRunner {

    private final SocialMediaService socialMediaService;
    private final SocialMediaServiceYT socialMediaServiceYT;

    public StartupRunner(SocialMediaService socialMediaService, SocialMediaServiceYT socialMediaServiceYT) {
        this.socialMediaService = socialMediaService;
        this.socialMediaServiceYT = socialMediaServiceYT;
    }

    @Override
    public void run(String... args) {
        System.out.println("🚀 App Started — Posting Content:");
        socialMediaService.post();
        socialMediaServiceYT.post();
    }
}


