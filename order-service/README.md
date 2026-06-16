# Order Service

Microservice quản lý đơn hàng trong hệ thống E-commerce.

## Tech Stack
- **Java**: 17
- **Spring Boot**: 3.3.0
- **Build Tool**: Gradle
- **Database**: H2 (in-memory, dev) / PostgreSQL (prod)
- **ORM**: Spring Data JPA / Hibernate

## Cấu trúc Project

```
order-service/
├── src/
│   ├── main/
│   │   ├── java/com/ecommerce/orderservice/
│   │   │   ├── controller/          # REST Controllers - nhận request, trả response
│   │   │   │   └── OrderController.java
│   │   │   ├── service/             # Business Logic Layer
│   │   │   │   ├── OrderService.java        (interface)
│   │   │   │   └── OrderServiceImpl.java    (implementation)
│   │   │   ├── repository/          # Data Access Layer
│   │   │   │   └── OrderRepository.java
│   │   │   ├── entity/              # JPA Entities (ánh xạ database)
│   │   │   │   ├── Order.java
│   │   │   │   └── OrderStatus.java
│   │   │   ├── dto/                 # Data Transfer Objects
│   │   │   │   ├── OrderRequest.java
│   │   │   │   ├── OrderResponse.java
│   │   │   │   └── ApiResponse.java
│   │   │   ├── exception/           # Exception Handling
│   │   │   │   ├── OrderNotFoundException.java
│   │   │   │   ├── DuplicateOrderException.java
│   │   │   │   └── GlobalExceptionHandler.java
│   │   │   └── OrderServiceApplication.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
│       └── java/com/ecommerce/orderservice/
│           ├── OrderServiceApplicationTests.java
│           └── OrderControllerTest.java
├── build.gradle
├── settings.gradle
└── README.md
```

## API Endpoints

| Method | Endpoint | Mô tả |
|--------|----------|-------|
| GET | `/api/v1/orders/health-check` | Health check |
| GET | `/api/v1/orders` | Lấy tất cả orders |
| GET | `/api/v1/orders/{id}` | Lấy order theo ID |
| GET | `/api/v1/orders/code/{orderCode}` | Lấy order theo code |
| POST | `/api/v1/orders` | Tạo order mới |
| PATCH | `/api/v1/orders/{id}/status` | Cập nhật trạng thái |
| DELETE | `/api/v1/orders/{id}` | Xóa order |

## Chạy Project

```bash
# Build
./gradlew build

# Run
./gradlew bootRun

# Test
./gradlew test
```

## Health Check

```
GET http://localhost:8080/api/v1/orders/health-check
Response: "Order Service is Up"
```
