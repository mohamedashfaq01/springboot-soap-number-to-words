
package com.example.numberconversion;

import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;
import org.junit.platform.suite.api.SuiteDisplayName;

@Suite
@SuiteDisplayName("Number Conversion Service Test Suite")
@SelectClasses({
    DemoApplicationTests.class,
    com.example.numberconversion.controller.NumberConversionControllerTest.class,
    com.example.numberconversion.controller.NumberConversionControllerParameterizedTest.class,
    com.example.numberconversion.client.NumberConversionClientTest.class,
    com.example.numberconversion.web.NumberConversionWebLayerTest.class,
    com.example.numberconversion.integration.NumberConversionIntegrationTest.class,
    com.example.numberconversion.performance.NumberConversionPerformanceTest.class
})
public class NumberConversionTestSuite {
    // This class serves as a test suite to run all tests together
}
