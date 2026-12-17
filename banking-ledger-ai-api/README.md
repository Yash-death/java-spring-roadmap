# Capstone Specification: Banking Ledger & AI Assistant API

> Built progressively across **Phases 2–4 (Weeks 6–16)** using **Java 17**, **Spring Boot 3.x**, **PostgreSQL (`pgvector`)**, **Spring Security 6 (JWT)**, **Spring AI**, **Redis**, **Docker**, and **Jenkins**.
>
> *All entities, policies, and business rules are generic open-source synthetic models (zero proprietary TCS code or customer data).*

---

## Target Architecture

```text
[Angular UI / Swagger / curl]
            |
            v
+---------------------------------------+
| Spring Boot 3.x API                   |
| - SecurityFilterChain (JWT + RBAC)    |
| - MDC CorrelationId Filter (Logs)     |
| - Controllers (Record DTOs + @Valid)  |
| - Services (@Transactional + Locking) |
| - Spring AI (ChatClient + @Tool)      |
+---------------------------------------+
      |              |             |
      v              v             v
[PostgreSQL 16   [Redis Cache]  [Ollama / Cloud LLM]
 + pgvector]
```

## Core REST Endpoints (Milestone Plan)

### Phase 2 (Weeks 6–8): In-Memory REST API
- `POST /api/v1/accounts` — Open account (Java `Record` DTO + `@Valid`)
- `GET /api/v1/accounts/{accountNumber}` — Fetch account summary
- `POST /api/v1/transfers` — Transfer funds with global `ProblemDetail` error handling

### Phase 3 (Weeks 9–12): PostgreSQL + Locking + JWT
- `POST /api/v1/auth/register` & `POST /api/v1/auth/login` — BCrypt + JWT issuance
- `GET /api/v1/accounts/{accountNumber}/transactions?page=0&size=20` — Paginated ledger history
- `POST /api/v1/transfers` — Atomic double-entry ledger transfer with `Idempotency-Key` header and `SELECT ... FOR UPDATE` pessimistic locking

### Phase 4 (Weeks 13–16): Spring AI + `pgvector` RAG + DevOps
- `POST /api/v1/assistant/ask` — Answers synthetic bank policy questions via **`pgvector` RAG** and safe read-only `@Tool` queries (with PII masking)
- `GET /actuator/health` — Health check for Docker Compose & Jenkins pipeline

## PostgreSQL Schema Sketch (Flyway `V1`–`V3`)

```sql
-- V1: Core accounts & optimistic lock version
CREATE TABLE accounts (
    id              UUID PRIMARY KEY,
    account_number  VARCHAR(32) UNIQUE NOT NULL,
    holder_name     VARCHAR(120) NOT NULL,
    balance         NUMERIC(19, 4) NOT NULL CHECK (balance >= 0),
    version         BIGINT NOT NULL DEFAULT 0,
    created_at      TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

-- V2: Immutable double-entry ledger + idempotency key
CREATE TABLE ledger_entries (
    id               UUID PRIMARY KEY,
    account_id       UUID NOT NULL REFERENCES accounts(id),
    idempotency_key  VARCHAR(64) NOT NULL,
    entry_type       VARCHAR(16) NOT NULL, -- DEBIT / CREDIT
    amount           NUMERIC(19, 4) NOT NULL CHECK (amount > 0),
    created_at       TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    UNIQUE (account_id, idempotency_key, entry_type)
);

-- V3 (Week 14): Vector store extension for Bank Policy RAG
CREATE EXTENSION IF NOT EXISTS vector;
```

## Weekend Milestone Checklist

- [ ] **Phase 2 Weekend**: Spring Initializr setup, `Record` DTOs, validation, `ProblemDetail`, Swagger UI, `MockMvc` tests
- [ ] **Phase 3 Weekend**: Docker Compose Postgres, Flyway `V1`/`V2`, atomic `@Transactional` transfer + JWT RBAC
- [ ] **Phase 4 Weekend**: `pgvector` RAG + `@Tool` assistant endpoint, Redis caching, `Dockerfile`, `Jenkinsfile`
