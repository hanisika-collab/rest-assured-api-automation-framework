# REST Assured API Automation Framework

A Java-based API automation framework built using **REST Assured, TestNG and Maven** to automate REST API testing, validate HTTP responses and perform data-driven testing.

## 1. Project Overview

This project demonstrates API automation using JSONPlaceholder, a public fake REST API.

The framework covers CRUD operations, positive and negative scenarios, reusable request specifications, reusable payloads and response validation.

## 2. Tech Stack

| Technology | Purpose |
|---|---|
| Java 21 | Programming language |
| REST Assured 7.0.0 | API automation |
| TestNG 7.10.2 | Test execution and assertions |
| Maven | Dependency and build management |
| Eclipse IDE | Development environment |
| Git & GitHub | Version control |

## 3. Features

- Automated GET, POST, PUT, PATCH and DELETE requests.
- Reusable request specification.
- Centralized test setup using BaseTest.
- Reusable JSON request payloads.
- TestNG DataProvider for data-driven testing.
- Positive and negative API testing.
- HTTP status code validation.
- JSON response body validation.
- Response header and Content-Type validation.
- Response-time validation.
- Reusable response validation utilities.
- Maven Surefire test execution reports.
- TestNG XML suite configuration.

## 4. Project Structure

```text
api-automation-framework
│
├── src/test/java
│   └── com.api.testing.api_automation_framework
│       │
│       ├── base
│       │   └── BaseTest.java
│       │
│       ├── utils
│       │   ├── RequestSpec.java
│       │   └── ResponseValidator.java
│       │
│       ├── payloads
│       │   └── UserPayload.java
│       │
│       ├── dataproviders
│       │   └── UserDataProvider.java
│       │
│       ├── GetTest.java
│       ├── PostTest.java
│       ├── PutTest.java
│       ├── PatchTest.java
│       └── DeleteTest.java
│
├── target
│   └── surefire-reports
│
├── testng.xml
├── pom.xml
├── .gitignore
└── README.md
```

## 5. API Test Coverage

| HTTP Method | Endpoint | Expected Status |
|---|---|---|
| GET | `/users/1` | 200 |
| GET | `/users/2` | 200 |
| GET | `/users/3` | 200 |
| GET | `/users/9999` | 404 |
| POST | `/users` | 201 |
| PUT | `/users/1` | 200 |
| PATCH | `/users/1` | 200 |
| DELETE | `/users/1` | 200 |

## 6. Data-Driven Testing

TestNG DataProvider is used to execute multiple test scenarios with different user IDs and expected HTTP status codes.

Example test data:

```java
{1, 200},
{2, 200},
{3, 200},
{9999, 404}
```

This allows one test method to validate multiple positive and negative scenarios.

## 7. Response Validation

The reusable `ResponseValidator` utility handles:

- Status code validation.
- Content-Type validation.
- Response-time validation.

Additional JSON body assertions verify expected response fields such as user ID, name, username and email.

## 8. How to Run the Project

### Prerequisites

- Java JDK 21
- Maven
- Git

### Clone the repository

```bash
git clone https://github.com/hanisika-collab/rest-assured-api-automation-framework.git
```

### Navigate to the project

```bash
cd rest-assured-api-automation-framework
```

### Execute the test suite

```bash
mvn clean test
```

The Maven Surefire Plugin executes the TestNG suite configured in `testng.xml`.

## 9. Test Execution Reports

After execution, Maven generates test reports in:

```text
target/surefire-reports/
```

The reports include TestNG execution results and test summaries.

## 10. Test Execution Summary

**Verified execution:**

| Metric | Result |
|---|---:|
| Total test executions | 9 |
| Passed | 9 |
| Failed | 0 |
| Skipped | 0 |
| Build status | SUCCESS |

## 11. API Environment

This project uses [JSONPlaceholder](https://jsonplaceholder.typicode.com/) as its public test API.

**Note:** JSONPlaceholder simulates write operations. POST, PUT, PATCH and DELETE responses do not represent persistent database changes.

## 12. Future Enhancements

- Authentication testing.
- Additional negative API scenarios.
- Advanced data-driven testing.
- Enhanced HTML reporting.
- CI/CD integration using GitHub Actions.
- Integration with a realistic booking API.

---

**Author:** Hanisika

**Repository:** https://github.com/hanisika-collab/rest-assured-api-automation-framework