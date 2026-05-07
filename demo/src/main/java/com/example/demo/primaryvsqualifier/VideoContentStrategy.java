package com.example.demo.primaryvsqualifier;

import org.springframework.stereotype.Component;

@Component("videoContentStrategy") // Bean name becomes "videoContentStrategy"
public class VideoContentStrategy implements ContentStrategy {

    @Override
    public void postContent() {
        System.out.println("🎬 Posting Video Content");
    }
}
