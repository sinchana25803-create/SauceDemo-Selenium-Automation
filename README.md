SauceDemo Selenium Automation Testing Project

Project Overview

This project automates the testing of the SauceDemo e-commerce website using Selenium WebDriver with Java.

The project follows the Page Object Model (POM) design pattern to maintain reusable and organized code.

Tools and Technologies

- Java
- Selenium WebDriver
- TestNG
- Maven
- Eclipse IDE
- Chrome Browser

Project Structure

- "pages" – Contains page classes and locators.
- "tests" – Contains TestNG test classes.
- "BaseTest.java" – Handles browser setup and teardown.
- "ScreenshotListener.java" – Captures screenshots when a test fails.
- "testng.xml" – Executes the complete test suite.
- "pom.xml" – Manages project dependencies.

Automated Test Scenarios

1. Login test
2. Home page test
3. Login functionality test
4. Invalid login test
5. Add product to cart
6. Verify cart
7. Remove product from cart
8. Logout test

Key Features

- Page Object Model (POM)
- Reusable page methods
- Explicit waits
- TestNG assertions
- TestNG XML suite execution
- Screenshot capture on test failure

Test Execution

Run the "testng.xml" file as a TestNG Suite in Eclipse.

Test Results

- Total test cases: 8
- Passed: 8
- Failed: 0
- Skipped: 0

Application Under Test

https://www.saucedemo.com/

Author

Sinchana N