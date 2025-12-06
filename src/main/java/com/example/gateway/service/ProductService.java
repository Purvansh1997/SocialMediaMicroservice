package com.example.gateway.service;

import com.example.gateway.exception.ResourceNotFoundException;
import com.example.gateway.model.Product;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class ProductService {
    private final Map<Long, Product> products = new ConcurrentHashMap<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    public ProductService() {
        products.put(1L, new Product(1L, "Laptop", "High-performance laptop", 999.99, 50, "Electronics"));
        products.put(2L, new Product(2L, "Smartphone", "Latest smartphone", 699.99, 100, "Electronics"));
        products.put(3L, new Product(3L, "Headphones", "Wireless headphones", 149.99, 200, "Accessories"));
        idCounter.set(4L);
    }

    public List<Product> getAllProducts() {
        return new ArrayList<>(products.values());
    }

    public Product getProductById(Long id) {
        return products.values().stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));
    }

    public List<Product> getProductsByCategory(String category) {
        return products.values().stream()
                .filter(p -> p.getCategory().equalsIgnoreCase(category))
                .toList();
    }

    public Product createProduct(Product product) {
        product.setId(idCounter.getAndIncrement());
        products.put(product.getId(), product);
        return product;
    }

    public Product updateProduct(Long id, Product productDetails) {
        Product product = getProductById(id);
        product.setName(productDetails.getName());
        product.setDescription(productDetails.getDescription());
        product.setPrice(productDetails.getPrice());
        product.setStock(productDetails.getStock());
        product.setCategory(productDetails.getCategory());
        return product;
    }

    public void deleteProduct(Long id) {
        if (!products.containsKey(id)) {
            throw new ResourceNotFoundException("Product not found with id: " + id);
        }
        products.remove(id);
    }
}
