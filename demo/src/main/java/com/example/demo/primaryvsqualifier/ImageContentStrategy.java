package com.example.demo.primaryvsqualifier;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component("imageContentStrategy") // Bean name becomes "imageContentStrategy"
@Primary
public class ImageContentStrategy implements ContentStrategy{
    @Override
    public void postContent() {
        System.out.println("📸 Posting Image Content");

    }
}
