package com.example.gateway.service;

import com.example.gateway.exception.ResourceNotFoundException;
import com.example.gateway.model.Order;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class OrderService {
    private final Map<Long, Order> orders = new ConcurrentHashMap<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    public OrderService() {
        orders.put(1L, new Order(1L, 1L, 1L, 2, 199.98));
        orders.put(2L, new Order(2L, 2L, 2L, 1, 299.99));
        idCounter.set(3L);
    }

    public List<Order> getAllOrders() {
        return new ArrayList<>(orders.values());
    }

    public Order getOrderById(Long id) {
        return orders.values().stream()
                .filter(o -> o.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with id: " + id));
    }

    public List<Order> getOrdersByUserId(Long userId) {
        return orders.values().stream()
                .filter(o -> o.getUserId().equals(userId))
                .toList();
    }

    public Order createOrder(Order order) {
        order.setId(idCounter.getAndIncrement());
        orders.put(order.getId(), order);
        return order;
    }

    public Order updateOrderStatus(Long id, String status) {
        Order order = getOrderById(id);
        order.setStatus(status);
        return order;
    }

    public void deleteOrder(Long id) {
        if (!orders.containsKey(id)) {
            throw new ResourceNotFoundException("Order not found with id: " + id);
        }
        orders.remove(id);
    }
}
