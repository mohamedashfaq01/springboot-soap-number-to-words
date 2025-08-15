package com.example.numberconversion.util;

import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.ArgumentsProvider;

import java.util.stream.Stream;

public class TestDataProvider implements ArgumentsProvider {

    @Override
    public Stream<? extends Arguments> provideArguments(ExtensionContext context) throws Exception {
        return Stream.of(
            Arguments.of(0L, "zero"),
            Arguments.of(1L, "one"),
            Arguments.of(10L, "ten"),
            Arguments.of(100L, "one hundred"),
            Arguments.of(123L, "one hundred and twenty three"),
            Arguments.of(1000L, "one thousand"),
            Arguments.of(999999L, "nine hundred and ninety nine thousand nine hundred and ninety nine")
        );
    }

    public static Stream<Long> invalidNumbers() {
        return Stream.of(
            -1L,
            -100L,
            -999999L,
            Long.MIN_VALUE
        );
    }

    public static Stream<Long> boundaryNumbers() {
        return Stream.of(
            0L,
            1L,
            999L,
            1000L,
            999999L,
            1000000L,
            Long.MAX_VALUE
        );
    }
}
