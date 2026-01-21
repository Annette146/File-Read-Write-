# Personal Finance Tracker

A simple console-based personal finance tracker in Java using MongoDB.

## Features
- Add transactions (date, description, amount, type).
- View all transactions.
- Calculate and view current balance.

## Prerequisites
- Java 21 or higher.
- Maven.
- MongoDB running locally on `mongodb://localhost:27017` (or update `CONNECTION_STRING` in `PersonalFinanceTracker.java`).

## How to Build
To compile the project and run tests:
```bash
mvn clean test
```

To build the executable JAR:
```bash
mvn package
```

## How to Run
After building the JAR, you can run the application using:
```bash
java -jar target/finance-tracker-1.0-SNAPSHOT.jar
```
Note: Ensure MongoDB is running before starting the application.
