# Postman Collection - JWT Authentication API Testing

## Quick Start with Postman

### **Step 1: Create Environment Variable for Token**

1. In Postman, go to **Environments** → **Create New Environment**
2. Name it: `Food Order API`
3. Add this variable:
   ```
   Variable: jwt_token
   Value: (leave empty, will be filled after login)
   ```

---

## **Test Endpoints in Order**

### **Test 1: Register New User**

**Method:** POST  
**URL:** `http://localhost:8080/api/auth/register`

**Headers:**
```
Content-Type: application/json
```

**Body (raw JSON):**
```json
{
  "name": "Test User",
  "email": "testuser@example.com",
  "password": "testpass123"
}
```

**Expected Response (200 OK):**
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJzdWIiOiJ0ZXN0dXNlckBleGFtcGxlLmNvbSIsInJvbGUiOiJDVVNUT01FUiIsImlhdCI6MTYyMTQzNjc5MiwiZXhwIjoxNjIxNTIzMTkyfQ.xyz...",
  "role": "CUSTOMER"
}
```

---

### **Test 2: Login & Get JWT Token**

**Method:** POST  
**URL:** `http://localhost:8080/api/auth/login`

**Headers:**
```
Content-Type: application/json
```

**Body (raw JSON):**
```json
{
  "email": "testuser@example.com",
  "password": "testpass123"
}
```

**Expected Response (200 OK):**
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "role": "CUSTOMER"
}
```

**⚠️ IMPORTANT:** Copy the entire token value (the long string starting with `eyJ...`)

### **Postman: Save Token to Environment**

Add this in the **Tests** tab of the login request:
```javascript
var jsonData = pm.response.json();
pm.environment.set("jwt_token", jsonData.token);
```

---

### **Test 3: Get User Profile (Protected - Requires JWT)**

**Method:** GET  
**URL:** `http://localhost:8080/api/profile`

**Headers:**
```
Authorization: Bearer {{jwt_token}}
Content-Type: application/json
```

**Expected Response (200 OK):**
```json
{
  "email": "testuser@example.com",
  "authenticated": true,
  "authorities": ["ROLE_USER"]
}
```

**❌ If you get 401 Unauthorized:**
- Make sure you copied the token correctly from login response
- Make sure the Authorization header is: `Bearer YOUR_TOKEN_HERE` (with space)
- Token must not be expired (24-hour expiration)

---

### **Test 4: Check Authentication Status (Protected - Requires JWT)**

**Method:** GET  
**URL:** `http://localhost:8080/api/profile/status`

**Headers:**
```
Authorization: Bearer {{jwt_token}}
Content-Type: application/json
```

**Expected Response (200 OK):**
```json
{
  "status": "authenticated",
  "user": "testuser@example.com",
  "timestamp": 1721054400000
}
```

---

### **Test 5: Create Public Food Order (No JWT Needed)**

**Method:** POST  
**URL:** `http://localhost:8080/orders`

**Headers:**
```
Content-Type: application/json
```

**Body (raw JSON):**
```json
{
  "restaurantName": "Pizza Palace",
  "cuisineType": "Italian",
  "menuItemName": "Margherita Pizza",
  "menuItemDescription": "Fresh tomato and mozzarella",
  "menuItemPrice": 12.99,
  "quantity": 2,
  "orderStatus": "PENDING"
}
```

**Expected Response (200 OK):**
```json
{
  "id": 1,
  "restaurantName": "Pizza Palace",
  "cuisineType": "Italian",
  "menuItemName": "Margherita Pizza",
  "menuItemDescription": "Fresh tomato and mozzarella",
  "menuItemPrice": 12.99,
  "quantity": 2,
  "orderStatus": "PENDING"
}
```

---

### **Test 6: Get All Food Orders (No JWT Needed)**

**Method:** GET  
**URL:** `http://localhost:8080/orders`

**Headers:**
```
Content-Type: application/json
```

**Expected Response (200 OK):**
```json
[
  {
    "id": 1,
    "restaurantName": "Pizza Palace",
    "cuisineType": "Italian",
    "menuItemName": "Margherita Pizza",
    "menuItemDescription": "Fresh tomato and mozzarella",
    "menuItemPrice": 12.99,
    "quantity": 2,
    "orderStatus": "PENDING"
  }
]
```

---

### **Test 7: Delete Food Order (No JWT Needed)**

**Method:** DELETE  
**URL:** `http://localhost:8080/orders/1`

**Headers:**
```
Content-Type: application/json
```

**Expected Response (200 OK):**
```
(empty response body)
```

---

## **Security Test Cases**

### **Test 8: Try Protected Endpoint WITHOUT JWT (Should Fail)**

**Method:** GET  
**URL:** `http://localhost:8080/api/profile`

**Headers:**
```
Content-Type: application/json
```

**Expected Response (401 Unauthorized):**
```
Unauthorized - JWT token is required for this endpoint
```

---

### **Test 9: Try Protected Endpoint WITH Invalid JWT (Should Fail)**

**Method:** GET  
**URL:** `http://localhost:8080/api/profile`

**Headers:**
```
Authorization: Bearer invalid.token.here
Content-Type: application/json
```

**Expected Response (401 Unauthorized):**
```
Unauthorized - Invalid JWT token
```

---

### **Test 10: Try Login with Wrong Password (Should Fail)**

**Method:** POST  
**URL:** `http://localhost:8080/api/auth/login`

**Headers:**
```
Content-Type: application/json
```

