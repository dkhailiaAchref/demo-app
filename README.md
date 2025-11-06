# Spring Boot Secure REST API

A production-ready Spring Boot application with JWT authentication, role-based authorization, and comprehensive API documentation. This project follows best practices for building secure and scalable RESTful APIs.

## 🚀 Features

### 🔐 Security
- **JWT Authentication** - Secure token-based authentication
- **Role-Based Access Control** - Fine-grained authorization with roles and permissions
- **Input Validation** - Bean Validation with custom error messages
- **CORS Support** - Configurable CORS policy

### 🏗️ Architecture
- **Layered Architecture** - Clear separation of concerns with Controller, Service, and Repository layers
- **Domain-Driven Design** - Focus on core domain and domain logic
- **Hexagonal Architecture** - Decoupled business logic from external concerns
- **Dependency Injection** - Loose coupling between components
- **Clean Code** - Follows SOLID principles and clean code practices

### 🛠️ Development & Operations
- **OpenAPI 3.0** - Interactive API documentation with Swagger UI
- **Database Migrations** - Versioned database schema using Flyway
- **JPA & Hibernate** - Robust ORM for data access
- **RESTful API** - Clean, resource-oriented API design
- **Global Exception Handling** - Consistent error responses
- **Logging** - Comprehensive logging with SLF4J
- **Actuator** - Production-ready monitoring endpoints
- **Maven** - Dependency and build management

### 🧪 Testing
- **Testcontainers** - Integration testing with real database instances
- **Test Coverage** - Comprehensive test suite with JUnit 5 and Mockito
- **Isolated Testing** - Independent test execution with clean state

### 💾 Database
- **H2 Database** - In-memory database for development with H2 Console
- **PostgreSQL** - Production-ready database support

## 📦 Prerequisites

- Java 17 or higher
- Maven 3.6.3 or higher
- Docker (required for Testcontainers)
- H2 Database (in-memory, no installation required)
- PostgreSQL (for production, optional for development with H2)

## 🛠️ Installation & Setup

1. **Clone the repository**
   ```bash
   git clone https://github.com/yourusername/spring-boot-secure-api.git
   cd spring-boot-secure-api
   ```

2. **Build the application**
   ```bash
   mvn clean install
   ```

3. **Run the application**
   ```bash
   mvn spring-boot:run
   ```

4. **Access the application**
   - API Base URL: `http://localhost:8080/api`
   - H2 Console: `http://localhost:8080/api/h2-console`
     - JDBC URL: `jdbc:h2:mem:demo-db`
     - Username: `sa`
     - Password: `password`
   - Swagger UI: `http://localhost:8080/api/swagger-ui.html`
   - API Docs: `http://localhost:8080/api/v3/api-docs`
   - Swagger Config: `http://localhost:8080/api/v3/api-docs/swagger-config`

## 🔐 JWT Authentication

The API uses JWT (JSON Web Tokens) for stateless authentication. 

### Authentication Flow

1. **Login** to get a JWT token:
   ```http
   POST /api/v1/auth/signin
   Content-Type: application/json
   
   {
     "username": "admin",
     "password": "admin"
   }
   ```

2. **Include the token** in subsequent requests:
   ```
   Authorization: Bearer your-jwt-token
   ```

### Default Users

- **Admin User**
  - Username: `admin`
  - Password: `admin`
  - Roles: `ROLE_ADMIN`, `ROLE_USER`
  - Automatically created on application startup

### Token Configuration

- **Secret Key**: 256-bit secret (configured in `application.properties`)
- **Expiration**: 24 hours (configurable)
- **Algorithm**: HS256
- **Issuer**: demo-app

### Security Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST   | /api/v1/auth/signin | Authenticate and get JWT token |
| POST   | /api/v1/auth/signup | Register new user (Admin only) |
| GET    | /api/v1/auth/me | Get current user info |

## 📚 API Endpoints

### Authentication
- `POST /api/v1/auth/signin` - Authenticate user and get JWT token
- `POST /api/v1/auth/signup` - Register a new user

