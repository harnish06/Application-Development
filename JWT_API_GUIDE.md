# 🔐 JWT Authentication API Guide

## Overview
This guide explains all API endpoints, which ones require JWT authentication, and how to use them.

---

## 🔓 **STEP 1: Get JWT Token (No Authentication Needed)**

### **POST `/api/auth/register`** - Register New User
**Authentication:** ❌ Not Required

**Request Body:**
```json
{
  "name": "John Doe",
  "email": "john@example.com",
  "password": "password123"
}
```

**Response (200 OK):**
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJzdWIiOiJqb2huQGV4YW1wbGUuY29tIiwicm9sZSI6IkNVU1RPTUVSIiwiaWF0IjoxNjIxNDM2NzkyLCJleHAiOjE2MjE1MjMxOTJ9.xyz...",
  "role": "CUSTOMER"
}
```

---

### **POST `/api/auth/login`** - Login & Get JWT Token
**Authentication:** ❌ Not Required

**Request Body:**
```json
{
  "email": "john@example.com",
  "password": "password123"
}
```

**Response (200 OK):**
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "role": "CUSTOMER"
}
```

**Error Response (401 Unauthorized):**
```
Invalid credentials
```

---

## 🔐 **STEP 2: Use JWT Token to Access Protected Endpoints**

> **Copy the token from login/register response and include it in the Authorization header:**
> ```
> Authorization: Bearer <your_token_here>
> ```

---

## 📊 Protected Endpoints (Require JWT Token)

### **GET `/api/profile`** - Get Your User Profile
**Authentication:** ✅ **REQUIRED** (JWT Token)

**Request Headers:**
```
Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...
```

**Response (200 OK):**
```json
{
  "email": "john@example.com",
  "authenticated": true,
  "authorities": ["ROLE_USER"]
}
```

**Error Response (401 Unauthorized):**
```
No JWT token provided or invalid token
```

---

### **GET `/api/profile/status`** - Check Authentication Status
**Authentication:** ✅ **REQUIRED** (JWT Token)

**Request Headers:**
```
Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...
```

**Response (200 OK):**
```json
{
  "status": "authenticated",
  "user": "john@example.com",
  "timestamp": 1721054400000
}
```

**Error Response (401 Unauthorized):**
```
No JWT token provided or invalid token
```

---

## 📦 Public Legacy Endpoints (No Authentication Needed)

These endpoints are **public for backward compatibility** with existing test cases.

### **POST `/orders`** - Place Food Order
**Authentication:** ❌ Not Required

**Request Body:**
```json
{
  "restaurantName": "Pizza Palace",
  "cuisineType": "Italian",
  "menuItemName": "Margherita Pizza",
  "menuItemDescription": "Fresh tomato and basil",
  "menuItemPrice": 12.99,
  "quantity": 2,
  "orderStatus": "PENDING"
}
```

**Response (200 OK):**
```json
{
  "id": 1,
  "restaurantName": "Pizza Palace",
  "cuisineType": "Italian",
  "menuItemName": "Margherita Pizza",
  "menuItemDescription": "Fresh tomato and basil",
  "menuItemPrice": 12.99,
  "quantity": 2,
  "orderStatus": "PENDING"
}
```

---

### **GET `/orders`** - Get All Food Orders
**Authentication:** ❌ Not Required

**Response (200 OK):**
```json
[
  {
    "id": 1,
    "restaurantName": "Pizza Palace",
    "cuisineType": "Italian",
    "menuItemName": "Margherita Pizza",
    "menuItemDescription": "Fresh tomato and basil",
    "menuItemPrice": 12.99,
    "quantity": 2,
    "orderStatus": "PENDING"
  },
  {
    "id": 2,
    "restaurantName": "Burger King",
    "cuisineType": "American",
    "menuItemName": "Whopper",
    "menuItemDescription": "Flame-grilled burger",
    "menuItemPrice": 8.99,
    "quantity": 1,
    "orderStatus": "CONFIRMED"
  }
]
```

---

### **DELETE `/orders/{id}`** - Delete Food Order
**Authentication:** ❌ Not Required

**Path Parameters:**
- `id` (required): Order ID to delete (e.g., `/orders/1`)

**Response (200 OK):**
```
Empty response with status 200
```

---

## 🧪 Testing with cURL Examples

### **1. Register a New User**
```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "name": "John Doe",
    "email": "john@example.com",
    "password": "password123"
  }'
```

### **2. Login to Get JWT Token**
```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "john@example.com",
    "password": "password123"
  }'
```

**Copy the token from response**

### **3. Access Protected Endpoint with JWT Token**
```bash
curl -X GET http://localhost:8080/api/profile \
  -H "Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9..."
```

