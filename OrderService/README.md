# OrderService

Kafka 기반 이벤트 발행을 담당하는 주문 서비스입니다.

---

## Architecture

- OrderService
- Apache Kafka (외부 인프라)
- Zookeeper

Kafka는 공통 인프라로 분리되어 있으며,
OrderService는 Kafka 브로커에 이벤트를 발행합니다.

---

## Prerequisites

- Docker
- Docker Compose
- JDK 25+
- Maven

---

##  Setup

### 1. Docker Network 생성 (최초 1회)

```bash
docker network create msa-network
```

###  2. Kafka 실행
```
docker compose -f kafka-compose.yaml up -d
```

###  3. OrderService 이미지 빌드 및 생성
```
mvn clean package -DskipTests
docker build -t order-service:1.0 .
```

###  4. OrderService 실행
```
docker compose up -d
```


###  Health Check
```
curl http://localhost:8081/actuator/health
```