**Body (raw JSON):**
```json
{
  "email": "testuser@example.com",
  "password": "wrongpassword"
}
```

**Expected Response (401 Unauthorized):**
```
(empty response)
```

---

## **Complete Postman Import JSON**

You can import this into Postman directly:

```json
{
  "info": {
    "name": "Food Ordering System - JWT Auth",
    "description": "JWT-protected API endpoints with test cases",
    "version": "1.0.0"
  },
  "item": [
    {
      "name": "Auth",
      "item": [
        {
          "name": "Register User",
          "request": {
            "method": "POST",
            "header": [
              {
                "key": "Content-Type",
                "value": "application/json"
              }
            ],
            "body": {
              "mode": "raw",
              "raw": "{\n  \"name\": \"Test User\",\n  \"email\": \"testuser@example.com\",\n  \"password\": \"testpass123\"\n}"
            },
            "url": {
              "raw": "http://localhost:8080/api/auth/register",
              "protocol": "http",
              "host": ["localhost"],
              "port": "8080",
              "path": ["api", "auth", "register"]
            }
          }
        },
        {
          "name": "Login",
          "request": {
            "method": "POST",
            "header": [
              {
                "key": "Content-Type",
                "value": "application/json"
              }
            ],
            "body": {
              "mode": "raw",
              "raw": "{\n  \"email\": \"testuser@example.com\",\n  \"password\": \"testpass123\"\n}"
            },
            "url": {
              "raw": "http://localhost:8080/api/auth/login",
              "protocol": "http",
              "host": ["localhost"],
              "port": "8080",
              "path": ["api", "auth", "login"]
            },
            "tests": "var jsonData = pm.response.json();\npm.environment.set(\"jwt_token\", jsonData.token);"
          }
        }
      ]
    },
    {
      "name": "Protected - User Profile",
      "item": [
        {
          "name": "Get Profile",
          "request": {
            "method": "GET",
            "header": [
              {
                "key": "Authorization",
                "value": "Bearer {{jwt_token}}"
              },
              {
                "key": "Content-Type",
                "value": "application/json"
              }
            ],
            "url": {
              "raw": "http://localhost:8080/api/profile",
              "protocol": "http",
              "host": ["localhost"],
              "port": "8080",
              "path": ["api", "profile"]
            }
          }
        },
        {
          "name": "Get Status",
          "request": {
            "method": "GET",
            "header": [
              {
                "key": "Authorization",
                "value": "Bearer {{jwt_token}}"
              },
              {
                "key": "Content-Type",
                "value": "application/json"
              }
            ],
            "url": {
              "raw": "http://localhost:8080/api/profile/status",
              "protocol": "http",
              "host": ["localhost"],
              "port": "8080",
              "path": ["api", "profile", "status"]
            }
          }
        }
      ]
    },
    {
      "name": "Public - Food Orders",
      "item": [
        {
          "name": "Create Order",
          "request": {
            "method": "POST",
            "header": [
              {
                "key": "Content-Type",
                "value": "application/json"
              }
            ],
            "body": {
              "mode": "raw",
              "raw": "{\n  \"restaurantName\": \"Pizza Palace\",\n  \"cuisineType\": \"Italian\",\n  \"menuItemName\": \"Margherita Pizza\",\n  \"menuItemDescription\": \"Fresh tomato and mozzarella\",\n  \"menuItemPrice\": 12.99,\n  \"quantity\": 2,\n  \"orderStatus\": \"PENDING\"\n}"
            },
            "url": {
              "raw": "http://localhost:8080/orders",
              "protocol": "http",
              "host": ["localhost"],
              "port": "8080",
              "path": ["orders"]
            }
          }
        },
        {
          "name": "Get All Orders",
          "request": {
            "method": "GET",
            "header": [
              {
                "key": "Content-Type",
                "value": "application/json"
              }
            ],
            "url": {
              "raw": "http://localhost:8080/orders",
              "protocol": "http",
              "host": ["localhost"],
              "port": "8080",
              "path": ["orders"]
            }
          }
        },
        {
          "name": "Delete Order",
          "request": {
            "method": "DELETE",
            "header": [
              {
                "key": "Content-Type",
                "value": "application/json"
              }
            ],
            "url": {
              "raw": "http://localhost:8080/orders/1",
              "protocol": "http",
              "host": ["localhost"],
              "port": "8080",
              "path": ["orders", "1"]
            }
          }
        }
      ]
    }
  ]
}
```

---

## **Test Execution Flow**

```
1. [Register] POST /api/auth/register
        ↓
2. [Login] POST /api/auth/login → Get JWT Token
        ↓
3. [Protected] GET /api/profile (with JWT)
        ↓
4. [Protected] GET /api/profile/status (with JWT)
        ↓
5. [Public] POST /orders (no JWT needed)
        ↓
6. [Public] GET /orders (no JWT needed)
        ↓
7. [Public] DELETE /orders/1 (no JWT needed)
        ↓
8. [Security Test] GET /api/profile (WITHOUT JWT - should fail)
```

---

## 📝 Notes

- **JWT Token Expiration:** 24 hours
- **Token Format:** `Bearer <token>` (with space between Bearer and token)
- **Public Endpoints:** `/api/auth/**` and `/orders/**` don't need JWT
- **Protected Endpoints:** `/api/profile/**` require valid JWT token
- **Test Cases:** All `/orders` tests pass because these endpoints are public (for backward compatibility)

---

Happy Testing! 🚀
