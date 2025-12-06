package com.example.gateway.config;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GatewayConfig {

    @Bean
    public RouteLocator customRoutes(RouteLocatorBuilder builder) {
        return builder.routes()
                .route("user-service", r -> r
                        .path("/gateway/users/**")
                        .filters(f -> f
                                .addRequestHeader("X-Gateway", "API-Gateway")
                                .addResponseHeader("X-Response-Time", String.valueOf(System.currentTimeMillis()))
                                .rewritePath("/gateway/users/(?<segment>.*)", "/api/users/${segment}"))
                        .uri("http://localhost:8080"))
                
                .route("order-service", r -> r
                        .path("/api/orders/**")
                        .filters(f -> f
                                .addRequestHeader("X-Gateway", "API-Gateway")
                                .stripPrefix(1))
                        .uri("http://localhost:8082"))
                
                .route("product-service", r -> r
                        .path("/api/products/**")
                        .and()
                        .method("GET", "POST")
                        .filters(f -> f.addRequestHeader("X-Gateway", "API-Gateway"))
                        .uri("http://localhost:8083"))
                
                .route("payment-service", r -> r
                        .path("/api/payments/**")
                        .filters(f -> f
                                .addRequestHeader("X-Gateway", "API-Gateway")
                                .addRequestHeader("X-Service", "Payment"))
                        .uri("http://localhost:8084"))
                
                .build();
    }
}
