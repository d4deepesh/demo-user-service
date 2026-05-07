package com.example.demo.primaryvsqualifier;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

/**
 * Service that relies on a ContentStrategy.
 * We inject a specific implementation using @Qualifier.
 */
@Service
public class SocialMediaService {

    private final ContentStrategy contentStrategy;

    public SocialMediaService(ContentStrategy contentStrategy) {
        this.contentStrategy = contentStrategy;
    }

    public void post() {
        contentStrategy.postContent();
    }
}

