#!/bin/bash

echo "=== Testing Enterprise Spring Boot Microservices ==="
echo ""

BASE_URL="http://localhost:8080"

echo "1. Testing User Service"
echo "GET /api/users"
curl -s $BASE_URL/api/users | jq '.'
echo ""

echo "2. Testing Product Service"
echo "GET /api/products"
curl -s $BASE_URL/api/products | jq '.'
echo ""

echo "3. Testing Order Service"
echo "GET /api/orders"
curl -s $BASE_URL/api/orders | jq '.'
echo ""

echo "4. Testing Payment Service"
echo "GET /api/payments"
curl -s $BASE_URL/api/payments | jq '.'
echo ""

echo "5. Creating a new user"
curl -s -X POST $BASE_URL/api/users \
  -H "Content-Type: application/json" \
  -d '{"name":"Test User","email":"test@example.com","phone":"9999999999"}' | jq '.'
echo ""

echo "6. Creating a new product"
curl -s -X POST $BASE_URL/api/products \
  -H "Content-Type: application/json" \
  -d '{"name":"Test Product","description":"Test Description","price":99.99,"stock":10,"category":"Test"}' | jq '.'
echo ""

echo "=== All Tests Completed ==="
