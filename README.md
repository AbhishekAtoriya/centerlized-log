# Centralized Logging System – Multi Microservice Demo (Spring Boot + ELK-ready)

This project shows **multiple Spring Boot microservices** sending logs in **JSON format**
that can be shipped to a **centralized logging system** (Elasticsearch + Kibana).

## 1. Project Structure

```text
centralized-logging-microservices/
├─ README.md
├─ docker-compose.yml              # Elasticsearch + Kibana
├─ filebeat/
│  └─ filebeat.yml                 # Ships logs from all services to Elasticsearch
└─ services/
   ├─ user-service/
   │  ├─ pom.xml
   │  └─ src/main/...
   └─ order-service/
      ├─ pom.xml
      └─ src/main/...
```

Both services:
- Log in **JSON** using `logstash-logback-encoder`
- Write logs to `logs/app.log`
- Expose simple REST endpoints

## 2. Prerequisites

- Java 17+
- Maven 3.x
- Docker + Docker Compose
- Filebeat (optional, installed on your machine)

## 3. Start Elasticsearch + Kibana

```bash
cd centralized-logging-microservices
docker compose up -d
```

- Elasticsearch: http://localhost:9200
- Kibana:       http://localhost:5601

## 4. Run Microservices

Open 2 terminals:

**Terminal 1 – User Service**
```bash
cd services/user-service
mvn spring-boot:run
```

**Terminal 2 – Order Service**
```bash
cd services/order-service
mvn spring-boot:run
```

## 5. Test Endpoints

- User Service (port 8081):
  - `GET http://localhost:8081/api/users/hello`
  - `GET http://localhost:8081/api/users/error`

- Order Service (port 8082):
  - `GET http://localhost:8082/api/orders/hello`
  - `GET http://localhost:8082/api/orders/error`

These will generate:
- INFO logs for `/hello`
- ERROR logs with stacktrace for `/error`

Logs are written to:
- `services/user-service/logs/app.log`
- `services/order-service/logs/app.log`

## 6. Filebeat Integration (Centralized Logging)

The `filebeat/filebeat.yml` contains a sample config that:
- Reads logs from **both services**
- Sends them to **Elasticsearch** at `localhost:9200`

Adjust paths if needed and run Filebeat on your host.

## 7. Centralized Logging Flow

1. Each microservice writes JSON logs to its own `logs/app.log`.
2. Filebeat tails those log files.
3. Filebeat sends logs to Elasticsearch.
4. You use Kibana to search:
   - by `service` name (`user-service` or `order-service`)
   - by `level` (`INFO`, `ERROR`)
   - by `message`, timestamp, etc.

## 8. Next Steps (You can extend)

- Add more microservices (payment, inventory, etc.)
- Add correlation IDs (traceId) in logs
- Use Kubernetes + EFK (Fluentd instead of Filebeat)
