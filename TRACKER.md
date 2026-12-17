# 16-Week Study & Misconception Tracker

> **Daily Rule (3–7–15–5)**: 3 min Recap & Misconception Check → 7 min Fresh Concept → 15 min Coding → 5 min Commit + Tomorrow Hook (`// TODO`).
> **2-Day Rule**: Never miss two weekdays in a row. On hectic TCS release days, do a 10-min review of yesterday's code.

---

## Phase 1: Core Java Review → Advanced Java (Weeks 1–4)

### Fresh-Start Bridge & Misconception Checks (Read Before Week 1)
- [ ] **Misconception Check 1**: Does Java pass objects by reference? *(Answer: No—Java is strictly pass-by-value; it passes a copy of the reference.)*
- [ ] **Misconception Check 2**: Is overriding `equals()` alone enough for `HashMap`/`HashSet`? *(Answer: No—equal objects must return the same `hashCode()`.)*
- [ ] **Misconception Check 3**: Is `String s = s + x` inside a loop fine? *(Answer: No—`String` is immutable, creating N objects; use `StringBuilder`.)*

### Week 1 — Core Java Fresh Review
- [ ] **Mon**: Classes, Constructors, `this`/`super`, Encapsulation & Immutability *(Recap: none — Day 1!)*
- [ ] **Tue**: Inheritance vs. Composition & Polymorphism *(3m Recap: Why private fields + defensive copies matter)*
- [ ] **Wed**: Abstract Classes vs. Interfaces + `default`/`static` methods *(3m Recap: Overloading vs. overriding rules)*
- [ ] **Thu**: `String`/`StringBuilder`, `static`/`final`, Pass-by-value, `equals()` & `hashCode()` *(3m Recap: When to pick Interface vs. Abstract Class)*
- [ ] **Fri**: Exceptions (`try-with-resources`, checked vs. unchecked, custom exceptions) + 3 review Qs
- [ ] **Weekend**: Start In-Memory Banking CLI model (`BankAccount`, `Transaction`, custom `InsufficientFundsException`)

### Week 2 — Collections, Generics & Modern Java 17
- [ ] **Mon**: `ArrayList` vs. `LinkedList` & `HashSet`/`TreeSet` *(3m Recap: Checked vs. unchecked exception design)*
- [ ] **Tue**: `HashMap` internals + `Comparable` vs. `Comparator` *(3m Recap: `Set` uniqueness depends on `equals`/`hashCode`)*
- [ ] **Wed**: Generics (`<T>`, `? extends` vs. `? super` PECS) *(3m Recap: `HashMap` O(1) lookup vs. treeification)*
- [ ] **Thu**: Java 17 `Records`, `Sealed Classes`, `switch` expressions, `var` *(3m Recap: Why generics catch type bugs at compile time)*
- [ ] **Fri**: Refactor Week 1 banking model with `Record`, `List`, `Map`
- [ ] **Weekend**: Extend Banking CLI with statement sorting (`Comparator`) and `Sealed` transaction statuses

### Week 3 — Functional Java & Unit Testing
- [ ] **Mon**: Lambdas & Functional Interfaces (`Predicate`, `Function`, `Consumer`, `Supplier`) *(3m Recap: `Record` immutability)*
- [ ] **Tue**: Streams Part 1 (`filter`, `map`, `sorted`, `distinct`) *(3m Recap: Functional interface = 1 abstract method)*
- [ ] **Wed**: Streams Part 2 (`flatMap`, `reduce`, `Collectors.groupingBy`, `toMap`) *(3m Recap: Streams are lazy until terminal op)*
- [ ] **Thu**: `Optional` best practices *(3m Recap: `groupingBy` vs. `toMap` duplicate key handling)*
- [ ] **Fri**: JUnit 5 (`@Test`, `assertEquals`, `assertThrows`, `@ParameterizedTest`)
- [ ] **Weekend**: Add Stream analytics (monthly spend summary, top transactions) + full JUnit 5 suite to Banking CLI

### Week 4 — Concurrency, Reflection & JVM Basics
- [ ] **Mon**: Threads, `Runnable`/`Callable`, `ExecutorService` *(3m Recap: Why `Optional.get()` without checking is an anti-pattern)*
- [ ] **Tue**: Race conditions, `synchronized`, `volatile`, `ConcurrentHashMap` *(3m Recap: Thread pool reuse vs. creating raw `new Thread()`)*
- [ ] **Wed**: `CompletableFuture` pipelines (`supplyAsync`, `thenApply`, `allOf`) *(3m Recap: Why `i++` is not atomic)*
- [ ] **Thu**: Reflection & Custom `@Annotations` + JVM Heap/Stack/GC basics *(3m Recap: Non-blocking async composition)*
- [ ] **Fri**: Thread-safe concurrent bank transfer test + Phase 1 recap
- [ ] **Weekend**: Complete Phase 1 Concurrent Batch Transfer Processor

