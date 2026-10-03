
# Spring Boot + Kafka Microservices Prototype

A runnable Java 17 / Spring Boot 3 prototype with an order API, Kafka-driven payment and notification consumers, and PostgreSQL persistence. It demonstrates a basic asynchronous event path; it is not a production commerce system.

## Services

- Order Service: `POST http://localhost:8081/orders`
- Payment Service: consumes `order-created`, publishes `payment-completed` (`8082`)
- Notification Service: consumes `payment-completed` (`8083`)
- Kafka: `localhost:9092`
- PostgreSQL: `localhost:5432`

The order endpoint creates a record and publishes its ID. The payment consumer forwards that ID, and the notification consumer logs the notification.

## Run

Requires Docker Compose. From the repository root:

```bash
docker compose up --build -d
curl --fail -X POST http://localhost:8081/orders
```

Stop services with `docker compose down`. PostgreSQL data is kept in the Compose volume; `docker compose down --volumes` removes it.

## Verify

```bash
bash ./test-all.sh
```

The smoke test creates an order and verifies its ID reaches the notification consumer. Maven build/tests run independently in each service directory:

```bash
cd order-service && mvn verify
cd ../payment-service && mvn verify
cd ../notification-service && mvn verify
```

## Scope

This is a portfolio prototype. It currently omits authentication, idempotency, retries/dead-letter handling, schema migrations, and production Kafka/PostgreSQL security settings.
