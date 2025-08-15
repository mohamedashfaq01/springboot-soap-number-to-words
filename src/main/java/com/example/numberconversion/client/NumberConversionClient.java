package com.example.numberconversion.client;

import com.example.numberconversion.generated.NumberConversion;
import com.example.numberconversion.generated.NumberConversionSoapType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.math.BigInteger;

@Component
public class NumberConversionClient {

    private static final Logger logger = LoggerFactory.getLogger(NumberConversionClient.class);
    private final NumberConversionSoapType soap;

    public NumberConversionClient() {
        NumberConversion service = new NumberConversion();
        soap = service.getNumberConversionSoap();
        logger.info("NumberConversionClient initialized successfully");
    }

    public String convertNumberToWords(long number) {
        try {
            logger.debug("Converting number to words: {}", number);
            
            // Convert long to BigInteger:
            BigInteger bigIntegerNumber = BigInteger.valueOf(number);
            String response = soap.numberToWords(bigIntegerNumber);
            
            logger.info("Successfully converted {} to words: {}", number, response);
            return response;
        } catch (Exception e) {
            logger.error("Error converting number {} to words: {}", number, e.getMessage(), e);
            throw new RuntimeException("Failed to convert number to words: " + e.getMessage(), e);
        }
    }
}
