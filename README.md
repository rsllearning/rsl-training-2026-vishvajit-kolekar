# Observability Skeleton

## Setup

1. Clone repository and cd into project directory.
2. Verify Java and Maven:
   java -version
   mvn -v
3. Build:
   mvn clean package
4. Run:
   mvn spring-boot:run

Application runs on http://localhost:8080

## Run with the OpenTelemetry Java Agent

Download the Java Agent outside the project so it is not committed:

mkdir -p "$HOME/.otel"
curl -fL -o "$HOME/.otel/opentelemetry-javaagent-2.21.0.jar" \
 https://repo.maven.apache.org/maven2/io/opentelemetry/javaagent/opentelemetry-javaagent/2.21.0/opentelemetry-javaagent-2.21.0.jar

Set the OTLP configuration in the shell. Use a rotated Grafana credential and do not put it in this repository:

export OTEL_SERVICE_NAME=otel-application-assignment
export OTEL_EXPORTER_OTLP_ENDPOINT=https://otlp-gateway-prod-ap-south-1.grafana.net/otlp
export OTEL_EXPORTER_OTLP_HEADERS='Authorization=Basic REPLACE_WITH_ROTATED_BASE64_CREDENTIAL'
export OTEL_TRACES_EXPORTER=otlp
export OTEL_METRICS_EXPORTER=otlp
export OTEL_LOGS_EXPORTER=otlp

Build and run with the Agent attached:

mvn clean package
java -javaagent:"$HOME/.otel/opentelemetry-javaagent-2.21.0.jar" \
 -jar target/observability-skeleton-0.0.1-SNAPSHOT.jar

## Exposed Endpoints

| Method | Endpoint    | Description                                                                              |
| ------ | ----------- | ---------------------------------------------------------------------------------------- |
| POST   | /users      | Create a user. Request JSON: {"name":"...","email":"..."}. Returns 201 and created user. |
| GET    | /users/{id} | Retrieve a user by id. Returns 200 and user, or 404 if not found.                        |
| DELETE | /users/{id} | Delete a user by id. Returns 204 on success, or 404 if not found.                        |

Example curl commands:

Create user:
curl -i -X POST http://localhost:8080/users \
 -H "Content-Type: application/json" \
 -d '{"name":"Alice","email":"alice@example.com"}'

Get user:
curl -i http://localhost:8080/users/1

Delete user:
curl -i -X DELETE http://localhost:8080/users/1
