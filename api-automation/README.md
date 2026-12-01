# API Test Automation – FakeRESTApi Books

## Overview
API automation for the Books endpoints of the FakeRESTApi (`https://fakerestapi.azurewebsites.net`).
All 5 endpoints are covered.

| # | Endpoint | Service method | Test | Type |
|---|---|---|---|---|
| 1 | GET `/api/v1/Books` | `getAllBooks()` | `shouldReturnAllBooks` | Required – happy path |
| 2 | POST `/api/v1/Books` | `createBook()` | `shouldCreateBook` | Required – happy path |
| 3 | GET `/api/v1/Books/{id}` | `getBookById()` | `shouldReturnNotFoundForNonExistingBook` | Required – negative |
| 4 | PUT `/api/v1/Books/{id}` | `updateBook()` | `shouldUpdateBook` | Additional coverage |
| 5 | DELETE `/api/v1/Books/{id}` | `deleteBook()` | `shouldDeleteBook` | Additional coverage |

### What each test checks
1. **shouldReturnAllBooks**: status 200, response time under the limit, the list matches the JSON schema, and the list is not empty.
2. **shouldCreateBook**: status 200, the response matches the JSON schema, and every field equals the data that was sent.
3. **shouldReturnNotFoundForNonExistingBook**: status 404 with an RFC 7807 error body where `status` = 404 and `title` = "Not Found".
4. **shouldUpdateBook**: status 200, the response matches the JSON schema, and every field equals the update that was sent.
5. **shouldDeleteBook**: status 200 and response time under the limit.

## Tech stack
Java 17 · REST Assured 5.5 · TestNG 7.10 · Maven · Jackson · REST Assured JSON Schema Validator

## Project structure
```
api-automation
├── pom.xml
├── testng.xml
└── src
    ├── main/java/com/assessment/api
    │   ├── config/ConfigReader.java     # Reads config.properties (overridable with -D)
    │   ├── models/Book.java             # POJO + fluent Builder (Jackson)
    │   └── services/                    # Service Object Model
    │       ├── BaseService.java         # Shared RequestSpecification
    │       └── BooksService.java        # One method per Books endpoint
    └── test
        ├── java/com/assessment/api
        │   ├── base/BaseApiTest.java
        │   ├── data/                    # BookDataFactory (JSON) + BooksDataProvider
        │   └── tests/BooksTest.java
        └── resources
            ├── config.properties
            ├── testdata/books-test-data.json
            └── schemas/                 # book-schema.json, books-list-schema.json
```

## Design decisions
- **Service Object Model**: `BooksService` hides the HTTP details, so tests read as business actions (`createBook(book)`).
- **BaseService**: the base URI, content type, and logging are defined once in a shared `RequestSpecification`. Full request and response logs print only when an assertion fails.
- **POJO + Builder**: `Book` is serialized and deserialized by Jackson. The builder keeps request-body creation readable.
- **Data-driven**: request bodies and ids live in JSON and are injected through TestNG `@DataProvider`.
- **Meaningful assertions**: status code, response time, JSON schema (contract), and field-by-field values. POST and PUT share one assertion helper, so the checks are not duplicated.

## How to run
```bash
# Full suite
mvn clean test

# One test class
mvn clean test -Dtest=BooksTest

# One test method
mvn clean test -Dtest=BooksTest#shouldCreateBook

# Point to another environment / change the threshold
mvn clean test -Dbase.uri=https://other-host -Dmax.response.time.ms=5000
```
From IntelliJ: right-click `testng.xml` and choose **Run**.

## Reports
TestNG HTML report: `target/surefire-reports/index.html` (or `emailable-report.html`).
If a test fails, the full request and response are printed in the console.

## Known API behaviour / observations
FakeRESTApi is a demo API that **simulates** write operations:

1. **POST does not persist data.** POST returns `200 OK` and echoes the sent book, but a later `GET /api/v1/Books/{id}` for that id does not return the created book.
2. **POST returns `200 OK`, not `201 Created`.** REST conventions expect 201 plus a `Location` header for resource creation. The test asserts the actual contract (200) and this difference is noted here.
3. **The client chooses the `id`.** The server accepts the `id` from the request body instead of generating it.
4. **PUT and DELETE are simulated.** PUT echoes the sent body and DELETE returns 200, but the stored data does not change (a GET after PUT/DELETE still returns the original book).
5. **The not-found error body** follows the RFC 7807 Problem Details format (`type`, `title`, `status`, `traceId`).
6. **Performance / stability.** The public server can be slow (over 10 s on the first call) and occasionally drops TLS connections. For this reason the response-time limit is configurable (`max.response.time.ms`).

> Because of points 1 and 4, end-to-end chains such as create → get → delete → get cannot be verified against this API. The tests validate the returned response, as the assessment requires.
