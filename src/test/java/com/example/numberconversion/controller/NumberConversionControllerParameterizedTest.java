package com.example.numberconversion.controller;

import com.example.numberconversion.client.NumberConversionClient;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class NumberConversionControllerParameterizedTest {

    @Mock
    private NumberConversionClient client;

    @InjectMocks
    private NumberConversionController controller;

    @ParameterizedTest
    @CsvSource({
        "0, zero",
        "1, one", 
        "10, ten",
        "100, one hundred",
        "123, one hundred and twenty three",
        "1000, one thousand",
        "999999, nine hundred and ninety nine thousand nine hundred and ninety nine"
    })
    void convertToWords_ValidNumbers_ReturnsSuccess(long number, String expectedWords) {
        // Arrange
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
    }

    @ParameterizedTest
    @ValueSource(longs = {-1, -100, -999999})
    void convertToWords_NegativeNumbers_ReturnsBadRequest(long negativeNumber) {
        // Act
        ResponseEntity<Map<String, Object>> response = controller.convertToWords(negativeNumber);

        // Assert
        assertNotNull(response);
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertNotNull(response.getBody());
        
        Map<String, Object> body = response.getBody();
        assertEquals("Number must be positive", body.get("error"));
        assertEquals("Please provide a positive number", body.get("message"));
    }

    @ParameterizedTest
    @ValueSource(longs = {0, 1, 999, 1000, 999999, 1000000})
    void convertToWords_BoundaryNumbers_ReturnsSuccess(long number) {
        // Arrange
        String expectedWords = "test response for " + number;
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
    }
}
