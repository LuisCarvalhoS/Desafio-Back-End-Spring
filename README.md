

# Desafio — Transações e Estatísticas (Spring Boot)

Simple Spring Boot application that accepts transactions and returns statistics (count, sum, average, max, min) for the last 60 seconds.

---

## ✅ Features
- Accept POST requests to create transactions
- DELETE all transactions in memory
- GET statistics for transactions in the last 60 seconds
- Input validation: required fields, non-negative value, date not in the future

---

## 🔧 Build & Run

Requirements:
- Java 17+
- Maven (optional) — this repo contains `mvnw` wrappers

Build:
```powershell
mvnw.cmd -v
mvnw.cmd clean package
```

Run (using the wrapper):
```powershell
mvnw.cmd spring-boot:run
```

Or run generated jar:
```powershell
java -jar target/desafio-0.0.1-SNAPSHOT.jar
```

Default server port: 8080

---

## 📡 Endpoints

Base: http://localhost:8080

- POST /transacao
  - Description: Register a new transaction
  - Status on success: 201 CREATED
  - Body (JSON):
    - `valor` (Double) — required, must not be negative
    - `dataHora` (OffsetDateTime) — required, must not be in the future; ISO-8601 format
  - Example:
    ```bash
    curl -X POST http://localhost:8080/transacao \
      -H "Content-Type: application/json" \
      -d '{"valor": 12.50, "dataHora": "2025-12-01T12:34:56Z"}'
    ```

- DELETE /transacao
  - Description: Clear all stored transactions (in-memory)
  - Status on success: 200 OK
  - Example:
    ```bash
    curl -X DELETE http://localhost:8080/transacao
    ```

- GET /estatistica
  - Description: Returns statistics for transactions that happened within the last 60 seconds
  - Status on success: 200 OK
  - Response JSON fields:
    - `count` (long)
    - `sum` (double)
    - `avg` (double)
    - `max` (double)
    - `min` (double)
  - Example:
    ```bash
    curl http://localhost:8080/estatistica
    # Example response:
    # {"count":5,"sum":50.0,"avg":10.0,"max":12.0,"min":8.0}
    ```

---

## ⚠️ Behavior and Validation Rules
- Transactions are stored in memory (no persistence). Deleting or restarting the app clears all data.
- Validations (errors return 422 with generic handler in this project):
  - `valor` and `dataHora` are required
  - `valor` must not be negative
  - `dataHora` must not be in the future

---

## 🧪 Tests
Run tests with:
```powershell
mvnw.cmd test
```

---
