package com.example.gateway;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class MockController {

    @GetMapping("/mock/users/{id}")
    public Map<String, Object> getUser(@PathVariable String id) {
        Map<String, Object> user = new HashMap<>();
        user.put("id", id);
        user.put("name", "Mock User " + id);
        user.put("service", "user-service");
        return user;
    }

    @GetMapping("/mock/orders/{id}")
    public Map<String, Object> getOrder(@PathVariable String id) {
        Map<String, Object> order = new HashMap<>();
        order.put("id", id);
        order.put("product", "Mock Product");
        order.put("service", "order-service");
        return order;
    }
}