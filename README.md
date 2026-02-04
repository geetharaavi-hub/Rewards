# Retailer Rewards Application

## Overview
This is a Spring Boot application designed to calculate reward points for customers based on their purchase transactions. It provides a RESTful API to retrieve transaction history and calculated reward points for individual customers or all customers.

The application is built to demonstrate clean architecture, robust error handling, and automated testing, adhering to modern Java development practices while maintaining compatibility with Java 8.

## Features
- **Reward Calculation Engine**: Automatically calculates points based on transaction amounts.
- **RESTful API**: Exposes endpoints for transactions and rewards.
- **In-Memory Database**: Uses H2 database for easy setup and testing, preloaded with mock data.
- **API Documentation**: Integrated Swagger UI for interactive API exploration.
- **Global Error Handling**: Centralized exception handling for consistent API error responses.
- **Logging**: Comprehensive logging using SLF4J.

## Reward Calculation Logic
The reward points are calculated based on the transaction amount for every transaction recorded in the last 3 months:
- **Over $100**: A customer receives **2 points** for every dollar spent over $100.
- **$50 - $100**: A customer receives **1 point** for every dollar spent between $50 and $100.
- **Under $50**: No points are awarded.

**Example:**
A transaction of **$120** results in **90 points**:
- $120 - $100 = $20 * 2 points = 40 points
- $100 - $50 = $50 * 1 point = 50 points
- Total: 40 + 50 = **90 points**

## Technology Stack
- **Language**: Java 8
- **Framework**: Spring Boot 2.7.18
- **Database**: H2 In-Memory Database
- **Persistence**: Spring Data JPA
- **Documentation**: SpringDoc OpenAPI (Swagger UI)
- **Tooling**: Lombok (for boilerplate code reduction)
- **Build Tool**: Maven

## Prerequisites
- Java Development Kit (JDK) 8 installed.
- Maven installed (or use the provided Maven Wrapper if available).

## Getting Started

### 1. Clone the Repository
```bash
git clone <repository-url>
cd Rewards
```

### 2. Build the Application
```bash
mvn clean install
```

### 3. Run the Application
```bash
mvn spring-boot:run
```
The application will start on port `8080`.

## API Documentation
Once the application is running, you can access the interactive Swagger UI documentation to test endpoints directly from your browser:

👉 **[http://localhost:8080/swagger-ui/index.html](http://localhost:8080/swagger-ui/index.html)**

## API Endpoints

### Rewards
- **Get All Rewards**: `GET /rewards`
  - Returns a list of reward reports for all customers.
- **Get Customer Rewards**: `GET /rewards/{customerId}`
  - Returns the reward report (monthly breakdown and total) for a specific customer.

### Transactions
- **Get All Transactions**: `GET /transactions`
  - Returns a list of all raw transactions in the system.
- **Get Transaction by ID**: `GET /transactions/{id}`
  - Returns details of a specific transaction.

## Database & Mock Data
The application uses an in-memory H2 database. When the application starts, the `DataLoader` class automatically seeds the database with sample transactions for testing purposes.

You can access the H2 Console at:
- **URL**: `http://localhost:8080/h2-console`
- **JDBC URL**: `jdbc:h2:mem:rewardsdb`
- **Username**: `rewardsdb`
- **Password**: `rewards`

After logging in, select the `TRANSACTION` table and run the query to view the mock data:
```sql
SELECT * FROM TRANSACTION;
```

## Running Tests
The project includes unit and integration tests using JUnit 5 and Mockito. To run the tests:

```bash
mvn test
```

## Project Structure
```
src/main/java/com/retailer/rewards
├── config/          # Configuration classes (DataLoader, etc.)
├── controller/      # REST Controllers (API Endpoints)
├── exception/       # Global Exception Handling
├── model/           # JPA Entities and POJOs
├── repository/      # Data Access Layer (Spring Data JPA)
└── service/         # Business Logic (Reward Calculation)
```
