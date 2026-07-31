# Smart Expense Tracker API

## Overview

A RESTful API built with Spring Boot for managing personal expenses.

## Features

- Add a new expense
- View all expenses
- Filter expenses by category
- Calculate total expenses
- Calculate total expenses by category
- Delete an expense

## Tech Stack

- Java 21
- Spring Boot 3
- Spring Data JPA
- H2 Database
- Maven

## Installation

Clone the repository:

```bash
git clone https://github.com/HarshAnand03/smart-expense-tracker-api.git
cd smart-expense-tracker-api
```

## Install Dependencies

```bash
mvn clean install
```

## Run the Application

```bash
mvn spring-boot:run
```

The application runs at:

```
http://localhost:8080
```

(or the port configured in `application.properties`).

## Run Tests

```bash
mvn test
```

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | /expenses | Add expense |
| GET | /expenses | Get all expenses |
| GET | /expenses/category/{category} | Filter by category |
| GET | /expenses/total | Total expenses |
| GET | /expenses/total/{category} | Total by category |
| DELETE | /expenses/{id} | Delete expense |

## Testing

The REST API was tested using:

- Postman (manual API testing)
- JUnit with MockMvc (`mvn test`)
## Sample Request

POST `/expenses`

```json
{
  "title": "Lunch",
  "amount": 250,
  "category": "Food",
  "date": "2026-07-31"
}
```