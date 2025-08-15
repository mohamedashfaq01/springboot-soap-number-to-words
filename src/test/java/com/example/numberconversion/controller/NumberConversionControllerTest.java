package com.example.numberconversion.controller;

import com.example.numberconversion.client.NumberConversionClient;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class NumberConversionControllerTest {

    @Mock
    private NumberConversionClient client;

    @InjectMocks
    private NumberConversionController controller;

    @Test
    void convertToWords_Success() {
        // Arrange
        long number = 123;
        String expectedWords = "one hundred and twenty three";
        when(client.convertNumberToWords(number)).thenReturn(expectedWords);

        // Act
        ResponseEntity<Map<String, Object>> response = controller.convertToWords(number);

        // Assert
        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        
        Map<String, Object> body = response.getBody();
        assertEquals(number, body.get("number"));
        assertEquals(expectedWords, body.get("words"));
        assertEquals("success", body.get("status"));
        
        verify(client, times(1)).convertNumberToWords(number);
    }

    @Test
    void convertToWords_NegativeNumber_ReturnsBadRequest() {
        // Arrange
        long negativeNumber = -123;

        // Act
        ResponseEntity<Map<String, Object>> response = controller.convertToWords(negativeNumber);

        // Assert
        assertNotNull(response);
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertNotNull(response.getBody());
        
        Map<String, Object> body = response.getBody();
        assertEquals("Number must be positive", body.get("error"));
        assertEquals("Please provide a positive number", body.get("message"));
        
        verify(client, never()).convertNumberToWords(anyLong());
    }

    @Test
    void convertToWords_Zero_ReturnsSuccess() {
        // Arrange
        long number = 0;
        String expectedWords = "zero";
        when(client.convertNumberToWords(number)).thenReturn(expectedWords);

        // Act
        ResponseEntity<Map<String, Object>> response = controller.convertToWords(number);

        // Assert
        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        
        Map<String, Object> body = response.getBody();
        assertEquals(number, body.get("number"));
        assertEquals(expectedWords, body.get("words"));
        assertEquals("success", body.get("status"));
        
        verify(client, times(1)).convertNumberToWords(number);
    }

    @Test
    void convertToWords_LargeNumber_ReturnsSuccess() {
        // Arrange
        long number = 999999;
        String expectedWords = "nine hundred and ninety nine thousand nine hundred and ninety nine";
        when(client.convertNumberToWords(number)).thenReturn(expectedWords);

        // Act
        ResponseEntity<Map<String, Object>> response = controller.convertToWords(number);

        // Assert
        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        
        Map<String, Object> body = response.getBody();
        assertEquals(number, body.get("number"));
        assertEquals(expectedWords, body.get("words"));
        assertEquals("success", body.get("status"));
        
        verify(client, times(1)).convertNumberToWords(number);
    }

    @Test
    void convertToWords_ClientThrowsException_ReturnsInternalServerError() {
        // Arrange
        long number = 123;
        String errorMessage = "SOAP service unavailable";
        when(client.convertNumberToWords(number)).thenThrow(new RuntimeException(errorMessage));

        // Act
        ResponseEntity<Map<String, Object>> response = controller.convertToWords(number);

        // Assert
        assertNotNull(response);
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        assertNotNull(response.getBody());
        
        Map<String, Object> body = response.getBody();
        assertEquals("Conversion failed", body.get("error"));
        assertEquals(errorMessage, body.get("message"));
        
        verify(client, times(1)).convertNumberToWords(number);
    }

    @Test
    void health_ReturnsOkStatus() {
        // Act
        ResponseEntity<Map<String, String>> response = controller.health();

        // Assert
        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        
        Map<String, String> body = response.getBody();
        assertEquals("UP", body.get("status"));
        assertEquals("Number Conversion Service", body.get("service"));
    }

    @Test
    void getInfo_ReturnsServiceInformation() {
        // Act
        ResponseEntity<Map<String, Object>> response = controller.getInfo();

        // Assert
        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        
        Map<String, Object> body = response.getBody();
        assertEquals("Number Conversion Web Service", body.get("service"));
        assertEquals("Converts numbers to words using SOAP web service", body.get("description"));
        assertEquals("/api/number-to-words/123", body.get("example"));
        
        @SuppressWarnings("unchecked")
        Map<String, String> endpoints = (Map<String, String>) body.get("endpoints");
        assertNotNull(endpoints);
        assertEquals("/api/number-to-words/{number}", endpoints.get("convert"));
        assertEquals("/api/health", endpoints.get("health"));
    }
}
