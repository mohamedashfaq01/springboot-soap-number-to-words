package com.example.numberconversion.web;

import com.example.numberconversion.client.NumberConversionClient;
import com.example.numberconversion.controller.NumberConversionController;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(NumberConversionController.class)
public class NumberConversionWebLayerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private NumberConversionClient client;

    @Test
    void convertToWords_Success() throws Exception {
        // Arrange
        when(client.convertNumberToWords(123L)).thenReturn("one hundred and twenty three");

        // Act & Assert
        mockMvc.perform(get("/api/number-to-words/123")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.number").value(123))
                .andExpect(jsonPath("$.words").value("one hundred and twenty three"))
                .andExpect(jsonPath("$.status").value("success"));
    }

    @Test
    void convertToWords_NegativeNumber_ReturnsBadRequest() throws Exception {
        // Act & Assert
        mockMvc.perform(get("/api/number-to-words/-123")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.error").value("Number must be positive"))
                .andExpect(jsonPath("$.message").value("Please provide a positive number"));
    }

    @Test
    void convertToWords_ClientException_ReturnsInternalServerError() throws Exception {
        // Arrange
        when(client.convertNumberToWords(anyLong())).thenThrow(new RuntimeException("SOAP service error"));

        // Act & Assert
        mockMvc.perform(get("/api/number-to-words/123")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isInternalServerError())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.error").value("Conversion failed"))
                .andExpect(jsonPath("$.message").value("SOAP service error"));
    }

    @Test
    void health_ReturnsOk() throws Exception {
        // Act & Assert
        mockMvc.perform(get("/api/health")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.status").value("UP"))
                .andExpect(jsonPath("$.service").value("Number Conversion Service"));
    }

    @Test
    void getInfo_ReturnsServiceInfo() throws Exception {
        // Act & Assert
        mockMvc.perform(get("/api/")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.service").value("Number Conversion Web Service"))
                .andExpect(jsonPath("$.description").value("Converts numbers to words using SOAP web service"))
                .andExpect(jsonPath("$.example").value("/api/number-to-words/123"))
                .andExpect(jsonPath("$.endpoints.convert").value("/api/number-to-words/{number}"))
                .andExpect(jsonPath("$.endpoints.health").value("/api/health"));
    }

    @Test
    void convertToWords_Zero_ReturnsSuccess() throws Exception {
        // Arrange
        when(client.convertNumberToWords(0L)).thenReturn("zero");

        // Act & Assert
        mockMvc.perform(get("/api/number-to-words/0")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.number").value(0))
                .andExpect(jsonPath("$.words").value("zero"))
                .andExpect(jsonPath("$.status").value("success"));
    }

    @Test
    void convertToWords_LargeNumber_ReturnsSuccess() throws Exception {
        // Arrange
        String expectedWords = "nine hundred and ninety nine thousand nine hundred and ninety nine";
        when(client.convertNumberToWords(999999L)).thenReturn(expectedWords);

        // Act & Assert
        mockMvc.perform(get("/api/number-to-words/999999")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.number").value(999999))
                .andExpect(jsonPath("$.words").value(expectedWords))
                .andExpect(jsonPath("$.status").value("success"));
    }
}