### Users
- `GET /api/v1/users` - Get all users (Admin only)
- `GET /api/v1/users/{id}` - Get user by ID
- `PUT /api/v1/users/{id}` - Update user
- `DELETE /api/v1/users/{id}` - Delete user (Admin only)

### Health Check
- `GET /api/health` - Application health status

## 🧪 Testing with Testcontainers and Karate

The project includes Testcontainers and Karate for integration testing, providing real database instances in Docker containers and powerful API testing capabilities.

### Running Tests

1. Ensure Docker is running on your system
2. Run all tests:
   ```bash
   mvn test
   ```
3. Run only Karate tests:
   ```bash
   mvn test -Dtest=KarateTestRunner
   ```
4. Run a specific feature:
   ```bash
   mvn test -Dtest=KarateTestRunner -Dkarate.options="classpath:com/example/demo/features/health/health-check.feature"
   ```

### Test Configuration

- Testcontainers manages database container lifecycle
- Each test class gets a fresh database instance
- Database schema is automatically applied using Flyway
- Karate features are located in `src/test/java/com/example/demo/features`
- Test data is isolated between test methods

### API Testing with Karate

Example test scenario (health check):

```gherkin
Feature: Health Check API

  Background:
    * configure ssl = true
    * url 'http://localhost:8080/api/v1/auth'
    * def login = call read('classpath:com/example/demo/features/common/auth.feature@login')
    * def authToken = login.response.token
    * headers { Authorization: '#(authToken)' }

  Scenario: Check health endpoint with authentication
    When method GET '/health'
    Then status 200
    And match response.status == 'UP'
```

## 🏗️ Project Structure

```
src/
├── main/
│   └── java/com/example/demo/
│       ├── config/                   # Configuration classes
│       ├── controller/               # REST controllers
│       │   ├── auth/                # Authentication endpoints
│       │   └── api/                 # Versioned API endpoints
│       ├── model/                   # Domain models
│       │   ├── entity/              # JPA entities
│       │   └── enums/               # Enumerations
│       ├── repository/              # Data access layer
│       ├── security/                # Security configuration
│       │   ├── jwt/                 # JWT components
│       │   └── services/            # User details service
│       └── service/                 # Business logic
│           ├── impl/                # Service implementations
└── test/
    └── java/com/example/demo/
        ├── config/                  # Test configurations
        ├── repository/              # Repository tests
        └── service/                 # Service layer tests
```
│   └── dto/                 # Data Transfer Objects
├── exception/               # Exception handling
└── DemoApplication.java     # Application entry point
```

## 🧪 Testing

Run tests with:
```bash
mvn test
```

### Test Coverage
Generate test coverage report with JaCoCo:
```bash
mvn clean test jacoco:report
```

## 🔧 Configuration

Application properties can be configured in `src/main/resources/application.properties`:

```properties
# Server
server.port=8080
server.servlet.context-path=/api

# Database
spring.datasource.url=jdbc:h2:mem:demo-db
spring.datasource.driver-class-name=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=

# JPA
spring.jpa.hibernate.ddl-auto=validate
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

# H2 Console
spring.h2.console.enabled=true
spring.h2.console.path=/h2-console

# JWT Configuration
jwt.secret=your-256-bit-secret-1234567890-1234567890-1234567890
jwt.expiration=86400000  # 24 hours
jwt.header=Authorization
jwt.prefix=Bearer 
jwt.refreshExpiration=2592000000  # 30 days

# Logging
logging.level.root=INFO
logging.level.com.example.demo=DEBUG
logging.file.name=logs/application.log
```

## 📜 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## 🤝 Contributing

Contributions are welcome! Please feel free to submit a Pull Request.

## Prerequisites

- Java 17 or higher
- Maven 3.6.3 or higher

## API Documentation

### Base URL
All API endpoints are relative to: `http://localhost:8080`

### Authentication
This API currently does not require authentication for demonstration purposes.

### Health Check

#### Get Application Health
```
GET /health
```

**Response**
```json
{
  "status": "UP",
  "service": "Demo Application",
  "timestamp": 1636123456789
}
```

### Samples API

