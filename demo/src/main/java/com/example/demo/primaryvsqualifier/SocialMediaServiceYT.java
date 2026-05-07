package com.example.demo.primaryvsqualifier;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

/**
 * Service that relies on a ContentStrategy.
 * We inject a specific implementation using @Qualifier.
 */
@Service
public class SocialMediaServiceYT {

    private final ContentStrategy contentStrategy;
    
    public SocialMediaServiceYT(@Qualifier("videoContentStrategy") ContentStrategy contentStrategy) {
        this.contentStrategy = contentStrategy;
    }

    public void post() {
        contentStrategy.postContent();
    }
}