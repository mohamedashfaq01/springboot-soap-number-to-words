# Spring Boot SOAP Number Conversion Service

A Spring Boot application that demonstrates SOAP web service integration for converting numbers to words using an external SOAP service.

## 🚀 Features

- **SOAP Web Service Integration**: Connects to external Number Conversion SOAP service
- **REST API**: Provides REST endpoints for number-to-words conversion
- **Web Interface**: Beautiful HTML interface for testing the service
- **Error Handling**: Comprehensive error handling and validation
- **Logging**: Detailed logging for debugging and monitoring
- **Health Check**: Service health monitoring endpoint

## 🛠️ Technology Stack

- **Spring Boot 3.4.8**
- **Java 21**
- **Maven**
- **JAX-WS** for SOAP client
- **Spring Web Services**
- **Lombok** for reducing boilerplate code

## 📋 Prerequisites

- Java 21 or higher
- Maven 3.6 or higher
- Internet connection (for SOAP service calls)

## 🚀 Quick Start

### 1. Clone and Navigate
```bash
cd springboot-soap
```

### 2. Build the Project
```bash
mvn clean compile
```

### 3. Run the Application
```bash
mvn spring-boot:run
```

### 4. Access the Application
- **Web Interface**: http://localhost:8080
- **REST API**: http://localhost:8080/api
- **Health Check**: http://localhost:8080/api/health

## 📚 API Endpoints

### Convert Number to Words
```
GET /api/number-to-words/{number}
```

**Example:**
```bash
curl http://localhost:8080/api/number-to-words/123
```

**Response:**
```json
{
  "number": 123,
  "words": "one hundred and twenty three",
  "status": "success"
}
```

### Health Check
```
GET /api/health
```

**Response:**
```json
{
  "status": "UP",
  "service": "Number Conversion Service"
}
```

### Service Information
```
GET /api/
```

**Response:**
```json
{
  "service": "Number Conversion Web Service",
  "description": "Converts numbers to words using SOAP web service",
  "endpoints": {
    "convert": "/api/number-to-words/{number}",
    "health": "/api/health"
  },
  "example": "/api/number-to-words/123"
}
```

## 🔧 Configuration

### Application Properties
```properties
spring.application.name=demo
server.port=8080

# Logging configuration
logging.level.com.example.numberconversion=DEBUG
logging.level.org.springframework.ws=DEBUG

# SOAP Web Service configuration
spring.webservices.wsdl-locations=classpath:wsdl/NumberConversion.wsdl
```

### WSDL Configuration
The application uses a local WSDL file located at:
```
src/main/resources/wsdl/NumberConversion.wsdl
```

## 🏗️ Project Structure

```
springboot-soap/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/example/numberconversion/
│   │   │       ├── client/
│   │   │       │   └── NumberConversionClient.java
│   │   │       ├── controller/
│   │   │       │   └── NumberConversionController.java
│   │   │       └── DemoApplication.java
│   │   └── resources/
│   │       ├── static/
│   │       │   └── index.html
│   │       ├── wsdl/
│   │       │   └── NumberConversion.wsdl
│   │       └── application.properties
│   └── test/
└── pom.xml
```

## 🔍 Key Components

### 1. NumberConversionClient
- SOAP client implementation
- Connects to external Number Conversion web service
- Handles number-to-words conversion
- Includes comprehensive error handling and logging

### 2. NumberConversionController
- REST API endpoints
- Input validation
- Error handling
- JSON response formatting

### 3. Web Interface (index.html)
- User-friendly web interface
- Real-time number conversion
- Example numbers for testing
- Responsive design

## 🧪 Testing

### Using cURL
```bash
# Test number conversion
curl http://localhost:8080/api/number-to-words/123

# Test health check
curl http://localhost:8080/api/health

# Test service info
curl http://localhost:8080/api/
```

### Using Web Interface
1. Open http://localhost:8080 in your browser
2. Enter a number in the input field
3. Click "Convert to Words" or press Enter
4. View the result

### Example Numbers to Test
- 123 → "one hundred and twenty three"
- 1000 → "one thousand"
- 999999 → "nine hundred and ninety nine thousand nine hundred and ninety nine"
- 2024 → "two thousand and twenty four"

## 🐛 Troubleshooting

### Common Issues

1. **Compilation Errors**
   - Ensure Java 21 is installed and set as JAVA_HOME
   - Run `mvn clean compile` to regenerate SOAP classes

2. **SOAP Connection Issues**
   - Check internet connection
   - Verify the external SOAP service is accessible
   - Check logs for detailed error messages

3. **Port Already in Use**
   - Change the port in `application.properties`
   - Or kill the process using port 8080

### Logs
Enable debug logging by setting in `application.properties`:
```properties
logging.level.com.example.numberconversion=DEBUG
logging.level.org.springframework.ws=DEBUG
```

## 📝 Development Notes

### SOAP Class Generation
The application uses Maven's `jaxws-maven-plugin` to generate SOAP client classes from the WSDL file during compilation.

### Error Handling
- Input validation for negative numbers
- SOAP service error handling
- Network error handling
- Proper HTTP status codes

### Performance
- SOAP client is initialized once and reused
- Connection pooling for SOAP calls
- Efficient error handling

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests if applicable
5. Submit a pull request

## 📄 License

This project is for educational purposes and demonstrates SOAP web service integration with Spring Boot.

## 🙏 Acknowledgments

- External SOAP service provided by dataaccess.com
- Spring Boot framework
- JAX-WS for SOAP client implementation
