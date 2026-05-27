# Automation Framework - RPA & AI Automation Engineer Challenge

## Overview

This project is an end-to-end automation framework developed using:

- Java
- Maven
- Playwright
- REST Assured
- TestNG

The framework covers:

- UI automation
- API automation
- Data-driven testing
- Retry mechanism
- Screenshot capture on failure
- Parallel execution
- Page Object Model (POM)

---

# Tech Stack

- Java 17
- Maven
- Playwright Java
- REST Assured
- TestNG

---

# Project Structure

src/main/java/com/automation
- base
- listeners
- models
- pages
- retry
- utils

src/test/java/com/automation/tests
- api
- ui

src/test/resources
- config.properties

---

# Features Implemented

## UI Automation
- Login functionality
- Product sorting validation
- Cart validation
- Checkout flow
- Order completion validation
- Logout functionality

## API Automation
- Create user
- Get user
- Update user
- Negative API testing

## Framework Features
- Retry Analyzer
- Screenshot capture on failure
- DataProvider support
- Config management
- Parallel execution
- POM architecture

---

# Setup Instructions

## Prerequisites

- Java 17 installed
- Maven installed
- IntelliJ IDEA recommended

---

# Install Dependencies

```bash
mvn clean install
```

---

# Install Playwright Browsers

```bash
mvn exec:java -e -Dexec.mainClass=com.microsoft.playwright.CLI -Dexec.args="install"
```

---

# Run Tests

```bash
mvn clean test
```

---

# Screenshot Location

Failed test screenshots are stored in:

target/screenshots/

---

# Parallel Execution

TestNG is configured for parallel execution using 2 threads.

---

# Notes

- No hardcoded credentials are used.
- Configurations are managed through config.properties.
- Framework follows Page Object Model design pattern.