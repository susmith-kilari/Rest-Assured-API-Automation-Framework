# Rest Assured API Automation Framework

## 📌 Project Overview

This project is a mini REST API automation framework developed using **Java, Rest Assured, TestNG, and Maven**.

The framework demonstrates how REST APIs can be automated using reusable components, request specifications, POJO classes, data-driven testing, configuration files, and response validations.

The project automates the following HTTP methods:

- GET
- POST
- PUT
- DELETE

---

## 🛠️ Technologies Used

- Java
- Rest Assured
- TestNG
- Maven
- Hamcrest
- Git & GitHub

---

## 🏗️ Framework Structure

```text
Rest-Assured-API-Automation-Framework
│
├── src
│   │
│   ├── main
│   │   ├── java
│   │   │   │
│   │   │   ├── base
│   │   │   │   └── BaseTest.java
│   │   │   │
│   │   │   ├── POJO
│   │   │   │   └── Post.java
│   │   │   │
│   │   │   ├── specifications
│   │   │   │   └── RequestSpec.java
│   │   │   │
│   │   │   └── utils
│   │   │       └── ConfigReader.java
│   │   │
│   │   └── resources
│   │       └── config.properties
│   │
│   └── test
│       └── java
│           └── tests
│               ├── GetPostTest.java
│               └── UserApiTest.java
│
├── pom.xml
├── README.md
└── .gitignore