---

## Phase 2: Spring & Spring Boot from Scratch (Weeks 5–8)

### Fresh-Start Bridge & Misconception Checks (Read Before Week 5)
- [ ] **Phase 1 Recap**: Interfaces, custom `@Annotations`, Reflection, Exceptions, and JUnit 5.
- [ ] **Misconception Check 1**: Is Spring Boot a separate framework from Spring? *(No—Spring Boot auto-configures Spring so you skip boilerplate.)*
- [ ] **Misconception Check 2**: Should I use `@Autowired` on fields? *(Prefer constructor injection for immutability and easy unit testing.)*

### Week 5 — Spring Core from Zero
- [ ] **Mon**: Coupling problem with `new Service()` → IoC & DI
- [ ] **Tue**: `ApplicationContext`, `@Component`, constructor injection
- [ ] **Wed**: `@Service`, `@Repository`, `@Configuration` + `@Bean`
- [ ] **Thu**: Bean Scopes (`singleton` vs. `prototype`) & `@PostConstruct`
- [ ] **Fri**: Inspect registered Spring beans in a minimal project

### Week 6 — Spring Boot Basics & First REST API
- [ ] **Mon**: `@SpringBootApplication`, Starter POMs & Auto-Configuration
- [ ] **Tue**: `application.yml`, `@ConfigurationProperties` & Profiles
- [ ] **Wed**: `@RestController`, `@GetMapping`, `@PostMapping`
- [ ] **Thu**: `@PathVariable`, `@RequestParam`, `@RequestBody`, `ResponseEntity`
- [ ] **Fri**: Curl/Postman endpoint checks
- [ ] **Weekend**: Initialize `banking-ledger-ai-api` with Accounts & Transfers REST endpoints (in-memory)

### Week 7 — Clean REST Architecture, Validation & Errors
- [ ] **Mon**: Layered architecture (`Controller → Service → Repository`)
- [ ] **Tue**: DTO pattern using Java `Record`s
- [ ] **Wed**: Bean Validation (`@Valid`, `@NotBlank`, `@Positive`)
- [ ] **Thu**: Global Exception Handling (`@RestControllerAdvice`, `ProblemDetail`)
- [ ] **Fri**: CORS for **Angular** + Swagger (`springdoc-openapi`)
- [ ] **Weekend**: Refactor Capstone with clean `Record` DTOs, validation, `ProblemDetail`, and Swagger UI

### Week 8 — Testing & Linux-Friendly Logging
- [ ] **Mon**: Mockito (`@Mock`, `@InjectMocks`, `verify`)
- [ ] **Tue**: `@WebMvcTest` & `MockMvc` controller tests
- [ ] **Wed**: SLF4J logging levels + `logback`
- [ ] **Thu**: `MDC` (`correlationId`) for Linux `grep` + Spring Boot Actuator
- [ ] **Fri**: Full test run + Phase 2 interview Q&A
- [ ] **Weekend**: Add Mockito + `MockMvc` test coverage and `MDC` correlation logging to Capstone

---

## Phase 3: PostgreSQL Persistence, Locking & Spring Security (Weeks 9–12)

### Fresh-Start Bridge & Misconception Checks (Read Before Week 9)
- [ ] **Phase 2 Recap**: Layered REST API, `Record` DTOs, Validation, `ProblemDetail`, and `MockMvc`.
- [ ] **Misconception Check 1**: Does JPA mean you don't need SQL? *(No—bad JPA causes N+1 queries; your Postgres SQL skills are a superpower.)*
- [ ] **Misconception Check 2**: Does `@Transactional` work on private or same-class self-called methods? *(No—Spring AOP proxies intercept external calls only.)*

### Week 9 — Spring Data JPA & PostgreSQL
- [ ] **Mon**: ORM mental model (`@Entity`, `@Table`, `@Id`)
- [ ] **Tue**: `JpaRepository` & derived queries (`findByAccountNumber`)
- [ ] **Wed**: PostgreSQL connection + HikariCP basics
- [ ] **Thu**: JPA Auditing & custom `@Query` (JPQL vs. Native SQL)
- [ ] **Fri**: `@DataJpaTest` basics

