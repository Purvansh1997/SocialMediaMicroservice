# Quick Start Guide

## Prerequisites

- Java 17 or higher
- Maven 3.6+
- Terminal/Command Prompt

## Step 1: Clone/Navigate to Project

```bash
cd /Users/purvansh/Documents/Java_Workspace/SocialMediaMicroservice
```

## Step 2: Build the Project

```bash
mvn clean install
```

Expected output: `BUILD SUCCESS`

## Step 3: Run the Application

```bash
mvn spring-boot:run
```

Wait for the message: `Started ApiGatewayApplication in X seconds`

## Step 4: Verify Application is Running

Open a new terminal and run:

```bash
curl http://localhost:8080/actuator/health
```

Expected response:
```json
{
  "status": "UP"
}
```

## Step 5: Test the APIs

### Get All Users
```bash
curl http://localhost:8080/api/users
```

### Get All Products
```bash
curl http://localhost:8080/api/products
```

### Get All Orders
```bash
curl http://localhost:8080/api/orders
```

### Get All Payments
```bash
curl http://localhost:8080/api/payments
```

## Step 6: Create New Data

### Create a User
```bash
curl -X POST http://localhost:8080/api/users \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Alice Johnson",
    "email": "alice@example.com",
    "phone": "5551234567"
  }'
```

### Create a Product
```bash
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Gaming Mouse",
    "description": "RGB Gaming Mouse",
    "price": 49.99,
    "stock": 100,
    "category": "Accessories"
  }'
```

### Create an Order
```bash
curl -X POST http://localhost:8080/api/orders \
  -H "Content-Type: application/json" \
  -d '{
    "userId": 1,
    "productId": 1,
    "quantity": 2,
    "totalAmount": 1999.98
  }'
```

### Process a Payment
```bash
curl -X POST http://localhost:8080/api/payments \
  -H "Content-Type: application/json" \
  -d '{
    "orderId": 1,
    "amount": 199.98,
    "paymentMethod": "CREDIT_CARD"
  }'
```

## Step 7: Update Data

### Update User
```bash
curl -X PUT http://localhost:8080/api/users/1 \
  -H "Content-Type: application/json" \
  -d '{
    "name": "John Doe Updated",
    "email": "john.updated@example.com",
    "phone": "9999999999"
  }'
```

### Update Order Status
```bash
curl -X PATCH "http://localhost:8080/api/orders/1/status?status=COMPLETED"
```

## Step 8: Query Specific Data

### Get User by ID
```bash
curl http://localhost:8080/api/users/1
```

### Get Product by Category
```bash
curl http://localhost:8080/api/products/category/Electronics
```

### Get Orders by User
```bash
curl http://localhost:8080/api/orders/user/1
```

### Get Payment by Order
```bash
curl http://localhost:8080/api/payments/order/1
```

## Step 9: Delete Data

### Delete a User
```bash
curl -X DELETE http://localhost:8080/api/users/1
```

### Delete an Order
```bash
curl -X DELETE http://localhost:8080/api/orders/1
```

## Step 10: Run Automated Tests

```bash
chmod +x test-apis.sh
./test-apis.sh
```

## Common Issues & Solutions

### Issue: Port 8080 already in use
**Solution**: Kill the process using port 8080
```bash
# macOS/Linux
lsof -ti:8080 | xargs kill -9

# Or change port in application.yml
server:
  port: 8081
```

### Issue: Maven build fails
**Solution**: Clean and rebuild
```bash
mvn clean
mvn install -U
```

### Issue: Application won't start
**Solution**: Check Java version
```bash
java -version
# Should be 17 or higher
```

## Stopping the Application

Press `Ctrl + C` in the terminal where the application is running.

## Next Steps

1. Read [API_DOCUMENTATION.md](API_DOCUMENTATION.md) for complete API reference
2. Check [ARCHITECTURE.md](ARCHITECTURE.md) for system architecture
3. Review [PROJECT_STRUCTURE.md](PROJECT_STRUCTURE.md) for code organization
4. See [REFACTORING_SUMMARY.md](REFACTORING_SUMMARY.md) for implementation details

## Sample Workflow

```bash
# 1. Start application
mvn spring-boot:run

# 2. In another terminal, create a user
curl -X POST http://localhost:8080/api/users \
  -H "Content-Type: application/json" \
  -d '{"name":"Bob","email":"bob@test.com","phone":"1234567890"}'

# 3. Create a product
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -d '{"name":"Laptop","description":"Gaming Laptop","price":1299.99,"stock":10,"category":"Electronics"}'

# 4. Create an order
curl -X POST http://localhost:8080/api/orders \
  -H "Content-Type: application/json" \
  -d '{"userId":3,"productId":4,"quantity":1,"totalAmount":1299.99}'

# 5. Process payment
curl -X POST http://localhost:8080/api/payments \
  -H "Content-Type: application/json" \
  -d '{"orderId":3,"amount":1299.99,"paymentMethod":"DEBIT_CARD"}'

# 6. Verify order
curl http://localhost:8080/api/orders/3

# 7. Update order status
curl -X PATCH "http://localhost:8080/api/orders/3/status?status=SHIPPED"
```

## Success Indicators

✅ Application starts without errors
✅ Health endpoint returns `{"status":"UP"}`
✅ All GET requests return data
✅ POST requests create new resources
✅ PUT/PATCH requests update resources
✅ DELETE requests remove resources
✅ All responses follow ApiResponse format

## Support

For issues or questions:
1. Check the documentation files
2. Review the code comments
3. Check application logs
4. Verify prerequisites are met

Happy coding! 🚀
