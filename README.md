# DuckDB CRUD API

A Spring Boot application demonstrating CRUD operations using DuckDB as an embedded database with Apache Camel for REST API routing.

## Features

- **Spring Boot 3.x** with Java 21
- **DuckDB** as embedded SQL database
- **Apache Camel** for REST API routing and integration patterns
- **JPA/Hibernate** for data persistence
- **Gradle** build system
- **CRUD operations** for Product management
- **Exception handling** with custom exceptions
- **Data validation** using Bean Validation
- **Swagger/OpenAPI** documentation

## Technologies Used

- Spring Boot 3.2.0
- Java 21
- DuckDB 1.0.0 JDBC Driver
- Apache Camel 4.2.0
- Spring Data JPA
- Hibernate
- Gradle 8.5

## Getting Started

### Prerequisites

- Java 21 or higher
- Gradle 8.5+ (or use the included wrapper)

### Running the Application

1. Clone the repository
2. Navigate to the project directory
3. Run the application:

```bash
./gradlew bootRun
```

The application will start on `http://localhost:8080`

### API Endpoints

The API provides the following endpoints:

#### Products

- **GET** `/api/products` - Get all products
- **GET** `/api/products/{id}` - Get product by ID
- **POST** `/api/products` - Create a new product
- **PUT** `/api/products/{id}` - Update a product
- **DELETE** `/api/products/{id}` - Delete a product
- **GET** `/api/products/search?name={name}` - Search products by name

#### API Documentation

- **Swagger UI**: `http://localhost:8080/api-doc`

### Sample Product JSON

```json
{
  "name": "Gaming Laptop",
  "description": "High-performance gaming laptop with RTX graphics",
  "price": 1499.99,
  "quantity": 5
}
```

### Example API Calls

#### Create a Product
```bash
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Gaming Mouse",
    "description": "RGB gaming mouse with high DPI",
    "price": 79.99,
    "quantity": 20
  }'
```

#### Get All Products
```bash
curl http://localhost:8080/api/products
```

#### Get Product by ID
```bash
curl http://localhost:8080/api/products/1
```

#### Update Product
```bash
curl -X PUT http://localhost:8080/api/products/1 \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Updated Gaming Mouse",
    "description": "Updated RGB gaming mouse with ultra-high DPI",
    "price": 89.99,
    "quantity": 15
  }'
```

#### Delete Product
```bash
curl -X DELETE http://localhost:8080/api/products/1
```

#### Search Products
```bash
curl "http://localhost:8080/api/products/search?name=laptop"
```

## Database

The application uses DuckDB as an embedded database. The database file is stored in `./data/crud_db.duckdb` and will be created automatically when the application starts.

### Sample Data

The application includes a data initializer that creates sample products when the database is empty:

1. Laptop - $1299.99
2. Smartphone - $699.99
3. Headphones - $199.99
4. Keyboard - $89.99
5. Mouse - $29.99

## Configuration

Key configuration properties in `application.properties`:

```properties
# Database
spring.datasource.url=jdbc:duckdb:./data/crud_db.duckdb
spring.datasource.driver-class-name=org.duckdb.DuckDBDriver

# Server
server.port=8080

# Camel
camel.rest.component=servlet
camel.rest.binding-mode=json
```

## Project Structure

```
src/
├── main/
│   ├── java/
│   │   └── com/example/duckdbcrud/
│   │       ├── DuckdbCrudApplication.java      # Main application class
│   │       ├── config/
│   │       │   ├── DataInitializer.java        # Sample data initialization
│   │       │   └── DuckDBConfig.java           # Database configuration
│   │       ├── exception/
│   │       │   └── ProductNotFoundException.java # Custom exception
│   │       ├── model/
│   │       │   └── Product.java                # Product entity
│   │       ├── repository/
│   │       │   └── ProductRepository.java      # Data access layer
│   │       ├── routes/
│   │       │   └── ProductRoutes.java          # Apache Camel routes
│   │       └── service/
│   │           └── ProductService.java         # Business logic
│   └── resources/
│       └── application.properties              # Configuration
└── test/
    └── java/
        └── com/example/duckdbcrud/
            └── DuckdbCrudApplicationTests.java # Basic tests
```

## Building

### Build the application
```bash
./gradlew build
```

### Run tests
```bash
./gradlew test
```

### Create JAR
```bash
./gradlew bootJar
```

## Health Check

The application includes Spring Boot Actuator for monitoring:

- **Health**: `http://localhost:8080/actuator/health`
- **Info**: `http://localhost:8080/actuator/info`
- **Metrics**: `http://localhost:8080/actuator/metrics`

## License

This project is for demonstration purposes.
