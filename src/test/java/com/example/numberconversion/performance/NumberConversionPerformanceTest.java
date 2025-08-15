package com.example.numberconversion.performance;

import com.example.numberconversion.client.NumberConversionClient;
import com.example.numberconversion.controller.NumberConversionController;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class NumberConversionPerformanceTest {

    @Mock
    private NumberConversionClient client;

    @InjectMocks
    private NumberConversionController controller;

    @Test
    void convertToWords_ConcurrentRequests_HandlesLoad() throws Exception {
        // Arrange
        when(client.convertNumberToWords(anyLong())).thenReturn("test response");
        
        int numberOfThreads = 10;
        int requestsPerThread = 100;
        ExecutorService executor = Executors.newFixedThreadPool(numberOfThreads);

        // Act
        long startTime = System.currentTimeMillis();
        
        CompletableFuture<?>[] futures = new CompletableFuture[numberOfThreads * requestsPerThread];
        int index = 0;
        
        for (int i = 0; i < numberOfThreads; i++) {
            for (int j = 0; j < requestsPerThread; j++) {
                final long number = i * requestsPerThread + j;
                futures[index++] = CompletableFuture.runAsync(() -> {
                    ResponseEntity<Map<String, Object>> response = controller.convertToWords(number);
                    assertNotNull(response);
                    assertEquals(HttpStatus.OK, response.getStatusCode());
                }, executor);
            }
        }

        // Wait for all requests to complete
        CompletableFuture.allOf(futures).get(30, TimeUnit.SECONDS);
        
        long endTime = System.currentTimeMillis();
        long totalTime = endTime - startTime;

        // Assert
        assertTrue(totalTime < 5000, "Performance test should complete within 5 seconds");
        
        executor.shutdown();
        assertTrue(executor.awaitTermination(10, TimeUnit.SECONDS));
    }

    @Test
    void convertToWords_ResponseTime_WithinAcceptableRange() {
        // Arrange
        when(client.convertNumberToWords(123L)).thenReturn("one hundred and twenty three");

        // Act
        long startTime = System.nanoTime();
        ResponseEntity<Map<String, Object>> response = controller.convertToWords(123L);
        long endTime = System.nanoTime();
        
        long responseTimeMs = (endTime - startTime) / 1_000_000; // Convert to milliseconds

        // Assert
        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertTrue(responseTimeMs < 100, "Response time should be less than 100ms");
    }
}
