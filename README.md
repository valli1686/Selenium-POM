# Selenium POM Automation Framework

## Project Overview

An end-to-end automation testing framework developed using Selenium WebDriver, Java, Maven and the Page Object Model (POM) design pattern.

## Technologies Used

- Java
- Selenium WebDriver
- Maven
- Eclipse IDE
- Git and GitHub

## Application Under Test

[SauceDemo](https://www.saucedemo.com/)

## Automated Test Scenarios

- User login verification
- Adding products to the cart
- Removing products from the cart
- Shopping cart verification
- Customer information entry
- Checkout and order placement
- Order confirmation verification

## Framework Features

- Page Object Model (POM)
- PageFactory and @FindBy annotations
- Reusable browser initialization and cleanup
- Explicit waits
- Screenshot capture
- Exception handling
- Sequential test execution
- Console-based test summary

## Project Structure

| Package | Responsibility |
|---|---|
| base | Browser setup and cleanup |
| pages | Page locators and interactions |
| utils | Screenshot and wait utilities |
| tests | Test execution and verification |

## How to Run

1. Clone the repository.
2. Import the Maven project into Eclipse or IntelliJ IDEA.
3. Update Maven dependencies.
4. Run TestRunner.java as a Java application.
5. Review the console output and generated screenshots.

## Learning Outcomes

- Selenium automation testing
- Java OOP concepts
- Automation framework development
- End-to-end functional testing
- Synchronization and debugging
- Reusable and maintainable test scripts