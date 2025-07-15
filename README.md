# Axon Ordering Saga Microservices

## Overview
This project demonstrates a distributed, event-driven microservices architecture for order processing using the Saga pattern with Axon Framework, Kafka, and Spring Boot 3 (Java 21). Each service is isolated with its own PostgreSQL database and communicates via Kafka events.

## Architecture
```mermaid
graph TD
    API["API Gateway (8080)"] --> Order["Order Service (8081)"]
    Order --> Inventory["Inventory Service (8082)"]
    Inventory --> Payment["Payment Service (8083)"]
    Payment --> Shipping["Shipping Service (8084)"]
    Shipping --> Notification["Notification Service (8085)"]
    Order --> Notification
    Inventory --> Notification
    Payment --> Notification
    Shipping --> Notification
    API -.-> Notification
    subgraph Infra
      Kafka[Kafka:9092]
      ZK[Zookeeper:2181]
      PGOrder[Postgres Order:5433]
      PGInv[Postgres Inventory:5434]
      PGPay[Postgres Payment:5435]
      PGShip[Postgres Shipping:5436]
    end
    Order --- Kafka
    Inventory --- Kafka
    Payment --- Kafka
    Shipping --- Kafka
    Notification --- Kafka
    Order --- PGOrder
    Inventory --- PGInv
    Payment --- PGPay
    Shipping --- PGShip
```

## Services & Ports
- **API Gateway**: `8080` - Entry point for order creation and status
- **Order Service**: `8081` - Starts saga, manages order state
- **Inventory Service**: `8082` - Manages stock, reserves/unreserves
- **Payment Service**: `8083` - Processes/refunds payments
- **Shipping Service**: `8084` - Ships/cancels shipments
- **Notification Service**: `8085` - Notifies customer at each stage
- **Kafka**: `9092` (broker), **Zookeeper**: `2181`
- **PostgreSQL**: `5433` (order), `5434` (inventory), `5435` (payment), `5436` (shipping)

## Build & Run
1. **Build all services:**
   ```bash
   mvn clean package
   ```
2. **Start the stack:**
   ```bash
   docker compose up --build
   ```

## Example API Calls
- **Add Inventory:**
  ```bash
  curl -X POST http://localhost:8082/inventory \
    -H 'Content-Type: application/json' \
    -d '{"sku":"ABC123","quantity":10,"price":99.99}'
  ```
- **Place Order:**
  ```bash
  curl -X POST http://localhost:8080/orders \
    -H 'Content-Type: application/json' \
    -d '{"sku":"ABC123","quantity":2,"price":99.99,"customerId":"cust1"}'
  ```
- **Check Order Status:**
  ```bash
  curl http://localhost:8080/orders/status/{orderId}
  ```

## Compensation Logic
If any step fails (inventory, payment, shipping), the saga triggers compensation:
- **Inventory**: Unreserves stock
- **Payment**: Refunds payment
- **Shipping**: Cancels shipment
- **Order**: Marked as failed

## Tech Stack
- Java 21, Spring Boot 3, Spring WebFlux
- Axon Framework (Saga, CQRS, Event Sourcing)
- Kafka (event transport)
- PostgreSQL (per service)
- Docker Compose (local orchestration)

---
For more details, see each service's source code and configuration. 