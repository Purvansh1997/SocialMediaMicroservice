package com.example.gateway.service;

import com.example.gateway.exception.ResourceNotFoundException;
import com.example.gateway.model.Payment;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class PaymentService {
    private final Map<Long, Payment> payments = new ConcurrentHashMap<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    public PaymentService() {
        Payment payment1 = new Payment(1L, 1L, 199.98, "CREDIT_CARD");
        payment1.setTransactionId("TXN" + UUID.randomUUID().toString().substring(0, 8));
        payments.put(1L, payment1);
        idCounter.set(2L);
    }

    public List<Payment> getAllPayments() {
        return new ArrayList<>(payments.values());
    }

    public Payment getPaymentById(Long id) {
        return payments.values().stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new ResourceNotFoundException("Payment not found with id: " + id));
    }

    public Payment getPaymentByOrderId(Long orderId) {
        return payments.values().stream()
                .filter(p -> p.getOrderId().equals(orderId))
                .findFirst()
                .orElseThrow(() -> new ResourceNotFoundException("Payment not found for order id: " + orderId));
    }

    public Payment createPayment(Payment payment) {
        payment.setId(idCounter.getAndIncrement());
        payment.setTransactionId("TXN" + UUID.randomUUID().toString().substring(0, 8));
        payment.setStatus("COMPLETED");
        payments.put(payment.getId(), payment);
        return payment;
    }

    public Payment updatePaymentStatus(Long id, String status) {
        Payment payment = getPaymentById(id);
        payment.setStatus(status);
        return payment;
    }
}
