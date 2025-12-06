# Postman Collection Guide

## Quick Start

### Import Collection

1. **Open Postman**
2. Click **Import** button (top left)
3. Select **postman_collection.json**
4. Collection imported with all 21 requests!

## What's Included

✅ **21 API Requests** organized in folders:
- **Users** (5 requests)
- **Orders** (6 requests)
- **Products** (6 requests)
- **Payments** (5 requests)
- **Health Check** (2 requests)

✅ **Environment Variable**: `{{baseUrl}}` = http://localhost:8080

## Using the Collection

### Step 1: Start Your Application
```bash
mvn spring-boot:run
```

### Step 2: Test Endpoints

#### Users Service
1. **Get All Users** - See existing users
2. **Create User** - Add new user
3. **Get User By ID** - Fetch specific user
4. **Update User** - Modify user details
5. **Delete User** - Remove user

#### Orders Service
1. **Get All Orders** - View all orders
2. **Create Order** - Place new order
3. **Get Order By ID** - Fetch specific order
4. **Get Orders By User ID** - User's orders
5. **Update Order Status** - Change status
6. **Delete Order** - Cancel order

#### Products Service
1. **Get All Products** - Browse catalog
2. **Create Product** - Add new product
3. **Get Product By ID** - View details
4. **Get Products By Category** - Filter by category
5. **Update Product** - Modify product
6. **Delete Product** - Remove product

#### Payments Service
1. **Get All Payments** - View all payments
2. **Process Payment** - Create payment
3. **Get Payment By ID** - Payment details
4. **Get Payment By Order ID** - Order payment
5. **Update Payment Status** - Change status

#### Health Check
1. **Health Check** - Application status
2. **Gateway Routes** - View routes

## Sample Workflow

### Complete Order Flow

1. **Create User**
   ```
   POST /api/users
   Body: {"name":"Alice","email":"alice@test.com","phone":"5551234567"}
   ```

2. **Create Product**
   ```
   POST /api/products
   Body: {"name":"Mouse","description":"Gaming Mouse","price":49.99,"stock":100,"category":"Accessories"}
   ```

3. **Create Order**
   ```
   POST /api/orders
   Body: {"userId":3,"productId":4,"quantity":2,"totalAmount":99.98}
   ```

4. **Process Payment**
   ```
   POST /api/payments
   Body: {"orderId":3,"amount":99.98,"paymentMethod":"CREDIT_CARD"}
   ```

5. **Update Order Status**
   ```
   PATCH /api/orders/3/status?status=COMPLETED
   ```

6. **Verify Everything**
   - Get Order: `GET /api/orders/3`
   - Get Payment: `GET /api/payments/order/3`

## Environment Variables

The collection uses `{{baseUrl}}` variable:

### Default Environment
- **baseUrl**: http://localhost:8080

### Create Custom Environment

1. Click **Environments** (left sidebar)
2. Click **+** to create new
3. Name it "Local Development"
4. Add variable:
   - Variable: `baseUrl`
   - Initial Value: `http://localhost:8080`
   - Current Value: `http://localhost:8080`
5. Save and select environment

### Multiple Environments

**Development**
```
baseUrl = http://localhost:8080
```

**Staging**
```
baseUrl = http://staging.example.com
```

**Production**
```
baseUrl = https://api.example.com
```

## Request Examples

### Create User
```json
POST {{baseUrl}}/api/users
Content-Type: application/json

{
  "name": "John Doe",
  "email": "john@example.com",
  "phone": "1234567890"
}
```

### Create Order
```json
POST {{baseUrl}}/api/orders
Content-Type: application/json

{
  "userId": 1,
  "productId": 1,
  "quantity": 2,
  "totalAmount": 199.98
}
```

### Update Status
```
PATCH {{baseUrl}}/api/orders/1/status?status=COMPLETED
```

## Response Format

All responses follow this structure:

```json
{
  "success": true,
  "message": "Success",
  "data": { ... },
  "timestamp": "2024-12-06T15:30:00"
}
```

## Testing Tips

### 1. Run Collection
- Click **...** next to collection name
- Select **Run collection**
- Click **Run** to test all endpoints

### 2. Save Responses
- Click **Save Response**
- Use as examples for documentation

### 3. Add Tests
Click **Tests** tab and add:
```javascript
pm.test("Status code is 200", function () {
    pm.response.to.have.status(200);
});

pm.test("Response has success field", function () {
    var jsonData = pm.response.json();
    pm.expect(jsonData).to.have.property('success');
});
```

### 4. Extract Variables
```javascript
// Save user ID from response
var jsonData = pm.response.json();
pm.environment.set("userId", jsonData.data.id);

// Use in next request: {{userId}}
```

## Advanced Features

### Pre-request Scripts
```javascript
// Generate random email
pm.environment.set("randomEmail", 
    "user" + Math.floor(Math.random() * 1000) + "@test.com"
);
```

### Chain Requests
1. Create User → Save ID
2. Create Product → Save ID
3. Create Order → Use saved IDs
4. Process Payment → Use order ID

### Automated Testing
```javascript
pm.test("User created successfully", function () {
    pm.response.to.have.status(201);
    var jsonData = pm.response.json();
    pm.expect(jsonData.success).to.be.true;
    pm.expect(jsonData.data).to.have.property('id');
});
```

## Troubleshooting

### Issue: Connection Refused
**Solution**: Ensure application is running
```bash
mvn spring-boot:run
```

### Issue: 404 Not Found
**Solution**: Check endpoint URL and method

### Issue: 500 Internal Server Error
**Solution**: Check request body format

### Issue: Empty Response
**Solution**: Verify Content-Type header

## Export Collection

1. Click **...** next to collection
2. Select **Export**
3. Choose **Collection v2.1**
4. Save file
5. Share with team

## Import to Other Tools

### Insomnia
1. Open Insomnia
2. Click **Create** → **Import**
3. Select `postman_collection.json`

### Thunder Client (VS Code)
1. Install Thunder Client extension
2. Click **Collections**
3. Click **Import**
4. Select file

## Collection Structure

```
Enterprise Spring Boot Microservices API
├── Users/
│   ├── Get All Users
│   ├── Get User By ID
│   ├── Create User
│   ├── Update User
│   └── Delete User
├── Orders/
│   ├── Get All Orders
│   ├── Get Order By ID
│   ├── Get Orders By User ID
│   ├── Create Order
│   ├── Update Order Status
│   └── Delete Order
├── Products/
│   ├── Get All Products
│   ├── Get Product By ID
│   ├── Get Products By Category
│   ├── Create Product
│   ├── Update Product
│   └── Delete Product
├── Payments/
│   ├── Get All Payments
│   ├── Get Payment By ID
│   ├── Get Payment By Order ID
│   ├── Process Payment
│   └── Update Payment Status
└── Health Check/
    ├── Health Check
    └── Gateway Routes
```

## Quick Commands

| Action | Shortcut |
|--------|----------|
| Send Request | Ctrl/Cmd + Enter |
| Save Request | Ctrl/Cmd + S |
| New Request | Ctrl/Cmd + N |
| Search | Ctrl/Cmd + F |
| Format JSON | Ctrl/Cmd + B |

## Next Steps

1. ✅ Import collection
2. ✅ Start application
3. ✅ Test all endpoints
4. ✅ Create environment
5. ✅ Add tests
6. ✅ Share with team

Happy Testing! 🚀
