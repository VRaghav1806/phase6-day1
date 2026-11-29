# Pharmacy Management System (Spring Boot, Java 21)

Basic CRUD project for Medicines and Suppliers. Uses plain `for` loops (no streams).
Data is kept in memory in the service classes (no database, no repository layer), so it resets when the app restarts.

## Run
```
mvn spring-boot:run
```
App: http://localhost:8080

## Endpoints
| Method | URL | Purpose |
|--------|-----|---------|
| POST   | /api/medicines | Add medicine |
| GET    | /api/medicines | List all |
| GET    | /api/medicines/{id} | Get one |
| PUT    | /api/medicines/{id} | Update |
| DELETE | /api/medicines/{id} | Delete |
| GET    | /api/medicines/search?name=para | Search by name |
| GET    | /api/medicines/low-stock?threshold=10 | Low stock |
| GET    | /api/medicines/expired | Expired medicines |
| POST/GET/PUT/DELETE | /api/suppliers, /api/suppliers/{id} | Supplier CRUD |
| GET    | /api/suppliers/search?name=med | Search suppliers |

## Sample request
```
curl -X POST http://localhost:8080/api/medicines -H "Content-Type: application/json" \
  -d '{"name":"Paracetamol 500mg","manufacturer":"Cipla","price":25.5,"quantity":100,"expiryDate":"2027-12-31"}'
```
