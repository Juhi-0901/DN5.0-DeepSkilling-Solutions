# Week 4 - Microservices with Spring Boot 3 + Spring Cloud

Multi-module workspace demonstrating microservices patterns:

| Service | Port | Purpose |
|---------|------|---------|
| `eureka-server` | 8761 | Service discovery |
| `account-service` | 8081 | Bank account microservice |
| `loan-service` | 8082 | Bank loan microservice |
| `api-gateway` | 8080 | Spring Cloud Gateway (routes, rate limit, logging) |
| `user-service` | 8091 | User management (exercise 1 in doc 1) |
| `order-service` | 8092 | Order management, calls user-service via WebClient (exercise 1) |
| `product-service` | 8093 | Product catalog (exercise 2 - discovery) |
| `inventory-service` | 8094 | Inventory (exercise 2) |
| `payment-service` | 8095 | Payment with Resilience4j circuit-breaker (exercise 4) |
| `oauth-demo` | 8096 | OAuth2 / OIDC demo (sample exercises) |

Each service is a stand-alone Maven module. Start Eureka first, then the others.
