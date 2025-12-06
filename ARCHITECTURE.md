# Application Architecture

## System Architecture Diagram

```
┌─────────────────────────────────────────────────────────────────┐
│                         Client Layer                             │
│                    (Browser, Mobile, API)                        │
└────────────────────────────┬────────────────────────────────────┘
                             │
                             ▼
┌─────────────────────────────────────────────────────────────────┐
│                    API Gateway (Port 8080)                       │
│  ┌──────────────────────────────────────────────────────────┐   │
│  │  - Request Routing                                       │   │
│  │  - Global Logging Filter                                 │   │
│  │  - CORS Configuration                                    │   │
│  │  - Fallback Handling                                     │   │
│  └──────────────────────────────────────────────────────────┘   │
└────────────────────────────┬────────────────────────────────────┘
                             │
        ┌────────────────────┼────────────────────┐
        │                    │                    │
        ▼                    ▼                    ▼
┌──────────────┐    ┌──────────────┐    ┌──────────────┐
│ User Service │    │Order Service │    │Product Svc   │
│              │    │              │    │              │
│ /api/users   │    │ /api/orders  │    │/api/products │
└──────────────┘    └──────────────┘    └──────────────┘
        │                    │                    │
        └────────────────────┼────────────────────┘
                             │
                             ▼
                    ┌──────────────┐
                    │Payment Svc   │
                    │              │
                    │/api/payments │
                    └──────────────┘
```

## Layered Architecture

```
┌─────────────────────────────────────────────────────────────────┐
│                      Controller Layer                            │
│  ┌──────────┐  ┌──────────┐  ┌──────────┐  ┌──────────┐       │
│  │   User   │  │  Order   │  │ Product  │  │ Payment  │       │
│  │Controller│  │Controller│  │Controller│  │Controller│       │
│  └────┬─────┘  └────┬─────┘  └────┬─────┘  └────┬─────┘       │
│       │             │              │              │             │
│       │  REST API   │   Handles    │   HTTP       │             │
│       │  Endpoints  │   Requests   │   Methods    │             │
└───────┼─────────────┼──────────────┼──────────────┼─────────────┘
        │             │              │              │
        ▼             ▼              ▼              ▼
┌─────────────────────────────────────────────────────────────────┐
│                       Service Layer                              │
│  ┌──────────┐  ┌──────────┐  ┌──────────┐  ┌──────────┐       │
│  │   User   │  │  Order   │  │ Product  │  │ Payment  │       │
│  │ Service  │  │ Service  │  │ Service  │  │ Service  │       │
│  └────┬─────┘  └────┬─────┘  └────┬─────┘  └────┬─────┘       │
│       │             │              │              │             │
│       │  Business   │   Logic &    │   Data       │             │
│       │  Logic      │   Validation │   Processing │             │
└───────┼─────────────┼──────────────┼──────────────┼─────────────┘
        │             │              │              │
        ▼             ▼              ▼              ▼
┌─────────────────────────────────────────────────────────────────┐
│                        Model Layer                               │
│  ┌──────────┐  ┌──────────┐  ┌──────────┐  ┌──────────┐       │
│  │   User   │  │  Order   │  │ Product  │  │ Payment  │       │
│  │  Model   │  │  Model   │  │  Model   │  │  Model   │       │
│  └────┬─────┘  └────┬─────┘  └────┬─────┘  └────┬─────┘       │
│       │             │              │              │             │
│       │  Domain     │   Entities   │   Data       │             │
│       │  Objects    │   & POJOs    │   Structure  │             │
└───────┼─────────────┼──────────────┼──────────────┼─────────────┘
        │             │              │              │
        ▼             ▼              ▼              ▼
┌─────────────────────────────────────────────────────────────────┐
│                    Data Storage Layer                            │
│                   (ConcurrentHashMap)                            │
│                    In-Memory Storage                             │
└─────────────────────────────────────────────────────────────────┘
```

## Request Flow

```
1. Client Request
   │
   ▼
2. API Gateway (Port 8080)
   │
   ├─► LoggingFilter (logs request)
   │
   ├─► CORS Filter (handles cross-origin)
   │
   ▼
3. Controller Layer
   │
   ├─► Validates request
   │
   ├─► Maps to endpoint
   │
   ▼
4. Service Layer
   │
   ├─► Business logic
   │
   ├─► Data validation
   │
   ▼
5. Model Layer
   │
   ├─► Data manipulation
   │
   ▼
6. Data Storage
   │
   ├─► ConcurrentHashMap
   │
   ▼
7. Response Flow (reverse)
   │
   ├─► Model → Service → Controller
   │
   ├─► Wrapped in ApiResponse<T>
   │
   ├─► LoggingFilter (logs response)
   │
   ▼
8. Client receives JSON response
```

## Component Interaction

