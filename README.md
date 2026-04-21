# RESTAPIAutomation
A comprehensive REST API automation  built with Rest Assured, covering POJO-based serialization/deserialization, data-driven &amp; Excel-driven testing, OAuth 2.0, end-to-end e-commerce API flows, Cucumber BDD, and CI/CD with Jenkins.


## RESTAPIAutomation

A robust and scalable REST API test automation framework built using **Rest Assured** and **Java**,
designed to demonstrate industry-standard practices in API testing and automation.

### 🔧 Tech Stack
- **Language:** Java
- **Framework:** Rest Assured, TestNG, Cucumber (BDD)
- **Build Tool:** Maven
- **CI/CD:** Jenkins (Local)
- **Excel Parsing:** Apache POI

### 📦 Key Features

- **POJO-based Serialization & Deserialization** — Map JSON request/response to Java objects using Jackson
- **Data-Driven Testing** — Parameterized tests using TestNG `@DataProvider`
- **Excel-Driven Testing** — Read test data dynamically from `.xlsx` files using Apache POI
- **OAuth 2.0 Authentication** — Handle grant-type flows (Client Credentials / Password) with Rest Assured
- **End-to-End E-Commerce API Flow** — Complete test coverage of a commerce API (add product → order → verify)
- **Cucumber BDD Framework** — Feature files with Gherkin syntax for human-readable test scenarios
- **CI/CD Pipeline** — Automated test execution via Jenkins running locally

### 📁 Project Structure
src/
├── main/java/          # POJOs, utilities, payload builders
└── test/java/
    ├── datadriven/     # Excel + DataProvider driven tests
    ├── oauth/          # OAuth 2.0 token handling
    ├── ecommerce/      # End-to-end API test flows
    └── cucumber/       # BDD step definitions & feature files
