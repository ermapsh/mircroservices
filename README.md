# Spring Boot Microservices – E-Commerce System

A hands-on microservices learning project built using **Java, Spring Boot, Spring Cloud Netflix Eureka, Spring Data JPA and PostgreSQL**.

The project demonstrates how independently running Spring Boot services can communicate using service discovery, manage their own data and expose REST APIs.

## Architecture

```mermaid
flowchart TD
    Client[Client / Postman]
    Eureka[Eureka Discovery Server :8761]
    Inventory[Inventory Service :9010]
    Order[Order Service :9020]
    Gateway[API Gateway - Planned]

    Client --> Inventory
    Client --> Order

    Inventory -. Register .-> Eureka
    Order -. Register .-> Eureka

    Inventory -->|Discover orderService| Eureka
    Inventory -->|RestClient HTTP call| Order
```

### Services

| Service | Port | Responsibility |
|---|---:|---|
| discoveryService | 8761 | Service registration and discovery |
| inventoryService | 9010 | Product and inventory management |
| orderService | 9020 | Order and order-item management |
| api_gateway | TBD | Gateway module (implementation pending) |

## Technology Stack

- **Language:** Java 25
- **Framework:** Spring Boot 4.2.0
- **Microservices:** Spring Cloud
- **Service Discovery:** Netflix Eureka Server and Client
- **API Communication:** REST, Spring RestClient
- **Database:** PostgreSQL
- **ORM:** Spring Data JPA / Hibernate
- **Object Mapping:** ModelMapper
- **Build Tool:** Maven
- **Monitoring:** Spring Boot Actuator

## Project Structure

```text
mircroservices/
│
├── discoveryService/
│   ├── src/main/java/
│   ├── src/main/resources/
│   │   └── application.yaml
│   └── pom.xml
│
├── inventoryService/
│   ├── src/main/java/
│   │   └── com/ermapsh/ecommerce/inventoryService/
│   │       ├── config/
│   │       ├── controller/
│   │       ├── dto/
│   │       ├── entity/
│   │       ├── repository/
│   │       └── service/
│   ├── src/main/resources/
│   │   ├── application.yaml
│   │   └── data.sql
│   └── pom.xml
│
├── orderService/
│   ├── src/main/java/
│   │   └── com/ermapsh/ecommerce/orderService/
│   │       ├── config/
│   │       ├── controller/
│   │       ├── dto/
│   │       ├── entity/
│   │       ├── enums/
│   │       ├── repository/
│   │       └── service/
│   ├── src/main/resources/
│   │   ├── application.yaml
│   │   └── data.sql
│   └── pom.xml
│
├── api_gateway/
│   └── Gateway implementation pending
│
└── README.md
```

## Microservices Overview

### 1. Discovery Service

**Port:** `8761`

Uses Netflix Eureka Server to maintain a registry of available microservices.

Responsibilities:

- Provides a central service registry.
- Allows services to register themselves.
- Maintains registered service instances.
- Allows services to discover other services dynamically.

Configuration:

```yaml
spring:
  application:
    name: discoveryService

eureka:
  client:
    register-with-eureka: false
    fetch-registry: false

server:
  port: 8761
```

Dashboard:

http://localhost:8761

### 2. Inventory Service

**Port:** `9010`

**Context path:** `/api/v1`

Manages product information and inventory.

Responsibilities:

- Retrieve all products.
- Retrieve products by ID.
- Maintain product details and stock.
- Register with Eureka.
- Discover and communicate with other services.

Main components:

- ProductController
- ProductService
- ProductRepository
- Product entity
- ProductDto

Database: `inventory`

Available endpoints:

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/v1/product` | Get all products |
| GET | `/api/v1/product/{id}` | Get product by ID |
| GET | `/api/v1/product/fetchFromOrders` | Test communication with Order Service |

### 3. Order Service

**Port:** `9020`

**Context path:** `/api/v1`

Manages customer orders and their associated items.

Responsibilities:

- Retrieve all orders.
- Retrieve orders by ID.
- Maintain order statuses.
- Maintain order-item relationships.
- Register with Eureka.

Main components:

- OrderController
- OrderService
- OrderRepository
- Order entity
- OrderItem entity
- OrderStatus enum
- OrderRequestDto

Database: `order`

Available endpoints:

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/v1/order` | Get all orders |
| GET | `/api/v1/order/{id}` | Get order by ID |
| GET | `/api/v1/order/hello` | Test endpoint |

## Inter-Service Communication

The Inventory Service communicates with the Order Service using Eureka service discovery and Spring RestClient.

Example implementation:

```java
ServiceInstance orderService =
    discoveryClient.getInstances("orderService").getFirst();

return restClient.get()
    .uri(orderService.getUri() + "/api/v1/order/hello")
    .retrieve()
    .body(String.class);
```

Communication flow:

1. Inventory Service asks Eureka for instances of `orderService`.
2. Eureka returns the available service instances.
3. Inventory Service obtains the service URI.
4. RestClient sends an HTTP request to the discovered instance.
5. Order Service processes the request and returns its response.

This avoids hardcoding the Order Service hostname and port in the Inventory Service.

## Database Configuration

The project uses separate PostgreSQL databases for each business service.

Create the databases:

```sql
CREATE DATABASE inventory;
CREATE DATABASE "order";
```

Configure database credentials through environment variables.

```bash
export DB_URL=jdbc:postgresql://localhost:5432/inventory
export DB_USER=postgres
export DB_PASSWORD=your_password
```

For Order Service, use:

```bash
export DB_URL=jdbc:postgresql://localhost:5432/order
export DB_USER=postgres
export DB_PASSWORD=your_password
```

The services currently use `data.sql` to insert sample records during initialization.

**Note:** The current Hibernate configuration uses `ddl-auto: create-drop`. This is suitable for learning and development but drops and recreates tables when the application lifecycle requires it. Do not use this setting for production data.

## Getting Started

### Prerequisites

- Java 25
- Maven
- PostgreSQL
- Git

### 1. Clone the repository

```bash
git clone https://github.com/ermapsh/mircroservices.git

cd mircroservices
```

### 2. Start PostgreSQL

Ensure PostgreSQL is running and create the databases:

```sql
CREATE DATABASE inventory;
CREATE DATABASE "order";
```

Configure the database credentials in your environment or application configuration.

### 3. Start Discovery Service

Open Terminal 1:

```bash
cd discoveryService

./mvnw spring-boot:run
```

Eureka Dashboard:

http://localhost:8761

### 4. Start Inventory Service

Open Terminal 2:

```bash
cd inventoryService

./mvnw spring-boot:run
```

### 5. Start