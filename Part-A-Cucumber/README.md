
# Shopping Cart - Cucumber BDD Testing

## Project Overview

This project demonstrates Behaviour Driven Development (BDD)
using Cucumber and Java. It tests the functionality of a
shopping cart system.

## Technologies Used

- Java 17
- Apache Maven
- Cucumber 7
- JUnit 5
- PicoContainer
- Visual Studio Code

## Product Catalogue

| Product | Price |
|---------|-------|
| Pen | $2 |
| Notebook | $5 |
| Backpack | $40 |
| Headphones | $60 |

## Features Tested

- Adding items to the cart
- Adding the same item multiple times
- Removing items
- Subtotal and total calculation
- Shipping charges
- Discount codes
- Invalid quantity validation
- Maximum quantity validation
- Invalid discount code validation

## Cucumber Concepts Used

- Gherkin Feature and Scenarios
- Given, When, Then, And and But
- Background
- Scenario Outline
- Examples Table
- Data Table
- Custom Parameter Type
- Before, After and AfterStep Hooks
- Smoke, Regression and Negative Tags
- Shared World State using PicoContainer
- HTML and JSON Reporting

## Setup

1. Install Java JDK 17 or higher.
2. Install Apache Maven.
3. Clone the repository.
4. Open the Part-A-Cucumber folder in VS Code.

## Run All Tests

    mvn clean test

## Run Smoke Tests

    mvn test "-Dcucumber.filter.tags=@smoke"

## Run Regression Tests

    mvn test "-Dcucumber.filter.tags=@regression"

## Run Negative Tests

    mvn test "-Dcucumber.filter.tags=@negative"

## Exclude Negative Tests

    mvn test "-Dcucumber.filter.tags=not @negative"

## Test Reports

HTML and JSON reports are generated in the target folder.

- target/cucumber-report.html
- target/cucumber-report.json

Copies of the final reports are stored in the reports folder.

## Expected Test Count

| Test Group | Tests |
|------------|-------|
| Basic Scenarios | 7 |
| Negative Scenarios | 3 |
| Scenario Outline Examples | 7 |
| Data Table Scenario | 1 |
| Total | 18 |

## Conclusion

This project demonstrates automated testing of a shopping
cart using Cucumber BDD, reusable step definitions,
data-driven testing and dependency injection.
