package com.example.numberconversion.controller;

import com.example.numberconversion.client.NumberConversionClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class NumberConversionController {

    private final NumberConversionClient client;

    public NumberConversionController(NumberConversionClient client) {
        this.client = client;
    }

    @GetMapping("/number-to-words/{number}")
    public ResponseEntity<Map<String, Object>> convertToWords(@PathVariable long number) {
        try {
            if (number < 0) {
                Map<String, Object> errorResponse = new HashMap<>();
                errorResponse.put("error", "Number must be positive");
                errorResponse.put("message", "Please provide a positive number");
                return ResponseEntity.badRequest().body(errorResponse);
            }
            
            String result = client.convertNumberToWords(number);
            Map<String, Object> response = new HashMap<>();
            response.put("number", number);
            response.put("words", result);
            response.put("status", "success");
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("error", "Conversion failed");
            errorResponse.put("message", e.getMessage());
            return ResponseEntity.internalServerError().body(errorResponse);
        }
    }

    @GetMapping("/health")
    public ResponseEntity<Map<String, String>> health() {
        Map<String, String> response = new HashMap<>();
        response.put("status", "UP");
        response.put("service", "Number Conversion Service");
        return ResponseEntity.ok(response);
    }

    @GetMapping("/")
    public ResponseEntity<Map<String, Object>> getInfo() {
        Map<String, Object> response = new HashMap<>();
        response.put("service", "Number Conversion Web Service");
        response.put("description", "Converts numbers to words using SOAP web service");
        response.put("endpoints", Map.of(
            "convert", "/api/number-to-words/{number}",
            "health", "/api/health"
        ));
        response.put("example", "/api/number-to-words/123");
        return ResponseEntity.ok(response);
    }
}
