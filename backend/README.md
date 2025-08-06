# Bank Management System - Backend

Spring Boot backend application for the Bank Management System.

## 🏗️ Architecture

This backend follows a layered architecture pattern:

- **Controller Layer**: REST API endpoints
- **Service Layer**: Business logic and validation
- **Repository Layer**: Data access and persistence
- **Model Layer**: JPA entities and DTOs
- **Exception Layer**: Global exception handling

## 🚀 Features

- ✅ RESTful APIs for customer management
- ✅ MySQL database integration with JPA/Hibernate
- ✅ Input validation with javax.validation
- ✅ Global exception handling
- ✅ Swagger API documentation
- ✅ CORS configuration
- ✅ Layered architecture
- ✅ Comprehensive error handling

## 🛠️ Prerequisites

- Java 11 or higher
- Maven 3.6 or higher
- MySQL 8.0 or higher

## 📦 Setup Instructions

### 1. Database Configuration

1. Start MySQL server
2. Update database credentials in `src/main/resources/application.properties`:

```properties
spring.datasource.username=your_username
spring.datasource.password=your_password
```

The database `bank_management` will be created automatically.

### 2. Build and Run

```bash
# Build the project
mvn clean install

# Run the application
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

### 3. API Documentation

Visit `http://localhost:8080/swagger-ui/` to view the Swagger documentation.

## 🎯 API Endpoints

| Method | Endpoint | Description | Request Body |
|--------|----------|-------------|--------------|
| GET | `/api/customers` | Get all customers | - |
| GET | `/api/customers/{id}` | Get customer by ID | - |
| POST | `/api/customers` | Create new customer | CustomerDTO |
| PUT | `/api/customers/{id}` | Update customer | CustomerDTO |
| DELETE | `/api/customers/{id}` | Delete customer | - |
| GET | `/api/customers/account-type/{type}` | Get customers by account type | - |

## 📊 Data Models

### Customer Entity

```java
@Entity
@Table(name = "customers")
public class Customer {
    private Long id;
    private String name;
    private String email;
    private String accountType;
    private BigDecimal balance;
    private LocalDateTime createdAt;
}
```

### CustomerDTO

```java
public class CustomerDTO {
    private Long id;
    private String name;
    private String email;
    private String accountType;
    private BigDecimal balance;
    private LocalDateTime createdAt;
}
```

## 🔧 Configuration

### Application Properties

Key configuration options in `application.properties`:

```properties
# Database
spring.datasource.url=jdbc:mysql://localhost:3306/bank_management
spring.datasource.username=root
spring.datasource.password=password

# JPA
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

# Server
server.port=8080

# Swagger
spring.mvc.pathmatch.matching-strategy=ant_path_matcher

# CORS
spring.web.cors.allowed-origins=http://localhost:3000
```

## 🧪 Testing

```bash
# Run all tests
mvn test

# Run specific test class
mvn test -Dtest=CustomerServiceTest

# Run with coverage
mvn test jacoco:report
```

## 📁 Project Structure

```
src/
├── main/
│   ├── java/com/bankmanagement/
│   │   ├── BankManagementApplication.java    # Main application class
│   │   ├── controller/
│   │   │   └── CustomerController.java       # REST endpoints
│   │   ├── service/
│   │   │   └── CustomerService.java          # Business logic
│   │   ├── repository/
│   │   │   └── CustomerRepository.java       # Data access
│   │   ├── model/
│   │   │   └── Customer.java                 # JPA entity
│   │   ├── dto/
│   │   │   └── CustomerDTO.java              # Data transfer object
│   │   ├── exception/
│   │   │   └── GlobalExceptionHandler.java   # Exception handling
│   │   └── config/
│   │       └── SwaggerConfig.java            # Swagger configuration
│   └── resources/
│       └── application.properties            # Configuration file
└── test/
    └── java/com/bankmanagement/
        └── [test classes]
```

## 🚀 Deployment

### JAR Deployment

```bash
# Build JAR
mvn clean package

# Run JAR
java -jar target/bank-management-system-0.0.1-SNAPSHOT.jar
```

### Docker Deployment

```dockerfile
FROM openjdk:11-jre-slim
COPY target/bank-management-system-0.0.1-SNAPSHOT.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app.jar"]
```

## 🔍 Monitoring

### Health Check

Visit `http://localhost:8080/actuator/health` for application health status.

### Logs

Application logs are configured to show:
- SQL queries (when `spring.jpa.show-sql=true`)
- Request/response details
- Error stack traces

## 🛡️ Security Considerations

- Input validation on all endpoints
- SQL injection prevention through JPA
- CORS configuration for frontend access
- Exception handling to prevent information leakage

## 🤝 Contributing

1. Follow the existing code structure
2. Add proper validation and error handling
3. Write unit tests for new features
4. Update API documentation
5. Follow Java coding conventions

## 📝 License

This project is licensed under the MIT License. 