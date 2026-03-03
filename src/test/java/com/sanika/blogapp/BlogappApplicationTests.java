package com.sanika.blogapp;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest
@ActiveProfiles("test") // Use in-memory DB for testing
class BlogappApplicationTests {

    @Test
    void contextLoads() {
        // Empty test just to check if Spring context loads
    }

}