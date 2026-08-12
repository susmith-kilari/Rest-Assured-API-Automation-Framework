# Rest Assured API Automation Mini Project

## 📌 Project Overview

This project is a mini API automation framework developed using **Java, Rest Assured, Maven, and TestNG**.

The project demonstrates automated testing of REST APIs using the main HTTP methods:

- GET
- POST
- PUT
- PATCH
- DELETE

## 🛠️ Technologies Used

- Java
- Rest Assured
- TestNG
- Maven
- Git & GitHub
- IntelliJ IDEA

## 🔍 API Operations Tested

| HTTP Method | Test Scenario | Purpose |
|---|---|---|
| GET | Get User | Retrieve user details |
| POST | Create User | Create a new user |
| PUT | Update User | Perform a complete update |
| PATCH | Update User Partially | Update selected fields |
| DELETE | Delete User | Delete an existing user |

## 🧪 Test Validations

The tests validate:

- HTTP status codes
- Response body fields
- API responses
- Request payloads
- Successful CRUD operations

## 📂 Project Structure

```text
RestAssured-API-Automation-MiniProject
│
├── src
│   ├── main
│   │   └── java
│   │
│   └── test
│       └── java
│           └── tests
│               └── UserTest.java
│
├── pom.xml
└── .gitignore
