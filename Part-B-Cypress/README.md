
# Cypress End-to-End Testing - SauceDemo

## Project Overview

This project demonstrates automated End-to-End testing
using Cypress on the SauceDemo website.

Website: https://www.saucedemo.com/

## Technologies Used

- Node.js
- NPM
- Cypress
- JavaScript
- Visual Studio Code

## Task 1 - Functional Testing

### Login Testing
- Login with valid credentials
- Login with incorrect password
- Login with empty credentials

### Navigation Testing
- Navigate to the shopping cart
- Navigate from products to product details

### Form Testing
- Complete and submit the checkout form
- Verify order confirmation

## Task 2 - Intermediate Cypress

### Assertions
- Visibility assertion
- Text assertion
- Attribute assertion
- Negative assertion

### Aliases
- Store an element using as()
- Reuse the element using its alias

### Custom Commands
- Create a reusable login command

### Hooks
- Use beforeEach() to open the website
  before every test

## Installation

Install Node.js and NPM.

Install project dependencies:

    npm ci

## Run Tests in Browser

    npx cypress open

## Run All Tests

    npx cypress run

## Run Login Tests

    npx cypress run --spec "cypress/e2e/login.cy.js"

## Run Navigation Tests

    npx cypress run --spec "cypress/e2e/navigation.cy.js"

## Run Form Tests

    npx cypress run --spec "cypress/e2e/form.cy.js"

## Run Task 2 Tests

    npx cypress run --spec "cypress/e2e/task2/*.cy.js"

## Test Case Count

| Test Category | Tests |
|---------------|-------|
| Login | 3 |
| Navigation | 2 |
| Form | 1 |
| Assertions | 4 |
| Aliases | 1 |
| Custom Commands | 1 |
| Total | 12 |

## Conclusion

This project demonstrates functional testing,
assertions, aliases, custom commands and hooks
using the Cypress testing framework.
