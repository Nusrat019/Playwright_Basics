# Playwright Basics (Java)

Hands-on web UI test automation practice project built with **Java**, **Playwright**, **TestNG**, and **Maven**. This repository 
covers foundational browser automation patterns, element locators, user interactions, assertions, and structured test execution.

## Tech Stack & Tools
- **Language:** Java
- **Test Automation:** Playwright for Java
- **Test Runner:** TestNG
- **Build & Dependency Management:** Maven
- **IDE / Environment:** IntelliJ IDEA / VS Code, Git

## What This Project Covers
- Browser and page lifecycle management (`BrowserType`, `BrowserContext`, `Page`)
- Element selection and resilient locator strategies
- Form inputs, button clicks, dropdowns, navigation, and wait/assertion patterns
- Organized TestNG test classes for repeatable UI verification

## Project Structure
```text
Playwright_Basics/
├── src/
│   ├── main/java/        # Helpers, page/action utilities (if applicable)
│   └── test/java/        # TestNG test classes
├── pom.xml               # Maven dependencies and build configuration
└── README.md
