# Kafka Order Processing Project

## Prerequisites

- Java 21
- Maven
- Docker and Docker Compose

## Start Kafka

From the project root:

```bash
docker compose up -d
docker compose ps
```

## Create the Topic

```bash
docker exec order-kafka /opt/kafka/bin/kafka-topics.sh \
  --bootstrap-server localhost:9092 \
  --create \
  --topic restaurant-orders \
  --partitions 3 \
  --replication-factor 1
```

Verify the topic:

```bash
docker exec order-kafka /opt/kafka/bin/kafka-topics.sh \
  --bootstrap-server localhost:9092 \
  --describe \
  --topic restaurant-orders
```

## Run the Consumers

Open a terminal for each service and run:

```bash
cd InventoryService
./mvnw spring-boot:run
```

```bash
cd KitchenService
./mvnw spring-boot:run
```

```bash
cd NotificationService
./mvnw spring-boot:run
```

The consumers use `inventory-service`, `kitchen-service`, and `notification-service` consumer groups and listen to `restaurant-orders`.

## Run the Producer

Build the producer and save its runtime classpath:

```bash
cd order-producer
mvn clean package
mvn dependency:build-classpath -Dmdep.outputFile=target/classpath.txt
```

Publish an order:

```bash
java -cp "target/classes:$(cat target/classpath.txt)" \
  com.vishvajit.orderProducerApplication \
  order1 restaurant1 customer1 pizza,burger CONFIRMED
```

Arguments:

```text
orderId restaurantId customerName items orderStatus
```

Separate multiple items with commas.

## Demonstrate Failure Recovery

1. Start all three consumers.
2. Stop one consumer with `Ctrl+C`.
3. Run the producer to publish an order.
4. The remaining consumers process the order, but the stopped consumer is temporarily unavailable.
5. Restart the stopped consumer.
6. The consumer resumes from its committed offset and processes the backlog.

Check consumer lag:

```bash
docker exec order-kafka /opt/kafka/bin/kafka-consumer-groups.sh \
  --bootstrap-server localhost:9092 \
  --describe \
  --group inventory-service
```

Repeat the lag check with `kitchen-service` and `notification-service`.

## Replay Messages

Stop all three consumers before resetting offsets.

Reset a consumer group to the earliest offset:

```bash
docker exec order-kafka /opt/kafka/bin/kafka-consumer-groups.sh \
  --bootstrap-server localhost:9092 \
  --group inventory-service \
  --topic restaurant-orders \
  --reset-offsets \
  --to-earliest \
  --execute
```

Restart the consumer to replay all retained messages.

To replay for the kitchen or notification service, replace `inventory-service` with `kitchen-service` or `notification-service`.