### **4. Try Accessing Protected Endpoint WITHOUT Token (Should Fail)**
```bash
curl -X GET http://localhost:8080/api/profile
```

**Response:** `401 Unauthorized`

### **5. Place a Public Order (No JWT Needed)**
```bash
curl -X POST http://localhost:8080/orders \
  -H "Content-Type: application/json" \
  -d '{
    "restaurantName": "Pizza Palace",
    "cuisineType": "Italian",
    "menuItemName": "Margherita Pizza",
    "menuItemDescription": "Fresh tomato and basil",
    "menuItemPrice": 12.99,
    "quantity": 2,
    "orderStatus": "PENDING"
  }'
```

### **6. Get All Public Orders (No JWT Needed)**
```bash
curl -X GET http://localhost:8080/orders
```

### **7. Delete Order (No JWT Needed)**
```bash
curl -X DELETE http://localhost:8080/orders/1
```

---

## 📋 API Endpoints Summary Table

| Endpoint | Method | Auth Required | Test Safe | Description |
|----------|--------|---------------|-----------|-------------|
| `/api/auth/register` | POST | ❌ No | ✅ Yes | Register new user, get JWT |
| `/api/auth/login` | POST | ❌ No | ✅ Yes | Login, get JWT token |
| `/api/profile` | GET | ✅ **Yes** | ✅ Yes | Get authenticated user profile |
| `/api/profile/status` | GET | ✅ **Yes** | ✅ Yes | Get auth status |
| `/orders` | POST | ❌ No | ✅ Yes | Create food order (legacy) |
| `/orders` | GET | ❌ No | ✅ Yes | Get all food orders (legacy) |
| `/orders/{id}` | DELETE | ❌ No | ✅ Yes | Delete food order (legacy) |

---

## 🔑 JWT Token Structure

**What's Inside Your JWT Token:**
```json
{
  "sub": "john@example.com",        // Subject (user email)
  "role": "CUSTOMER",                // User role
  "iat": 1621436792,                 // Issued at (Unix timestamp)
  "exp": 1621523192                  // Expiration (24 hours later)
}
```

**Token Validity:** 24 hours from login

---

## ❌ Common Errors

### **401 Unauthorized - Missing Token**
```bash
curl http://localhost:8080/api/profile
# Error: No JWT token provided
```

**Solution:** Add the Authorization header:
```bash
curl http://localhost:8080/api/profile \
  -H "Authorization: Bearer YOUR_TOKEN_HERE"
```

### **401 Unauthorized - Invalid/Expired Token**
```bash
curl http://localhost:8080/api/profile \
  -H "Authorization: Bearer invalid.token.here"
# Error: Invalid JWT token
```

**Solution:** Get a fresh token by logging in again

### **400 Bad Request - Missing Required Fields**
```bash
curl -X POST http://localhost:8080/api/auth/login \
  -d '{"email":"john@example.com"}'
# Error: Password required
```

**Solution:** Include all required fields in request body

---

## ✅ Security Implementation

- ✅ **JWT Token Validation:** Every protected endpoint validates the token before allowing access
- ✅ **HMAC-SHA256 Signing:** Tokens are cryptographically signed, can't be forged
- ✅ **24-Hour Expiration:** Tokens expire after 24 hours for security
- ✅ **Test Case Compatibility:** Legacy `/orders` endpoints remain public to preserve existing tests
- ✅ **Role-Based Access:** (Future enhancement) Can add role-based authorization on endpoints

---

## 🧑‍💻 Integration Example (JavaScript)

```javascript
// Step 1: Register/Login to get token
async function login(email, password) {
  const response = await fetch('http://localhost:8080/api/auth/login', {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify({ email, password })
  });
  const data = await response.json();
  localStorage.setItem('jwt_token', data.token);
  return data.token;
}

// Step 2: Use token to access protected endpoints
async function getUserProfile() {
  const token = localStorage.getItem('jwt_token');
  const response = await fetch('http://localhost:8080/api/profile', {
    method: 'GET',
    headers: { 'Authorization': `Bearer ${token}` }
  });
  return await response.json();
}

// Usage
async function main() {
  await login('john@example.com', 'password123');
  const profile = await getUserProfile();
  console.log(profile);
}
```

---

## 📚 Next Steps

1. ✅ **Register a user** at `/api/auth/register`
2. ✅ **Login** at `/api/auth/login` to get JWT token
3. ✅ **Copy the token** from the response
4. ✅ **Add `Authorization: Bearer {token}` header** to protected endpoint requests
5. ✅ **Access `/api/profile`** or `/api/profile/status` with the token

**Enjoy secure API access!** 🚀
