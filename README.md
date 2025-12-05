# API Gateway Application

A Spring Cloud Gateway implementation for routing requests to microservices.

## Features

- **Request Routing** - Routes to user, order, and product services
- **Global Logging** - Tracks all requests and responses
- **CORS Support** - Cross-origin resource sharing enabled
- **Fallback Handling** - Graceful degradation when services are down
- **Health Monitoring** - Actuator endpoints for monitoring

## Routes

| Path | Target Service | Port |
|------|---------------|------|
| `/api/users/**` | User Service | 8081 |
| `/api/orders/**` | Order Service | 8082 |
| `/api/products/**` | Product Service | 8083 |
| `/api/payments/**` | Payment Service | 8084 |

## Running the Application

```bash
mvn spring-boot:run
```

The gateway will start on port 8080.

## Monitoring

- Health: http://localhost:8080/actuator/health
- Gateway Routes: http://localhost:8080/actuator/gateway/routes

## Testing

Test the gateway by making requests to:
- http://localhost:8080/api/users/1
- http://localhost:8080/api/orders/1
- http://localhost:8080/api/products/1

## Configuration

Routes can be configured in:
1. `application.yml` (declarative)
2. `GatewayConfig.java` (programmatic)