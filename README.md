# Independent Makers Marketplace

A Spring Boot REST API for **Lab 02 — Independent Makers Marketplace**. The domain is a directory of makers' shop profiles and the product listings they own.

> **Current status:** this repository currently contains the project foundation and both REST controllers. All required routes, HTTP verbs, and Java method names are in place. The DTO, service, and persistence layers are intentionally not built yet, so every endpoint currently returns `501 Not Implemented`.

## Domain

| Entity | Purpose | Key fields |
| --- | --- | --- |
| `SellerProfile` | A maker's shop profile; a profile can own many product listings. | Shop name, contact email (unique), shop description, maker category tags, generated ID |
| `Product` | A catalog listing owned by exactly one existing seller. | Product name, description, category tags, seller ID, generated ID |

Planned sample walkthrough:

1. Create **Clay Studio** (`clay@example.test`) with description `Makes ceramic kitchenware` and tag `ceramics`.
2. Create **Glazed tea mug** with description `Handmade blue stoneware mug` and tag `drinkware` under that profile.
3. Find each record by tag, then retrieve the listing through its owner.

## Tech Stack

- **Java 17** (source/target; built and run locally on JDK 25)
- **Spring Boot 4.1.2** — Spring MVC, Spring Data JPA, Bean Validation
- **H2** embedded relational database, stored on disk
- **Maven** via the included Maven Wrapper (`mvnw` / `mvnw.cmd`)

## Project Structure

```text
Spring_Boot_EndTerm_Project/
├── .gitignore
├── .mvn/wrapper/maven-wrapper.properties
├── mvnw
├── mvnw.cmd
├── pom.xml
├── README.md
└── src/main
    ├── java/edu/sst/independentmakersmarketplace
    │   ├── IndependentMakersMarketplaceApplication.java
    │   └── controller
    │       ├── ProductController.java
    │       └── SellerProfileController.java
    └── resources
        └── application.properties
```

Base package: `edu.sst.independentmakersmarketplace`

## Getting Started

Prerequisites: **JDK 17 or newer**. Maven does not need to be installed separately because the Maven Wrapper is included.

Run the application (Windows):

```powershell
.\mvnw.cmd spring-boot:run
```

Run the application (macOS/Linux):

```bash
./mvnw spring-boot:run
```

Build the executable jar:

```powershell
.\mvnw.cmd clean package
java -jar target\independent-makers-marketplace-0.0.1-SNAPSHOT.jar
```

Run the test phase:

```powershell
.\mvnw.cmd test
```

The application listens on `http://localhost:8080` by default.

## Database Configuration

The database settings live in `src/main/resources/application.properties`:

| Property | Value |
| --- | --- |
| `spring.datasource.url` | `jdbc:h2:file:./data/makers-marketplace` |
| `spring.datasource.driver-class-name` | `org.h2.Driver` |
| `spring.datasource.username` | `sa` |
| `spring.datasource.password` | *(empty)* |
| `spring.jpa.hibernate.ddl-auto` | `update` |
| `spring.jpa.open-in-view` | `false` |

- H2 runs in embedded **file mode**, so data persists across restarts in the `./data/` directory (ignored by Git).
- Delete the `data/` directory to start with a fresh database.
- To use a different relational database (for example PostgreSQL or MySQL), add its JDBC driver to `pom.xml` and update the datasource properties above.

## API Endpoints

All endpoints use JSON request and response bodies unless noted otherwise.

### Seller profiles — `/api/profiles`

| Method | Full path | Java method | Result |
| --- | --- | --- | --- |
| `POST` | `/api/profiles` | `create` | `201 Created` |
| `GET` | `/api/profiles` | `findAll` | `200 OK` |
| `GET` | `/api/profiles/{id}` | `findById` | `200 OK` |
| `PUT` | `/api/profiles/{id}` | `replace` | `200 OK` |
| `PATCH` | `/api/profiles/{id}` | `patch` | `200 OK` |
| `GET` | `/api/profiles/search?tag={tag}` | `searchByTag` | `200 OK` |

### Product listings — `/api/listings`

| Method | Full path | Java method | Result |
| --- | --- | --- | --- |
| `POST` | `/api/listings` | `create` | `201 Created` |
| `GET` | `/api/listings` | `findAll` | `200 OK` |
| `GET` | `/api/listings/{id}` | `findById` | `200 OK` |
| `PUT` | `/api/listings/{id}` | `replace` | `200 OK` |
| `PATCH` | `/api/listings/{id}` | `patch` | `200 OK` |
| `GET` | `/api/listings/search?tag={tag}` | `searchByTag` | `200 OK` |
| `GET` | `/api/listings/by-owner/{ownerId}` | `findByOwnerId` | `200 OK` |

Example request paths once the API is wired:

```text
GET http://localhost:8080/api/profiles
GET http://localhost:8080/api/profiles/1
GET http://localhost:8080/api/profiles/search?tag=ceramics
GET http://localhost:8080/api/listings
GET http://localhost:8080/api/listings/search?tag=drinkware
GET http://localhost:8080/api/listings/by-owner/1
```

### Planned API contract

These rules come from the Lab 02 specification and will be implemented with the DTO and service layers:

- Create returns `201`; reads and updates return `200`.
- A search or list with no matches returns an empty JSON array.
- `400` for invalid input.
- `404` for a missing record or owner.
- `409` for a conflicting contact email.
- Tag search matches a complete tag without regard to case and returns each matching record once.
- A product must refer to an existing seller profile.
- `PUT` replaces the full editable state; `PATCH` changes only supplied fields. Explicit `null` handling and request/response shapes will be documented with the DTO layer.

## Out of Scope

Authentication, pagination, and a global error handler are outside this submission. Prices, inventory, shopping carts, order fulfilment, and checkout belong to later labs.

## Verification

Verified on the committed tree:

- `.\mvnw.cmd -B clean package` → **BUILD SUCCESS** (no test sources yet).
- The packaged jar starts successfully on an alternate port and creates the file-based H2 database.
- All controller routes resolve; endpoints currently respond with `501` placeholders until the service and DTO layers are added.
