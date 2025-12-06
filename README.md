# Enterprise Spring Boot Microservices Application

A complete enterprise-level Spring Boot application with microservices architecture, implementing User, Order, Product, and Payment services with proper layered architecture.

## 🚀 Features

- **4 Microservices** - User, Order, Product, Payment services
- **19 REST APIs** - Complete CRUD operations
- **Layered Architecture** - Controller → Service → Model
- **Global Exception Handling** - Centralized error management
- **API Response Wrapper** - Standardized JSON responses
- **Request Logging** - Tracks all requests and responses
- **CORS Support** - Cross-origin resource sharing enabled
- **Health Monitoring** - Actuator endpoints for monitoring
- **Thread-Safe Storage** - ConcurrentHashMap for data

## 📁 Project Structure

```
src/main/java/com/example/gateway/
├── controller/          # REST API Controllers (5 files)
├── service/            # Business Logic Layer (4 files)
├── model/              # Domain Models (4 files)
├── dto/                # Data Transfer Objects (1 file)
├── config/             # Configuration Classes (1 file)
├── filter/             # Gateway Filters (1 file)
└── exception/          # Exception Handlers (2 files)
```

## 🛠️ Technology Stack

- **Spring Boot** 3.2.0
- **Spring Cloud Gateway** 2023.0.0
- **Java** 17
- **Maven** - Build tool
- **Spring Boot Actuator** - Monitoring

## 🏃 Running the Application

```bash
# Build the project
mvn clean install

# Run the application
mvn spring-boot:run
```

The application will start on **port 8080**.

## 📚 API Endpoints

### User Service
- `GET /api/users` - Get all users
- `GET /api/users/{id}` - Get user by ID
- `POST /api/users` - Create user
- `PUT /api/users/{id}` - Update user
- `DELETE /api/users/{id}` - Delete user

### Order Service
- `GET /api/orders` - Get all orders
- `GET /api/orders/{id}` - Get order by ID
- `GET /api/orders/user/{userId}` - Get orders by user
- `POST /api/orders` - Create order
- `PATCH /api/orders/{id}/status` - Update order status
- `DELETE /api/orders/{id}` - Delete order

### Product Service
- `GET /api/products` - Get all products
- `GET /api/products/{id}` - Get product by ID
- `GET /api/products/category/{category}` - Get products by category
- `POST /api/products` - Create product
- `PUT /api/products/{id}` - Update product
- `DELETE /api/products/{id}` - Delete product

### Payment Service
- `GET /api/payments` - Get all payments
- `GET /api/payments/{id}` - Get payment by ID
- `GET /api/payments/order/{orderId}` - Get payment by order
- `POST /api/payments` - Process payment
- `PATCH /api/payments/{id}/status` - Update payment status

## 🧪 Testing

### Automated Testing
```bash
./test-apis.sh
```

### Manual Testing
```bash
# Get all users
curl http://localhost:8080/api/users

# Create a user
curl -X POST http://localhost:8080/api/users \
  -H "Content-Type: application/json" \
  -d '{"name":"John Doe","email":"john@example.com","phone":"1234567890"}'

# Get all products
curl http://localhost:8080/api/products

# Create an order
curl -X POST http://localhost:8080/api/orders \
  -H "Content-Type: application/json" \
  -d '{"userId":1,"productId":1,"quantity":2,"totalAmount":199.98}'
```

## 📊 Monitoring

- **Health Check**: http://localhost:8080/actuator/health
- **Gateway Routes**: http://localhost:8080/actuator/gateway/routes

## 📖 Documentation

- **[openapi.yaml](openapi.yaml)** - OpenAPI 3.0 specification
- **[API_DOCUMENTATION.md](API_DOCUMENTATION.md)** - Complete API reference
- **[PROJECT_STRUCTURE.md](PROJECT_STRUCTURE.md)** - Architecture details
- **[ARCHITECTURE.md](ARCHITECTURE.md)** - System architecture diagrams
- **[REFACTORING_SUMMARY.md](REFACTORING_SUMMARY.md)** - Refactoring details

## 🎯 Response Format

All APIs return standardized JSON responses:

```json
{
  "success": true,
  "message": "Success",
  "data": { ... },
  "timestamp": "2024-12-06T15:30:00"
}
```

## 🏗️ Architecture Highlights

- **Separation of Concerns** - Clear layer boundaries
- **Dependency Injection** - Constructor-based injection
- **Exception Handling** - Global error management
- **RESTful Design** - Proper HTTP methods and status codes
- **Thread Safety** - Concurrent data structures
- **Clean Code** - Meaningful names and structure

## 🚀 Next Steps

1. Add database integration (JPA/Hibernate)
2. Implement Spring Security
3. Add input validation
4. Implement caching (Redis)
5. Add API documentation (Swagger)
6. Implement rate limiting
7. Add circuit breaker
8. Implement distributed tracing
9. Add comprehensive tests
10. Containerize with Docker

## 📝 License

This project is for educational purposes.