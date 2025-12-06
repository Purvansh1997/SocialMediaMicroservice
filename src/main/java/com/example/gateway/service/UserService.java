package com.example.gateway.service;

import com.example.gateway.exception.ResourceNotFoundException;
import com.example.gateway.model.User;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class UserService {
    private final Map<Long, User> users = new ConcurrentHashMap<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    public UserService() {
        users.put(1L, new User(1L, "John Doe", "john@example.com", "1234567890"));
        users.put(2L, new User(2L, "Jane Smith", "jane@example.com", "0987654321"));
        idCounter.set(3L);
    }

    public List<User> getAllUsers() {
        return new ArrayList<>(users.values());
    }

    public User getUserById(Long id) {
        return users.values().stream()
                .filter(u -> u.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
    }

    public User createUser(User user) {
        user.setId(idCounter.getAndIncrement());
        users.put(user.getId(), user);
        return user;
    }

    public User updateUser(Long id, User userDetails) {
        User user = getUserById(id);
        user.setName(userDetails.getName());
        user.setEmail(userDetails.getEmail());
        user.setPhone(userDetails.getPhone());
        return user;
    }

    public void deleteUser(Long id) {
        if (!users.containsKey(id)) {
            throw new ResourceNotFoundException("User not found with id: " + id);
        }
        users.remove(id);
    }
}
