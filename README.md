# SauceDemo Automation Testing

This project automates the testing of the SauceDemo website using Java, Selenium WebDriver, TestNG, and Maven.

## Technologies Used
- Java
- Selenium WebDriver
- TestNG
- Maven
- Eclipse IDE
- Chrome Browser

## Project Structure

```text
SauceDemoAutomation
│
├── src/main/java
│   └── com.sauce.tests
│       ├── BaseTest.java
│       ├── LoginTest.java
│       ├── ProductTest.java
│       ├── CartTest.java
│       └── CheckoutTest.java
│
└── pom.xml
```

## Test Classes

### 1. BaseTest.java
- Initializes the Chrome browser.
- Maximizes the browser window.
- Opens the SauceDemo website.
- Closes the browser after test execution.

### 2. LoginTest.java
- Verifies the login page.
- Tests login functionality.
- Validates successful login.

### 3. ProductTest.java
- Verifies product information.
- Checks product visibility.
- Tests product-related functionality.

### 4. CartTest.java
- Verifies the shopping cart page.
- Checks whether the selected product is displayed.
- Tests product removal from the cart.

### 5. CheckoutTest.java
- Verifies the checkout page.
- Tests customer details submission.
- Verifies successful order completion.

## Execution

1. Import the Maven project into Eclipse.
2. Update Maven dependencies.
3. Run the required test class using TestNG.
4. Check the TestNG Results tab for execution results.

## Website

https://www.saucedemo.com/

## Project Objective

The objective of this project is to understand and implement automated functional testing using Selenium WebDriver and TestNG, covering login, product selection, shopping cart, and checkout functionalities.
