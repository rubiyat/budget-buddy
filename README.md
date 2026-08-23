
<div align="center">

```
██████╗ ██╗   ██╗██████╗  ██████╗ ███████╗████████╗
██╔══██╗██║   ██║██╔══██╗██╔════╝ ██╔════╝╚══██╔══╝
██████╔╝██║   ██║██║  ██║██║  ███╗█████╗     ██║   
██╔══██╗██║   ██║██║  ██║██║   ██║██╔══╝     ██║   
██████╔╝╚██████╔╝██████╔╝╚██████╔╝███████╗   ██║   
╚═════╝  ╚═════╝ ╚═════╝  ╚═════╝ ╚══════╝   ╚═╝   

██████╗ ██╗   ██╗██████╗ ██████╗ ██╗   ██╗
██╔══██╗██║   ██║██╔══██╗██╔══██╗╚██╗ ██╔╝
██████╔╝██║   ██║██║  ██║██║  ██║ ╚████╔╝ 
██╔══██╗██║   ██║██║  ██║██║  ██║  ╚██╔╝  
██████╔╝╚██████╔╝██████╔╝██████╔╝   ██║   
╚═════╝  ╚═════╝ ╚═════╝ ╚═════╝    ╚═╝   
                                     L I T E
```

**Personal Finance Tracking API — Own Your Data, Control Your Money**