```
┌─────────────────────────────────────────────────────────────────┐
│                    Cross-Cutting Concerns                        │
│  ┌──────────────────────────────────────────────────────────┐   │
│  │  Global Exception Handler                                │   │
│  │  - ResourceNotFoundException                             │   │
│  │  - Generic Exception Handling                            │   │
│  │  - Standardized Error Responses                          │   │
│  └──────────────────────────────────────────────────────────┘   │
│                                                                   │
│  ┌──────────────────────────────────────────────────────────┐   │
│  │  Logging Filter                                          │   │
│  │  - Request/Response Logging                              │   │
│  │  - Performance Tracking                                  │   │
│  └──────────────────────────────────────────────────────────┘   │
│                                                                   │
│  ┌──────────────────────────────────────────────────────────┐   │
│  │  API Response Wrapper                                    │   │
│  │  - Success/Error Standardization                         │   │
│  │  - Timestamp Tracking                                    │   │
│  └──────────────────────────────────────────────────────────┘   │
└─────────────────────────────────────────────────────────────────┘
```

## Data Flow Example: Create Order

```
1. POST /api/orders
   {
     "userId": 1,
     "productId": 1,
     "quantity": 2,
     "totalAmount": 199.98
   }
   │
   ▼
2. OrderController.createOrder()
   │
   ├─► Receives Order object
   │
   ▼
3. OrderService.createOrder()
   │
   ├─► Generates new ID
   │
   ├─► Sets default status: "PENDING"
   │
   ├─► Sets order date: LocalDateTime.now()
   │
   ├─► Stores in ConcurrentHashMap
   │
   ▼
4. Returns Order object
   │
   ▼
5. Controller wraps in ApiResponse
   {
     "success": true,
     "message": "Order created successfully",
     "data": {
       "id": 3,
       "userId": 1,
       "productId": 1,
       "quantity": 2,
       "totalAmount": 199.98,
       "status": "PENDING",
       "orderDate": "2024-12-06T15:30:00"
     },
     "timestamp": "2024-12-06T15:30:00"
   }
   │
   ▼
6. HTTP 201 Created response sent to client
```

## Technology Stack

```
┌─────────────────────────────────────────────────────────────────┐
│                      Application Stack                           │
│                                                                   │
│  ┌────────────────────────────────────────────────────────────┐ │
│  │  Spring Boot 3.2.0                                         │ │
│  │  - Core Framework                                          │ │
│  └────────────────────────────────────────────────────────────┘ │
│                                                                   │
│  ┌────────────────────────────────────────────────────────────┐ │
│  │  Spring Cloud Gateway 2023.0.0                             │ │
│  │  - API Gateway & Routing                                   │ │
│  └────────────────────────────────────────────────────────────┘ │
│                                                                   │
│  ┌────────────────────────────────────────────────────────────┐ │
│  │  Spring Boot Actuator                                      │ │
│  │  - Health Monitoring                                       │ │
│  └────────────────────────────────────────────────────────────┘ │
│                                                                   │
│  ┌────────────────────────────────────────────────────────────┐ │
│  │  Java 17                                                   │ │
│  │  - Programming Language                                    │ │
│  └────────────────────────────────────────────────────────────┘ │
│                                                                   │
│  ┌────────────────────────────────────────────────────────────┐ │
│  │  Maven                                                     │ │
│  │  - Build Tool & Dependency Management                      │ │
│  └────────────────────────────────────────────────────────────┘ │
└─────────────────────────────────────────────────────────────────┘
```

## Design Patterns Used

1. **Layered Architecture Pattern**
   - Separation of Controller, Service, Model layers

2. **Dependency Injection Pattern**
   - Constructor-based injection via Spring

3. **Singleton Pattern**
   - Spring-managed beans

4. **Factory Pattern**
   - ApiResponse static factory methods

5. **Filter Pattern**
   - LoggingFilter for cross-cutting concerns

6. **Repository Pattern**
   - Service layer acts as repository

7. **DTO Pattern**
   - ApiResponse for data transfer

8. **Exception Handler Pattern**
   - GlobalExceptionHandler for centralized error handling

## Scalability Considerations

```
Current: Single Application
┌─────────────────────┐
│   API Gateway       │
│   + All Services    │
│   (Port 8080)       │
└─────────────────────┘

Future: Distributed Microservices
┌─────────────────────┐
│   API Gateway       │
│   (Port 8080)       │
└──────────┬──────────┘
           │
    ┌──────┴──────┬──────────┬──────────┐
    │             │          │          │
    ▼             ▼          ▼          ▼
┌────────┐  ┌────────┐  ┌────────┐  ┌────────┐
│ User   │  │ Order  │  │Product │  │Payment │
│Service │  │Service │  │Service │  │Service │
│:8081   │  │:8082   │  │:8083   │  │:8084   │
└────────┘  └────────┘  └────────┘  └────────┘
```

## Monitoring & Health

```
Actuator Endpoints:
├─► /actuator/health
│   └─► Application health status
│
├─► /actuator/gateway/routes
│   └─► Gateway route information
│
└─► /actuator/info
    └─► Application information
```