#### Get All Samples
```
GET /api/samples
```

**Response**
```json
[
  {
    "id": 1,
    "name": "Sample 1",
    "description": "First sample",
    "createdAt": "2023-11-05T15:30:00Z",
    "updatedAt": "2023-11-05T15:30:00Z"
  },
  {
    "id": 2,
    "name": "Sample 2",
    "description": "Second sample",
    "createdAt": "2023-11-05T15:35:00Z",
    "updatedAt": "2023-11-05T15:35:00Z"
  }
]
```

#### Get Sample by ID
```
GET /api/samples/{id}
```

**Path Parameters**
- `id` (required): The ID of the sample to retrieve

**Response**
```json
{
  "id": 1,
  "name": "Sample 1",
  "description": "First sample",
  "createdAt": "2023-11-05T15:30:00Z",
  "updatedAt": "2023-11-05T15:30:00Z"
}
```

#### Create a New Sample
```
POST /api/samples
```

**Request Body**
```json
{
  "name": "New Sample",
  "description": "This is a new sample"
}
```

**Response**
```json
{
  "id": 3,
  "name": "New Sample",
  "description": "This is a new sample",
  "createdAt": "2023-11-05T15:40:00Z",
  "updatedAt": "2023-11-05T15:40:00Z"
}
```

#### Delete a Sample
```
DELETE /api/samples/{id}
```

**Path Parameters**
- `id` (required): The ID of the sample to delete

**Response**
- Status: 204 No Content

### Error Responses

#### 400 Bad Request
```json
{
  "timestamp": "2023-11-05T15:45:00Z",
  "status": 400,
  "error": "Bad Request",
  "message": "Validation failed",
  "path": "/api/samples"
}
```

#### 404 Not Found
```json
{
  "timestamp": "2023-11-05T15:46:00Z",
  "status": 404,
  "error": "Not Found",
  "message": "Sample not found with id: 999",
  "path": "/api/samples/999"
}
```

## Interactive API Documentation

You can explore and test the API interactively using Swagger UI:

- **Swagger UI**: http://localhost:8080/swagger-ui.html
- **OpenAPI JSON**: http://localhost:8080/v3/api-docs

## Getting Started

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd demo
   ```

2. **Build and run the application**
   ```bash
   ./mvnw spring-boot:run
   ```

   The application will start on http://localhost:8080

3. **Access the API**
   - Health Check: http://localhost:8080/health
   - Samples API: http://localhost:8080/api/samples
   - Swagger UI: http://localhost:8080/swagger-ui.html

4. **Run tests**
   ```bash
   ./mvnw test
   ```

5. **Run contract tests**
   ```bash
   ./mvnw test -Dtest=ContractTestRunner -Dspring.profiles.active=test
   ```
   ./mvnw clean install
   ```

3. **Run the application**
   ```bash
   ./mvnw spring-boot:run
   ```

## Database

The application uses H2 in-memory database for development. The database console is available at:

- **H2 Console URL**: http://localhost:8080/h2-console
- **JDBC URL**: `jdbc:h2:mem:demo-db`
- **Username**: `sa`
- **Password**: `password`

## API Endpoints

### Health Check
- `GET /health` - Check application health

### Sample Entity
- `GET /api/samples` - Get all samples
- `GET /api/samples/{id}` - Get a sample by ID
- `POST /api/samples` - Create a new sample
  ```json
  {
    "name": "Sample Name"
  }
  ```
- `DELETE /api/samples/{id}` - Delete a sample

## Database Migrations

Database migrations are managed by Flyway and are located in `src/main/resources/db/migration/`.

### Creating a New Migration
1. Create a new SQL file following the naming convention: `V{version}__{description}.sql`
   Example: `V2__add_new_table.sql`

## Testing

Run the tests using:
```bash
./mvnw test
```

## Code Style

This project follows the Google Java Style Guide with some modifications. Code style is enforced using Checkstyle.

## Contributing

1. Fork the repository
2. Create your feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## Acknowledgments

- Spring Boot Team
- Domain-Driven Design Community
- Flyway Team
