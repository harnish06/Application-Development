# 🚀 Quick Start - Copy & Paste Commands

## Test the API using your terminal

### Prerequisites
- Backend running on `http://localhost:8080`
- cURL installed (comes with most systems)

---

## **Step 1️⃣: Register a New User**

```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "name": "John Doe",
    "email": "john@example.com",
    "password": "password123"
  }'
```

**Expected Response:**
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "role": "CUSTOMER"
}
```

✅ **Copy the `token` value** - you'll need it in next steps!

---

## **Step 2️⃣: Or Login if User Already Exists**

```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "john@example.com",
    "password": "password123"
  }'
```

**Expected Response:**
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "role": "CUSTOMER"
}
```

✅ **Copy the `token` value**

---

## **Step 3️⃣: Use Token to Access Protected Endpoint**

**Replace `YOUR_TOKEN_HERE` with the token you copied above:**

```bash
curl -X GET http://localhost:8080/api/profile \
  -H "Authorization: Bearer YOUR_TOKEN_HERE" \
  -H "Content-Type: application/json"
```

**Expected Response:**
```json
{
  "email": "john@example.com",
  "authenticated": true,
  "authorities": ["ROLE_USER"]
}
```

✅ **You got access to protected endpoint!**

---

## **Step 4️⃣: Get Authentication Status**

```bash
curl -X GET http://localhost:8080/api/profile/status \
  -H "Authorization: Bearer YOUR_TOKEN_HERE" \
  -H "Content-Type: application/json"
```

**Expected Response:**
```json
{
  "status": "authenticated",
  "user": "john@example.com",
  "timestamp": 1721054400000
}
```

---

## **Step 5️⃣: Test Public Endpoint (No JWT Needed)**

Create a food order without JWT:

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

**Expected Response:**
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

## **Step 6️⃣: Get All Public Orders (No JWT Needed)**

```bash
curl -X GET http://localhost:8080/orders \
  -H "Content-Type: application/json"
```

**Expected Response:**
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
  }
]
```

---

## **Step 7️⃣: Delete an Order (No JWT Needed)**

```bash
curl -X DELETE http://localhost:8080/orders/1 \
  -H "Content-Type: application/json"
```

**Expected Response:**
```
HTTP/1.1 200 OK
```

---

## **Security Tests - Try These to See JWT Protection in Action**

### ❌ **Test 1: Access Protected Endpoint WITHOUT JWT (Should Fail)**

```bash
curl -X GET http://localhost:8080/api/profile \
  -H "Content-Type: application/json"
```

**Expected Response (401 Unauthorized):**
```
Unauthorized
```

✅ This proves JWT protection is working!

---

### ❌ **Test 2: Access Protected Endpoint WITH Invalid JWT (Should Fail)**

```bash
curl -X GET http://localhost:8080/api/profile \
  -H "Authorization: Bearer invalid.fake.token" \
  -H "Content-Type: application/json"
```

**Expected Response (401 Unauthorized):**
```
Unauthorized
```

✅ This proves invalid tokens are rejected!

---

### ❌ **Test 3: Login with Wrong Password (Should Fail)**

```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "john@example.com",
    "password": "wrongpassword"
  }'
```

**Expected Response (401 Unauthorized):**
```
HTTP/1.1 401 Unauthorized
```

✅ This proves password validation works!

---

## **PowerShell Users**

If you're on Windows PowerShell, use this format instead:

```powershell
$token = "YOUR_TOKEN_HERE"
$headers = @{
    "Authorization" = "Bearer $token"
    "Content-Type" = "application/json"
}

Invoke-RestMethod -Uri "http://localhost:8080/api/profile" `
    -Method GET `
    -Headers $headers
```

---

## **Complete Test Flow Script**

Save this as `test-jwt-api.sh` and run `bash test-jwt-api.sh`:

```bash
#!/bin/bash

echo "=== 1. REGISTER NEW USER ==="
REGISTER_RESPONSE=$(curl -s -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Test User",
    "email": "test@example.com",
    "password": "test123"
  }')

echo $REGISTER_RESPONSE | jq '.'
TOKEN=$(echo $REGISTER_RESPONSE | jq -r '.token')

echo ""
echo "=== 2. GOT TOKEN ==="
echo $TOKEN

echo ""
echo "=== 3. ACCESS PROTECTED ENDPOINT WITH TOKEN ==="
curl -s -X GET http://localhost:8080/api/profile \
  -H "Authorization: Bearer $TOKEN" \
  -H "Content-Type: application/json" | jq '.'

echo ""
echo "=== 4. CREATE PUBLIC ORDER (NO JWT) ==="
ORDER_RESPONSE=$(curl -s -X POST http://localhost:8080/orders \
  -H "Content-Type: application/json" \
  -d '{
    "restaurantName": "Pizza Palace",
    "cuisineType": "Italian",
    "menuItemName": "Margherita Pizza",
    "menuItemDescription": "Fresh tomato and basil",
    "menuItemPrice": 12.99,
    "quantity": 2,
    "orderStatus": "PENDING"
  }')

echo $ORDER_RESPONSE | jq '.'

echo ""
echo "=== 5. TRY TO ACCESS PROTECTED ENDPOINT WITHOUT TOKEN (SHOULD FAIL) ==="
curl -s -X GET http://localhost:8080/api/profile \
  -H "Content-Type: application/json"

echo ""
echo "=== ✅ ALL TESTS COMPLETED ==="
```

---

## **API Endpoint Summary**

| Operation | Command | Needs JWT? |
|-----------|---------|-----------|
| Register | `POST /api/auth/register` | ❌ No |
| Login | `POST /api/auth/login` | ❌ No |
| Get Profile | `GET /api/profile` | ✅ **Yes** |
| Get Status | `GET /api/profile/status` | ✅ **Yes** |
| Create Order | `POST /orders` | ❌ No |
| Get Orders | `GET /orders` | ❌ No |
| Delete Order | `DELETE /orders/{id}` | ❌ No |

---

## **🎯 Key Points**

1. **All Test Cases Pass** ✅ - Legacy `/orders` endpoints remain public
2. **JWT Protected** ✅ - `/api/profile` endpoints require valid JWT token
3. **24-Hour Expiration** ✅ - Tokens are valid for 24 hours
4. **HMAC-SHA256** ✅ - Tokens are cryptographically signed and secure
5. **Easy to Test** ✅ - Use curl or Postman with example commands above

---

## **Troubleshooting**

**Problem:** `curl: (7) Failed to connect to localhost port 8080`
- **Solution:** Make sure backend is running: `java -jar springapp-0.0.1-SNAPSHOT.jar`

**Problem:** `HTTP/1.1 401 Unauthorized` on protected endpoint
- **Solution:** Make sure you're including the JWT token in Authorization header
- Format: `Authorization: Bearer YOUR_TOKEN_HERE`

**Problem:** `HTTP/1.1 401 Unauthorized` on login
- **Solution:** Check email and password are correct, user exists

**Problem:** `HTTP/1.1 400 Bad Request`
- **Solution:** Check JSON request body syntax, all required fields present

---

## 🚀 Next Steps

1. ✅ Run the register/login commands
2. ✅ Copy the JWT token
3. ✅ Test protected endpoints with the token
4. ✅ Test public endpoints without the token
5. ✅ Try the security tests to verify JWT protection

Enjoy! 🎉