### Week 10 — Relationships & N+1 Prevention
- [ ] **Mon**: `@ManyToOne` / `@OneToMany` (`Account` ↔ `LedgerEntry`)
- [ ] **Tue**: `LAZY` vs. `EAGER` loading
- [ ] **Wed**: Spotting & fixing **N+1 queries** (`JOIN FETCH`, `@EntityGraph`)
- [ ] **Thu**: `Pageable` pagination & sorting
- [ ] **Fri**: Dynamic filters (`Specification`)
- [ ] **Weekend**: Wire PostgreSQL entities, relationships, and paginated statements into Capstone

### Week 11 — Banking `@Transactional`, Locking & Flyway
- [ ] **Mon**: `@Transactional` atomicity & rollback rules
- [ ] **Tue**: Self-invocation trap, `readOnly = true`, `REQUIRES_NEW` audit logs
- [ ] **Wed**: Postgres concurrency (`@Version` optimistic vs. `SELECT FOR UPDATE` pessimistic)
- [ ] **Thu**: **Flyway** migrations (`V1__...sql`, `V2__...sql`)
- [ ] **Fri**: Testcontainers / Postgres concurrency test
- [ ] **Weekend**: Implement atomic double-entry transfers with Flyway + locking + `Idempotency-Key`

### Week 12 — Spring Security 6 & JWT
- [ ] **Mon**: `SecurityFilterChain` & stateless auth
- [ ] **Tue**: `BCryptPasswordEncoder` & `UserDetailsService`
- [ ] **Wed**: Registration & login issuing signed **JWT**
- [ ] **Thu**: `OncePerRequestFilter` JWT validation
- [ ] **Fri**: Role-based access (`@PreAuthorize`) + security tests
- [ ] **Weekend**: Secure Capstone endpoints with JWT + Customer/Teller/Admin roles

---

## Phase 4: Applied AI, DevOps & Interview Readiness (Weeks 13–16)

### Fresh-Start Bridge & Misconception Checks (Read Before Week 13)
- [ ] **Phase 3 Recap**: Secured PostgreSQL-backed Banking API with `@Transactional` safety & JWT.
- [ ] **Misconception Check**: Does RAG mean fine-tuning a model? *(No—RAG retrieves relevant chunks from `pgvector` at runtime, keeping answers auditable and current.)*

### Week 13 — AI Fundamentals & Spring AI
- [ ] **Mon**: LLMs (tokens, context window, temperature, hallucinations)
- [ ] **Tue**: Safe AI coding workflows (tests, SQL review, zero PII/proprietary leaks)
- [ ] **Wed**: **Spring AI** `ChatClient` (Ollama or Gemini/OpenAI)
- [ ] **Thu**: Prompt templates & **Structured `Record` Outputs**
- [ ] **Fri**: Banking PII redaction & prompt injection guardrails

### Week 14 — RAG (`pgvector`) & Tool Calling
- [ ] **Mon**: Embeddings & cosine similarity
- [ ] **Tue**: PostgreSQL **`pgvector`** + Spring AI `VectorStore`
- [ ] **Wed**: Bank Policy/FAQ RAG pipeline
- [ ] **Thu**: `@Tool` function calling (read-only balance/transactions)
- [ ] **Fri**: AI Agents & MCP overview
- [ ] **Weekend**: Build `/api/v1/assistant/ask` (RAG + `@Tool` + PII masking)

### Week 15 — Caching, Docker & Jenkins CI/CD
- [ ] **Mon**: Redis caching (`@Cacheable`, `@CacheEvict`)
- [ ] **Tue**: `@Async` & `@Scheduled` reconciliation
- [ ] **Wed**: Multi-stage `Dockerfile` + `docker-compose.yml`
- [ ] **Thu**: `Jenkinsfile` (test → build → Docker) + Linux log checks
- [ ] **Fri**: Angular OpenAPI client generation + architecture diagram
- [ ] **Weekend**: Add Redis + Docker Compose + `Jenkinsfile`

### Week 16 — Interview Sprint & Portfolio Polish
- [ ] **Mon**: Core + Advanced Java Q&A
- [ ] **Tue**: Spring, JPA & Security Q&A
- [ ] **Wed**: Banking System Design Q&A
- [ ] **Thu**: Applied AI Q&A + 30-min live-coding drill
- [ ] **Fri**: 5-min career pitch + GitHub `README.md` polish

---

## Tomorrow Hook Log

| Date | Today's 1-Line Summary | Misconception Fixed / Note | Tomorrow's `// TODO` |
| :--- | :--- | :--- | :--- |
| | | | |
