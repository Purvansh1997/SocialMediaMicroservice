# API Documentation

## Overview
Enterprise-level Spring Boot microservices application with proper layered architecture.

## Architecture

```
src/main/java/com/example/gateway/
├── controller/          # REST Controllers
├── service/            # Business Logic Layer
├── model/              # Domain Models
├── dto/                # Data Transfer Objects
├── config/             # Configuration Classes
├── filter/             # Gateway Filters
└── exception/          # Exception Handlers
```

## API Endpoints

### User Service (Port 8080)

#### Get All Users
```
GET /api/users
Response: ApiResponse<List<User>>
```

#### Get User by ID
```
GET /api/users/{id}
Response: ApiResponse<User>
```

#### Create User
```
POST /api/users
Body: {
  "name": "John Doe",
  "email": "john@example.com",
  "phone": "1234567890"
}
Response: ApiResponse<User>
```

#### Update User
```
PUT /api/users/{id}
Body: {
  "name": "John Updated",
  "email": "john.updated@example.com",
  "phone": "9876543210"
}
Response: ApiResponse<User>
```

#### Delete User
```
DELETE /api/users/{id}
Response: ApiResponse<Void>
```

---

### Order Service (Port 8080)

#### Get All Orders
```
GET /api/orders
Response: ApiResponse<List<Order>>
```

#### Get Order by ID
```
GET /api/orders/{id}
Response: ApiResponse<Order>
```

#### Get Orders by User ID
```
GET /api/orders/user/{userId}
Response: ApiResponse<List<Order>>
```

#### Create Order
```
POST /api/orders
Body: {
  "userId": 1,
  "productId": 1,
  "quantity": 2,
  "totalAmount": 199.98
}
Response: ApiResponse<Order>
```

#### Update Order Status
```
PATCH /api/orders/{id}/status?status=COMPLETED
Response: ApiResponse<Order>
```

#### Delete Order
```
DELETE /api/orders/{id}
Response: ApiResponse<Void>
```

---

### Product Service (Port 8080)

#### Get All Products
```
GET /api/products
Response: ApiResponse<List<Product>>
```

#### Get Product by ID
```
GET /api/products/{id}
Response: ApiResponse<Product>
```

#### Get Products by Category
```
GET /api/products/category/{category}
Response: ApiResponse<List<Product>>
```

#### Create Product
```
POST /api/products
Body: {
  "name": "Laptop",
  "description": "High-performance laptop",
  "price": 999.99,
  "stock": 50,
  "category": "Electronics"
}
Response: ApiResponse<Product>
```

#### Update Product
```
PUT /api/products/{id}
Body: {
  "name": "Updated Laptop",
  "description": "Updated description",
  "price": 899.99,
  "stock": 45,
  "category": "Electronics"
}
Response: ApiResponse<Product>
```

#### Delete Product
```
DELETE /api/products/{id}
Response: ApiResponse<Void>
```

---

### Payment Service (Port 8080)

#### Get All Payments
```
GET /api/payments
Response: ApiResponse<List<Payment>>
```

#### Get Payment by ID
```
GET /api/payments/{id}
Response: ApiResponse<Payment>
```

#### Get Payment by Order ID
```
GET /api/payments/order/{orderId}
Response: ApiResponse<Payment>
```

#### Create Payment
```
POST /api/payments
Body: {
  "orderId": 1,
  "amount": 199.98,
  "paymentMethod": "CREDIT_CARD"
}
Response: ApiResponse<Payment>
```

#### Update Payment Status
```
PATCH /api/payments/{id}/status?status=COMPLETED
Response: ApiResponse<Payment>
```

---

## Response Format

All API responses follow this structure:

```json
{
  "success": true,
  "message": "Success message",
  "data": { ... },
  "timestamp": "2024-12-06T15:30:00"
}
```

## Error Handling

### 404 Not Found
```json
{
  "success": false,
  "message": "Resource not found with id: 123",
  "data": null,
  "timestamp": "2024-12-06T15:30:00"
}
```

### 500 Internal Server Error
```json
{
  "success": false,
  "message": "An error occurred: ...",
  "data": null,
  "timestamp": "2024-12-06T15:30:00"
}
```

## Testing with cURL

### Create a User
```bash
curl -X POST http://localhost:8080/api/users \
  -H "Content-Type: application/json" \
  -d '{"name":"John Doe","email":"john@example.com","phone":"1234567890"}'
```

### Get All Products
```bash
curl http://localhost:8080/api/products
```

### Create an Order
```bash
curl -X POST http://localhost:8080/api/orders \
  -H "Content-Type: application/json" \
  -d '{"userId":1,"productId":1,"quantity":2,"totalAmount":199.98}'
```

### Process Payment
```bash
curl -X POST http://localhost:8080/api/payments \
  -H "Content-Type: application/json" \
  -d '{"orderId":1,"amount":199.98,"paymentMethod":"CREDIT_CARD"}'
```

## Running the Application

```bash
mvn spring-boot:run
```

The application will start on port 8080.

## Monitoring

- Health Check: http://localhost:8080/actuator/health
- Gateway Routes: http://localhost:8080/actuator/gateway/routes
