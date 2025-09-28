# Selenium-Cucumber Automation Framework

![Java](https://img.shields.io/badge/Java-17-blue)
![Maven](https://img.shields.io/badge/Maven-3.x-red)
![GitHub Actions](https://img.shields.io/badge/GitHub_Actions-Enabled-green)

This project is a **Selenium + Cucumber** automation framework for web application testing. It supports **Selenium Grid**, generates **Cucumber** and **Extent** reports, and can be executed locally or via **GitHub Actions**.

---

## Table of Contents
- [Project Overview](#project-overview)
- [Prerequisites](#prerequisites)
- [Setup](#setup)
- [Running Tests Locally](#running-tests-locally)
- [Running Tests on Selenium Grid](#running-tests-on-selenium-grid)
- [Reports](#reports)
- [GitHub Actions Workflow](#github-actions-workflow)
- [Contributing](#contributing)


---

## Project Overview
- **Language:** Java 17  
- **Frameworks:** Selenium WebDriver, Cucumber, JUnit  
- **Reporting:** Cucumber HTML reports, Extent reports  
- **Test Management:** Scenario-based feature files using Gherkin  
- **Execution:** Supports local and remote execution via Selenium Grid  

---

## Prerequisites
- Java JDK 17 or above
- Maven 3.x
- Chrome browser installed (or desired browser)
- Internet connection (for GitHub Actions and Maven dependencies)

---

## Setup

1. Clone the repository:
   ```bash
   git clone https://github.com/athulautomation/Selenium-Cucumber.git
   cd Selenium-Cucumber
2. Build the project:
   mvn clean install -DskipTests
## Running Tests Locally:
   mvn test
   
   Reports will be generated in:
   
  Cucumber: target/cucumber-reports.html
  
  Extent: target/extent-reports/
## Running Tests on Selenium Grid
  Start Selenium Grid (Hub + Node) or use the standalone container:
  docker run -d -p 4444:4444 selenium/standalone-chrome:latest
  Run tests pointing to Grid URL:
  mvn test -DGRID_URL=http://localhost:4444/wd/hub
## Reports
  Cucumber Report: target/cucumber-reports.html
  Extent Report: target/extent-reports/
  You can upload these reports as artifacts in CI/CD pipelines for analysis.
## GitHub Actions Workflow  
  Workflow triggers: manual only (workflow_dispatch)
  Selenium Grid runs as a service container in the workflow.
  Example workflow file: .github/workflows/selenium-cucumber.yml
## Contributing
  Fork the repository
  Create a new branch (git checkout -b feature/YourFeature)
  Commit your changes (git commit -m "Add your feature")
  Push to the branch (git push origin feature/YourFeature)
  Open a Pull Request
