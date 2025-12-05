package com.example.gateway;

import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
public class UserServiceController {

    @GetMapping("/{id}")
    public Map<String, Object> getUser(@PathVariable String id, 
                                       @RequestHeader(value = "X-Gateway", required = false) String gateway) {
        Map<String, Object> user = new HashMap<>();
        user.put("id", id);
        user.put("name", "John Doe " + id);
        user.put("email", "user" + id + "@example.com");
        user.put("service", "user-service");
        user.put("port", 8080);
        user.put("gatewayHeader", gateway);
        return user;
    }

    @GetMapping
    public Map<String, Object> getAllUsers(@RequestHeader(value = "X-Gateway", required = false) String gateway) {
        Map<String, Object> response = new HashMap<>();
        response.put("users", new String[]{"user1", "user2", "user3"});
        response.put("service", "user-service");
        response.put("gatewayHeader", gateway);
        return response;
    }

    @PostMapping
    public Map<String, Object> createUser(@RequestBody Map<String, Object> userData,
                                          @RequestHeader(value = "X-Gateway", required = false) String gateway) {
        Map<String, Object> response = new HashMap<>();
        response.put("message", "User created successfully");
        response.put("userData", userData);
        response.put("service", "user-service");
        response.put("gatewayHeader", gateway);
        return response;
    }
}