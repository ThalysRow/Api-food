<div align="center">

![API Food Banner](.github/assets/banner.jpg)

# 🍽️ API Food

**A production-inspired REST API for restaurant management, food delivery, order workflows, cloud media storage, and sales analytics — built with Java 24 & Spring Boot 3.4.**

[![Java](https://img.shields.io/badge/Java-24-ED8B00?style=flat&logo=openjdk&logoColor=white)](https://openjdk.org/)
[![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.4.5-6DB33F?style=flat&logo=springboot&logoColor=white)](https://spring.io/projects/spring-boot)
[![PostgreSQL](https://img.shields.io/badge/PostgreSQL-17.5-4169E1?style=flat&logo=postgresql&logoColor=white)](https://www.postgresql.org/)
[![Flyway](https://img.shields.io/badge/Flyway-Migrations-CC0200?style=flat&logo=flyway&logoColor=white)](https://flywaydb.org/)
[![Docker](https://img.shields.io/badge/Docker-Compose-2496ED?style=flat&logo=docker&logoColor=white)](https://www.docker.com/)
[![Backblaze B2](https://img.shields.io/badge/Backblaze_B2-AWS_S3_SDK-E21E29?style=flat&logo=backblaze&logoColor=white)](https://www.backblaze.com/cloud-storage)
[![MapStruct](https://img.shields.io/badge/MapStruct-1.5.5-FF6F00?style=flat)](https://mapstruct.org/)
[![PDFBox](https://img.shields.io/badge/Apache_PDFBox-3.0.4-D22128?style=flat&logo=apache&logoColor=white)](https://pdfbox.apache.org/)
[![FreeMarker](https://img.shields.io/badge/FreeMarker-HTML_Emails-007ACC?style=flat)](https://freemarker.apache.org/)

[✨ Features](#-features) •
[🏗️ Architecture](#️-architecture) •
[🔄 Order Flow & Events](#-order-lifecycle--domain-events) •
[🗄️ Database Schema](#️-database-schema) •
[🔌 API Reference](#-api-reference) •
[⚙️ Environment & Email](#️-environment--email-modes) •
[🚀 Getting Started](#-getting-started)

</div>

---

## ✨ Features

| Category | Capabilities |
| :--- | :--- |
| 🏪 **Restaurant & Catalog Management** | Full CRUD for **Kitchens**, **Restaurants**, **Products**, **Payment Methods**, **Cities**, and **States**. Supports opening/closing, single & batch activation/deactivation, and responsible user assignments. |
| 🛒 **Order Engine & Validations** | End-to-end order creation with strict domain checks: verifies restaurant open/active status (`RestaurantClosedException`), accepted payment methods, and active products before persisting. |
| ⚡ **Event-Driven Notifications** | Aggregate root (`OrderModel`) publishes `OrderConfirmedEvent` and `OrderCanceledEvent`. Listeners automatically render **FreeMarker HTML templates** and dispatch emails. |
| 📧 **Pluggable Email Providers** | Switch seamlessly via `algafood.mail.impl` between **`fake`** (console log), **`sandbox`** (redirects all emails to a dev inbox), and **`smtp`** (production SMTP with STARTTLS). |
| ☁️ **Cloud Photo Storage (S3)** | Upload, serve, and remove product photos with custom Bean Validation (`@FileSize`, `@FileContentType`) stored in **Backblaze B2** via the **AWS SDK S3**. |
| 📊 **Daily Sales & PDF Reports** | Dynamic sales aggregation by restaurant and date range served as **JSON** (`application/json`) or generated on-the-fly as **PDF reports** (`application/pdf`) using **Apache PDFBox 3**. |
| 🚀 **Caching & HTTP ETag** | Application-level caching (`@EnableCaching`) for kitchen listings combined with `ShallowEtagHeaderFilter` and HTTP cache headers for fast conditional requests. |
| 🔍 **Dynamic Search & Pagination** | Flexible order filtering via **JPA Specifications** (`OrderSpecs`), custom sort field translation (`PageableTranslator`), and standardized paginated responses (`PageResponseOutput`). |
| 🔐 **Users, Groups & Permissions** | Role-based domain modeling with **Users**, **Groups**, and **Permissions**, plus password updates and duplicate-name/email validation. |
| 🧱 **Clean Error Handling & Migrations** | Centralized `GlobalExceptionHandler` with custom domain exceptions, strict Jackson deserialization, and versioned **Flyway** SQL migrations (`V001`–`V011`) + seed data (`afterMigrate.sql`). |

---

## 🏗️ Architecture

<div align="center">

![API Food Architecture](.github/assets/architecture.jpg)

</div>

### Layered Package Flow

```mermaid
flowchart LR
    Client["REST Clients / Frontends"] -->|"HTTP / JSON / Multipart / ETag"| Sec["WebSecurityConfig (CORS & ShallowEtag)"]
    Sec --> Api["API Layer (Controllers & DTOs)"]
    Api -->|"MapStruct"| Domain["Domain Layer (Services, Models, Specs, Events)"]
    Domain --> Repo["JPA Repositories"]
    Repo --> DB[("PostgreSQL 17.5 + Flyway")]
    Domain --> Storage["BackblazePhotoStorage (AWS S3 SDK)"]
    Domain -->|"Spring Events"| Mail["EmailSendService (SMTP / Sandbox / Fake + FreeMarker)"]
    Domain --> Report["PdfSalesReportService (Apache PDFBox)"]
```

### Project Structure

```text
src/main/
├── java/com/api_food/Algaworks_Food/
│   ├── api/
│   │   ├── controller/          # 12 REST Controllers (Orders, Restaurants, Products, Photos, Statistics...)
│   │   └── dto/                 # Request Input & Response Output DTOs
│   ├── config/                  # EmailConfig, JacksonConfig, WebSecurityConfig (CORS + ETag)
│   ├── core/validation/         # Custom Bean Validation (@FileSize, @FileContentType)
│   ├── domain/
│   │   ├── enums/               # OrderStatus (CREATED, CONFIRMED, CANCELED, DELIVERED)
│   │   ├── event/               # OrderConfirmedEvent, OrderCanceledEvent
│   │   ├── exception/           # GlobalExceptionHandler & custom domain exceptions
│   │   ├── listener/            # Order notification event listeners
│   │   ├── mapper/              # MapStruct mappers
│   │   ├── model/               # JPA Entities & Aggregate Roots
│   │   ├── repository/          # Spring Data JPA repositories
│   │   ├── service/             # Business rules & transactional services
│   │   └── specs/               # JPA Criteria Specifications (OrderSpecs)
│   ├── infra/
│   │   ├── repository/          # Custom repository implementations
│   │   ├── service/email/       # Smtp, Sandbox & Fake EmailSendService implementations
│   │   ├── service/query/       # Aggregated sales queries (SalesQueryImpl)
│   │   ├── service/report/      # PDF report generator (PdfSalesReportService)
│   │   └── storage/             # Backblaze B2 S3 photo storage
│   └── utils/                   # Formatter, PageableTranslator
└── resources/
    ├── db/migration/            # Flyway SQL migrations (V001 to V011)
    ├── db/testdata/             # afterMigrate.sql seed data
    └── templates/               # FreeMarker HTML templates (Order-confirmed.html, Order-canceled.html)
```

---

## 🔄 Order Lifecycle & Domain Events

<div align="center">

![Order Lifecycle and Domain Events](.github/assets/order-flow.jpg)

</div>

### Order State Machine

State transitions are strictly encapsulated inside `OrderModel`. Invalid transitions throw `BusinessException`.

```mermaid
stateDiagram-v2
    [*] --> CREATED : POST /orders/new
    CREATED --> CONFIRMED : PUT /orders/{id}/confirm
    CREATED --> CANCELED : PUT /orders/{id}/cancel
    CONFIRMED --> DELIVERED : PUT /orders/{id}/deliver
    CONFIRMED --> CANCELED : PUT /orders/{id}/cancel
    DELIVERED --> [*]
    CANCELED --> [*]
```

### Event-Driven Email Dispatch

```mermaid
sequenceDiagram
    actor Client
    participant Ctrl as OrderFlowController
    participant Svc as OrderFlowService
    participant Agg as OrderModel (Aggregate)
    participant Repo as OrderRepository
    participant Evt as NotificationListener
    participant Mail as EmailSendService (FreeMarker)

    Client->>Ctrl: PUT /orders/{id}/confirm
    Ctrl->>Svc: confirm(orderId)
    Svc->>Agg: order.confirm()
    Note right of Agg: Validates status == CREATED<br/>Sets status = CONFIRMED<br/>registerEvent(OrderConfirmedEvent)
    Svc->>Repo: save(order)
    Repo-->>Evt: Publishes OrderConfirmedEvent
    Evt->>Mail: send(Order-confirmed.html)
    Mail-->>Client: Email sent (SMTP / Sandbox / Fake)
```

---

## 🗄️ Database Schema

Managed automatically with **Flyway** (`V001`–`V011`) on **PostgreSQL 17.5**.

```mermaid
erDiagram
    STATES ||--o{ CITIES : contains
    KITCHENS ||--o{ RESTAURANTS : classifies
    CITIES ||--o{ RESTAURANTS : locates
    RESTAURANTS ||--o{ PRODUCTS : offers
    PRODUCTS ||--o| PHOTO_PRODUCT : has
    RESTAURANTS }o--o{ PAYMENT_METHODS : accepts
    RESTAURANTS }o--o{ USERS : managed_by
    USERS }o--o{ GROUPS : belongs_to
    GROUPS }o--o{ PERMISSIONS : grants
    USERS ||--o{ ORDERS : places
    RESTAURANTS ||--o{ ORDERS : receives
    PAYMENT_METHODS ||--o{ ORDERS : paid_with
    CITIES ||--o{ ORDERS : delivers_to
    ORDERS ||--|{ ORDER_ITEMS : contains
    PRODUCTS ||--o{ ORDER_ITEMS : referenced_in

    RESTAURANTS {
        uuid id PK
        string name
        decimal delivery_fee
        boolean active
        boolean open
        uuid kitchen_id FK
    }
    ORDERS {
        int id PK
        decimal subtotal
        decimal delivery_fee
        decimal total_price
        string status
        timestamp date_created
        uuid restaurant_id FK
        uuid user_id FK
        int payment_method_id FK
    }
    PRODUCTS {
        int id PK
        string name
        string description
        decimal price
        boolean active
        uuid restaurant_id FK
    }
```

---

## 🔌 API Reference

Base URL: `http://localhost:8080`

<details open>
<summary><b>🛒 Orders & Order Flow</b> — <code>/orders</code></summary>

| Method | Endpoint | Description |
| :---: | :--- | :--- |
| `POST` | `/orders/new` | Create a new order (validates open/active restaurant, payment method & active products) |
| `GET` | `/orders/all` | Search & paginate orders with dynamic filters (`OrderFilterInput`) |
| `GET` | `/orders/{id}` | Retrieve full order details |
| `PUT` | `/orders/{orderId}/confirm` | Confirm order (`CREATED` → `CONFIRMED`) and trigger confirmation email |
| `PUT` | `/orders/{orderId}/deliver` | Mark order as delivered (`CONFIRMED` → `DELIVERED`) |
| `PUT` | `/orders/{orderId}/cancel` | Cancel order (`CREATED`/`CONFIRMED` → `CANCELED`) and trigger cancellation email |

```json
// POST /orders/new
{
  "restaurant": { "id": "d41bbf05-b002-445c-a6a7-69c99ecdd056" },
  "user": { "id": "a12bbf05-b002-445c-a6a7-69c99ecdd111" },
  "paymentMethod": { "id": 1 },
  "deliveryAddress": {
    "zipcode": "01001-000",
    "street": "Av. Paulista",
    "number": "1000",
    "complement": "Apt 42",
    "neighborhood": "Bela Vista",
    "city": { "id": 1 }
  },
  "items": [
    {
      "productId": 1,
      "quantity": 2,
      "observations": "No onions"
    }
  ]
}
```

</details>

<details>
<summary><b>🏪 Restaurants</b> — <code>/restaurants</code></summary>

| Method | Endpoint | Description |
| :---: | :--- | :--- |
| `POST` | `/restaurants/add` | Register a new restaurant |
| `GET` | `/restaurants/all` | List all restaurants |
| `GET` | `/restaurants/{id}` | Get restaurant by UUID |
| `PUT` | `/restaurants/{id}` | Update restaurant details |
| `DELETE` | `/restaurants/{id}` | Delete a restaurant |
| `PUT` | `/restaurants/{id}/activate` | Activate a restaurant |
| `DELETE` | `/restaurants/{id}/deactivate` | Deactivate a restaurant |
| `PUT` | `/restaurants/activates` | Batch activate restaurants (`List<UUID>`) |
| `DELETE` | `/restaurants/activates` | Batch deactivate restaurants (`List<UUID>`) |
| `PUT` | `/restaurants/{id}/open` | Open restaurant for orders |
| `PUT` | `/restaurants/{id}/close` | Close restaurant |
| `GET` | `/restaurants/{id}/payment-method/all` | List accepted payment methods |
| `PUT` | `/restaurants/{restaurantId}/payment-method/{paymentMethodId}` | Associate payment method |
| `DELETE` | `/restaurants/{restaurantId}/payment-method/{paymentMethodId}` | Disassociate payment method |
| `GET` | `/restaurants/{id}/responsibles` | List responsible users |
| `PUT` | `/restaurants/{restaurantId}/responsibles/{userId}` | Add responsible user |
| `DELETE` | `/restaurants/{restaurantId}/responsibles/{userId}` | Remove responsible user |

```json
// POST /restaurants/add  &  PUT /restaurants/{id}
{
  "name": "Italian Bistro",
  "deliveryFee": 12.50,
  "kitchen": {
    "id": "d41bbf05-b002-445c-a6a7-69c99ecdd056"
  },
  "address": {
    "zipcode": "01001-000",
    "street": "Av. Paulista",
    "number": "1000",
    "complement": "Store 2",
    "neighborhood": "Bela Vista",
    "city": {
      "id": 1
    }
  }
}
```

```json
// PUT /restaurants/activates  &  DELETE /restaurants/activates
[
  "d41bbf05-b002-445c-a6a7-69c99ecdd056",
  "f82bbf05-b002-445c-a6a7-69c99ecdd999"
]
```

</details>

<details>
<summary><b>🍔 Products & Photos</b> — <code>/restaurants/{restaurantId}/products</code></summary>

| Method | Endpoint | Description |
| :---: | :--- | :--- |
| `POST` | `/restaurants/{restaurantId}/products/new` | Create product for a restaurant |
| `GET` | `/restaurants/{restaurantId}/products/all` | List restaurant products |
| `GET` | `/restaurants/{restaurantId}/products/{productId}` | Get product details |
| `PUT` | `/restaurants/{restaurantId}/products/{productId}` | Update product |
| `PUT` | `/restaurants/{restaurantId}/products/{productId}/photo` | Upload/replace product photo (`multipart/form-data`, stored on Backblaze B2) |
| `GET` | `/restaurants/{restaurantId}/products/{productId}/photo` | Get photo metadata (`application/json`) or image binary (`image/jpeg`, `image/png`) |
| `DELETE` | `/restaurants/{restaurantId}/products/{productId}/photo` | Delete product photo from DB & Backblaze B2 |

```json
// POST /restaurants/{restaurantId}/products/new  &  PUT /restaurants/{restaurantId}/products/{productId}
{
  "name": "Margherita Pizza",
  "description": "Artisanal pizza with fresh mozzarella, basil, and San Marzano tomato sauce",
  "price": 49.90,
  "active": true
}
```

```bash
# PUT /restaurants/{restaurantId}/products/{productId}/photo (multipart/form-data, JPG/PNG up to 20MB)
curl -X PUT http://localhost:8080/restaurants/{restaurantId}/products/{productId}/photo \
  -F "image=@pizza.jpg;type=image/jpeg" \
  -F "description=Margherita Pizza photo"
```

</details>

<details>
<summary><b>📊 Statistics & PDF Reports</b> — <code>/statistics</code></summary>

| Method | Endpoint | `Accept` Header | Description |
| :---: | :--- | :--- | :--- |
| `GET` | `/statistics/daily-sales` | `application/json` | Aggregated daily sales (count & total revenue) with optional restaurant/date filters |
| `GET` | `/statistics/daily-sales` | `application/pdf` | Downloads a formatted daily sales report generated with **Apache PDFBox** |

</details>

<details>
<summary><b>👨‍🍳 Kitchens</b> — <code>/kitchens</code> <i>(cached & paginated)</i></summary>

| Method | Endpoint | Description |
| :---: | :--- | :--- |
| `POST` | `/kitchens/create` | Create a new kitchen |
| `GET` | `/kitchens/all` | List all kitchens (paginated & cached) |
| `GET` | `/kitchens/{id}` | Get kitchen by UUID |
| `PUT` | `/kitchens/{id}` | Update kitchen |
| `DELETE` | `/kitchens/{id}` | Delete kitchen |

```json
// POST /kitchens/create  &  PUT /kitchens/{id}
{
  "name": "Italian"
}
```

</details>

<details>
<summary><b>💳 Payment Methods</b> — <code>/paymentMethod</code> <i>(HTTP cache)</i></summary>

| Method | Endpoint | Description |
| :---: | :--- | :--- |
| `POST` | `/paymentMethod/new` | Create a new payment method |
| `GET` | `/paymentMethod/all` | List all payment methods |
| `GET` | `/paymentMethod/{id}` | Get payment method by ID |
| `PUT` | `/paymentMethod/{id}` | Update payment method |
| `DELETE` | `/paymentMethod/{id}` | Delete payment method |

```json
// POST /paymentMethod/new  &  PUT /paymentMethod/{id}
{
  "name": "Credit Card"
}
```

</details>

<details>
<summary><b>📍 Cities & States</b> — <code>/cities</code> & <code>/states</code></summary>

| Resource | Endpoints |
| :--- | :--- |
| **Cities** | `POST /cities/new` • `GET /cities/all` • `GET /cities/{id}` • `PUT /cities/{id}` • `DELETE /cities/{id}` |
| **States** | `POST /states/new` • `GET /states/all` • `GET /states/{id}` • `PUT /states/{id}` • `DELETE /states/{id}` |

```json
// POST /states/new  &  PUT /states/{id}
{
  "name": "São Paulo"
}
```

```json
// POST /cities/new  &  PUT /cities/{id}
{
  "name": "Campinas",
  "state": {
    "id": 1
  }
}
```

</details>

<details>
<summary><b>👥 Users, Groups & Permissions</b> — <code>/users</code> & <code>/groups</code></summary>

| Resource | Endpoints |
| :--- | :--- |
| **Users** | `POST /users/new` • `GET /users/all` • `GET /users/{id}` • `PUT /users/{id}` • `PUT /users/{id}/password` • `DELETE /users/{id}` |
| **User Groups** | `GET /users/{userId}/groups/list` • `PUT /users/{userId}/groups/{groupId}` • `DELETE /users/{userId}/groups/{groupId}` |
| **Groups** | `POST /groups/new` • `GET /groups/all` • `GET /groups/{id}` • `PUT /groups/{id}` • `DELETE /groups/{id}` |
| **Group Permissions** | `GET /groups/{groupId}/permissions` • `PUT /groups/{groupId}/permissions/{permissionId}` • `DELETE /groups/{groupId}/permissions/{permissionId}` |

```json
// POST /users/new (password: 8–30 chars, no spaces)
{
  "name": "Jane Doe",
  "email": "jane.doe@example.com",
  "password": "StrongPassword123"
}
```

```json
// PUT /users/{id}
{
  "name": "Jane Doe Updated",
  "email": "jane.updated@example.com"
}
```

```json
// PUT /users/{id}/password
{
  "currentPassword": "StrongPassword123",
  "newPassword": "NewStrongPassword456"
}
```

```json
// POST /groups/new  &  PUT /groups/{id}
{
  "name": "Manager"
}
```

</details>

---

## ⚙️ Environment & Email Modes

Copy `.env.example` to `.env` in the project root and fill in the variables:

| Variable | Category | Description |
| :--- | :---: | :--- |
| `NAME_DB`, `USER_DB`, `PASSWORD_DB`, `PORT_DB` | 🗄️ Database | PostgreSQL credentials & exposed port (`compose.yaml` & Spring datasource) |
| `BACKBLAZE_KEY_ID`, `BACKBLAZE_APP_KEY` | ☁️ Storage | Backblaze B2 S3-compatible credentials |
| `BACKBLAZE_BUCKET_NAME`, `BACKBLAZE_ENDPOINT` | ☁️ Storage | Target bucket name and S3 endpoint URL |
| `MAIL_HOST`, `MAIL_PORT`, `MAIL_USERNAME`, `MAIL_PASSWORD` | 📧 Email | SMTP server settings (STARTTLS enabled) |
| `MAIL_SENDER`, `EMAIL_DEV_TEST` | 📧 Email | Default sender address and sandbox override recipient |

### Email Implementation Modes (`algafood.mail.impl`)

| Mode | Implementation | Behavior |
| :---: | :--- | :--- |
| `fake` *(default)* | `FakeEmailSendService` | Renders FreeMarker HTML template and logs it to the console without sending real emails |
| `sandbox` | `SandboxEmailSendService` | Sends real SMTP emails, redirecting **all** recipients to `EMAIL_DEV_TEST` |
| `smtp` | `SmtpEmailSendService` | Production mode — sends HTML emails directly to the order's customer |

---

## 🚀 Getting Started

### Prerequisites

- ☕ **Java 24** (JDK 24)
- 🐳 **Docker & Docker Compose**
- 📦 **Maven** (or use the included `./mvnw` wrapper)

### Run Locally

```bash
# 1. Clone the repository
git clone https://github.com/ThalysRow/Api-food.git
cd Api-food

# 2. Configure environment variables
cp .env.example .env
# Edit .env with your database, Backblaze B2, and email settings

# 3. Start PostgreSQL 17.5 via Docker Compose
docker compose up -d

# 4. Run the Spring Boot application (Flyway migrations run automatically)
./mvnw spring-boot:run
```

The API will be available at **`http://localhost:8080`**.

### Running Tests

```bash
./mvnw test
```

---

## 🤝 Contributing

1. Fork the repository
2. Create your feature branch: `git checkout -b feat/your-feature`
3. Commit your changes using Conventional Commits: `git commit -m 'feat(scope): add amazing feature'`
4. Push to the branch: `git push origin feat/your-feature`
5. Open a Pull Request

---

<div align="center">

Developed with ❤️ by **[Thalys Row](https://github.com/ThalysRow)**

</div>