[![Java](https://img.shields.io/badge/Java-21-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://openjdk.org/projects/jdk/21/)
[![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.3-6DB33F?style=for-the-badge&logo=spring-boot&logoColor=white)](https://spring.io/projects/spring-boot)
[![PostgreSQL](https://img.shields.io/badge/PostgreSQL-16-336791?style=for-the-badge&logo=postgresql&logoColor=white)](https://www.postgresql.org/)
[![Docker](https://img.shields.io/badge/Docker-Compose-2496ED?style=for-the-badge&logo=docker&logoColor=white)](https://docs.docker.com/compose/)
[![License: MIT](https://img.shields.io/badge/License-MIT-yellow?style=for-the-badge)](LICENSE)

[![Build](https://img.shields.io/github/actions/workflow/status/YOUR_USERNAME/budgetbuddy-lite/ci.yml?style=flat-square&label=CI)](https://github.com/YOUR_USERNAME/budgetbuddy-lite/actions)
[![Coverage](https://img.shields.io/badge/coverage-80%25%2B-brightgreen?style=flat-square)](https://github.com/YOUR_USERNAME/budgetbuddy-lite)
[![OpenAPI](https://img.shields.io/badge/OpenAPI-3.0-85EA2D?style=flat-square&logo=swagger&logoColor=white)](http://localhost:8080/swagger-ui.html)
[![Endpoints](https://img.shields.io/badge/endpoints-35%2B-blue?style=flat-square)](http://localhost:8080/swagger-ui.html)

[**📖 Swagger Docs**](http://localhost:8080/swagger-ui.html) • [**🐛 Report Bug**](https://github.com/YOUR_USERNAME/budgetbuddy-lite/issues) • [**💡 Request Feature**](https://github.com/YOUR_USERNAME/budgetbuddy-lite/issues) • [**📬 Discussions**](https://github.com/YOUR_USERNAME/budgetbuddy-lite/discussions)

</div>

---

<div align="center">

### ⚡ Up and running in 60 seconds

```bash
git clone https://github.com/YOUR_USERNAME/budgetbuddy-lite.git && cd budgetbuddy-lite
docker-compose up -d && ./mvnw spring-boot:run -Dspring-boot.run.profiles=dev
# → Open http://localhost:8080/swagger-ui.html
```

</div>

---

## 📌 Table of Contents

<details open>
<summary>Click to expand</summary>

- [Why This Exists](#-why-this-exists)
- [What It Does](#-what-it-does)
- [System Architecture](#-system-architecture)
  - [High-Level Overview](#high-level-overview)
  - [Layered Architecture](#layered-architecture--responsibility-matrix)
  - [Request Lifecycle](#request-lifecycle)
  - [Deployment Architecture](#deployment-architecture)
- [System Design](#-system-design)
  - [Core Principles](#core-design-principles)
  - [CQRS-Lite Pattern](#cqrs-lite-pattern)
  - [Generic CRUD Engine](#generic-crud-engine--template-method-pattern)
  - [Dynamic Filtering](#dynamic-filtering--specification-pattern)
  - [Strategy Pattern — Export](#strategy-pattern--export-service)
- [Security Architecture](#-security-architecture)
  - [Security Layers](#five-layer-security-model)
  - [Authentication Flow](#authentication--token-flow)
- [Data Model](#-data-model)
  - [Entity Relationships](#entity-relationships)
  - [Design Decisions](#database-design-decisions)
  - [Indexing Strategy](#indexing-strategy)
- [API Design Philosophy](#-api-design-philosophy)
  - [REST Maturity](#rest-maturity-level)
  - [Response Envelope](#unified-response-envelope)
  - [Exception Handling](#exception-handling-architecture)
- [API Reference](#-api-reference)
- [Quick Start](#-quick-start)
- [Project Structure](#-project-structure)
- [Tech Stack](#-tech-stack)
- [Testing](#-testing)
- [Scalability Considerations](#-scalability-considerations)
- [Roadmap](#-roadmap)
- [Contributing](#-contributing)

</details>

---

## 💡 Why This Exists

> *"Every budgeting app I tried either cost money, sold my data, or disappeared after a funding round."*

I wanted a **self-hosted** finance tracker I could trust — one where I owned the data, could query it however I wanted, and could plug into any frontend or spreadsheet tool. BudgetBuddy Lite is that backend.

It's intentionally **backend-only and API-first.** Bring your own UI, connect it to Notion, Grafana, a React app — or just explore it through Swagger. Your data, your rules.

---

## 🚀 What It Does

<table>
<tr>
<td width="50%">

**💸 Transactions**
- Record income, expenses & transfers
- Advanced filtering by date, category, amount, type
- Full-text search on notes
- Pagination + multi-field sorting

**🏷️ Smart Categories**
- Pre-seeded defaults at signup (Food, Rent, Salary…)
- Custom categories with icon & color support
- Income vs Expense type separation

</td>
<td width="50%">

**📊 Budget Tracking**
- Monthly limits per category
- Real-time `spent / remaining / percentUsed`
- Over-budget flag on every response

**📈 Analytics**
- Monthly income / expense / savings summary
- Spending breakdown by category with %
- Multi-month trend, daily heatmap, top spenders
- Per-account balance snapshots

</td>
</tr>
<tr>
<td width="50%">

**💳 Multi-Account**
- Cash, Bank, Mobile Wallet, Credit Card
- Balances derived from transactions (never stale)
- Soft-delete with transaction protection

</td>
<td width="50%">

**🔐 Security**
- JWT access + refresh token flow
- BCrypt password hashing
- Per-user data isolation enforced at service layer
- Password reset flow built in

</td>
</tr>
</table>

---

# 🏗 System Architecture

## High-Level Overview

```
╔══════════════════════════════════════════════════════════════════════════╗
║                            CLIENT LAYER                                ║
║                                                                        ║
║   ┌─────────────┐  ┌─────────────┐  ┌─────────────┐  ┌─────────────┐ ║
║   │  React /    │  │  Flutter /  │  │  Postman /  │  │  Swagger UI │ ║
║   │  Next.js    │  │  Mobile     │  │  cURL       │  │  /swagger-ui│ ║
║   └──────┬──────┘  └──────┬──────┘  └──────┬──────┘  └──────┬──────┘ ║
║          └────────────────┴────────────────┴────────────────┘         ║
║                               HTTPS / REST                             ║
╚═══════════════════════════════════╤════════════════════════════════════╝
                                    │
╔═══════════════════════════════════▼════════════════════════════════════╗
║              APPLICATION SERVER  ─  Spring Boot 3.3                   ║
║                                                                        ║
║  ┌─────────────────────────────────────────────────────────────────┐  ║
║  │                     FILTER CHAIN                                │  ║
║  │   [CORS Filter] ──▶ [Rate Limiter] ──▶ [JWT Auth Filter]       │  ║
║  │                                         Extract · Validate ·   │  ║
║  │                                         Set SecurityContext     │  ║
║  └──────────────────────────────┬──────────────────────────────────┘  ║
║                                 │                                      ║
║  ┌──────────────────────────────▼──────────────────────────────────┐  ║
║  │                    CONTROLLER LAYER                             │  ║
║  │   BaseController<Req, Res, ID>  ◄── generic: GET/POST/PUT/DEL  │  ║
║  │      │                                                          │  ║
║  │      ├── AuthCtrl   AccountCtrl   CategoryCtrl                 │  ║
║  │      └── TransactionCtrl   BudgetCtrl   AnalyticsCtrl          │  ║
║  └──────────────────────────────┬──────────────────────────────────┘  ║
║                                 │                                      ║
║  ┌──────────────────────────────▼──────────────────────────────────┐  ║
║  │                    SERVICE LAYER                                │  ║
║  │   AbstractCrudService<E, ID>  ◄── generic: CRUD + ownership    │  ║
║  │      │                                                          │  ║
║  │      ├── AuthSvc   AccountSvc   CategorySvc                    │  ║
║  │      └── TransactionSvc   BudgetSvc   AnalyticsSvc             │  ║
║  └──────────────────────────────┬──────────────────────────────────┘  ║
║                                 │                                      ║
║  ┌──────────────────────────────▼──────────────────────────────────┐  ║
║  │                REPOSITORY LAYER  (Data Access)                  │  ║
║  │     Spring Data JPA  │  JPA Specifications  │  Custom @Query    │  ║
║  │     (auto CRUD)      │  (dynamic filters)   │  (analytics agg)  │  ║
║  └──────────────────────────────┬──────────────────────────────────┘  ║
║                                 │                                      ║
║  ┌──────────────────────────────▼──────────────────────────────────┐  ║
║  │          MIGRATION LAYER  ─  Flyway v10                         │  ║
║  │      V1__users  V2__accounts  V3__categories                    │  ║
║  │      V4__transactions  V5__budgets  V6__indexes                 │  ║
║  └──────────────────────────────┬──────────────────────────────────┘  ║
╚═════════════════════════════════╪══════════════════════════════════════╝
                                  │
╔═════════════════════════════════▼══════════════════════════════════════╗
║                            DATA LAYER                                  ║
║                                                                        ║
║         ┌─────────────────────────────────────────────────┐           ║
║         │              PostgreSQL 16                       │           ║
║         │  users │ accounts │ categories │ transactions   │           ║
║         │  budgets │ composite indexes │ FK constraints   │           ║
║         │  NUMERIC(15,2) for all money values             │           ║
║         └─────────────────────────────────────────────────┘           ║
╚════════════════════════════════════════════════════════════════════════╝
```

---

## Layered Architecture — Responsibility Matrix

```
┌─────────────────────┬────────────────────────────┬──────────────────────────┐
│      LAYER          │       RESPONSIBILITIES      │  KNOWS / NEVER TOUCHES   │
├─────────────────────┼────────────────────────────┼──────────────────────────┤
│                     │                            │                          │
│  🔵 FILTER CHAIN    │  • CORS validation         │  ✅ HTTP, headers, IPs   │
│                     │  • Rate limiting            │  ✅ Tokens, claims       │
│                     │  • JWT extraction +         │  ❌ Business logic       │
│                     │    validation               │  ❌ Database             │
│                     │  • SecurityContext load      │                          │
│                     │  • Request logging          │                          │
├─────────────────────┼────────────────────────────┼──────────────────────────┤
│                     │                            │                          │
│  🟢 CONTROLLER      │  • HTTP routing            │  ✅ DTOs, HTTP verbs     │
│                     │  • Input validation (@Valid)│  ✅ Status codes         │
│                     │  • Call service             │  ❌ SQL, JPA             │
│                     │  • Map entity → DTO         │  ❌ Business rules       │
│                     │  • Wrap in ApiResponse      │  ❌ Password hashing     │
├─────────────────────┼────────────────────────────┼──────────────────────────┤
│                     │                            │                          │
│  🟡 SERVICE         │  • ALL business logic here │  ✅ Entities, repos      │
│                     │  • Ownership enforcement    │  ✅ @Transactional       │
│                     │  • Business rule checks     │  ❌ HTTP, status codes   │
│                     │  • @Transactional boundary  │  ❌ Request/Response DTOs│
│                     │  • Throw domain exceptions  │                          │
├─────────────────────┼────────────────────────────┼──────────────────────────┤
│                     │                            │                          │
│  🟠 MAPPER          │  • Entity ↔ DTO transform  │  ✅ Entity & DTO fields  │
│                     │  • Compile-time generation  │  ❌ Business logic       │
│                     │  • Zero runtime reflection  │  ❌ HTTP, database       │
│                     │  • Nested object mapping    │                          │
├─────────────────────┼────────────────────────────┼──────────────────────────┤
│                     │                            │                          │
│  🔴 REPOSITORY      │  • Data access only        │  ✅ Entities, JPA        │
│                     │  • Auto CRUD via JPA        │  ✅ SQL, Specifications  │
│                     │  • Dynamic Specifications   │  ❌ Business rules       │
│                     │  • Analytics @Query         │  ❌ HTTP, DTOs           │
│                     │  • Pagination + Sorting     │                          │
├─────────────────────┼────────────────────────────┼──────────────────────────┤
│                     │                            │                          │
│  ⚫ MIGRATION       │  • Schema versioning        │  ✅ SQL, DDL             │
│                     │  • Flyway runs on startup   │  ✅ Table structure      │
│                     │  • Seed default data        │  ❌ Java, runtime logic  │
│                     │  • Forward-only changes     │                          │
└─────────────────────┴────────────────────────────┴──────────────────────────┘
```

---

## Request Lifecycle

```mermaid
sequenceDiagram
    actor Client
    participant F as Filter Chain
    participant C as Controller
    participant V as Bean Validator
    participant S as Service
    participant SC as SecurityContextHelper
    participant R as Repository
    participant DB as PostgreSQL

    Client->>F: HTTP Request + Bearer Token

    Note over F: ① CORS check
    Note over F: ② Rate limit check
    Note over F: ③ JWT validate + parse userId

    alt Token missing or invalid
        F-->>Client: 401 Unauthorized
    end

    F->>C: Request with SecurityContext set

    C->>V: Validate @RequestBody
    alt Validation fails
        V-->>Client: 400 + fieldErrors[]
    end

    C->>S: Invoke service method (entity)

    S->>SC: getCurrentUserId()
    SC-->>S: userId from JWT claims

    S->>S: Scope entity to userId
    S->>S: Apply business rules

    alt Business rule violated
        S-->>Client: 422 BusinessRuleException
    end

    S->>R: repository.save / findAll(spec, pageable)
    R->>DB: Parameterized SQL query
    DB-->>R: Result
    R-->>S: Entity / Page<Entity>

    S-->>C: Entity
    C->>C: MapStruct → ResponseDTO
    C-->>Client: 200/201 ApiResponse<DTO> JSON
```

---

## Deployment Architecture

```mermaid
graph TB
    subgraph DEV["🖥 Developer Machine"]
        direction TB
        DA["Spring Boot App\nDev Profile + Hot Reload"]
        DPG["PostgreSQL 16\nPort 5432"]
        DPA["pgAdmin 4\nPort 5050"]
        DA -->|JDBC| DPG
        DPA -->|Admin| DPG
    end

    subgraph CI["⚙️ CI Pipeline"]
        direction TB
        B["Maven Build"]
        UT["Unit Tests\nJUnit 5 + Mockito"]
        IT["Integration Tests"]
        TC["Testcontainers\nEphemeral PostgreSQL"]
        IMG["Docker Image Build"]
        B --> UT --> IT
        IT -.->|spins up| TC
        IT --> IMG
    end

    subgraph PROD["🚀 Production"]
        direction TB
        PA["Spring Boot App\nProd Profile"]
        PPG["PostgreSQL 16\nPersistent Volume"]
        PA -->|JDBC + Pool| PPG
    end
```

---

# 🎨 System Design

## Core Design Principles

```
 ╔══════════════════════════════════════════════════════════════════════╗
 ║                                                                      ║
 ║  1.  SEPARATION OF CONCERNS                                          ║
 ║      Each layer has exactly one job. Controllers never touch the     ║
 ║      database. Services never know about HTTP. Mappers contain       ║
 ║      zero logic. Clean, testable, independently changeable.          ║
 ║                                                                      ║
 ║  2.  DON'T REPEAT YOURSELF (DRY)                                     ║
 ║      AbstractCrudService, BaseController, and BaseMapper provide     ║
 ║      shared behavior once. 4 domain modules inherit it for free.     ║
 ║      Adding a new resource: ~63 lines. Without the base: ~205 lines. ║
 ║      Savings: 69% less boilerplate code per module.                  ║
 ║                                                                      ║
 ║  3.  OPEN / CLOSED PRINCIPLE                                         ║
 ║      Base classes are open for extension (subclass and override      ║
 ║      hooks) but closed for modification. Adding a new resource       ║
 ║      never changes the generic base classes.                         ║
 ║                                                                      ║
 ║  4.  DEPENDENCY INVERSION                                            ║
 ║      Services depend on Repository interfaces. Controllers depend    ║
 ║      on Service interfaces. Everything is injectable, mockable,      ║
 ║      and independently testable.                                     ║
 ║                                                                      ║
 ║  5.  FAIL FAST, FAIL CLEAN                                           ║
 ║      Validate at the edge (Bean Validation on DTOs before the        ║
 ║      service layer is ever called). When errors happen, return       ║
 ║      consistent structured responses — never raw stack traces.       ║
 ║                                                                      ║
 ║  6.  IMPLICIT MULTI-TENANCY                                          ║
 ║      Every single database query is automatically scoped:            ║
 ║          WHERE user_id = :currentAuthenticatedUserId                 ║
 ║      Enforced at the service layer. One user can never read,         ║
 ║      modify, or even discover another user's data.                   ║
 ║                                                                      ║
 ║  7.  DTO BOUNDARY                                                    ║
 ║      JPA Entities never reach the API surface. Separate             ║
 ║      RequestDTO (inbound) and ResponseDTO (outbound) per resource.  ║
 ║      MapStruct converts at compile time — zero runtime reflection.   ║
 ║                                                                      ║
 ╚══════════════════════════════════════════════════════════════════════╝
```

---

## CQRS-Lite Pattern

Write and read operations are separated at the service layer. Not full CQRS — but the same principle applied where it matters:

```
  ┌──────────────────────────────────────────────────────────────────┐
  │                                                                  │
  │   WRITE SIDE  (Commands)         READ SIDE  (Queries)           │
  │   ══════════════════════         ═══════════════════            │
  │                                                                  │
  │   POST /transactions             GET /analytics/summary         │
  │   PUT  /transactions/{id}        GET /analytics/by-category     │
  │   DEL  /transactions/{id}        GET /analytics/trend           │
  │   POST /budgets                  GET /analytics/daily-spending  │
  │          │                              │                        │
  │          ▼                              ▼                        │
  │   AbstractCrudService            AnalyticsService               │
  │   • Validates ownership          • Read-only (@Transactional    │
  │   • Enforces business rules        readOnly = true)             │
  │   • Mutates state                • Aggregate queries            │
  │   • @Transactional               • SUM, GROUP BY, COUNT        │
  │          │                              │                        │
  │          ▼                              ▼                        │
  │   JpaRepository.save()           Custom @Query JPQL             │
  │   JpaRepository.delete()         (no mutations)                 │
  │          │                              │                        │
  │          └──────────┬───────────────────┘                       │
  │                     ▼                                            │
  │              PostgreSQL 16                                       │
  │                                                                  │
  │  WHY: Analytics queries (SUM, GROUP BY across 10k+ rows) have  │
  │  completely different access patterns than single-row CRUD.     │
  │  Separating them keeps each independently readable, testable,  │
  │  and optimizable with query-level hints or future read replicas.│
  │                                                                  │
  └──────────────────────────────────────────────────────────────────┘
```

---

## Generic CRUD Engine — Template Method Pattern

The single most impactful design decision. The base class defines the algorithm; subclasses plug in their unique parts:

```mermaid
classDiagram
    class AbstractCrudService~E_ID~ {
        <<abstract>>
        +findById(ID) E
        +findAll(Pageable) Page~E~
        +create(E) E
        +update(ID, E) E
        +delete(ID) void
        #getRepository()* JpaRepository
        #getEntityName()* String
        #updateFields(E existing, E updated)* void
        #findByIdAndOwner(ID)* Optional~E~
    }

    class AccountService {
        #getRepository() AccountRepository
        #getEntityName() "Account"
        #updateFields() "name, type"
        #findByIdAndOwner() "userId scope"
    }

    class CategoryService {
        #getRepository() CategoryRepository
        #getEntityName() "Category"
        #updateFields() "name, icon, color"
        #findByIdAndOwner() "userId scope"
        +seedDefaults(User) void
    }

    class TransactionService {
        #getRepository() TransactionRepository
        #getEntityName() "Transaction"
        #updateFields() "amount, date, note..."
        #findByIdAndOwner() "userId scope"
        +findFiltered(Params, Pageable) Page
    }

    class BudgetService {
        #getRepository() BudgetRepository
        #getEntityName() "Budget"
        #updateFields() "limitAmount"
        #findByIdAndOwner() "userId scope"
        +calculateSpent(Budget) BigDecimal
    }

    AbstractCrudService~E_ID~ <|-- AccountService
    AbstractCrudService~E_ID~ <|-- CategoryService
    AbstractCrudService~E_ID~ <|-- TransactionService
    AbstractCrudService~E_ID~ <|-- BudgetService
```

```
  ┌──────────────────────────────────────────────────────────────────┐
  │              CODE SAVINGS PER DOMAIN MODULE                      │
  ├───────────────────┬────────────────┬────────────────┬────────────┤
  │   Component       │  Without Base  │  With Base     │  Saved     │
  ├───────────────────┼────────────────┼────────────────┼────────────┤
  │  Service          │   ~80 lines    │   ~20 lines    │  ~60 lines │
  │  Controller       │   ~70 lines    │   ~15 lines    │  ~55 lines │
  │  Mapper           │   ~15 lines    │    ~3 lines    │  ~12 lines │
  │  Entity           │   ~40 lines    │   ~25 lines    │  ~15 lines │
  ├───────────────────┼────────────────┼────────────────┼────────────┤
  │  Per module total │  ~205 lines    │   ~63 lines    │  69% less  │
  ├───────────────────┼────────────────┼────────────────┼────────────┤
  │  × 4 modules      │  ~820 lines    │  ~252 + 130    │  ~568 lines│
  │                   │                │  base = 382    │  saved     │
  └───────────────────┴────────────────┴────────────────┴────────────┘
```

---

## Dynamic Filtering — Specification Pattern

Transactions support up to 8 composable filters in a single request:

```mermaid
flowchart TD
    REQ["GET /api/v1/transactions\n?startDate=2026-08-01\n&endDate=2026-08-31\n&categoryId=3\n&type=EXPENSE\n&minAmount=10\n&maxAmount=500\n&search=grocery\n&page=0&size=20&sort=date,desc"]

    REQ --> BIND["Bind → TransactionFilterParams POJO\n@ModelAttribute in controller"]

    BIND --> SPEC["TransactionSpecification.withFilters(params)"]

    SPEC --> C1["Specification: belongsToUser(userId)"]
    SPEC --> C2["Specification: dateBetween(start, end)"]
    SPEC --> C3["Specification: hasCategory(3)"]
    SPEC --> C4["Specification: hasType(EXPENSE)"]
    SPEC --> C5["Specification: amountBetween(10, 500)"]
    SPEC --> C6["Specification: noteContains('grocery')"]

    C1 --> COMP["Spec.where(C1).and(C2).and(C3)\n.and(C4).and(C5).and(C6)"]
    C2 --> COMP
    C3 --> COMP
    C4 --> COMP
    C5 --> COMP
    C6 --> COMP

    COMP --> EXEC["repository.findAll(composedSpec, pageable)"]

    EXEC --> SQL["SELECT * FROM transactions\nWHERE user_id = 42\nAND transaction_date BETWEEN ... AND ...\nAND category_id = 3\nAND type = 'EXPENSE'\nAND amount BETWEEN 10 AND 500\nAND LOWER(note) LIKE '%grocery%'\nORDER BY transaction_date DESC\nLIMIT 20 OFFSET 0"]

    SQL --> DB[("PostgreSQL\nIndex: idx_txn_user_date\nidx_txn_user_category")]
    DB --> RESP["PagedResponse JSON"]
```

---

## Strategy Pattern — Export Service

```mermaid
classDiagram
    class ExportStrategy {
        <<interface>>
        +export(List~Transaction~, OutputStream) void
        +getContentType() String
        +getFileExtension() String
    }

    class CsvExportStrategy {
        +export() "Apache Commons CSV rows"
        +getContentType() "text/csv"
        +getFileExtension() ".csv"
    }

    class PdfExportStrategy {
        +export() "iText PDF pages"
        +getContentType() "application/pdf"
        +getFileExtension() ".pdf"
    }

    class ExportService {
        -strategies Map~String, ExportStrategy~
        +exportTransactions(format, filters) byte[]
        +getResponse(format, filters) ResponseEntity
    }

    ExportStrategy <|.. CsvExportStrategy : implements
    ExportStrategy <|.. PdfExportStrategy : implements
    ExportService o-- ExportStrategy : uses
```

> Adding a new export format (Excel, JSON) = **create one new class** that implements `ExportStrategy`. Zero changes to `ExportService` or the controller. Pure Open/Closed.

---

## Design Pattern Catalog

```
  ╔══════════════════════╦════════════════════════════╦════════════════════╗
  ║  Pattern             ║  Where Applied             ║  Problem Solved    ║
  ╠══════════════════════╬════════════════════════════╬════════════════════╣
  ║  Template Method     ║  AbstractCrudService       ║  Shared CRUD flow  ║
  ║                      ║                            ║  customisable hooks║
  ╠══════════════════════╬════════════════════════════╬════════════════════╣
  ║  Specification       ║  TransactionSpecification  ║  Composable        ║
  ║                      ║                            ║  dynamic filters   ║
  ╠══════════════════════╬════════════════════════════╬════════════════════╣
  ║  Strategy            ║  ExportService (CSV/PDF)   ║  Swappable export  ║
  ║                      ║                            ║  format per request║
  ╠══════════════════════╬════════════════════════════╬════════════════════╣
  ║  DTO / Transfer Obj  ║  Every API boundary        ║  Decouple entity   ║
  ║                      ║                            ║  from API contract ║
  ╠══════════════════════╬════════════════════════════╬════════════════════╣
  ║  Builder             ║  ApiResponse, ErrorResp.   ║  Readable object   ║
  ║                      ║                            ║  construction      ║
  ╠══════════════════════╬════════════════════════════╬════════════════════╣
  ║  Observer / Event    ║  UserRegistered event      ║  Decouple signup   ║
  ║                      ║  → seeds categories        ║  from seeding      ║
  ╠══════════════════════╬════════════════════════════╬════════════════════╣
  ║  Repository          ║  Spring Data JPA repos     ║  Abstract data     ║
  ║                      ║                            ║  access            ║
  ╠══════════════════════╬════════════════════════════╬════════════════════╣
  ║  Filter / Chain of   ║  Spring Security filter    ║  Sequential cross- ║
  ║  Responsibility      ║  chain                     ║  cutting concerns  ║
  ╠══════════════════════╬════════════════════════════╬════════════════════╣
  ║  Wrapper / Envelope  ║  ApiResponse<T>            ║  Consistent API    ║
  ║                      ║  PagedResponse<T>          ║  response shape    ║
  ╚══════════════════════╩════════════════════════════╩════════════════════╝
```

---

# 🔒 Security Architecture

## Five-Layer Security Model

```
  ╔══════════════════════════════════════════════════════════════════╗
  ║                                                                  ║
  ║  LAYER 1 ── TRANSPORT                                           ║
  ║  ┌──────────────────────────────────────────────────────────┐   ║
  ║  │  HTTPS (TLS 1.3)                                         │   ║
  ║  │  Security Headers:                                       │   ║
  ║  │    X-Content-Type-Options: nosniff                       │   ║
  ║  │    X-Frame-Options: DENY                                 │   ║
  ║  │    Strict-Transport-Security: max-age=31536000           │   ║
  ║  │  CORS: configurable allowed origins per environment      │   ║
  ║  └──────────────────────────────────────────────────────────┘   ║
  ║                              ▼                                   ║
  ║  LAYER 2 ── AUTHENTICATION                                      ║
  ║  ┌──────────────────────────────────────────────────────────┐   ║
  ║  │  JWT Access Token   (15 min)   │  Refresh Token (7 days) │   ║
  ║  │  • Short-lived = low exposure  │  • Revocable at logout  │   ║
  ║  │  • Parsed every request        │  • Blacklisted on use   │   ║
  ║  │                                                          │   ║
  ║  │  BCrypt (cost 10) for password hashing                   │   ║
  ║  └──────────────────────────────────────────────────────────┘   ║
  ║                              ▼                                   ║
  ║  LAYER 3 ── AUTHORIZATION                                       ║
  ║  ┌──────────────────────────────────────────────────────────┐   ║
  ║  │  PUBLIC endpoints           │  PROTECTED endpoints       │   ║
  ║  │  /auth/register             │  Everything else           │   ║
  ║  │  /auth/login                │  requires valid JWT        │   ║
  ║  │  /auth/refresh              │  with USER / ADMIN role    │   ║
  ║  │  /swagger-ui/**             │                            │   ║
  ║  │  /actuator/health           │                            │   ║
  ║  └──────────────────────────────────────────────────────────┘   ║
  ║                              ▼                                   ║
  ║  LAYER 4 ── DATA ISOLATION                                      ║
  ║  ┌──────────────────────────────────────────────────────────┐   ║
  ║  │  Every service query is automatically scoped:            │   ║
  ║  │       WHERE user_id = :authenticatedUserId               │   ║
  ║  │                                                          │   ║
  ║  │  User A owns Transaction #7                              │   ║
  ║  │  User B calls  GET /transactions/7                       │   ║
  ║  │  Result:  404 Not Found  ← not 403, prevents discovery   │   ║
  ║  └──────────────────────────────────────────────────────────┘   ║
  ║                              ▼                                   ║
  ║  LAYER 5 ── INPUT PROTECTION                                    ║
  ║  ┌──────────────────────────────────────────────────────────┐   ║
  ║  │  • Bean Validation on all incoming DTOs (@Valid)         │   ║
  ║  │  • JPA parameterized queries (SQL injection proof)       │   ║
  ║  │  • Input sanitization (HTML / script tags stripped)      │   ║
  ║  │  • BigDecimal for all money (no IEEE 754 floating point) │   ║
  ║  │  • Sensitive fields never returned in API responses      │   ║
  ║  └──────────────────────────────────────────────────────────┘   ║
  ║                                                                  ║
  ╚══════════════════════════════════════════════════════════════════╝
```

## Authentication & Token Flow

```mermaid
sequenceDiagram
    actor User
    participant A as Auth Controller
    participant S as Auth Service
    participant B as BCrypt
    participant J as JWT Provider
    participant DB as PostgreSQL

    rect rgb(220, 245, 220)
        Note over User,DB: ① Registration
        User->>A: POST /auth/register
        A->>S: register(email, password, name)
        S->>DB: Check email unique
        S->>B: hash(password) → $2a$10$...
        S->>DB: INSERT user
        S->>DB: INSERT 12 default categories
        S->>J: generatePair(userId)
        J-->>User: accessToken (15min) + refreshToken (7d)
    end

    rect rgb(220, 230, 245)
        Note over User,DB: ② Login
        User->>A: POST /auth/login
        A->>S: login(email, password)
        S->>DB: SELECT user WHERE email = ?
        S->>B: matches(plaintext, hash)
        alt ✅ Match
            S->>J: generatePair(userId)
            J-->>User: accessToken + refreshToken
        else ❌ No match
            S-->>User: 401 Invalid credentials
        end
    end

    rect rgb(245, 235, 220)
        Note over User,DB: ③ Authenticated Call
        User->>A: Any API call + Bearer token
        A->>J: Validate + extract userId
        J-->>A: userId = 42
        A->>DB: SELECT ... WHERE user_id = 42
        DB-->>User: User-scoped data only
    end
```

---

# 📐 Data Model

## Entity Relationships

```mermaid
erDiagram
    USER ||--o{ ACCOUNT    : "has many"
    USER ||--o{ CATEGORY   : "has many"
    USER ||--o{ BUDGET     : "sets"
    ACCOUNT ||--o{ TRANSACTION  : "records in"
    CATEGORY ||--o{ TRANSACTION : "classifies"
    CATEGORY ||--o{ BUDGET      : "limits spending on"

    USER {
        bigint   id           PK
        varchar  email        UK
        varchar  password_hash   "BCrypt"
        varchar  display_name
        varchar  currency_code   "default USD"
        boolean  active          "soft delete"
        timestamp created_at
        timestamp updated_at
    }

    ACCOUNT {
        bigint  id        PK
        bigint  user_id   FK
        varchar name
        varchar type         "CASH|BANK|MOBILE_WALLET|CREDIT_CARD"
        boolean active
        timestamp created_at
        timestamp updated_at
    }

    CATEGORY {
        bigint  id         PK
        bigint  user_id    FK
        varchar name
        varchar type       "INCOME | EXPENSE"
        varchar icon
        varchar color_hex
        boolean is_default
        timestamp created_at
    }

    TRANSACTION {
        bigint   id                PK
        bigint   user_id           FK
        bigint   account_id        FK
        bigint   category_id       FK
        varchar  type              "INCOME|EXPENSE|TRANSFER"
        numeric  amount            "NUMERIC(15,2)"
        date     transaction_date
        varchar  note
        uuid     transfer_group_id "nullable — links transfer pairs"
        timestamp created_at
        timestamp updated_at
    }

    BUDGET {
        bigint  id            PK
        bigint  user_id       FK
        bigint  category_id   FK
        varchar month         "e.g. 2026-08"
        numeric limit_amount  "NUMERIC(15,2)"
        timestamp created_at
        timestamp updated_at
    }
```

## Database Design Decisions

```
  ┌──────────────────────┬─────────────────────────────────────────────┐
  │  Decision            │  Rationale                                  │
  ├──────────────────────┼─────────────────────────────────────────────┤
  │                      │                                             │
  │  NUMERIC(15,2)       │  All money uses NUMERIC(15,2) in PostgreSQL │
  │  for all money       │  and BigDecimal in Java.                    │
  │                      │  NEVER float / double — IEEE 754 makes      │
  │                      │  0.1 + 0.2 ≠ 0.3. Unacceptable for money. │
  │                      │                                             │
  ├──────────────────────┼─────────────────────────────────────────────┤
  │                      │                                             │
  │  Derived balances    │  Account balance is NOT stored as a column. │
  │  (no stored balance) │  It's computed: SUM(income) − SUM(expense) │
  │                      │  This eliminates sync bugs. The balance is  │
  │                      │  always mathematically correct by design.   │
  │                      │                                             │
  ├──────────────────────┼─────────────────────────────────────────────┤
  │                      │                                             │
  │  user_id on every    │  Every table has user_id as a direct FK.   │
  │  table               │  Ownership checks are O(1) indexed lookups, │
  │                      │  not expensive multi-table joins.           │
  │                      │                                             │
  ├──────────────────────┼─────────────────────────────────────────────┤
  │                      │                                             │
  │  Selective soft      │  Users + Accounts: soft delete (active=false│
  │  delete              │  Transactions: hard delete — no point       │
  │                      │  keeping deleted entries in financial sums. │
  │                      │                                             │
  ├──────────────────────┼─────────────────────────────────────────────┤
  │                      │                                             │
  │  month as VARCHAR    │  Budget.month = "2026-08" as a string.      │
  │  not DATE            │  Budgets are per-month, not per-day.        │
  │                      │  String comparison + indexing is simpler    │
  │                      │  than DATE_TRUNC on every query.            │
  │                      │                                             │
  ├──────────────────────┼─────────────────────────────────────────────┤
  │                      │                                             │
  │  transfer_group_id   │  Account-to-account transfers create two    │
  │  UUID                │  transactions sharing a UUID. Keeps the     │
  │                      │  table simple — no self-joins required.      │
  │                      │                                             │
  ├──────────────────────┼─────────────────────────────────────────────┤
  │                      │                                             │
  │  Composite unique    │  UK (user_id, category_id, month) on        │
  │  constraints         │  budgets — one budget per category per      │
  │                      │  month enforced at DB level, not just app.  │
  │                      │  UK (user_id, name) on categories.          │
  │                      │                                             │
  └──────────────────────┴─────────────────────────────────────────────┘
```

## Indexing Strategy

```
  ┌─────────────────────────────────────────────────────────────────────┐
  │                          INDEX MAP                                   │
  │                                                                      │
  │  transactions  (highest query volume — most critical)               │
  │  ───────────────────────────────────────────────────────────────    │
  │  idx_txn_user_date       (user_id, transaction_date)                │
  │    → Used by: monthly listing, date filters, all analytics          │
  │                                                                      │
  │  idx_txn_user_category   (user_id, category_id)                     │
  │    → Used by: category filter, spending-by-category analytics        │
  │                                                                      │
  │  idx_txn_user_account    (user_id, account_id)                      │
  │    → Used by: account filter, balance calculation                    │
  │                                                                      │
  │  idx_txn_user_type       (user_id, type)                            │
  │    → Used by: income vs expense filter & annual analytics            │
  │                                                                      │
  │  ⚠️  user_id is ALWAYS the leading column on every index.           │
  │  Every query starts with WHERE user_id = ? so PostgreSQL            │
  │  eliminates ~99% of rows before applying secondary filters.         │
  │                                                                      │
  │  users                                                               │
  │  ───────────────────────────────────────────────────────────────    │
  │  UK (email)  →  Login lookup + duplicate prevention                 │
  │                                                                      │
  │  categories                                                          │
  │  ───────────────────────────────────────────────────────────────    │
  │  UK (user_id, name)  →  Prevents duplicate category names per user  │
  │                                                                      │
  │  budgets                                                             │
  │  ───────────────────────────────────────────────────────────────    │
  │  UK (user_id, category_id, month)  →  One budget per category/month │
  │                                                                      │
  └─────────────────────────────────────────────────────────────────────┘
```

---

# 🌐 API Design Philosophy

## REST Maturity Level

```
  ┌──────────────────────────────────────────────────────────────────┐
  │            RICHARDSON MATURITY MODEL                             │
  │                                                                  │
  │  ✅ Level 0 — Single endpoint  (we skip this entirely)           │
  │                                                                  │
  │  ✅ Level 1 — Resources                                          │
  │     /accounts  /categories  /transactions  /budgets             │
  │     Each concept has its own URL.                               │
  │                                                                  │
  │  ✅ Level 2 — HTTP Verbs + Status Codes                          │
  │     GET    = read only, never mutates                           │
  │     POST   = create → 201 Created                              │
  │     PUT    = full update → 200 OK                              │
  │     DELETE = remove → 204 No Content                           │
  │     Correct status codes throughout: 400, 401, 404, 409, 422   │
  │                                                                  │
  │  ⬜ Level 3 — HATEOAS  (planned for future)                      │
  │     Self-descriptive navigable responses                        │
  │                                                                  │
  │  This API sits at Level 2 — the industry sweet spot.           │
  │  Clean, predictable, understood by any developer.              │
  └──────────────────────────────────────────────────────────────────┘
```

## Unified Response Envelope

```
   SUCCESS                                ERROR
   ─────────────────────────────          ─────────────────────────────
   {                                      {
     "status": 200,                         "status": 400,
     "message": "Transactions              "error": "Bad Request",
                 retrieved",               "message": "Validation failed",
     "data": {                             "fieldErrors": [
       "content": [...],                     {
       "page": 0,                              "field": "amount",
       "size": 20,                             "rejected": -50,
       "totalElements": 156,                   "message": "must be > 0"
       "totalPages": 8,                      }
       "last": false                        ],
     },                                    "path": "/api/v1/transactions",
     "timestamp": "2026-08-19T…"           "timestamp": "2026-08-19T…"
   }                                      }

   ApiResponse<T>                         ErrorResponse
   ─ Generic data field                   ─ Always has error + message
   ─ Same shape for every endpoint        ─ fieldErrors[] for validation
   ─ Clients parse the wrapper once       ─ path for easy debugging
```

## Exception Handling Architecture

```mermaid
flowchart TD
    IN["Incoming Request"] --> CL["Controller"]
    CL --> SL["Service"]

    CL -->|"@Valid fails"| E1["MethodArgumentNotValidException"]
    CL -->|"Type mismatch"| E2["MethodArgumentTypeMismatchException"]
    SL -->|"Missing entity"| E3["ResourceNotFoundException"]
    SL -->|"Duplicate name"| E4["DuplicateResourceException"]
    SL -->|"Rule violated"| E5["BusinessRuleException"]
    SL -->|"Wrong user"| E6["UnauthorizedException"]
    SL -->|"Bug"| E7["Unexpected RuntimeException"]

    E1 --> GH["@RestControllerAdvice\nGlobalExceptionHandler"]
    E2 --> GH
    E3 --> GH
    E4 --> GH
    E5 --> GH
    E6 --> GH
    E7 --> GH

    GH --> R1["400 + fieldErrors[]"]
    GH --> R2["400 + type info"]
    GH --> R3["404 Not Found"]
    GH --> R4["409 Conflict"]
    GH --> R5["422 Unprocessable"]
    GH --> R6["401 Unauthorized"]
    GH --> R7["500 — no stack trace in prod"]

    R1 & R2 & R3 & R4 & R5 & R6 & R7 --> OUT["Consistent ErrorResponse JSON"]
```

---

# 📖 API Reference

> 🔗 **Full interactive docs** → [localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html) when running locally

<details>
<summary><strong>🔐 Auth</strong> — 6 endpoints</summary>
<br>

| Method | Endpoint | Auth | Description |
|--------|----------|:----:|-------------|
| `POST` | `/api/v1/auth/register` | ❌ | Create a new account |
| `POST` | `/api/v1/auth/login` | ❌ | Get access + refresh tokens |
| `POST` | `/api/v1/auth/refresh` | ❌ | Refresh an expired access token |
| `POST` | `/api/v1/auth/logout` | ✅ | Invalidate refresh token |
| `POST` | `/api/v1/auth/forgot-password` | ❌ | Request password reset email |
| `POST` | `/api/v1/auth/reset-password` | ❌ | Set new password with token |

```bash
# Register → get tokens immediately
curl -X POST http://localhost:8080/api/v1/auth/register \
  -H "Content-Type: application/json" \
  -d '{"email":"you@email.com","password":"Pass123!","displayName":"Your Name"}'

# Login
export TOKEN=$(curl -s -X POST http://localhost:8080/api/v1/auth/login \
  -H "Content-Type: application/json" \
  -d '{"email":"you@email.com","password":"Pass123!"}' \
  | jq -r '.data.accessToken')
```

</details>

<details>
<summary><strong>👤 Profile</strong> — 4 endpoints</summary>
<br>

| Method | Endpoint | Description |
|--------|----------|-------------|
| `GET` | `/api/v1/users/me` | View your profile |
| `PUT` | `/api/v1/users/me` | Update display name, currency preference |
| `PUT` | `/api/v1/users/me/password` | Change password (old password required) |
| `DELETE` | `/api/v1/users/me` | Delete account (soft delete) |

</details>

<details>
<summary><strong>💳 Accounts</strong> — 5 endpoints</summary>
<br>

| Method | Endpoint | Description |
|--------|----------|-------------|
| `POST` | `/api/v1/accounts` | Add an account |
| `GET` | `/api/v1/accounts` | List all your accounts with balances |
| `GET` | `/api/v1/accounts/{id}` | Single account details + balance |
| `PUT` | `/api/v1/accounts/{id}` | Rename or change type |
| `DELETE` | `/api/v1/accounts/{id}` | Remove account |

**Account Types:** `CASH` · `BANK` · `MOBILE_WALLET` · `CREDIT_CARD`

</details>

<details>
<summary><strong>🏷️ Categories</strong> — 5 endpoints</summary>
<br>

| Method | Endpoint | Description |
|--------|----------|-------------|
| `POST` | `/api/v1/categories` | Create a custom category |
| `GET` | `/api/v1/categories` | List all (`?type=INCOME` or `?type=EXPENSE`) |
| `GET` | `/api/v1/categories/{id}` | Category details |
| `PUT` | `/api/v1/categories/{id}` | Update name, icon, color |
| `DELETE` | `/api/v1/categories/{id}` | Remove category |

**Auto-seeded at signup:**
```
EXPENSE: Food · Transport · Rent · Utilities · Entertainment · Shopping · Healthcare
INCOME:  Salary · Freelance · Investment · Gift
```

</details>

<details>
<summary><strong>💸 Transactions</strong> — 5 endpoints + 8 query filters</summary>
<br>

| Method | Endpoint | Description |
|--------|----------|-------------|
| `POST` | `/api/v1/transactions` | Record a transaction |
| `GET` | `/api/v1/transactions` | List with filters + pagination |
| `GET` | `/api/v1/transactions/{id}` | Transaction details |
| `PUT` | `/api/v1/transactions/{id}` | Edit a transaction |
| `DELETE` | `/api/v1/transactions/{id}` | Delete a transaction |

**Available filters** — combine any:

| Parameter | Example | Effect |
|-----------|---------|--------|
| `startDate` | `2026-08-01` | From date (inclusive) |
| `endDate` | `2026-08-31` | To date (inclusive) |
| `categoryId` | `3` | Filter by category |
| `accountId` | `1` | Filter by account |
| `type` | `EXPENSE` | `INCOME` \| `EXPENSE` \| `TRANSFER` |
| `minAmount` | `10` | Minimum amount |
| `maxAmount` | `5000` | Maximum amount |
| `search` | `grocery` | Search inside notes |
| `page` | `0` | Page number (zero-based) |
| `size` | `20` | Items per page |
| `sort` | `transactionDate,desc` | Multi-field sort |

```bash
# Example — August expenses in Food, over $10, newest first
curl "http://localhost:8080/api/v1/transactions\
?startDate=2026-08-01&endDate=2026-08-31\
&categoryId=1&type=EXPENSE&minAmount=10\
&page=0&size=20&sort=transactionDate,desc" \
  -H "Authorization: Bearer $TOKEN"
```

</details>

<details>
<summary><strong>📊 Budgets</strong> — 5 endpoints</summary>
<br>

| Method | Endpoint | Description |
|--------|----------|-------------|
| `POST` | `/api/v1/budgets` | Set a monthly budget for a category |
| `GET` | `/api/v1/budgets` | List budgets (`?month=2026-08`) |
| `GET` | `/api/v1/budgets/{id}` | Budget with live tracking data |
| `PUT` | `/api/v1/budgets/{id}` | Change the limit |
| `DELETE` | `/api/v1/budgets/{id}` | Remove a budget |

Every budget response includes real-time tracking:
```json
{
  "category": "Food",
  "month": "2026-08",
  "limitAmount": 500.00,
  "spentAmount": 347.25,
  "remainingAmount": 152.75,
  "percentUsed": 69.45,
  "isOverBudget": false
}
```

</details>

<details>
<summary><strong>📈 Analytics</strong> — 8 endpoints</summary>
<br>

| Method | Endpoint | Description |
|--------|----------|-------------|
| `GET` | `/api/v1/analytics/monthly-summary` | Total income, expense, net savings |
| `GET` | `/api/v1/analytics/spending-by-category` | Category breakdown with % share |
| `GET` | `/api/v1/analytics/monthly-trend` | Last N months comparison |
| `GET` | `/api/v1/analytics/daily-spending` | Day-by-day totals for a month |
| `GET` | `/api/v1/analytics/top-categories` | Top N spending categories |
| `GET` | `/api/v1/analytics/income-vs-expense` | Annual income vs expense view |
| `GET` | `/api/v1/analytics/account-balances` | Current balance per account |
| `GET` | `/api/v1/analytics/budget-overview` | All budgets status for a month |

```bash
# Monthly summary
curl "http://localhost:8080/api/v1/analytics/monthly-summary?month=2026-08" \
  -H "Authorization: Bearer $TOKEN"
# → { totalIncome: 5000, totalExpense: 3247.50, netSavings: 1752.50, savingsRate: 35.05 }
```

</details>

<details>
<summary><strong>📥 Export</strong> — 2 endpoints</summary>
<br>

| Method | Endpoint | Description |
|--------|----------|-------------|
| `GET` | `/api/v1/export/transactions?format=csv` | Download transactions as CSV |
| `GET` | `/api/v1/export/monthly-report` | Combined monthly summary report |

</details>

---

# ⚡ Quick Start

### Prerequisites

- **Java 21+**
- **Docker + Docker Compose**
- **Maven 3.9+** (or use the included `./mvnw`)

### 🐳 One-command start (recommended)

```bash
# 1. Clone
git clone https://github.com/YOUR_USERNAME/budgetbuddy-lite.git
cd budgetbuddy-lite

# 2. Start PostgreSQL + pgAdmin
docker-compose up -d

# 3. Run the app
./mvnw spring-boot:run -Dspring-boot.run.profiles=dev
```

```
✅ API ready at        → http://localhost:8080
📄 Swagger UI at      → http://localhost:8080/swagger-ui.html
❤️  Health check at   → http://localhost:8080/actuator/health
🗄️  pgAdmin at        → http://localhost:5050
```

### Try it in 30 seconds

```bash
# Step 1: Register (automatically seeds default categories)
curl -s -X POST http://localhost:8080/api/v1/auth/register \
  -H "Content-Type: application/json" \
  -d '{"email":"demo@test.com","password":"Demo1234!","displayName":"Demo User"}' \
  | jq .

# Step 2: Save your token
export TOKEN="paste-your-accessToken-here"

# Step 3: Add a transaction
curl -s -X POST http://localhost:8080/api/v1/transactions \
  -H "Authorization: Bearer $TOKEN" \
  -H "Content-Type: application/json" \
  -d '{"amount":45.50,"type":"EXPENSE","categoryId":1,"accountId":1,"transactionDate":"2026-08-19","note":"Weekly groceries"}' \
  | jq .

# Step 4: See where your money went
curl -s "http://localhost:8080/api/v1/analytics/monthly-summary?month=2026-08" \
  -H "Authorization: Bearer $TOKEN" | jq .
```

### Configuration

| Variable | Description | Default |
|----------|-------------|---------|
| `DB_HOST` | PostgreSQL host | `localhost` |
| `DB_PORT` | PostgreSQL port | `5432` |
| `DB_NAME` | Database name | `budgetbuddy` |
| `DB_USERNAME` | Database user | `budgetbuddy` |
| `DB_PASSWORD` | Database password | `budgetbuddy` |
| `JWT_SECRET` | Token signing key | — **(required in prod)** |
| `JWT_ACCESS_EXPIRATION` | Access token lifetime (ms) | `900000` (15 min) |
| `JWT_REFRESH_EXPIRATION` | Refresh token lifetime (ms) | `604800000` (7 days) |

---

# 📁 Project Structure

```
budgetbuddy-lite/
│
├── src/main/java/com/budgetbuddy/
│   │
│   ├── 🧩 common/                    ← Reusable Foundation
│   │   ├── entity/BaseEntity.java    ← id, createdAt, updatedAt
│   │   ├── service/
│   │   │   ├── CrudService.java      ← Interface
│   │   │   └── AbstractCrudService.java ← Generic implementation
│   │   ├── controller/
│   │   │   └── BaseController.java   ← Generic REST endpoints
│   │   ├── mapper/
│   │   │   └── BaseMapper.java       ← MapStruct base interface
│   │   ├── dto/
│   │   │   ├── ApiResponse.java      ← Success envelope
│   │   │   ├── PagedResponse.java    ← Paginated envelope
│   │   │   └── ErrorResponse.java    ← Error envelope
│   │   ├── exception/
│   │   │   ├── BaseException.java
│   │   │   ├── ResourceNotFoundException.java
│   │   │   ├── DuplicateResourceException.java
│   │   │   ├── BusinessRuleException.java
│   │   │   └── GlobalExceptionHandler.java
│   │   └── security/
│   │       └── SecurityContextHelper.java
│   │
│   ├── ⚙️  config/                   ← Configuration
│   │   ├── SecurityConfig.java
│   │   ├── OpenApiConfig.java
│   │   ├── AuditingConfig.java
│   │   └── filter/RequestLoggingFilter.java
│   │
│   ├── 🔐 auth/                      ← Auth Module
│   ├── 👤 user/                      ← User Module
│   │
│   ├── 💳 account/                   ← Domain (inherits base)
│   │   ├── entity/Account.java       extends BaseEntity
│   │   ├── repository/AccountRepository.java
│   │   ├── dto/ (AccountRequest, AccountResponse)
│   │   ├── mapper/AccountMapper.java extends BaseMapper
│   │   ├── service/AccountService.java extends AbstractCrudService
│   │   └── controller/AccountController.java extends BaseController
│   │
│   ├── 🏷️  category/                 ← Same structure as account/
│   ├── 💸 transaction/               ← + TransactionSpecification
│   ├── 📊 budget/                    ← + calculateSpent()
│   ├── 📈 analytics/                 ← Read-only, no base class
│   └── 📥 export/                    ← Strategy pattern
│
├── src/main/resources/
│   ├── application.yml
│   ├── application-dev.yml
│   ├── application-prod.yml
│   └── db/migration/
│       ├── V1__create_users.sql
│       ├── V2__create_accounts.sql
│       ├── V3__create_categories.sql
│       ├── V4__create_transactions.sql
│       ├── V5__create_budgets.sql
│       └── V6__create_indexes.sql
│
├── src/test/java/com/budgetbuddy/
│   ├── common/     ← Base class tests
│   ├── auth/
│   ├── transaction/ ← Specification tests
│   ├── budget/
│   └── analytics/
│
├── 🐳 docker-compose.yml
├── 🐳 Dockerfile
├── 📄 pom.xml
└── 📄 README.md
```

---

# 🛠 Tech Stack

| | Technology | Why This Choice |
|:-:|-----------|----------------|
| ☕ | **Java 21** | Latest LTS — virtual threads, pattern matching, sealed classes |
| 🍃 | **Spring Boot 3.3** | Production-proven framework, rich ecosystem, auto-configuration |
| 🐘 | **PostgreSQL 16** | ACID compliance critical for financial data, excellent JSON support |
| 🔄 | **Flyway v10** | Schema changes live in Git — reproducible across all environments |
| 🔑 | **jjwt** | Stateless JWT auth — enables horizontal scaling with no session store |
| 📄 | **SpringDoc OpenAPI 3** | Auto-generated docs from annotations — always in sync with code |
| 🔀 | **MapStruct** | Compile-time DTO mapping — type-safe, zero runtime reflection |
| 📝 | **Lombok** | Eliminates getter/setter/constructor boilerplate |
| 🧪 | **Testcontainers** | Integration tests against real PostgreSQL, not H2 approximations |
| 🐳 | **Docker Compose** | One-command setup, production-parity local environment |
| 🏗️ | **Maven** | Standard build tool, reproducible builds |

---

# 🧪 Testing

```bash
# All tests
./mvnw test

# Coverage report → target/site/jacoco/index.html
./mvnw test jacoco:report

# Integration tests only (Docker must be running — Testcontainers)
./mvnw verify -P integration-test

# Single class
./mvnw test -Dtest=TransactionServiceTest
```

| Layer | Tool | What's Tested |
|-------|------|---------------|
| Unit | JUnit 5 + Mockito | Service logic, ownership checks, business rules |
| Repository | `@DataJpaTest` | Custom queries, Specification filters |
| Integration | Testcontainers | Full API request → real PostgreSQL → response |
| API Contract | MockMvc | Request validation, response shape |

---

# 📈 Scalability Considerations

```
  ┌─────────────────────────────────────────────────────────────────┐
  │  CURRENT DESIGN: Monolith  (right-sized for this problem)       │
  │                                                                 │
  │  A single Spring Boot app + PostgreSQL instance comfortably     │
  │  handles thousands of users and millions of transactions.       │
  │  The complexity of microservices solves problems this app       │
  │  doesn't have.                                                  │
  └─────────────────────────────────────────────────────────────────┘
                              │
              What's already ready to scale
                              │
  ┌─────────────────────────────────────────────────────────────────┐
  │                                                                 │
  │  ✅ Stateless JWT auth                                          │
  │     No server-side sessions → run N app instances behind        │
  │     a load balancer with zero sticky-session issues             │
  │                                                                 │
  │  ✅ User-scoped composite indexes                               │
  │     user_id as leading index column on every table → queries    │
  │     stay fast as data grows from hundreds to millions of rows   │
  │                                                                 │
  │  ✅ Paginated list endpoints                                     │
  │     Nothing loads a full table into memory. Every list uses     │
  │     Spring Pageable → controlled memory footprint               │
  │                                                                 │
  │  ✅ HikariCP connection pooling                                  │
  │     Configurable pool size to tune for production load          │
  │                                                                 │
  │  ✅ CQRS-lite separation                                         │
  │     Analytics queries can target a read replica later without   │
  │     changing any domain service code                            │
  │                                                                 │
  │  ✅ Docker containerized                                         │
  │     docker-compose scale app=3 for instant horizontal scale     │
  │                                                                 │
  └─────────────────────────────────────────────────────────────────┘
                              │
               If millions of users ever arrive
                              │
  ┌─────────────────────────────────────────────────────────────────┐
  │                                                                 │
  │  → PostgreSQL read replicas for analytics queries               │
  │  → Redis caching for frequently-requested summaries             │
  │  → Partition transactions table by user_id range                │
  │  → Async export processing via message queue                    │
  │                                                                 │
  └─────────────────────────────────────────────────────────────────┘
```

---

# 🗺 Roadmap

- [ ] Recurring transactions — auto-create monthly bills via scheduler
- [ ] PDF export for monthly reports
- [ ] Multi-currency support with live exchange rates
- [ ] Budget over-limit webhook notifications
- [ ] Import from CSV / bank statement files
- [ ] Tagging system alongside categories

Got an idea? [Open an issue](https://github.com/YOUR_USERNAME/budgetbuddy-lite/issues) or start a [Discussion](https://github.com/YOUR_USERNAME/budgetbuddy-lite/discussions).

---

# 🤝 Contributing

Pull requests are welcome. For major changes, open an issue first.

```bash
git checkout -b feature/your-feature
# Make your changes and write tests
git commit -m "feat: add your feature"
git push origin feature/your-feature
# Open a Pull Request
```

Please ensure:
- New features include unit tests
- Integration tests pass with `./mvnw verify -P integration-test`
- Code follows the existing layered architecture pattern

---

## License

[MIT](LICENSE) — use it however you want.

---

<div align="center">

**If this saved you time, a ⭐ goes a long way**

<br/>

*Built by Rubiyat Hasan Siddik(https://github.com/rubiyat) — because spreadsheets aren't a financial plan.*

</div>
