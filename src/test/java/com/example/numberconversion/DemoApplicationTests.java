package com.example.numberconversion;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest
@ActiveProfiles("test")
public class DemoApplicationTests {

    @Test
    void contextLoads() {
        // This test verifies that the Spring application context loads successfully
        // If there are any configuration issues, this test will fail
    }

    @Test
    void mainMethodStartsApplication() {
        // Test that the main method can be called without throwing exceptions
        String[] args = {};
        DemoApplication.main(args);
        // If the application starts successfully, this test passes
    }
}
