# Ejemplos de API

## Login

```http
POST /api/auth/login
Content-Type: application/json

{"email":"admin@restaurant.local","password":"Admin123!"}
```

```json
{
  "accessToken": "eyJ...",
  "tokenType": "Bearer",
  "expiresIn": 28800000,
  "user": {
    "id": 1,
    "fullName": "Administrador",
    "email": "admin@restaurant.local",
    "roles": ["ROLE_ADMIN"],
    "permissions": ["ADMIN", "TABLES_WRITE"]
  }
}
```

## Abrir pedido y agregar producto

```http
POST /api/orders
Authorization: Bearer {{token}}
Content-Type: application/json

{"tableId":1}
```

```http
POST /api/orders/1/items
Authorization: Bearer {{token}}
Content-Type: application/json

{"menuItemId":1,"quantity":2,"notes":"Una sin sal"}
```

## Facturar

```http
POST /api/orders/1/invoice
Authorization: Bearer {{token}}
Content-Type: application/json

{"paymentMethod":"CARD"}
```

```json
{
  "id": 1,
  "number": "FAC-20260630-000001",
  "tableNumber": 1,
  "employee": "Administrador",
  "paymentMethod": "CARD",
  "subtotal": 25000.00,
  "tip": 2500.00,
  "total": 27500.00,
  "items": [
    {"product":"Hamburguesa de la casa","quantity":2,"unitPrice":12500.00,"subtotal":25000.00}
  ]
}
```

Los errores siguen RFC 9457 `application/problem+json`; los errores de validación agregan
un mapa `errors` por campo.
