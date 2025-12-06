# OpenAPI 3.0 Specification Guide

## Overview

The `openapi.yaml` file contains the complete API specification for all microservices in OpenAPI 3.0 format.

## What's Included

✅ **19 API Endpoints** - All REST operations documented
✅ **Request/Response Schemas** - Complete data models
✅ **Error Responses** - Standardized error handling
✅ **Examples** - Sample requests and responses
✅ **Tags** - Organized by service (Users, Orders, Products, Payments)

## Viewing the Specification

### Option 1: Swagger UI (Online)
1. Go to https://editor.swagger.io/
2. Click **File → Import File**
3. Select `openapi.yaml`
4. View interactive documentation

### Option 2: Swagger UI (Local)
```bash
# Using Docker
docker run -p 8081:8080 -e SWAGGER_JSON=/openapi.yaml -v $(pwd):/usr/share/nginx/html swaggerapi/swagger-ui

# Access at: http://localhost:8081
```

### Option 3: VS Code Extension
1. Install "OpenAPI (Swagger) Editor" extension
2. Open `openapi.yaml`
3. Right-click → "Preview Swagger"

### Option 4: Redoc
```bash
# Using npx
npx @redocly/cli preview-docs openapi.yaml

# Access at: http://localhost:8080
```

## API Structure

### Services
- **Users** - User management (5 endpoints)
- **Orders** - Order processing (6 endpoints)
- **Products** - Product catalog (6 endpoints)
- **Payments** - Payment processing (5 endpoints)

### Schemas
- **Request Models** - UserRequest, OrderRequest, ProductRequest, PaymentRequest
- **Response Models** - Wrapped in ApiResponse<T>
- **Domain Models** - User, Order, Product, Payment
- **Error Model** - ErrorResponse

## Using the Specification

### Generate Client Code
```bash
# Java
openapi-generator-cli generate -i openapi.yaml -g java -o ./client

# TypeScript
openapi-generator-cli generate -i openapi.yaml -g typescript-axios -o ./client

# Python
openapi-generator-cli generate -i openapi.yaml -g python -o ./client
```

### Generate Server Stubs
```bash
# Spring Boot
openapi-generator-cli generate -i openapi.yaml -g spring -o ./server

# Node.js
openapi-generator-cli generate -i openapi.yaml -g nodejs-express-server -o ./server
```

### Validate Specification
```bash
# Using Swagger CLI
swagger-cli validate openapi.yaml

# Using Redocly
npx @redocly/cli lint openapi.yaml
```

## Example Usage

### Test with Swagger UI
1. Open Swagger UI with the spec
2. Click "Try it out" on any endpoint
3. Fill in parameters
4. Click "Execute"
5. View response

### Import to Postman
1. Open Postman
2. Click **Import**
3. Select `openapi.yaml`
4. All endpoints imported as collection

### Import to Insomnia
1. Open Insomnia
2. Click **Create → Import**
3. Select `openapi.yaml`
4. All endpoints available

## Key Features

### Request Examples
```yaml
# User creation example
{
  "name": "John Doe",
  "email": "john@example.com",
  "phone": "1234567890"
}
```

### Response Format
```yaml
# Standard response wrapper
{
  "success": true,
  "message": "Success",
  "data": { ... },
  "timestamp": "2024-12-06T15:30:00"
}
```

### Error Handling
```yaml
# Error response
{
  "success": false,
  "message": "Resource not found",
  "data": null,
  "timestamp": "2024-12-06T15:30:00"
}
```

## API Testing

### Using curl with OpenAPI
```bash
# Get all users
curl http://localhost:8080/api/users

# Create user (from spec example)
curl -X POST http://localhost:8080/api/users \
  -H "Content-Type: application/json" \
  -d '{"name":"John Doe","email":"john@example.com","phone":"1234567890"}'
```

### Using HTTPie
```bash
# Get all products
http GET http://localhost:8080/api/products

# Create product
http POST http://localhost:8080/api/products \
  name="Laptop" \
  description="High-performance laptop" \
  price:=999.99 \
  stock:=50 \
  category="Electronics"
```

## Integration

### Spring Boot Integration
Add Springdoc OpenAPI dependency:
```xml
<dependency>
    <groupId>org.springdoc</groupId>
    <artifactId>springdoc-openapi-starter-webmvc-ui</artifactId>
    <version>2.2.0</version>
</dependency>
```

Access at: http://localhost:8080/swagger-ui.html

### API Documentation Hosting
- **GitHub Pages** - Host static Swagger UI
- **Redoc** - Beautiful API documentation
- **Stoplight** - API design platform
- **SwaggerHub** - Collaborative API design

## Specification Details

### Endpoints by Service

**Users (5)**
- GET /api/users
- GET /api/users/{id}
- POST /api/users
- PUT /api/users/{id}
- DELETE /api/users/{id}

**Orders (6)**
- GET /api/orders
- GET /api/orders/{id}
- GET /api/orders/user/{userId}
- POST /api/orders
- PATCH /api/orders/{id}/status
- DELETE /api/orders/{id}

**Products (6)**
- GET /api/products
- GET /api/products/{id}
- GET /api/products/category/{category}
- POST /api/products
- PUT /api/products/{id}
- DELETE /api/products/{id}

**Payments (5)**
- GET /api/payments
- GET /api/payments/{id}
- GET /api/payments/order/{orderId}
- POST /api/payments
- PATCH /api/payments/{id}/status

## Benefits

✅ **API-First Development** - Design before implementation
✅ **Auto-Generated Docs** - Always up-to-date
✅ **Client Generation** - Generate SDKs automatically
✅ **Contract Testing** - Validate API contracts
✅ **Team Collaboration** - Single source of truth
✅ **Standards Compliance** - OpenAPI 3.0 standard

## Next Steps

1. **View in Swagger UI** - Interactive documentation
2. **Generate Client** - Create SDK for your language
3. **Import to Postman** - Test all endpoints
4. **Share with Team** - Collaborate on API design
5. **Version Control** - Track API changes

## Resources

- [OpenAPI Specification](https://swagger.io/specification/)
- [Swagger Editor](https://editor.swagger.io/)
- [OpenAPI Generator](https://openapi-generator.tech/)
- [Redocly](https://redocly.com/)
- [Postman](https://www.postman.com/)

Your API is now fully documented with OpenAPI 3.0! 🚀
