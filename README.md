# Spring Boot SOAP Number Conversion Service

A Spring Boot application that converts numbers to words using external SOAP web service integration.

## 🚀 Quick Start

```bash
# Build & Run
mvn clean compile
mvn spring-boot:run

# Access
Web UI: http://localhost:8080
API: http://localhost:8080/api
```

## �� Features

- **SOAP Integration**: Connects to external Number Conversion service
- **REST API**: `/api/number-to-words/{number}` endpoint
- **Web Interface**: User-friendly HTML UI
- **Error Handling**: Input validation & comprehensive error responses
- **Health Monitoring**: `/api/health` endpoint
- **Comprehensive Testing**: Unit, integration, and performance tests
- **CORS Support**: Cross-origin requests enabled
- **Logging**: Detailed debug logging for troubleshooting
- **Maven Plugin**: Automatic SOAP class generation from WSDL

## 🛠️ Tech Stack

- **Spring Boot 3.4.8** + **Java 21**
- **JAX-WS** for SOAP client
- **Maven** for build management
- **JUnit 5** + **Mockito** for testing
- **Lombok** for reducing boilerplate code
- **JaCoCo** for code coverage reporting

## 📚 API Endpoints

| Endpoint | Method | Description |
|----------|--------|-------------|
| `/api/number-to-words/{number}` | GET | Convert number to words |
| `/api/health` | GET | Service health check |
| `/api/` | GET | Service information |

**Example:**
```bash
curl http://localhost:8080/api/number-to-words/123
# Response: {"number": 123, "words": "one hundred and twenty three", "status": "success"}
```

## ��️ Project Structure

```
src/
├── main/java/com/example/numberconversion/
│   ├── client/NumberConversionClient.java      # SOAP client
│   ├── controller/NumberConversionController.java  # REST API
│   └── DemoApplication.java                    # Main class
├── main/resources/
│   ├── wsdl/NumberConversion.wsdl              # SOAP definition
│   ├── static/index.html                       # Web interface
│   └── application.properties                  # Configuration
└── test/                                       # Comprehensive test suite
    ├── controller/                             # Controller tests
    ├── client/                                 # Client tests
    ├── web/                                    # Web layer tests
    ├── integration/                            # Integration tests
    ├── performance/                            # Performance tests
    └── util/                                   # Test utilities
```

## �� Testing

```bash
# Run all tests
mvn test

# Run with coverage
mvn test jacoco:report

# Test categories
mvn test -Dtest=*ControllerTest
mvn test -Dtest=*IntegrationTest
mvn test -Dtest=*WebLayerTest
mvn test -Dtest=*PerformanceTest

# Run test suite
mvn test -Dtest=NumberConversionTestSuite
```

**Test Coverage:**
- ✅ Unit tests for all components
- ✅ Integration tests with REST API
- ✅ Web layer tests with MockMvc
- ✅ Performance tests with concurrent requests
- ✅ Parameterized tests for edge cases
- ✅ Error handling tests
- ✅ Boundary value testing

## ⚙️ Configuration

```properties
# application.properties
spring.application.name=demo
server.port=8080
logging.level.com.example.numberconversion=DEBUG
logging.level.org.springframework.ws=DEBUG
spring.webservices.wsdl-locations=classpath:wsdl/NumberConversion.wsdl
```

## 🔧 Maven Configuration

**Key Dependencies:**
- `spring-boot-starter-web-services`
- `jaxws-rt` for SOAP runtime
- `junit-jupiter-params` for parameterized tests
- `junit-platform-suite` for test suites

**Plugins:**
- `jaxws-maven-plugin` for SOAP class generation
- `jacoco-maven-plugin` for coverage reporting

## �� Troubleshooting

| Issue | Solution |
|-------|----------|
| Compilation errors | `mvn clean compile` |
| SOAP connection fails | Check internet connection |
| Port in use | Change `server.port` in properties |
| Tests fail | Ensure Java 21 and Maven 3.6+ |
| WSDL import fails | Verify WSDL file location |
| Generated classes missing | Run `mvn clean compile` |

## �� Key Components

1. **NumberConversionClient**: SOAP service integration with error handling and logging
2. **NumberConversionController**: REST API with validation, CORS, and JSON responses
3. **Web Interface**: Responsive HTML UI with JavaScript for real-time testing
4. **Test Suite**: Comprehensive coverage with multiple test types and scenarios

## 📊 Error Handling

- **Input Validation**: Negative numbers return 400 Bad Request
- **SOAP Errors**: Network issues return 500 Internal Server Error
- **JSON Responses**: Structured error messages with details
- **Logging**: Detailed error logging for debugging

## 🚀 Performance Features

- **Connection Pooling**: SOAP client reuse
- **Error Recovery**: Graceful handling of service failures
- **Response Caching**: Efficient request processing
- **Concurrent Testing**: Performance tests with multiple threads

## �� Example Usage

```bash
# Test numbers
123 → "one hundred and twenty three"
1000 → "one thousand"
999999 → "nine hundred and ninety nine thousand nine hundred and ninety nine"
2024 → "two thousand and twenty four"

# Error cases
-123 → {"error": "Number must be positive", "message": "Please provide a positive number"}
```

## 🌐 External Dependencies

- **SOAP Service**: https://www.dataaccess.com/webservicesserver/NumberConversion.wso
- **WSDL**: Local copy for offline development
- **Internet**: Required for SOAP service calls

## 📄 License

Educational project demonstrating SOAP web service integration with Spring Boot.